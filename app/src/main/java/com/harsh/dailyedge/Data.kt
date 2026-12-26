package com.harsh.dailyedge

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import java.util.Calendar

object Data {
    const val BASE = "https://raw.githubusercontent.com/hv532660-stack/Daily-Edge/main/content/part_"
    const val START = 20813L

    val fallback = intArrayOf(R.drawable.bg_t0, R.drawable.bg_t1, R.drawable.bg_t2, R.drawable.bg_t3, R.drawable.bg_t4, R.drawable.bg_t5, R.drawable.bg_t6)

    fun s(o: JSONObject, k: String): String = o.optString(k, "")

    private fun part(ctx: Context, n: Int): String? {
        val p = ctx.getSharedPreferences("c", Context.MODE_PRIVATE).getString("p" + n, null)
        if (p != null) return p
        return try { ctx.assets.open("part_" + n + ".json").bufferedReader().use { it.readText() } } catch (e: Exception) { null }
    }

    fun all(ctx: Context): List<JSONObject> {
        val out = ArrayList<JSONObject>()
        var n = 1
        while (n < 100) {
            val t = part(ctx, n) ?: break
            try {
                val a = JSONArray(t)
                for (i in 0 until a.length()) out.add(a.getJSONObject(i))
            } catch (e: Exception) { }
            n++
        }
        return out
    }

    fun today(ctx: Context): JSONObject {
        val l = all(ctx)
        if (l.isEmpty()) return JSONObject()
        val c = Calendar.getInstance()
        val local = c.timeInMillis + c.timeZone.getOffset(c.timeInMillis)
        val d = (Math.floorDiv(local, 86400000L) - START).toInt()
        return l[Math.floorMod(d, l.size)]
    }

    fun img(ctx: Context, name: String, fb: Int): Int {
        val id = ctx.resources.getIdentifier(name, "drawable", ctx.packageName)
        return if (id != 0) id else fb
    }

    fun tImg(ctx: Context, key: String): Int {
        val name = if (key == "sparta") "img_t2" else "img_" + key
        return img(ctx, name, fallback[Math.abs(key.hashCode()) % 7])
    }

    // Downloads new content parts from GitHub (content/part_1.json, part_2.json ...)
    fun refresh(ctx: Context) {
        val sp = ctx.getSharedPreferences("c", Context.MODE_PRIVATE)
        val now = System.currentTimeMillis()
        if (now - sp.getLong("t", 0L) < 6 * 3600 * 1000L) return
        var n = 1
        while (n < 100) {
            try {
                val c = URL(BASE + n + ".json").openConnection() as HttpURLConnection
                c.connectTimeout = 4000
                c.readTimeout = 4000
                if (c.responseCode != 200) break
                val txt = c.inputStream.bufferedReader().use { it.readText() }
                JSONArray(txt)
                sp.edit().putString("p" + n, txt).apply()
            } catch (e: Exception) { return }
            n++
        }
        sp.edit().putLong("t", now).apply()
    }
}
