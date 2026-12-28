package j3;

import d3.InterfaceC1456b;
import l3.InterfaceC1979a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class N implements InterfaceC1456b {

    /* renamed from: a, reason: collision with root package name */
    private final r7.a f19430a;

    /* renamed from: b, reason: collision with root package name */
    private final r7.a f19431b;

    /* renamed from: c, reason: collision with root package name */
    private final r7.a f19432c;

    /* renamed from: d, reason: collision with root package name */
    private final r7.a f19433d;

    /* renamed from: e, reason: collision with root package name */
    private final r7.a f19434e;

    public N(r7.a aVar, r7.a aVar2, r7.a aVar3, r7.a aVar4, r7.a aVar5) {
        this.f19430a = aVar;
        this.f19431b = aVar2;
        this.f19432c = aVar3;
        this.f19433d = aVar4;
        this.f19434e = aVar5;
    }

    public static N a(r7.a aVar, r7.a aVar2, r7.a aVar3, r7.a aVar4, r7.a aVar5) {
        return new N(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static M c(InterfaceC1979a interfaceC1979a, InterfaceC1979a interfaceC1979a2, Object obj, Object obj2, r7.a aVar) {
        return new M(interfaceC1979a, interfaceC1979a2, (AbstractC1620e) obj, (W) obj2, aVar);
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public M get() {
        return c((InterfaceC1979a) this.f19430a.get(), (InterfaceC1979a) this.f19431b.get(), this.f19432c.get(), this.f19433d.get(), this.f19434e);
    }
}
