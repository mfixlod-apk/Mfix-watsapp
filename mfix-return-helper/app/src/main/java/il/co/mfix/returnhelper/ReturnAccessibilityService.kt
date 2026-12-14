package il.co.mfix.returnhelper

import android.accessibilityservice.AccessibilityService
import android.os.Handler
import android.os.Looper
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo
import java.util.Locale

class ReturnAccessibilityService : AccessibilityService() {
    private val handler = Handler(Looper.getMainLooper())
    private var sawCromite = false
    private var armedForWhatsApp = false
    private var returnPending = false

    private val whatsappPackages = setOf("com.whatsapp", "com.whatsapp.w4b")
    private val cromitePackage = "org.chromium.chrome"

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (event == null) return
        val pkg = event.packageName?.toString() ?: return

        if (event.eventType == AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED) {
            if (pkg == cromitePackage) {
                sawCromite = true
                if (!returnPending) armedForWhatsApp = false
                return
            }
            if (pkg in whatsappPackages && sawCromite) {
                armedForWhatsApp = true
                return
            }
        }

        if (event.eventType == AccessibilityEvent.TYPE_VIEW_CLICKED &&
            pkg in whatsappPackages && armedForWhatsApp && !returnPending &&
            isSendControl(event)) {
            returnPending = true
            handler.postDelayed({
                val activePackage = rootInActiveWindow?.packageName?.toString()
                if (activePackage in whatsappPackages) {
                    performGlobalAction(GLOBAL_ACTION_BACK)
                }
                armedForWhatsApp = false
                returnPending = false
                sawCromite = false
            }, 650L)
        }
    }

    private fun isSendControl(event: AccessibilityEvent): Boolean {
        val labels = mutableListOf<String>()
        event.text?.forEach { labels.add(it.toString()) }
        event.contentDescription?.toString()?.let(labels::add)
        val source: AccessibilityNodeInfo? = event.source
        source?.text?.toString()?.let(labels::add)
        source?.contentDescription?.toString()?.let(labels::add)
        val normalized = labels.joinToString(" ").lowercase(Locale.ROOT)
            .replace("ך", "כ")
        return normalized.split(Regex("[^\\p{L}]+"))
            .any { it == "send" || it == "שלח" || it == "שליחה" }
    }

    override fun onInterrupt() {
        handler.removeCallbacksAndMessages(null)
        returnPending = false
        armedForWhatsApp = false
        sawCromite = false
    }
}
