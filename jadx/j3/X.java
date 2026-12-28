package j3;

import android.content.Context;
import d3.InterfaceC1456b;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class X implements InterfaceC1456b {

    /* renamed from: a, reason: collision with root package name */
    private final r7.a f19447a;

    /* renamed from: b, reason: collision with root package name */
    private final r7.a f19448b;

    /* renamed from: c, reason: collision with root package name */
    private final r7.a f19449c;

    public X(r7.a aVar, r7.a aVar2, r7.a aVar3) {
        this.f19447a = aVar;
        this.f19448b = aVar2;
        this.f19449c = aVar3;
    }

    public static X a(r7.a aVar, r7.a aVar2, r7.a aVar3) {
        return new X(aVar, aVar2, aVar3);
    }

    public static W c(Context context, String str, int i5) {
        return new W(context, str, i5);
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public W get() {
        return c((Context) this.f19447a.get(), (String) this.f19448b.get(), ((Integer) this.f19449c.get()).intValue());
    }
}
