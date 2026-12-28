package h4;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class m1 extends com.google.android.gms.common.internal.AbstractC1177c {

    /* renamed from: K, reason: collision with root package name */
    private final h4.f1 f24463K;

    public m1(android.content.Context context, android.os.Looper looper, z3.C3512d c3512d, h4.f1 f1Var, x3.InterfaceC3422e interfaceC3422e, x3.InterfaceC3427j interfaceC3427j) {
        super(context, looper, 1, c3512d, interfaceC3422e, interfaceC3427j);
        this.f24463K = f1Var;
    }

    @Override // com.google.android.gms.common.internal.AbstractC1176b
    protected final android.os.Bundle A() {
        android.os.Bundle bundle = new android.os.Bundle();
        h4.f1 f1Var = this.f24463K;
        bundle.putInt("com.google.android.gms.games.key.API_VERSION", f1Var.f24440a);
        bundle.putString("com.google.android.gms.games.key.gamePackageName", f1Var.f24441b);
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.AbstractC1176b
    protected final java.lang.String E() {
        return "com.google.android.gms.games.internal.connect.IGamesConnectService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC1176b
    protected final java.lang.String F() {
        return "com.google.android.gms.games.internal.connect.service.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC1176b
    public final boolean T() {
        return true;
    }

    @Override // com.google.android.gms.common.internal.AbstractC1176b, com.google.android.gms.common.api.a.f
    public final int k() {
        return 213000000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC1176b
    protected final /* synthetic */ android.os.IInterface s(android.os.IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        android.os.IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.games.internal.connect.IGamesConnectService");
        return queryLocalInterface instanceof h4.C2037d ? (h4.C2037d) queryLocalInterface : new h4.C2037d(iBinder);
    }
}
