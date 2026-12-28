package m0;

import android.text.Editable;
import androidx.emoji2.text.o;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class b extends Editable.Factory {

    /* renamed from: a, reason: collision with root package name */
    private static final Object f21842a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private static volatile Editable.Factory f21843b;

    /* renamed from: c, reason: collision with root package name */
    private static Class f21844c;

    private b() {
        try {
            f21844c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, b.class.getClassLoader());
        } catch (Throwable unused) {
        }
    }

    public static Editable.Factory getInstance() {
        if (f21843b == null) {
            synchronized (f21842a) {
                try {
                    if (f21843b == null) {
                        f21843b = new b();
                    }
                } finally {
                }
            }
        }
        return f21843b;
    }

    @Override // android.text.Editable.Factory
    public Editable newEditable(CharSequence charSequence) {
        Class cls = f21844c;
        return cls != null ? o.c(cls, charSequence) : super.newEditable(charSequence);
    }
}
