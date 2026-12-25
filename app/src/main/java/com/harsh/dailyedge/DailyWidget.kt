package com.harsh.dailyedge

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews

class DailyWidget : AppWidgetProvider() {
    override fun onUpdate(ctx: Context, m: AppWidgetManager, ids: IntArray) {
        val i = Data.today()
        val v = RemoteViews(ctx.packageName, R.layout.widget)
        v.setTextViewText(R.id.verse, "“" + Data.verses[i][0] + "”")
        v.setTextViewText(R.id.ref, Data.verses[i][1])
        v.setTextViewText(R.id.ttl, Data.tactics[i][0])
        v.setTextViewText(R.id.who, Data.tactics[i][1] + " · tap to read")
        v.setImageViewResource(R.id.vbg, Data.pick(ctx, "img_verse", R.drawable.bg_verse))
        v.setImageViewResource(R.id.tbg, Data.pick(ctx, "img_t$i", Data.fallback[i]))
        val pi = PendingIntent.getActivity(ctx, 0, Intent(ctx, ReadActivity::class.java),
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
        v.setOnClickPendingIntent(R.id.root, pi)
        for (id in ids) m.updateAppWidget(id, v)
    }
}
