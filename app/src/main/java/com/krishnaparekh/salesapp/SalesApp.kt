package com.krishnaparekh.salesapp

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ShowChart
import androidx.compose.material.icons.outlined.Category
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Inventory2
import androidx.compose.material.icons.outlined.Place
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

private val Indigo = Color(0xFF202A63)
private val Marigold = Color(0xFFFFB52E)
private val Blue = Color(0xFF257DE0)
private val Soft = Color(0xFF5C6073)
private val Tint = Color(0xFFEEF3FB)
private val Grey = Color(0xFFB9BECB)

enum class Tab(val label: String, val icon: ImageVector) {
    Home("Home", Icons.Outlined.Home),
    Categories("Products", Icons.Outlined.Category),
    States("States", Icons.Outlined.Place),
    Forecast("Forecast", Icons.AutoMirrored.Outlined.ShowChart),
    Restock("Restock", Icons.Outlined.Inventory2),
}

@Composable
fun SalesApp(data: SalesData, start: Tab = Tab.Home) {
    var tab by rememberSaveable { mutableStateOf(start) }
    MaterialTheme(colorScheme = lightColorScheme(primary = Indigo, surface = Color.White, background = Color.White, secondaryContainer = Tint)) {
        Scaffold(bottomBar = {
            NavigationBar(containerColor = Color.White) {
                Tab.entries.forEach { t ->
                    NavigationBarItem(selected = tab == t, onClick = { tab = t }, icon = { Icon(t.icon, contentDescription = null) }, label = { Text(t.label, maxLines = 1) })
                }
            }
        }) { pad ->
            var group by rememberSaveable { mutableStateOf("All") }
            LazyColumn(Modifier.fillMaxSize().padding(bottom = pad.calculateBottomPadding()), contentPadding = PaddingValues(bottom = 24.dp)) {
                when (tab) {
                    Tab.Home -> home(data)
                    Tab.Categories -> ranking("Sets and kurtas lead", "Net sales by category", data.categories)
                    Tab.States -> ranking("Three states make 40%", "Net sales by state", data.states)
                    Tab.Forecast -> forecast(data.forecasts, group) { group = it }
                    Tab.Restock -> restock(data.restock)
                }
            }
        }
    }
}

@Composable
private fun Header(title: String, sub: String, content: @Composable ColumnScope.() -> Unit = {}) {
    Column(Modifier.fillMaxWidth().background(Indigo).statusBarsPadding().padding(20.dp)) {
        Text(title, color = Color.White, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Text(sub, color = Color(0xFFCFD5EF), style = MaterialTheme.typography.bodyMedium)
        content()
    }
}

@Composable
private fun Note(text: String) = Text(text, Modifier.padding(horizontal = 20.dp, vertical = 8.dp), color = Soft, style = MaterialTheme.typography.bodySmall)

@Composable
private fun Section(text: String) = Text(text, Modifier.padding(start = 20.dp, end = 20.dp, top = 24.dp, bottom = 8.dp), style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)

private fun LazyListScope.home(d: SalesData) {
    item {
        Header("Amazon India sales", "One clothing seller, April to June 2022") {
            Spacer(Modifier.height(20.dp))
            Text(inr(d.kpis.netInr), color = Marigold, style = MaterialTheme.typography.displaySmall, fontWeight = FontWeight.Bold)
            Text("net sales", color = Color.White)
            Row(Modifier.padding(top = 20.dp), horizontalArrangement = Arrangement.spacedBy(28.dp)) {
                listOf(grouped(d.kpis.orders.toLong()) to "orders", "₹${d.kpis.avgOrder}" to "average order", "${d.kpis.cancelPct}%" to "cancelled").forEach { (v, l) ->
                    Column { Text(v, color = Color.White, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold); Text(l, color = Color(0xFFCFD5EF), style = MaterialTheme.typography.bodySmall) }
                }
            }
        }
    }
    item {
        Section("Daily net sales")
        LineChart(d.daily.map { it.net.toFloat() }, "Daily net sales with 7 day average", average = true)
        AxisDates(d.daily.first().date, d.daily.last().date)
        Note("Grey is each day, blue is the 7-day average. Best day: ${d.daily.maxBy { it.net }.let { "${shortDate(it.date)}, ${inr(it.net)}" }}.")
    }
    item {
        Section("Who ships matters")
        Bar("Shipped by seller", d.kpis.sellerCancelPct / 20, "${d.kpis.sellerCancelPct}% cancelled")
        Bar("Shipped by Amazon", d.kpis.amazonCancelPct / 20, "${d.kpis.amazonCancelPct}% cancelled")
        Note("Portfolio project by Krishna Parekh, MCA. Public Kaggle data. Not connected to Amazon.")
    }
}

private fun LazyListScope.ranking(title: String, sub: String, rows: List<Ranked>) {
    item { Header(title, sub); Spacer(Modifier.height(12.dp)) }
    val max = rows.maxOf { it.net }.toDouble()
    items(rows, key = { it.name }) { Bar(it.name, it.net / max, inr(it.net), "${grouped(it.lines.toLong())} lines, ${it.cancelPct}% cancelled") }
}

@OptIn(ExperimentalMaterial3Api::class)
private fun LazyListScope.forecast(all: List<Forecast>, group: String, onPick: (String) -> Unit) {
    val f = all.first { it.group == group }
    item {
        Header("${grouped(f.days.sumOf { it.units }.toLong())} units", "expected in the 14 days after the data ends")
        Row(Modifier.horizontalScroll(rememberScrollState()).padding(horizontal = 20.dp, vertical = 12.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            all.forEach { FilterChip(selected = it.group == group, onClick = { onPick(it.group) }, label = { Text(it.group) }) }
        }
        LineChart(f.days.map { it.units.toFloat() }, "14 day forecast", low = f.days.map { it.low.toFloat() }, high = f.days.map { it.high.toFloat() })
        AxisDates(f.days.first().date, f.days.last().date)
        Note("Average error in backtests: ${f.errorPct}%. The shaded band held about 80% of past errors.")
    }
    items(f.days, key = { it.date }) { d ->
        Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 10.dp)) {
            Text(shortDate(d.date), Modifier.weight(1f)); Text("${d.low} to ${d.high}", color = Soft); Text(grouped(d.units.toLong()), Modifier.width(72.dp), fontWeight = FontWeight.Bold, textAlign = androidx.compose.ui.text.style.TextAlign.End)
        }
        HorizontalDivider(Modifier.padding(horizontal = 20.dp), color = Tint)
    }
}

