package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.AbstractC0816b;
import j$.util.Objects;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class v extends n {

    /* renamed from: g, reason: collision with root package name */
    public final IBinder f12923g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ AbstractC0816b f12924h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(AbstractC0816b abstractC0816b, int i5, IBinder iBinder, Bundle bundle) {
        super(abstractC0816b, i5, bundle);
        Objects.requireNonNull(abstractC0816b);
        this.f12924h = abstractC0816b;
        this.f12923g = iBinder;
    }

    @Override // com.google.android.gms.common.internal.n
    protected final boolean e() {
        try {
            IBinder iBinder = this.f12923g;
            AbstractC2546k.l(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            AbstractC0816b abstractC0816b = this.f12924h;
            if (!abstractC0816b.E().equals(interfaceDescriptor)) {
                String E5 = abstractC0816b.E();
                StringBuilder sb = new StringBuilder(String.valueOf(E5).length() + 34 + String.valueOf(interfaceDescriptor).length());
                sb.append("service descriptor mismatch: ");
                sb.append(E5);
                sb.append(" vs. ");
                sb.append(interfaceDescriptor);
                Log.w("GmsClient", sb.toString());
                return false;
            }
            IInterface s5 = abstractC0816b.s(this.f12923g);
            if (s5 == null || !(abstractC0816b.Y(2, 4, s5) || abstractC0816b.Y(3, 4, s5))) {
                return false;
            }
            abstractC0816b.h0(null);
            AbstractC0816b.a e02 = abstractC0816b.e0();
            Bundle x5 = abstractC0816b.x();
            if (e02 == null) {
                return true;
            }
            abstractC0816b.e0().k(x5);
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }

    @Override // com.google.android.gms.common.internal.n
    protected final void f(ConnectionResult connectionResult) {
        AbstractC0816b abstractC0816b = this.f12924h;
        if (abstractC0816b.f0() != null) {
            abstractC0816b.f0().g(connectionResult);
        }
        abstractC0816b.L(connectionResult);
    }
}
