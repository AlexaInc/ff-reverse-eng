package B3;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class e extends com.google.android.gms.common.internal.AbstractC1177c {

    /* renamed from: K, reason: collision with root package name */
    private final z3.p f130K;

    public e(android.content.Context context, android.os.Looper looper, z3.C3512d c3512d, z3.p pVar, x3.InterfaceC3422e interfaceC3422e, x3.InterfaceC3427j interfaceC3427j) {
        super(context, looper, 270, c3512d, interfaceC3422e, interfaceC3427j);
        this.f130K = pVar;
    }

    @Override // com.google.android.gms.common.internal.AbstractC1176b
    protected final android.os.Bundle A() {
        return this.f130K.b();
    }

    @Override // com.google.android.gms.common.internal.AbstractC1176b
    protected final java.lang.String E() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC1176b
    protected final java.lang.String F() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC1176b
    protected final boolean I() {
        return true;
    }

    @Override // com.google.android.gms.common.internal.AbstractC1176b, com.google.android.gms.common.api.a.f
    public final int k() {
        return 203400000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC1176b
    protected final /* synthetic */ android.os.IInterface s(android.os.IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        android.os.IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return queryLocalInterface instanceof B3.a ? (B3.a) queryLocalInterface : new B3.a(iBinder);
    }

    @Override // com.google.android.gms.common.internal.AbstractC1176b
    public final com.google.android.gms.common.Feature[] v() {
        return d4.d.f23315b;
    }
}
