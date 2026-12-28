package Z0;

import P0.AbstractC0299u;
import Q0.S;
import android.text.TextUtils;
import androidx.work.impl.WorkDatabase;
import java.util.List;

/* renamed from: Z0.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC0422e {

    /* renamed from: a, reason: collision with root package name */
    private static final String f3643a = AbstractC0299u.i("EnqueueRunnable");

    public static boolean a(Q0.G g5) {
        S h5 = g5.h();
        WorkDatabase q5 = h5.q();
        q5.e();
        try {
            AbstractC0423f.a(q5, h5.j(), g5);
            boolean e5 = e(g5);
            q5.D();
            return e5;
        } finally {
            q5.i();
        }
    }

    public static void b(Q0.G g5) {
        if (!g5.i()) {
            if (a(g5)) {
                f(g5);
            }
        } else {
            throw new IllegalStateException("WorkContinuation has cycles (" + g5 + ")");
        }
    }

    private static boolean c(Q0.G g5) {
        boolean d5 = d(g5.h(), g5.g(), (String[]) Q0.G.m(g5).toArray(new String[0]), g5.e(), g5.c());
        g5.l();
        return d5;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0163  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean d(Q0.S r18, java.util.List r19, java.lang.String[] r20, java.lang.String r21, P0.EnumC0288i r22) {
        /*
            Method dump skipped, instructions count: 491
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Z0.AbstractC0422e.d(Q0.S, java.util.List, java.lang.String[], java.lang.String, P0.i):boolean");
    }

    private static boolean e(Q0.G g5) {
        List<Q0.G> f5 = g5.f();
        boolean z5 = false;
        if (f5 != null) {
            for (Q0.G g6 : f5) {
                if (g6.k()) {
                    AbstractC0299u.e().k(f3643a, "Already enqueued work ids (" + TextUtils.join(", ", g6.d()) + ")");
                } else {
                    z5 |= e(g6);
                }
            }
        }
        return c(g5) | z5;
    }

    public static void f(Q0.G g5) {
        S h5 = g5.h();
        androidx.work.impl.a.f(h5.j(), h5.q(), h5.o());
    }
}
