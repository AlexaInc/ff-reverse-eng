package W;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class U {

    /* renamed from: a, reason: collision with root package name */
    private static java.util.Map f5190a = j$.util.DesugarCollections.synchronizedMap(new java.util.WeakHashMap());

    private static class a {
        static float a(android.view.VelocityTracker velocityTracker, int i9) {
            return velocityTracker.getAxisVelocity(i9);
        }
    }

    public static void a(android.view.VelocityTracker velocityTracker, android.view.MotionEvent motionEvent) {
        velocityTracker.addMovement(motionEvent);
        if (android.os.Build.VERSION.SDK_INT < 34 && motionEvent.getSource() == 4194304) {
            if (!f5190a.containsKey(velocityTracker)) {
                f5190a.put(velocityTracker, new W.V());
            }
            ((W.V) f5190a.get(velocityTracker)).a(motionEvent);
        }
    }

    public static void b(android.view.VelocityTracker velocityTracker, int i9) {
        c(velocityTracker, i9, Float.MAX_VALUE);
    }

    public static void c(android.view.VelocityTracker velocityTracker, int i9, float f9) {
        velocityTracker.computeCurrentVelocity(i9, f9);
        W.V e9 = e(velocityTracker);
        if (e9 != null) {
            e9.c(i9, f9);
        }
    }

    public static float d(android.view.VelocityTracker velocityTracker, int i9) {
        if (android.os.Build.VERSION.SDK_INT >= 34) {
            return W.U.a.a(velocityTracker, i9);
        }
        if (i9 == 0) {
            return velocityTracker.getXVelocity();
        }
        if (i9 == 1) {
            return velocityTracker.getYVelocity();
        }
        W.V e9 = e(velocityTracker);
        if (e9 != null) {
            return e9.d(i9);
        }
        return 0.0f;
    }

    private static W.V e(android.view.VelocityTracker velocityTracker) {
        return (W.V) f5190a.get(velocityTracker);
    }
}
