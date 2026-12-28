package X;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class K {
    public static void a(android.view.accessibility.AccessibilityRecord accessibilityRecord, int i9) {
        accessibilityRecord.setMaxScrollX(i9);
    }

    public static void b(android.view.accessibility.AccessibilityRecord accessibilityRecord, int i9) {
        accessibilityRecord.setMaxScrollY(i9);
    }

    public static void c(android.view.accessibility.AccessibilityRecord accessibilityRecord, android.view.View view, int i9) {
        accessibilityRecord.setSource(view, i9);
    }
}
