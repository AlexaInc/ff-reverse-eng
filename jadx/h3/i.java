package h3;

import android.content.Context;
import d3.AbstractC1458d;
import d3.InterfaceC1456b;
import i3.x;
import j3.InterfaceC1619d;
import l3.InterfaceC1979a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class i implements InterfaceC1456b {

    /* renamed from: a, reason: collision with root package name */
    private final r7.a f19091a;

    /* renamed from: b, reason: collision with root package name */
    private final r7.a f19092b;

    /* renamed from: c, reason: collision with root package name */
    private final r7.a f19093c;

    /* renamed from: d, reason: collision with root package name */
    private final r7.a f19094d;

    public i(r7.a aVar, r7.a aVar2, r7.a aVar3, r7.a aVar4) {
        this.f19091a = aVar;
        this.f19092b = aVar2;
        this.f19093c = aVar3;
        this.f19094d = aVar4;
    }

    public static i a(r7.a aVar, r7.a aVar2, r7.a aVar3, r7.a aVar4) {
        return new i(aVar, aVar2, aVar3, aVar4);
    }

    public static x c(Context context, InterfaceC1619d interfaceC1619d, i3.f fVar, InterfaceC1979a interfaceC1979a) {
        return (x) AbstractC1458d.d(h.a(context, interfaceC1619d, fVar, interfaceC1979a));
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public x get() {
        return c((Context) this.f19091a.get(), (InterfaceC1619d) this.f19092b.get(), (i3.f) this.f19093c.get(), (InterfaceC1979a) this.f19094d.get());
    }
}
