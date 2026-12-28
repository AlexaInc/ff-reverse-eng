package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.AbstractC0820j;
import com.google.android.gms.common.internal.AbstractC0816b;
import r4.InterfaceC2331f;

/* renamed from: com.google.android.gms.measurement.internal.n2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1340n2 extends AbstractC0816b {
    public C1340n2(Context context, Looper looper, AbstractC0816b.a aVar, AbstractC0816b.InterfaceC0186b interfaceC0186b) {
        super(context, looper, 93, aVar, interfaceC0186b, null);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    protected final String E() {
        return "com.google.android.gms.measurement.internal.IMeasurementService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    protected final String F() {
        return "com.google.android.gms.measurement.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b, com.google.android.gms.common.api.a.f
    public final int k() {
        return AbstractC0820j.f12944a;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    public final /* synthetic */ IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
        return queryLocalInterface instanceof InterfaceC2331f ? (InterfaceC2331f) queryLocalInterface : new C1305i2(iBinder);
    }
}
