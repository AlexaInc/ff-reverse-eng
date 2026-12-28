package androidx.appcompat.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class b0 {

    static class a {
        static void a(android.view.View view, java.lang.CharSequence charSequence) {
            view.setTooltipText(charSequence);
        }
    }

    public static void a(android.view.View view, java.lang.CharSequence charSequence) {
        if (android.os.Build.VERSION.SDK_INT >= 26) {
            androidx.appcompat.widget.b0.a.a(view, charSequence);
        } else {
            androidx.appcompat.widget.e0.g(view, charSequence);
        }
    }
}
