package c4;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class f extends com.google.android.gms.common.internal.AbstractC1177c {

    /* renamed from: K, reason: collision with root package name */
    private final p3.g f12386K;

    public f(android.content.Context context, android.os.Looper looper, z3.C3512d c3512d, p3.g gVar, com.google.android.gms.common.api.c.a aVar, com.google.android.gms.common.api.c.b bVar) {
        super(context, looper, 68, c3512d, aVar, bVar);
        p3.f fVar = new p3.f(gVar == null ? p3.g.f30166d : gVar);
        fVar.a(c4.b.a());
        this.f12386K = new p3.g(fVar);
    }

    @Override // com.google.android.gms.common.internal.AbstractC1176b
    protected final android.os.Bundle A() {
        return this.f12386K.a();
    }

    @Override // com.google.android.gms.common.internal.AbstractC1176b
    protected final java.lang.String E() {
        return "com.google.android.gms.auth.api.credentials.internal.ICredentialsService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC1176b
    protected final java.lang.String F() {
        return "com.google.android.gms.auth.api.credentials.service.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC1176b, com.google.android.gms.common.api.a.f
    public final int k() {
        return 12800000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC1176b
    protected final /* synthetic */ android.os.IInterface s(android.os.IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        android.os.IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        return queryLocalInterface instanceof c4.g ? (c4.g) queryLocalInterface : new c4.g(iBinder);
    }
}
