package com.harsh.dailyedge

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews

class DailyWidget : AppWidgetProvider() {
    override fun onUpdate(ctx: Context, m: AppWidgetManager, ids: IntArray) {
        render(ctx, m, ids)
        val pr = goAsync()
        Thread {
            try { Data.refresh(ctx); render(ctx, m, ids) } catch (e: Exception) { } finally { pr.finish() }
        }.start()
    }

    private fun render(ctx: Context, m: AppWidgetManager, ids: IntArray) {
        val e = Data.today(ctx)
        val v = RemoteViews(ctx.packageName, R.layout.widget)
        v.setTextViewText(R.id.verse, "“" + Data.s(e, "v") + "”")
        v.setTextViewText(R.id.ref, Data.s(e, "r"))
        v.setTextViewText(R.id.ttl, Data.s(e, "t"))
        v.setTextViewText(R.id.who, Data.s(e, "n") + " · tap to read")
        v.setImageViewResource(R.id.vbg, Data.img(ctx, "img_verse", R.drawable.bg_verse))
        v.setImageViewResource(R.id.tbg, Data.tImg(ctx, Data.s(e, "f")))
        val pi = PendingIntent.getActivity(ctx, 0, Intent(ctx, ReadActivity::class.java),
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
        v.setOnClickPendingIntent(R.id.root, pi)
        for (id in ids) m.updateAppWidget(id, v)
    }
}
