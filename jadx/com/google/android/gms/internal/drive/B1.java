package com.google.android.gms.internal.drive;

import com.google.android.gms.internal.drive.T0;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class B1 implements InterfaceC0872o1 {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC0878q1 f13724a;

    /* renamed from: b, reason: collision with root package name */
    private final String f13725b;

    /* renamed from: c, reason: collision with root package name */
    private final Object[] f13726c;

    /* renamed from: d, reason: collision with root package name */
    private final int f13727d;

    B1(InterfaceC0878q1 interfaceC0878q1, String str, Object[] objArr) {
        this.f13724a = interfaceC0878q1;
        this.f13725b = str;
        this.f13726c = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.f13727d = charAt;
            return;
        }
        int i5 = charAt & 8191;
        int i6 = 13;
        int i7 = 1;
        while (true) {
            int i8 = i7 + 1;
            char charAt2 = str.charAt(i7);
            if (charAt2 < 55296) {
                this.f13727d = i5 | (charAt2 << i6);
                return;
            } else {
                i5 |= (charAt2 & 8191) << i6;
                i6 += 13;
                i7 = i8;
            }
        }
    }

    @Override // com.google.android.gms.internal.drive.InterfaceC0872o1
    public final int a() {
        return (this.f13727d & 1) == 1 ? T0.c.f13905i : T0.c.f13906j;
    }

    @Override // com.google.android.gms.internal.drive.InterfaceC0872o1
    public final boolean b() {
        return (this.f13727d & 2) == 2;
    }

    @Override // com.google.android.gms.internal.drive.InterfaceC0872o1
    public final InterfaceC0878q1 c() {
        return this.f13724a;
    }

    final String d() {
        return this.f13725b;
    }

    final Object[] e() {
        return this.f13726c;
    }
}
