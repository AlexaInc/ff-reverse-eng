package com.google.crypto.tink.internal;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class e extends Z4.g {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.crypto.tink.internal.o f21454a;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f21455a;

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f21456b;

        static {
            int[] iArr = new int[l5.y.c.values().length];
            f21456b = iArr;
            try {
                iArr[l5.y.c.SYMMETRIC.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                f21456b[l5.y.c.ASYMMETRIC_PRIVATE.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[l5.EnumC2905I.values().length];
            f21455a = iArr2;
            try {
                iArr2[l5.EnumC2905I.TINK.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                f21455a[l5.EnumC2905I.LEGACY.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                f21455a[l5.EnumC2905I.RAW.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                f21455a[l5.EnumC2905I.CRUNCHY.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
        }
    }

    public e(com.google.crypto.tink.internal.o oVar, Z4.y yVar) {
        a(oVar, yVar);
        this.f21454a = oVar;
    }

    private static void a(com.google.crypto.tink.internal.o oVar, Z4.y yVar) {
        int i9 = com.google.crypto.tink.internal.e.a.f21456b[oVar.d().ordinal()];
        if (i9 == 1 || i9 == 2) {
            Z4.y.b(yVar);
        }
    }
}
