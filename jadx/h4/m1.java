package h4;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.internal.AbstractC0817c;
import x3.InterfaceC2478e;
import x3.InterfaceC2483j;
import z3.C2539d;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class m1 extends AbstractC0817c {

    /* renamed from: K, reason: collision with root package name */
    private final f1 f19206K;

    public m1(Context context, Looper looper, C2539d c2539d, f1 f1Var, InterfaceC2478e interfaceC2478e, InterfaceC2483j interfaceC2483j) {
        super(context, looper, 1, c2539d, interfaceC2478e, interfaceC2483j);
        this.f19206K = f1Var;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    protected final Bundle A() {
        Bundle bundle = new Bundle();
        f1 f1Var = this.f19206K;
        bundle.putInt("com.google.android.gms.games.key.API_VERSION", f1Var.f19183a);
        bundle.putString("com.google.android.gms.games.key.gamePackageName", f1Var.f19184b);
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    protected final String E() {
        return "com.google.android.gms.games.internal.connect.IGamesConnectService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    protected final String F() {
        return "com.google.android.gms.games.internal.connect.service.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    public final boolean T() {
        return true;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b, com.google.android.gms.common.api.a.f
    public final int k() {
        return 213000000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    protected final /* synthetic */ IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.games.internal.connect.IGamesConnectService");
        return queryLocalInterface instanceof C1543d ? (C1543d) queryLocalInterface : new C1543d(iBinder);
    }
}
