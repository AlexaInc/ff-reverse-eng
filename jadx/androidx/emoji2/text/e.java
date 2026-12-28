package androidx.emoji2.text;

import android.os.Build;
import android.text.TextPaint;
import androidx.emoji2.text.f;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class e implements f.e {

    /* renamed from: b, reason: collision with root package name */
    private static final ThreadLocal f6749b = new ThreadLocal();

    /* renamed from: a, reason: collision with root package name */
    private final TextPaint f6750a;

    e() {
        TextPaint textPaint = new TextPaint();
        this.f6750a = textPaint;
        textPaint.setTextSize(10.0f);
    }

    private static StringBuilder b() {
        ThreadLocal threadLocal = f6749b;
        if (threadLocal.get() == null) {
            threadLocal.set(new StringBuilder());
        }
        return (StringBuilder) threadLocal.get();
    }

    @Override // androidx.emoji2.text.f.e
    public boolean a(CharSequence charSequence, int i5, int i6, int i7) {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 < 23 && i7 > i8) {
            return false;
        }
        StringBuilder b5 = b();
        b5.setLength(0);
        while (i5 < i6) {
            b5.append(charSequence.charAt(i5));
            i5++;
        }
        return M.c.a(this.f6750a, b5.toString());
    }
}
