package com.google.android.gms.common.moduleinstall.internal;

import E3.e;
import E3.f;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import d4.AbstractC1459a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class a extends AbstractC1459a implements IInterface {
    a(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService");
    }

    public final void M1(e eVar, ApiFeatureRequest apiFeatureRequest) {
        Parcel f5 = f();
        d4.c.d(f5, eVar);
        d4.c.c(f5, apiFeatureRequest);
        g(1, f5);
    }

    public final void N1(e eVar, ApiFeatureRequest apiFeatureRequest, f fVar) {
        Parcel f5 = f();
        d4.c.d(f5, eVar);
        d4.c.c(f5, apiFeatureRequest);
        d4.c.d(f5, fVar);
        g(2, f5);
    }
}
