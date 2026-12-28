package h3;

import d3.InterfaceC1456b;
import i3.x;
import j3.InterfaceC1619d;
import java.util.concurrent.Executor;
import k3.InterfaceC1686b;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class d implements InterfaceC1456b {

    /* renamed from: a, reason: collision with root package name */
    private final r7.a f19085a;

    /* renamed from: b, reason: collision with root package name */
    private final r7.a f19086b;

    /* renamed from: c, reason: collision with root package name */
    private final r7.a f19087c;

    /* renamed from: d, reason: collision with root package name */
    private final r7.a f19088d;

    /* renamed from: e, reason: collision with root package name */
    private final r7.a f19089e;

    public d(r7.a aVar, r7.a aVar2, r7.a aVar3, r7.a aVar4, r7.a aVar5) {
        this.f19085a = aVar;
        this.f19086b = aVar2;
        this.f19087c = aVar3;
        this.f19088d = aVar4;
        this.f19089e = aVar5;
    }

    public static d a(r7.a aVar, r7.a aVar2, r7.a aVar3, r7.a aVar4, r7.a aVar5) {
        return new d(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static c c(Executor executor, c3.e eVar, x xVar, InterfaceC1619d interfaceC1619d, InterfaceC1686b interfaceC1686b) {
        return new c(executor, eVar, xVar, interfaceC1619d, interfaceC1686b);
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((Executor) this.f19085a.get(), (c3.e) this.f19086b.get(), (x) this.f19087c.get(), (InterfaceC1619d) this.f19088d.get(), (InterfaceC1686b) this.f19089e.get());
    }
}
