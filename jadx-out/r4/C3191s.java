package r4;

/* renamed from: r4.s, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C3191s {

    /* renamed from: a, reason: collision with root package name */
    private final r4.r f30539a;

    public C3191s(r4.r rVar) {
        z3.AbstractC3519k.l(rVar);
        this.f30539a = rVar;
    }

    public final void a(android.content.Context context, android.content.Intent intent) {
        com.google.android.gms.measurement.internal.X2 J9 = com.google.android.gms.measurement.internal.X2.J(context, null, null);
        com.google.android.gms.measurement.internal.C1741t2 b9 = J9.b();
        if (intent == null) {
            b9.w().a("Receiver called with null intent");
            return;
        }
        J9.a();
        java.lang.String action = intent.getAction();
        b9.v().b("Local receiver got", action);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(action)) {
            if ("com.android.vending.INSTALL_REFERRER".equals(action)) {
                b9.w().a("Install Referrer Broadcasts are deprecated");
            }
        } else {
            android.content.Intent className = new android.content.Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementService");
            className.setAction("com.google.android.gms.measurement.UPLOAD");
            b9.v().a("Starting wakeful intent.");
            this.f30539a.a(context, className);
        }
    }
}
