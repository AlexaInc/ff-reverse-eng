package W;

import android.os.Build;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import j$.util.DesugarCollections;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class U {

    /* renamed from: a, reason: collision with root package name */
    private static Map f3046a = DesugarCollections.synchronizedMap(new WeakHashMap());

    private static class a {
        static float a(VelocityTracker velocityTracker, int i5) {
            return velocityTracker.getAxisVelocity(i5);
        }
    }

    public static void a(VelocityTracker velocityTracker, MotionEvent motionEvent) {
        velocityTracker.addMovement(motionEvent);
        if (Build.VERSION.SDK_INT < 34 && motionEvent.getSource() == 4194304) {
            if (!f3046a.containsKey(velocityTracker)) {
                f3046a.put(velocityTracker, new V());
            }
            ((V) f3046a.get(velocityTracker)).a(motionEvent);
        }
    }

    public static void b(VelocityTracker velocityTracker, int i5) {
        c(velocityTracker, i5, Float.MAX_VALUE);
    }

    public static void c(VelocityTracker velocityTracker, int i5, float f5) {
        velocityTracker.computeCurrentVelocity(i5, f5);
        V e5 = e(velocityTracker);
        if (e5 != null) {
            e5.c(i5, f5);
        }
    }

    public static float d(VelocityTracker velocityTracker, int i5) {
        if (Build.VERSION.SDK_INT >= 34) {
            return a.a(velocityTracker, i5);
        }
        if (i5 == 0) {
            return velocityTracker.getXVelocity();
        }
        if (i5 == 1) {
            return velocityTracker.getYVelocity();
        }
        V e5 = e(velocityTracker);
        if (e5 != null) {
            return e5.d(i5);
        }
        return 0.0f;
    }

    private static V e(VelocityTracker velocityTracker) {
        return (V) f3046a.get(velocityTracker);
    }
}
