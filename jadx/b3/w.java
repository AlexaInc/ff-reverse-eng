package b3;

import d3.InterfaceC1456b;
import l3.InterfaceC1979a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class w implements InterfaceC1456b {

    /* renamed from: a, reason: collision with root package name */
    private final r7.a f9060a;

    /* renamed from: b, reason: collision with root package name */
    private final r7.a f9061b;

    /* renamed from: c, reason: collision with root package name */
    private final r7.a f9062c;

    /* renamed from: d, reason: collision with root package name */
    private final r7.a f9063d;

    /* renamed from: e, reason: collision with root package name */
    private final r7.a f9064e;

    public w(r7.a aVar, r7.a aVar2, r7.a aVar3, r7.a aVar4, r7.a aVar5) {
        this.f9060a = aVar;
        this.f9061b = aVar2;
        this.f9062c = aVar3;
        this.f9063d = aVar4;
        this.f9064e = aVar5;
    }

    public static w a(r7.a aVar, r7.a aVar2, r7.a aVar3, r7.a aVar4, r7.a aVar5) {
        return new w(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static u c(InterfaceC1979a interfaceC1979a, InterfaceC1979a interfaceC1979a2, h3.e eVar, i3.r rVar, i3.v vVar) {
        return new u(interfaceC1979a, interfaceC1979a2, eVar, rVar, vVar);
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public u get() {
        return c((InterfaceC1979a) this.f9060a.get(), (InterfaceC1979a) this.f9061b.get(), (h3.e) this.f9062c.get(), (i3.r) this.f9063d.get(), (i3.v) this.f9064e.get());
    }
}
