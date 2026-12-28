package w3;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class m extends BasePendingResult {

    /* renamed from: n, reason: collision with root package name */
    private final i f23277n;

    public m(com.google.android.gms.common.api.c cVar, i iVar) {
        super(cVar);
        this.f23277n = iVar;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    protected final i e(Status status) {
        return this.f23277n;
    }
}
