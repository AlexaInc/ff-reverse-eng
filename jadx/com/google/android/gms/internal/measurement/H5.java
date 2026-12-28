package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class H5 implements InterfaceC1084u5 {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC1108x5 f14284a;

    /* renamed from: b, reason: collision with root package name */
    private final String f14285b;

    /* renamed from: c, reason: collision with root package name */
    private final Object[] f14286c;

    /* renamed from: d, reason: collision with root package name */
    private final int f14287d;

    H5(InterfaceC1108x5 interfaceC1108x5, String str, Object[] objArr) {
        this.f14284a = interfaceC1108x5;
        this.f14285b = str;
        this.f14286c = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.f14287d = charAt;
            return;
        }
        int i5 = charAt & 8191;
        int i6 = 1;
        int i7 = 13;
        while (true) {
            int i8 = i6 + 1;
            char charAt2 = str.charAt(i6);
            if (charAt2 < 55296) {
                this.f14287d = i5 | (charAt2 << i7);
                return;
            } else {
                i5 |= (charAt2 & 8191) << i7;
                i7 += 13;
                i6 = i8;
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1084u5
    public final int a() {
        int i5 = this.f14287d;
        if ((i5 & 1) != 0) {
            return 1;
        }
        return (i5 & 4) == 4 ? 3 : 2;
    }

    final String b() {
        return this.f14285b;
    }

    final Object[] c() {
        return this.f14286c;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1084u5
    public final InterfaceC1108x5 zza() {
        return this.f14284a;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1084u5
    public final boolean zzb() {
        return (this.f14287d & 2) == 2;
    }
}
