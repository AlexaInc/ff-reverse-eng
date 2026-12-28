package B3;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.AbstractC0817c;
import x3.InterfaceC2478e;
import x3.InterfaceC2483j;
import z3.C2539d;
import z3.p;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class e extends AbstractC0817c {

    /* renamed from: K, reason: collision with root package name */
    private final p f116K;

    public e(Context context, Looper looper, C2539d c2539d, p pVar, InterfaceC2478e interfaceC2478e, InterfaceC2483j interfaceC2483j) {
        super(context, looper, 270, c2539d, interfaceC2478e, interfaceC2483j);
        this.f116K = pVar;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    protected final Bundle A() {
        return this.f116K.b();
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    protected final String E() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    protected final String F() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    protected final boolean I() {
        return true;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b, com.google.android.gms.common.api.a.f
    public final int k() {
        return 203400000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    protected final /* synthetic */ IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return queryLocalInterface instanceof a ? (a) queryLocalInterface : new a(iBinder);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    public final Feature[] v() {
        return d4.d.f18374b;
    }
}
