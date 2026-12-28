package h4;

/* renamed from: h4.u0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C2071u0 extends com.google.android.gms.common.internal.AbstractC1177c {
    public C2071u0(android.content.Context context, android.os.Looper looper, z3.C3512d c3512d, x3.InterfaceC3422e interfaceC3422e, x3.InterfaceC3427j interfaceC3427j) {
        super(context, looper, 1, c3512d, interfaceC3422e, interfaceC3427j);
    }

    @Override // com.google.android.gms.common.internal.AbstractC1176b
    protected final java.lang.String E() {
        return "com.google.android.gms.games.internal.recall.IRecallService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC1176b
    protected final java.lang.String F() {
        return "com.google.android.gms.games.internal.recall.service.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC1176b, com.google.android.gms.common.api.a.f
    public final int k() {
        return 223600000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC1176b
    protected final /* synthetic */ android.os.IInterface s(android.os.IBinder iBinder) {
        return h4.AbstractBinderC2051k.g(iBinder);
    }

    @Override // com.google.android.gms.common.internal.AbstractC1176b
    public final com.google.android.gms.common.Feature[] v() {
        return new com.google.android.gms.common.Feature[]{T3.m.f4352e};
    }
}
