package X;

import android.view.View;
import android.view.accessibility.AccessibilityRecord;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class K {
    public static void a(AccessibilityRecord accessibilityRecord, int i5) {
        accessibilityRecord.setMaxScrollX(i5);
    }

    public static void b(AccessibilityRecord accessibilityRecord, int i5) {
        accessibilityRecord.setMaxScrollY(i5);
    }

    public static void c(AccessibilityRecord accessibilityRecord, View view, int i5) {
        accessibilityRecord.setSource(view, i5);
    }
}
