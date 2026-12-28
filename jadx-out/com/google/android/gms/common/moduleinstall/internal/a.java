package com.google.android.gms.common.moduleinstall.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class a extends d4.AbstractC1900a implements android.os.IInterface {
    a(android.os.IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService");
    }

    public final void M1(E3.e eVar, com.google.android.gms.common.moduleinstall.internal.ApiFeatureRequest apiFeatureRequest) {
        android.os.Parcel f9 = f();
        d4.c.d(f9, eVar);
        d4.c.c(f9, apiFeatureRequest);
        g(1, f9);
    }

    public final void N1(E3.e eVar, com.google.android.gms.common.moduleinstall.internal.ApiFeatureRequest apiFeatureRequest, E3.f fVar) {
        android.os.Parcel f9 = f();
        d4.c.d(f9, eVar);
        d4.c.c(f9, apiFeatureRequest);
        d4.c.d(f9, fVar);
        g(2, f9);
    }
}
