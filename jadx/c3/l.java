package c3;

import android.content.Context;
import d3.InterfaceC1456b;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class l implements InterfaceC1456b {

    /* renamed from: a, reason: collision with root package name */
    private final r7.a f9388a;

    /* renamed from: b, reason: collision with root package name */
    private final r7.a f9389b;

    public l(r7.a aVar, r7.a aVar2) {
        this.f9388a = aVar;
        this.f9389b = aVar2;
    }

    public static l a(r7.a aVar, r7.a aVar2) {
        return new l(aVar, aVar2);
    }

    public static k c(Context context, Object obj) {
        return new k(context, (i) obj);
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public k get() {
        return c((Context) this.f9388a.get(), this.f9389b.get());
    }
}
