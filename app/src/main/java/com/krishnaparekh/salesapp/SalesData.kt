package com.krishnaparekh.salesapp

import org.json.JSONArray
import org.json.JSONObject
import java.util.Locale

data class Kpis(val orders: Int, val netInr: Long, val avgOrder: Int, val cancelPct: Double,
                val sellerCancelPct: Double, val amazonCancelPct: Double)
data class Ranked(val name: String, val net: Long, val lines: Int, val cancelPct: Double)
data class DailySales(val date: String, val net: Long)
data class ForecastDay(val date: String, val units: Int, val low: Int, val high: Int)
data class Forecast(val group: String, val errorPct: Double, val days: List<ForecastDay>)
data class RestockItem(val sku: String, val category: String, val stock: Int, val perDay: Double,
                       val daysLeft: Double, val reorder: Int, val riskInr: Long)
data class SalesData(val kpis: Kpis, val daily: List<DailySales>, val categories: List<Ranked>, val states: List<Ranked>,
                     val forecasts: List<Forecast>, val restock: List<RestockItem>)

private fun <T> JSONArray.map(f: (JSONObject) -> T): List<T> = (0 until length()).map { f(getJSONObject(it)) }

/** Turns the JSON file shipped inside the app into typed Kotlin objects. No internet needed. */
fun parseSales(json: String): SalesData {
    val root = JSONObject(json)
    val k = root.getJSONObject("kpis")
    fun ranked(key: String) = root.getJSONArray(key).map {
        Ranked(it.getString("name"), it.getLong("net"), it.getInt("lines"), it.getDouble("cancelPct"))
    }
    val f = root.getJSONObject("forecast")
    return SalesData(
        kpis = Kpis(k.getInt("orders"), k.getLong("netInr"), k.getInt("avgOrderInr"), k.getDouble("cancelPct"),
            k.getDouble("sellerCancelPct"), k.getDouble("amazonCancelPct")),
        daily = root.getJSONArray("daily").map { DailySales(it.getString("date"), it.getLong("net")) },
        categories = ranked("categories"),
        states = ranked("states"),
        forecasts = f.keys().asSequence().map { name ->
            val o = f.getJSONObject(name)
            Forecast(name, o.getDouble("errorPct"), o.getJSONArray("days").map {
                ForecastDay(it.getString("date"), it.getInt("units"), it.getInt("low"), it.getInt("high"))
            })
        }.toList(),
        restock = root.getJSONArray("restock").map {
            RestockItem(it.getString("sku"), it.getString("category"), it.getDouble("stock").toInt(), it.getDouble("units_per_day"),
                it.getDouble("days_of_cover"), it.getInt("reorder_units"), it.getDouble("sales_at_risk_inr").toLong())
        },
    )
}

/** Indian money format: lakh and crore. */
fun inr(v: Long): String = when {
    v >= 10_000_000 -> String.format(Locale.US, "₹%.2f crore", v / 1e7)
    v >= 100_000 -> String.format(Locale.US, "₹%.1f lakh", v / 1e5)
    else -> "₹" + grouped(v)
}

/** Indian digit grouping: 1,20,378. Written by hand because it works on every Android version. */
fun grouped(v: Long): String {
    val s = v.toString()
    if (s.length <= 3) return s
    return s.dropLast(3).reversed().chunked(2).joinToString(",").reversed() + "," + s.takeLast(3)
}

private val MONTHS = listOf("Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec")
fun shortDate(iso: String): String = iso.split("-").let { "${it[2].toInt()} ${MONTHS[it[1].toInt() - 1]}" }
