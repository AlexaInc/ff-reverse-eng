package h3;

import d3.AbstractC1458d;
import d3.InterfaceC1456b;
import l3.InterfaceC1979a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class g implements InterfaceC1456b {

    /* renamed from: a, reason: collision with root package name */
    private final r7.a f19090a;

    public g(r7.a aVar) {
        this.f19090a = aVar;
    }

    public static i3.f a(InterfaceC1979a interfaceC1979a) {
        return (i3.f) AbstractC1458d.d(f.a(interfaceC1979a));
    }

    public static g b(r7.a aVar) {
        return new g(aVar);
    }

    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public i3.f get() {
        return a((InterfaceC1979a) this.f19090a.get());
    }
}
