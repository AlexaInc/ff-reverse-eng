package V0;

import P0.EnumC0300v;
import Y0.w;
import android.os.Build;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class h extends a {

    /* renamed from: b, reason: collision with root package name */
    private final int f2925b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(W0.h hVar) {
        super(hVar);
        Intrinsics.checkNotNullParameter(hVar, "tracker");
        this.f2925b = 7;
    }

    @Override // V0.d
    public boolean b(w wVar) {
        Intrinsics.checkNotNullParameter(wVar, "workSpec");
        EnumC0300v f5 = wVar.f3467j.f();
        if (f5 != EnumC0300v.UNMETERED) {
            return Build.VERSION.SDK_INT >= 30 && f5 == EnumC0300v.TEMPORARILY_UNMETERED;
        }
        return true;
    }

    @Override // V0.a
    protected int e() {
        return this.f2925b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // V0.a
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public boolean f(U0.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "value");
        return !eVar.a() || eVar.b();
    }
}
