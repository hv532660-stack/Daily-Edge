package com.harsh.dailyedge

import android.app.Activity
import android.graphics.Typeface
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

class ReadActivity : Activity() {
    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        Thread { try { Data.refresh(applicationContext) } catch (e: Exception) { } }.start()
        val gold = 0xFFE6C36A.toInt()
        val white = 0xFFEEF0F7.toInt()
        val mute = 0xFFE8E0C8.toInt()
        val d = resources.displayMetrics.density
        val e = Data.today(this)
        val mp = ViewGroup.LayoutParams.MATCH_PARENT

        fun bgImage(res: Int): ImageView {
            val iv = ImageView(this)
            iv.scaleType = ImageView.ScaleType.CENTER_CROP
            iv.setImageResource(res)
            return iv
        }
        fun scrim(a: Int): View { val s = View(this); s.setBackgroundColor(a shl 24); return s }
        fun text(parent: LinearLayout, s: String, sz: Float, c: Int, bold: Boolean = false, gap: Int = 24) {
            val x = TextView(this)
            x.text = s; x.textSize = sz; x.setTextColor(c)
            x.typeface = Typeface.create("serif", if (bold) Typeface.BOLD else Typeface.NORMAL)
            x.setLineSpacing(0f, 1.2f)
            x.setPadding(0, 0, 0, gap)
            parent.addView(x)
        }

        val page = FrameLayout(this)
        page.addView(bgImage(Data.tImg(this, Data.s(e, "f"))), FrameLayout.LayoutParams(mp, mp))
        page.addView(scrim(0x99), FrameLayout.LayoutParams(mp, mp))

        val col = LinearLayout(this)
        col.orientation = LinearLayout.VERTICAL

        val vb = FrameLayout(this)
        vb.addView(bgImage(Data.img(this, "img_verse", R.drawable.bg_verse)), FrameLayout.LayoutParams(mp, mp))
        vb.addView(scrim(0x77), FrameLayout.LayoutParams(mp, mp))
        val vt = LinearLayout(this)
        vt.orientation = LinearLayout.VERTICAL
        vt.setPadding(56, (70 * d).toInt(), 56, 40)
        text(vt, "TODAY’S WORD", 12f, gold, true, 8)
        text(vt, "“" + Data.s(e, "v") + "”", 21f, white, false, 8)
        text(vt, Data.s(e, "r"), 14f, mute, false, 8)
        text(vt, Data.s(e, "k"), 15f, white, false, 8)
        vb.addView(vt, FrameLayout.LayoutParams(mp, mp))
        col.addView(vb, LinearLayout.LayoutParams(mp, (340 * d).toInt()))

        val tt = LinearLayout(this)
        tt.orientation = LinearLayout.VERTICAL
        tt.setPadding(56, 56, 56, 90)
        text(tt, "TODAY’S TACTIC", 12f, gold, true, 8)
        text(tt, Data.s(e, "t"), 26f, white, true, 4)
        text(tt, Data.s(e, "n"), 14f, mute, false, 28)
        val heads = arrayOf("WHAT IT MEANS", "HOW IT WAS USED", "USE IT TODAY", "IF IT’S USED ON YOU")
        val keys = arrayOf("m", "h", "u", "c")
        for (k in 0..3) { text(tt, heads[k], 12f, gold, true, 6); text(tt, Data.s(e, keys[k]), 16f, white, false, 28) }
        col.addView(tt, LinearLayout.LayoutParams(mp, ViewGroup.LayoutParams.WRAP_CONTENT))

        val sv = ScrollView(this)
        sv.addView(col)
        page.addView(sv, FrameLayout.LayoutParams(mp, mp))
        setContentView(page)
    }
}
