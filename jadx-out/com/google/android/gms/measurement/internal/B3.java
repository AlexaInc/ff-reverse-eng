package com.google.android.gms.measurement.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class B3 {

    /* renamed from: a, reason: collision with root package name */
    final android.content.Context f18812a;

    /* renamed from: b, reason: collision with root package name */
    java.lang.String f18813b;

    /* renamed from: c, reason: collision with root package name */
    java.lang.String f18814c;

    /* renamed from: d, reason: collision with root package name */
    java.lang.String f18815d;

    /* renamed from: e, reason: collision with root package name */
    java.lang.Boolean f18816e;

    /* renamed from: f, reason: collision with root package name */
    long f18817f;

    /* renamed from: g, reason: collision with root package name */
    com.google.android.gms.internal.measurement.zzdh f18818g;

    /* renamed from: h, reason: collision with root package name */
    boolean f18819h;

    /* renamed from: i, reason: collision with root package name */
    final java.lang.Long f18820i;

    /* renamed from: j, reason: collision with root package name */
    java.lang.String f18821j;

    public B3(android.content.Context context, com.google.android.gms.internal.measurement.zzdh zzdhVar, java.lang.Long l9) {
        this.f18819h = true;
        z3.AbstractC3519k.l(context);
        android.content.Context applicationContext = context.getApplicationContext();
        z3.AbstractC3519k.l(applicationContext);
        this.f18812a = applicationContext;
        this.f18820i = l9;
        if (zzdhVar != null) {
            this.f18818g = zzdhVar;
            this.f18813b = zzdhVar.f18039f;
            this.f18814c = zzdhVar.f18038e;
            this.f18815d = zzdhVar.f18037d;
            this.f18819h = zzdhVar.f18036c;
            this.f18817f = zzdhVar.f18035b;
            this.f18821j = zzdhVar.f18041h;
            android.os.Bundle bundle = zzdhVar.f18040g;
            if (bundle != null) {
                this.f18816e = java.lang.Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }
}
