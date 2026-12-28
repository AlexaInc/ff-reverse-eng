package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
final class B1 implements com.google.android.gms.internal.drive.InterfaceC1232o1 {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.internal.drive.InterfaceC1238q1 f16807a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f16808b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.Object[] f16809c;

    /* renamed from: d, reason: collision with root package name */
    private final int f16810d;

    B1(com.google.android.gms.internal.drive.InterfaceC1238q1 interfaceC1238q1, java.lang.String str, java.lang.Object[] objArr) {
        this.f16807a = interfaceC1238q1;
        this.f16808b = str;
        this.f16809c = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.f16810d = charAt;
            return;
        }
        int i9 = charAt & 8191;
        int i10 = 13;
        int i11 = 1;
        while (true) {
            int i12 = i11 + 1;
            char charAt2 = str.charAt(i11);
            if (charAt2 < 55296) {
                this.f16810d = i9 | (charAt2 << i10);
                return;
            } else {
                i9 |= (charAt2 & 8191) << i10;
                i10 += 13;
                i11 = i12;
            }
        }
    }

    @Override // com.google.android.gms.internal.drive.InterfaceC1232o1
    public final int a() {
        return (this.f16810d & 1) == 1 ? com.google.android.gms.internal.drive.T0.c.f16988i : com.google.android.gms.internal.drive.T0.c.f16989j;
    }

    @Override // com.google.android.gms.internal.drive.InterfaceC1232o1
    public final boolean b() {
        return (this.f16810d & 2) == 2;
    }

    @Override // com.google.android.gms.internal.drive.InterfaceC1232o1
    public final com.google.android.gms.internal.drive.InterfaceC1238q1 c() {
        return this.f16807a;
    }

    final java.lang.String d() {
        return this.f16808b;
    }

    final java.lang.Object[] e() {
        return this.f16809c;
    }
}
