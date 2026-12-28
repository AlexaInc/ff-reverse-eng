package A;

import android.os.Looper;
import kotlin.jvm.functions.Function0;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private static final s7.i f0a = s7.j.a(C0000a.f2b);

    /* renamed from: b, reason: collision with root package name */
    private static final long f1b;

    /* renamed from: A.a$a, reason: collision with other inner class name */
    static final class C0000a extends G7.n implements Function0 {

        /* renamed from: b, reason: collision with root package name */
        public static final C0000a f2b = new C0000a();

        C0000a() {
            super(0);
        }

        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final e invoke() {
            return Looper.getMainLooper() != null ? c.f3a : h.f10a;
        }
    }

    static {
        long j5;
        try {
            j5 = Looper.getMainLooper().getThread().getId();
        } catch (Exception unused) {
            j5 = -1;
        }
        f1b = j5;
    }

    public static final long a() {
        return f1b;
    }
}
