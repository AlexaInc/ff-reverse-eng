package w3;

/* loaded from: /home/user/ff_apk/classes.dex */
final class m extends com.google.android.gms.common.api.internal.BasePendingResult {

    /* renamed from: n, reason: collision with root package name */
    private final w3.i f31189n;

    public m(com.google.android.gms.common.api.c cVar, w3.i iVar) {
        super(cVar);
        this.f31189n = iVar;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    protected final w3.i e(com.google.android.gms.common.api.Status status) {
        return this.f31189n;
    }
}
