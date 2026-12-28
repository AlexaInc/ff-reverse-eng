package b3;

import d3.AbstractC1458d;
import d3.InterfaceC1456b;
import java.util.concurrent.Executor;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class k implements InterfaceC1456b {

    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        private static final k f9043a = new k();
    }

    public static k a() {
        return a.f9043a;
    }

    public static Executor b() {
        return (Executor) AbstractC1458d.d(j.a());
    }

    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Executor get() {
        return b();
    }
}
