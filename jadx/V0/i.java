package V0;

import Y0.w;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class i extends a {

    /* renamed from: b, reason: collision with root package name */
    private final int f2926b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(W0.h hVar) {
        super(hVar);
        Intrinsics.checkNotNullParameter(hVar, "tracker");
        this.f2926b = 9;
    }

    @Override // V0.d
    public boolean b(w wVar) {
        Intrinsics.checkNotNullParameter(wVar, "workSpec");
        return wVar.f3467j.k();
    }

    @Override // V0.a
    protected int e() {
        return this.f2926b;
    }

    @Override // V0.a
    public /* bridge */ /* synthetic */ boolean f(Object obj) {
        return g(((Boolean) obj).booleanValue());
    }

    protected boolean g(boolean z5) {
        return !z5;
    }
}
