package W;

import android.graphics.Rect;
import android.view.Gravity;

/* renamed from: W.s, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC0387s {
    public static void a(int i5, int i6, int i7, Rect rect, Rect rect2, int i8) {
        Gravity.apply(i5, i6, i7, rect, rect2, i8);
    }

    public static int b(int i5, int i6) {
        return Gravity.getAbsoluteGravity(i5, i6);
    }
}
