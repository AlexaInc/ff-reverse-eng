package D3;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import w3.InterfaceC2441d;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private final List f350a;

    /* renamed from: b, reason: collision with root package name */
    private final Executor f351b;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private final List f352a = new ArrayList();

        /* renamed from: b, reason: collision with root package name */
        private Executor f353b;

        public a a(InterfaceC2441d interfaceC2441d) {
            this.f352a.add(interfaceC2441d);
            return this;
        }

        public d b() {
            return new d(this.f352a, null, this.f353b, true, null);
        }
    }

    /* synthetic */ d(List list, D3.a aVar, Executor executor, boolean z5, g gVar) {
        AbstractC2546k.m(list, "APIs must not be null.");
        AbstractC2546k.b(!list.isEmpty(), "APIs must not be empty.");
        if (executor != null) {
            AbstractC2546k.m(aVar, "Listener must not be null when listener executor is set.");
        }
        this.f350a = list;
        this.f351b = executor;
    }

    public static a d() {
        return new a();
    }

    public List a() {
        return this.f350a;
    }

    public D3.a b() {
        return null;
    }

    public Executor c() {
        return this.f351b;
    }
}
