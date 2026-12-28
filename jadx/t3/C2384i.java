package t3;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;

/* renamed from: t3.i, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C2384i extends AbstractC2387l {
    C2384i(com.google.android.gms.common.api.c cVar) {
        super(cVar);
    }

    @Override // com.google.android.gms.common.api.internal.a
    protected final /* bridge */ /* synthetic */ void n(a.b bVar) {
        C2382g c2382g = (C2382g) bVar;
        ((C2394s) c2382g.D()).M1(new BinderC2383h(this), c2382g.o0());
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    protected final /* bridge */ /* synthetic */ w3.i e(Status status) {
        return status;
    }
}
