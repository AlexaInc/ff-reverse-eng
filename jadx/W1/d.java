package W1;

import android.text.method.PasswordTransformationMethod;
import android.util.Patterns;
import android.view.View;
import android.widget.TextView;
import kotlin.text.CharsKt;
import kotlin.text.Regex;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f3266a = new d();

    private d() {
    }

    private final boolean a(TextView textView) {
        String replace = new Regex("\\s").replace(f.k(textView), "");
        int length = replace.length();
        if (length >= 12 && length <= 19) {
            int i5 = 0;
            boolean z5 = false;
            for (int i6 = length - 1; -1 < i6; i6--) {
                char charAt = replace.charAt(i6);
                if (!Character.isDigit(charAt)) {
                    return false;
                }
                int c5 = CharsKt.c(charAt);
                if (z5 && (c5 = c5 * 2) > 9) {
                    c5 = (c5 % 10) + 1;
                }
                i5 += c5;
                z5 = !z5;
            }
            if (i5 % 10 == 0) {
                return true;
            }
        }
        return false;
    }

    private final boolean b(TextView textView) {
        if (textView.getInputType() == 32) {
            return true;
        }
        String k5 = f.k(textView);
        if (k5 == null || k5.length() == 0) {
            return false;
        }
        return Patterns.EMAIL_ADDRESS.matcher(k5).matches();
    }

    private final boolean c(TextView textView) {
        if (textView.getInputType() == 128) {
            return true;
        }
        return textView.getTransformationMethod() instanceof PasswordTransformationMethod;
    }

    private final boolean d(TextView textView) {
        return textView.getInputType() == 96;
    }

    private final boolean e(TextView textView) {
        return textView.getInputType() == 3;
    }

    private final boolean f(TextView textView) {
        return textView.getInputType() == 112;
    }

    public static final boolean g(View view) {
        if (!(view instanceof TextView)) {
            return false;
        }
        d dVar = f3266a;
        TextView textView = (TextView) view;
        return dVar.c(textView) || dVar.a(textView) || dVar.d(textView) || dVar.f(textView) || dVar.e(textView) || dVar.b(textView);
    }
}
