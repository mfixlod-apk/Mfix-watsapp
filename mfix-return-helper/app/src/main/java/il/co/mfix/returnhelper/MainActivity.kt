package il.co.mfix.returnhelper

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val pad = (20 * resources.displayMetrics.density).toInt()
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(pad, pad, pad, pad)
        }
        val title = TextView(this).apply {
            text = "MFIX – חזרה אוטומטית לקופה"
            textSize = 22f
        }
        val info = TextView(this).apply {
            text = "\nהאפליקציה ממתינה לפתיחת WhatsApp מתוך Cromite. אחרי לחיצה על כפתור שליחה מזוהה, היא מבצעת חזרה אחת למסך הקודם.\n\nהיא לא שולחת הודעות, לא קוראת תוכן הודעות ולא מתחברת לאינטרנט.\n\nיש להפעיל את שירות הנגישות במסך ההגדרות של Android."
            textSize = 16f
        }
        val button = Button(this).apply {
            text = "פתיחת הגדרות נגישות"
            setOnClickListener { startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)) }
        }
        layout.addView(title)
        layout.addView(info)
        layout.addView(button)
        setContentView(layout)
    }
}
