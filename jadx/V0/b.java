package V0;

import Y0.w;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class b extends a {

    /* renamed from: b, reason: collision with root package name */
    private final int f2916b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(W0.h hVar) {
        super(hVar);
        Intrinsics.checkNotNullParameter(hVar, "tracker");
        this.f2916b = 6;
    }

    @Override // V0.d
    public boolean b(w wVar) {
        Intrinsics.checkNotNullParameter(wVar, "workSpec");
        return wVar.f3467j.i();
    }

    @Override // V0.a
    protected int e() {
        return this.f2916b;
    }

    @Override // V0.a
    public /* bridge */ /* synthetic */ boolean f(Object obj) {
        return g(((Boolean) obj).booleanValue());
    }

    protected boolean g(boolean z5) {
        return !z5;
    }
}
