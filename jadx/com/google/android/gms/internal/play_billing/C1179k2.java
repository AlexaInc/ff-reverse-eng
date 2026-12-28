package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.k2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1179k2 implements Y1 {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC1134b2 f15516a;

    /* renamed from: b, reason: collision with root package name */
    private final String f15517b;

    /* renamed from: c, reason: collision with root package name */
    private final Object[] f15518c;

    /* renamed from: d, reason: collision with root package name */
    private final int f15519d;

    C1179k2(InterfaceC1134b2 interfaceC1134b2, String str, Object[] objArr) {
        this.f15516a = interfaceC1134b2;
        this.f15517b = str;
        this.f15518c = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.f15519d = charAt;
            return;
        }
        int i5 = charAt & 8191;
        int i6 = 1;
        int i7 = 13;
        while (true) {
            int i8 = i6 + 1;
            char charAt2 = str.charAt(i6);
            if (charAt2 < 55296) {
                this.f15519d = i5 | (charAt2 << i7);
                return;
            } else {
                i5 |= (charAt2 & 8191) << i7;
                i7 += 13;
                i6 = i8;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.Y1
    public final int a() {
        int i5 = this.f15519d;
        if ((i5 & 1) != 0) {
            return 1;
        }
        return (i5 & 4) == 4 ? 3 : 2;
    }

    final String b() {
        return this.f15517b;
    }

    final Object[] c() {
        return this.f15518c;
    }

    @Override // com.google.android.gms.internal.play_billing.Y1
    public final InterfaceC1134b2 zza() {
        return this.f15516a;
    }

    @Override // com.google.android.gms.internal.play_billing.Y1
    public final boolean zzb() {
        return (this.f15519d & 2) == 2;
    }
}
