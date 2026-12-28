package W;

import android.view.MotionEvent;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class A {
    public static boolean a(MotionEvent motionEvent, int i5) {
        return (motionEvent.getSource() & i5) == i5;
    }
}
