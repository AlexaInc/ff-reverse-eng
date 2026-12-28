package c3;

import android.content.Context;
import d3.InterfaceC1456b;
import l3.InterfaceC1979a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class j implements InterfaceC1456b {

    /* renamed from: a, reason: collision with root package name */
    private final r7.a f9380a;

    /* renamed from: b, reason: collision with root package name */
    private final r7.a f9381b;

    /* renamed from: c, reason: collision with root package name */
    private final r7.a f9382c;

    public j(r7.a aVar, r7.a aVar2, r7.a aVar3) {
        this.f9380a = aVar;
        this.f9381b = aVar2;
        this.f9382c = aVar3;
    }

    public static j a(r7.a aVar, r7.a aVar2, r7.a aVar3) {
        return new j(aVar, aVar2, aVar3);
    }

    public static i c(Context context, InterfaceC1979a interfaceC1979a, InterfaceC1979a interfaceC1979a2) {
        return new i(context, interfaceC1979a, interfaceC1979a2);
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        return c((Context) this.f9380a.get(), (InterfaceC1979a) this.f9381b.get(), (InterfaceC1979a) this.f9382c.get());
    }
}
