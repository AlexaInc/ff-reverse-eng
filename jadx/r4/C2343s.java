package r4;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.measurement.internal.C1381t2;
import com.google.android.gms.measurement.internal.X2;
import z3.AbstractC2546k;

/* renamed from: r4.s, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2343s {

    /* renamed from: a, reason: collision with root package name */
    private final r f22991a;

    public C2343s(r rVar) {
        AbstractC2546k.l(rVar);
        this.f22991a = rVar;
    }

    public final void a(Context context, Intent intent) {
        X2 J5 = X2.J(context, null, null);
        C1381t2 b5 = J5.b();
        if (intent == null) {
            b5.w().a("Receiver called with null intent");
            return;
        }
        J5.a();
        String action = intent.getAction();
        b5.v().b("Local receiver got", action);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(action)) {
            if ("com.android.vending.INSTALL_REFERRER".equals(action)) {
                b5.w().a("Install Referrer Broadcasts are deprecated");
            }
        } else {
            Intent className = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementService");
            className.setAction("com.google.android.gms.measurement.UPLOAD");
            b5.v().a("Starting wakeful intent.");
            this.f22991a.a(context, className);
        }
    }
}
