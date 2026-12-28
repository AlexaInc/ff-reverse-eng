package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
final class H5 implements com.google.android.gms.internal.measurement.InterfaceC1444u5 {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.internal.measurement.InterfaceC1468x5 f17367a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f17368b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.Object[] f17369c;

    /* renamed from: d, reason: collision with root package name */
    private final int f17370d;

    H5(com.google.android.gms.internal.measurement.InterfaceC1468x5 interfaceC1468x5, java.lang.String str, java.lang.Object[] objArr) {
        this.f17367a = interfaceC1468x5;
        this.f17368b = str;
        this.f17369c = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.f17370d = charAt;
            return;
        }
        int i9 = charAt & 8191;
        int i10 = 1;
        int i11 = 13;
        while (true) {
            int i12 = i10 + 1;
            char charAt2 = str.charAt(i10);
            if (charAt2 < 55296) {
                this.f17370d = i9 | (charAt2 << i11);
                return;
            } else {
                i9 |= (charAt2 & 8191) << i11;
                i11 += 13;
                i10 = i12;
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1444u5
    public final int a() {
        int i9 = this.f17370d;
        if ((i9 & 1) != 0) {
            return 1;
        }
        return (i9 & 4) == 4 ? 3 : 2;
    }

    final java.lang.String b() {
        return this.f17368b;
    }

    final java.lang.Object[] c() {
        return this.f17369c;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1444u5
    public final com.google.android.gms.internal.measurement.InterfaceC1468x5 zza() {
        return this.f17367a;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1444u5
    public final boolean zzb() {
        return (this.f17370d & 2) == 2;
    }
}
