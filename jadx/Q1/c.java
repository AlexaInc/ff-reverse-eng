package Q1;

import android.view.View;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class c {
    public static void a(View view, int i5) {
        if (view == null || view.getVisibility() == i5 || !b(i5)) {
            return;
        }
        view.setVisibility(i5);
    }

    private static boolean b(int i5) {
        return i5 == 0 || i5 == 8 || i5 == 4;
    }
}
