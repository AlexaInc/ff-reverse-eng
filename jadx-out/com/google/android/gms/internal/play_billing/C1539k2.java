package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.k2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C1539k2 implements com.google.android.gms.internal.play_billing.Y1 {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.internal.play_billing.InterfaceC1494b2 f18599a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f18600b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.Object[] f18601c;

    /* renamed from: d, reason: collision with root package name */
    private final int f18602d;

    C1539k2(com.google.android.gms.internal.play_billing.InterfaceC1494b2 interfaceC1494b2, java.lang.String str, java.lang.Object[] objArr) {
        this.f18599a = interfaceC1494b2;
        this.f18600b = str;
        this.f18601c = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.f18602d = charAt;
            return;
        }
        int i9 = charAt & 8191;
        int i10 = 1;
        int i11 = 13;
        while (true) {
            int i12 = i10 + 1;
            char charAt2 = str.charAt(i10);
            if (charAt2 < 55296) {
                this.f18602d = i9 | (charAt2 << i11);
                return;
            } else {
                i9 |= (charAt2 & 8191) << i11;
                i11 += 13;
                i10 = i12;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.Y1
    public final int a() {
        int i9 = this.f18602d;
        if ((i9 & 1) != 0) {
            return 1;
        }
        return (i9 & 4) == 4 ? 3 : 2;
    }

    final java.lang.String b() {
        return this.f18600b;
    }

    final java.lang.Object[] c() {
        return this.f18601c;
    }

    @Override // com.google.android.gms.internal.play_billing.Y1
    public final com.google.android.gms.internal.play_billing.InterfaceC1494b2 zza() {
        return this.f18599a;
    }

    @Override // com.google.android.gms.internal.play_billing.Y1
    public final boolean zzb() {
        return (this.f18602d & 2) == 2;
    }
}
