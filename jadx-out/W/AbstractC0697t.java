package W;

/* renamed from: W.t, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC0697t {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f5303a;

    /* renamed from: b, reason: collision with root package name */
    private static java.lang.reflect.Method f5304b;

    /* renamed from: c, reason: collision with root package name */
    private static boolean f5305c;

    /* renamed from: d, reason: collision with root package name */
    private static java.lang.reflect.Field f5306d;

    /* renamed from: W.t$a */
    public interface a {
        boolean s(android.view.KeyEvent keyEvent);
    }

    private static boolean a(android.app.ActionBar actionBar, android.view.KeyEvent keyEvent) {
        if (!f5303a) {
            try {
                f5304b = actionBar.getClass().getMethod("onMenuKeyEvent", android.view.KeyEvent.class);
            } catch (java.lang.NoSuchMethodException unused) {
            }
            f5303a = true;
        }
        java.lang.reflect.Method method = f5304b;
        if (method != null) {
            try {
                java.lang.Object invoke = method.invoke(actionBar, keyEvent);
                if (invoke == null) {
                    return false;
                }
                return ((java.lang.Boolean) invoke).booleanValue();
            } catch (java.lang.IllegalAccessException | java.lang.reflect.InvocationTargetException unused2) {
            }
        }
        return false;
    }

    private static boolean b(android.app.Activity activity, android.view.KeyEvent keyEvent) {
        activity.onUserInteraction();
        android.view.Window window = activity.getWindow();
        if (window.hasFeature(8)) {
            android.app.ActionBar actionBar = activity.getActionBar();
            if (keyEvent.getKeyCode() == 82 && actionBar != null && a(actionBar, keyEvent)) {
                return true;
            }
        }
        if (window.superDispatchKeyEvent(keyEvent)) {
            return true;
        }
        android.view.View decorView = window.getDecorView();
        if (W.X.j(decorView, keyEvent)) {
            return true;
        }
        return keyEvent.dispatch(activity, decorView != null ? decorView.getKeyDispatcherState() : null, activity);
    }

    private static boolean c(android.app.Dialog dialog, android.view.KeyEvent keyEvent) {
        android.content.DialogInterface.OnKeyListener f9 = f(dialog);
        if (f9 != null && f9.onKey(dialog, keyEvent.getKeyCode(), keyEvent)) {
            return true;
        }
        android.view.Window window = dialog.getWindow();
        if (window.superDispatchKeyEvent(keyEvent)) {
            return true;
        }
        android.view.View decorView = window.getDecorView();
        if (W.X.j(decorView, keyEvent)) {
            return true;
        }
        return keyEvent.dispatch(dialog, decorView != null ? decorView.getKeyDispatcherState() : null, dialog);
    }

    public static boolean d(android.view.View view, android.view.KeyEvent keyEvent) {
        return W.X.k(view, keyEvent);
    }

    public static boolean e(W.AbstractC0697t.a aVar, android.view.View view, android.view.Window.Callback callback, android.view.KeyEvent keyEvent) {
        if (aVar == null) {
            return false;
        }
        return android.os.Build.VERSION.SDK_INT >= 28 ? aVar.s(keyEvent) : callback instanceof android.app.Activity ? b((android.app.Activity) callback, keyEvent) : callback instanceof android.app.Dialog ? c((android.app.Dialog) callback, keyEvent) : (view != null && W.X.j(view, keyEvent)) || aVar.s(keyEvent);
    }

    private static android.content.DialogInterface.OnKeyListener f(android.app.Dialog dialog) {
        if (!f5305c) {
            try {
                java.lang.reflect.Field declaredField = android.app.Dialog.class.getDeclaredField("mOnKeyListener");
                f5306d = declaredField;
                declaredField.setAccessible(true);
            } catch (java.lang.NoSuchFieldException unused) {
            }
            f5305c = true;
        }
        java.lang.reflect.Field field = f5306d;
        if (field == null) {
            return null;
        }
        try {
            return (android.content.DialogInterface.OnKeyListener) field.get(dialog);
        } catch (java.lang.IllegalAccessException unused2) {
            return null;
        }
    }
}
