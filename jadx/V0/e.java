package V0;

import P0.EnumC0300v;
import Y0.w;
import android.os.Build;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class e extends a {

    /* renamed from: b, reason: collision with root package name */
    private final int f2918b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(W0.h hVar) {
        super(hVar);
        Intrinsics.checkNotNullParameter(hVar, "tracker");
        this.f2918b = 7;
    }

    @Override // V0.d
    public boolean b(w wVar) {
        Intrinsics.checkNotNullParameter(wVar, "workSpec");
        return wVar.f3467j.f() == EnumC0300v.CONNECTED;
    }

    @Override // V0.a
    protected int e() {
        return this.f2918b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // V0.a
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public boolean f(U0.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "value");
        return Build.VERSION.SDK_INT >= 26 ? (eVar.a() && eVar.d()) ? false : true : !eVar.a();
    }
}
