package V0;

import Y0.w;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class c extends a {

    /* renamed from: b, reason: collision with root package name */
    private final int f2917b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(W0.c cVar) {
        super(cVar);
        Intrinsics.checkNotNullParameter(cVar, "tracker");
        this.f2917b = 5;
    }

    @Override // V0.d
    public boolean b(w wVar) {
        Intrinsics.checkNotNullParameter(wVar, "workSpec");
        return wVar.f3467j.h();
    }

    @Override // V0.a
    protected int e() {
        return this.f2917b;
    }

    @Override // V0.a
    public /* bridge */ /* synthetic */ boolean f(Object obj) {
        return g(((Boolean) obj).booleanValue());
    }

    protected boolean g(boolean z5) {
        return !z5;
    }
}
