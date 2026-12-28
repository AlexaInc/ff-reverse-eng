package androidx.core.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    private static java.lang.reflect.Method f9309a;

    /* renamed from: b, reason: collision with root package name */
    private static boolean f9310b;

    /* renamed from: c, reason: collision with root package name */
    private static java.lang.reflect.Field f9311c;

    /* renamed from: d, reason: collision with root package name */
    private static boolean f9312d;

    static class a {
        static void a(android.widget.PopupWindow popupWindow, boolean z9) {
            popupWindow.setOverlapAnchor(z9);
        }

        static void b(android.widget.PopupWindow popupWindow, int i9) {
            popupWindow.setWindowLayoutType(i9);
        }
    }

    public static void a(android.widget.PopupWindow popupWindow, boolean z9) {
        if (android.os.Build.VERSION.SDK_INT >= 23) {
            androidx.core.widget.g.a.a(popupWindow, z9);
            return;
        }
        if (!f9312d) {
            try {
                java.lang.reflect.Field declaredField = android.widget.PopupWindow.class.getDeclaredField("mOverlapAnchor");
                f9311c = declaredField;
                declaredField.setAccessible(true);
            } catch (java.lang.NoSuchFieldException e9) {
                android.util.Log.i("PopupWindowCompatApi21", "Could not fetch mOverlapAnchor field from PopupWindow", e9);
            }
            f9312d = true;
        }
        java.lang.reflect.Field field = f9311c;
        if (field != null) {
            try {
                field.set(popupWindow, java.lang.Boolean.valueOf(z9));
            } catch (java.lang.IllegalAccessException e10) {
                android.util.Log.i("PopupWindowCompatApi21", "Could not set overlap anchor field in PopupWindow", e10);
            }
        }
    }

    public static void b(android.widget.PopupWindow popupWindow, int i9) {
        if (android.os.Build.VERSION.SDK_INT >= 23) {
            androidx.core.widget.g.a.b(popupWindow, i9);
            return;
        }
        if (!f9310b) {
            try {
                java.lang.reflect.Method declaredMethod = android.widget.PopupWindow.class.getDeclaredMethod("setWindowLayoutType", java.lang.Integer.TYPE);
                f9309a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (java.lang.Exception unused) {
            }
            f9310b = true;
        }
        java.lang.reflect.Method method = f9309a;
        if (method != null) {
            try {
                method.invoke(popupWindow, java.lang.Integer.valueOf(i9));
            } catch (java.lang.Exception unused2) {
            }
        }
    }

    public static void c(android.widget.PopupWindow popupWindow, android.view.View view, int i9, int i10, int i11) {
        popupWindow.showAsDropDown(view, i9, i10, i11);
    }
}
