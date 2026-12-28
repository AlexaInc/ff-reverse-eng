package h4;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.AbstractC0817c;
import x3.InterfaceC2478e;
import x3.InterfaceC2483j;
import z3.C2539d;

/* renamed from: h4.u0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1577u0 extends AbstractC0817c {
    public C1577u0(Context context, Looper looper, C2539d c2539d, InterfaceC2478e interfaceC2478e, InterfaceC2483j interfaceC2483j) {
        super(context, looper, 1, c2539d, interfaceC2478e, interfaceC2483j);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    protected final String E() {
        return "com.google.android.gms.games.internal.recall.IRecallService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    protected final String F() {
        return "com.google.android.gms.games.internal.recall.service.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b, com.google.android.gms.common.api.a.f
    public final int k() {
        return 223600000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    protected final /* synthetic */ IInterface s(IBinder iBinder) {
        return AbstractBinderC1557k.g(iBinder);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    public final Feature[] v() {
        return new Feature[]{T3.m.f2561e};
    }
}
