package W1;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final W1.d f5410a = new W1.d();

    private d() {
    }

    private final boolean a(android.widget.TextView textView) {
        java.lang.String replace = new kotlin.text.Regex("\\s").replace(W1.f.k(textView), "");
        int length = replace.length();
        if (length >= 12 && length <= 19) {
            int i9 = 0;
            boolean z9 = false;
            for (int i10 = length - 1; -1 < i10; i10--) {
                char charAt = replace.charAt(i10);
                if (!java.lang.Character.isDigit(charAt)) {
                    return false;
                }
                int c9 = kotlin.text.CharsKt.c(charAt);
                if (z9 && (c9 = c9 * 2) > 9) {
                    c9 = (c9 % 10) + 1;
                }
                i9 += c9;
                z9 = !z9;
            }
            if (i9 % 10 == 0) {
                return true;
            }
        }
        return false;
    }

    private final boolean b(android.widget.TextView textView) {
        if (textView.getInputType() == 32) {
            return true;
        }
        java.lang.String k9 = W1.f.k(textView);
        if (k9 == null || k9.length() == 0) {
            return false;
        }
        return android.util.Patterns.EMAIL_ADDRESS.matcher(k9).matches();
    }

    private final boolean c(android.widget.TextView textView) {
        if (textView.getInputType() == 128) {
            return true;
        }
        return textView.getTransformationMethod() instanceof android.text.method.PasswordTransformationMethod;
    }

    private final boolean d(android.widget.TextView textView) {
        return textView.getInputType() == 96;
    }

    private final boolean e(android.widget.TextView textView) {
        return textView.getInputType() == 3;
    }

    private final boolean f(android.widget.TextView textView) {
        return textView.getInputType() == 112;
    }

    public static final boolean g(android.view.View view) {
        if (!(view instanceof android.widget.TextView)) {
            return false;
        }
        W1.d dVar = f5410a;
        android.widget.TextView textView = (android.widget.TextView) view;
        return dVar.c(textView) || dVar.a(textView) || dVar.d(textView) || dVar.f(textView) || dVar.e(textView) || dVar.b(textView);
    }
}