private fun LazyListScope.restock(rows: List<RestockItem>) {
    item { Header("Reorder first", "Fast sellers with less than 30 days of stock"); Note("The stock file has no date. Check current stock before ordering.") }
    items(rows, key = { it.sku }) { r ->
        Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(r.sku, fontWeight = FontWeight.Bold)
                Text("${r.category}. ${r.stock} left, sells ${r.perDay} a day", color = Soft, style = MaterialTheme.typography.bodySmall)
                Text(if (r.daysLeft < 1) "Under 1 day of stock" else "${r.daysLeft} days of stock", color = if (r.daysLeft < 3) Color(0xFFB3261E) else Soft, style = MaterialTheme.typography.bodySmall)
            }
            Column(horizontalAlignment = Alignment.End) { Text("+${r.reorder}", style = MaterialTheme.typography.titleLarge, color = Indigo, fontWeight = FontWeight.Bold); Text("units", color = Soft, style = MaterialTheme.typography.bodySmall) }
        }
        HorizontalDivider(Modifier.padding(horizontal = 20.dp), color = Tint)
    }
}

@Composable
private fun Bar(name: String, share: Double, value: String, detail: String? = null) {
    Column(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp)) {
        Row { Text(name, Modifier.weight(1f)); Text(value, fontWeight = FontWeight.Bold) }
        Box(Modifier.padding(vertical = 5.dp).fillMaxWidth().height(10.dp)) {
            Box(Modifier.fillMaxWidth(share.toFloat().coerceIn(0.005f, 1f)).fillMaxHeight().background(Blue, RoundedCornerShape(topEnd = 4.dp, bottomEnd = 4.dp)))
        }
        if (detail != null) Text(detail, color = Soft, style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
private fun AxisDates(a: String, b: String) = Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp), horizontalArrangement = Arrangement.SpaceBetween) {
    Text(shortDate(a), color = Soft, style = MaterialTheme.typography.bodySmall); Text(shortDate(b), color = Soft, style = MaterialTheme.typography.bodySmall)
}

/** Line chart drawn on a Canvas. The vertical axis starts at zero. */
@Composable
private fun LineChart(values: List<Float>, label: String, average: Boolean = false, low: List<Float>? = null, high: List<Float>? = null) {
    Canvas(Modifier.fillMaxWidth().height(170.dp).padding(horizontal = 20.dp, vertical = 8.dp).semantics { contentDescription = label }) {
        val top = (high ?: values).max() * 1.05f
        fun x(i: Int) = i * size.width / (values.size - 1)
        fun y(v: Float) = size.height * (1 - v / top)
        fun path(v: List<Float>, from: Int = 0) = Path().apply { v.forEachIndexed { i, p -> if (i == 0) moveTo(x(i + from), y(p)) else lineTo(x(i + from), y(p)) } }
        drawLine(Grey, androidx.compose.ui.geometry.Offset(0f, size.height), androidx.compose.ui.geometry.Offset(size.width, size.height))
        if (low != null && high != null) {
            val band = path(high); low.indices.reversed().forEach { band.lineTo(x(it), y(low[it])) }; band.close()
            drawPath(band, Blue.copy(alpha = .15f))
        }
        drawPath(path(values), if (average) Grey else Blue, style = Stroke(if (average) 1.5.dp.toPx() else 2.5.dp.toPx()))
        if (average) drawPath(path(values.windowed(7) { it.average().toFloat() }, from = 6), Blue, style = Stroke(2.5.dp.toPx()))
    }
}
