package p8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private static final byte[] f30176a = o8.d0.a("0123456789abcdef");

    public static final byte[] a() {
        return f30176a;
    }

    public static final java.lang.String b(o8.C3065e c3065e, long j9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(c3065e, "<this>");
        if (j9 > 0) {
            long j10 = j9 - 1;
            if (c3065e.h(j10) == 13) {
                java.lang.String y9 = c3065e.y(j10);
                c3065e.skip(2L);
                return y9;
            }
        }
        java.lang.String y10 = c3065e.y(j9);
        c3065e.skip(1L);
        return y10;
    }

    public static final int c(o8.C3065e c3065e, o8.N options, boolean z9) {
        int i9;
        int i10;
        o8.U u9;
        int i11;
        int i12;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(c3065e, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(options, "options");
        o8.U u10 = c3065e.f29958a;
        if (u10 == null) {
            return z9 ? -2 : -1;
        }
        byte[] bArr = u10.f29915a;
        int i13 = u10.f29916b;
        int i14 = u10.f29917c;
        int[] h9 = options.h();
        o8.U u11 = u10;
        int i15 = 0;
        int i16 = -1;
        loop0: while (true) {
            int i17 = i15 + 1;
            int i18 = h9[i15];
            int i19 = i15 + 2;
            int i20 = h9[i17];
            if (i20 != -1) {
                i16 = i20;
            }
            if (u11 == null) {
                break;
            }
            if (i18 >= 0) {
                i9 = i13 + 1;
                int i21 = bArr[i13] & 255;
                int i22 = i19 + i18;
                while (i19 != i22) {
                    if (i21 == h9[i19]) {
                        i10 = h9[i19 + i18];
                        if (i9 == i14) {
                            u11 = u11.f29920f;
                            kotlin.jvm.internal.Intrinsics.c(u11);
                            i9 = u11.f29916b;
                            bArr = u11.f29915a;
                            i14 = u11.f29917c;
                            if (u11 == u10) {
                                u11 = null;
                            }
                        }
                        if (i10 >= 0) {
                            return i10;
                        }
                        i15 = -i10;
                        i13 = i9;
                    } else {
                        i19++;
                    }
                }
                break loop0;
            }
            int i23 = i19 + (i18 * (-1));
            while (true) {
                int i24 = i13 + 1;
                int i25 = i19 + 1;
                if ((bArr[i13] & 255) != h9[i19]) {
                    break loop0;
                }
                boolean z10 = i25 == i23;
                if (i24 == i14) {
                    kotlin.jvm.internal.Intrinsics.c(u11);
                    o8.U u12 = u11.f29920f;
                    kotlin.jvm.internal.Intrinsics.c(u12);
                    i12 = u12.f29916b;
                    byte[] bArr2 = u12.f29915a;
                    i11 = u12.f29917c;
                    if (u12 != u10) {
                        u9 = u12;
                        bArr = bArr2;
                    } else {
                        if (!z10) {
                            break loop0;
                        }
                        bArr = bArr2;
                        u9 = null;
                    }
                } else {
                    u9 = u11;
                    i11 = i14;
                    i12 = i24;
                }
                if (z10) {
                    i10 = h9[i25];
                    i9 = i12;
                    i14 = i11;
                    u11 = u9;
                    break;
                }
                i13 = i12;
                i14 = i11;
                u11 = u9;
                i19 = i25;
            }
        }
        if (z9) {
            return -2;
        }
        return i16;
    }

    public static /* synthetic */ int d(o8.C3065e c3065e, o8.N n9, boolean z9, int i9, java.lang.Object obj) {
        if ((i9 & 2) != 0) {
            z9 = false;
        }
        return c(c3065e, n9, z9);
    }
}
