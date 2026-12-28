package i3;

import android.content.Context;
import d3.InterfaceC1456b;
import j3.InterfaceC1618c;
import j3.InterfaceC1619d;
import java.util.concurrent.Executor;
import k3.InterfaceC1686b;
import l3.InterfaceC1979a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class s implements InterfaceC1456b {

    /* renamed from: a, reason: collision with root package name */
    private final r7.a f19343a;

    /* renamed from: b, reason: collision with root package name */
    private final r7.a f19344b;

    /* renamed from: c, reason: collision with root package name */
    private final r7.a f19345c;

    /* renamed from: d, reason: collision with root package name */
    private final r7.a f19346d;

    /* renamed from: e, reason: collision with root package name */
    private final r7.a f19347e;

    /* renamed from: f, reason: collision with root package name */
    private final r7.a f19348f;

    /* renamed from: g, reason: collision with root package name */
    private final r7.a f19349g;

    /* renamed from: h, reason: collision with root package name */
    private final r7.a f19350h;

    /* renamed from: i, reason: collision with root package name */
    private final r7.a f19351i;

    public s(r7.a aVar, r7.a aVar2, r7.a aVar3, r7.a aVar4, r7.a aVar5, r7.a aVar6, r7.a aVar7, r7.a aVar8, r7.a aVar9) {
        this.f19343a = aVar;
        this.f19344b = aVar2;
        this.f19345c = aVar3;
        this.f19346d = aVar4;
        this.f19347e = aVar5;
        this.f19348f = aVar6;
        this.f19349g = aVar7;
        this.f19350h = aVar8;
        this.f19351i = aVar9;
    }

    public static s a(r7.a aVar, r7.a aVar2, r7.a aVar3, r7.a aVar4, r7.a aVar5, r7.a aVar6, r7.a aVar7, r7.a aVar8, r7.a aVar9) {
        return new s(aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9);
    }

    public static r c(Context context, c3.e eVar, InterfaceC1619d interfaceC1619d, x xVar, Executor executor, InterfaceC1686b interfaceC1686b, InterfaceC1979a interfaceC1979a, InterfaceC1979a interfaceC1979a2, InterfaceC1618c interfaceC1618c) {
        return new r(context, eVar, interfaceC1619d, xVar, executor, interfaceC1686b, interfaceC1979a, interfaceC1979a2, interfaceC1618c);
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public r get() {
        return c((Context) this.f19343a.get(), (c3.e) this.f19344b.get(), (InterfaceC1619d) this.f19345c.get(), (x) this.f19346d.get(), (Executor) this.f19347e.get(), (InterfaceC1686b) this.f19348f.get(), (InterfaceC1979a) this.f19349g.get(), (InterfaceC1979a) this.f19350h.get(), (InterfaceC1618c) this.f19351i.get());
    }
}
