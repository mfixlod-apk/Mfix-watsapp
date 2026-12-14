# MFIX Return Helper (Android)

Small Android Accessibility Service prototype for the MFIX POS workflow.

## Intended behavior
1. MFIX POS is open in Cromite.
2. POS opens WhatsApp or WhatsApp Business using an Android intent.
3. The user manually taps Send.
4. The service looks only at the clicked control's accessibility labels. If it matches a Send label, it issues one Android Back action after 650 ms.
5. This should return to the previous Cromite screen if Android kept it in the task back stack.

## Important limitations
- This is a prototype, not yet validated on the user's generic Android 14 tablet.
- Cromite's Android package is assumed to be `org.chromium.chrome`; verify on the actual tablet. If the installed build uses a different package ID, update `cromitePackage`.
- WhatsApp may expose the send button with a different label or no accessible label. In that case no automatic return occurs; it should fail safely rather than return on a timer.
- Some WhatsApp builds may emit a click event for another control with a matching label. Test with a non-critical invoice first.
- The service does not read message bodies, contacts, invoice URLs, or send messages. It does not use network access.
- Android Accessibility is a powerful permission. Enable it only if you trust this app; review the source code before enabling.
- It does not force-close WhatsApp. It performs one Android Back action after the detected Send control click.

## Build
Open this folder in Android Studio, or use the repository GitHub Actions workflow `.github/workflows/build-return-helper.yml`.
