package Z4;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    private final l5.C2897A f5975a;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f5976a;

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f5977b;

        static {
            int[] iArr = new int[Z4.l.b.values().length];
            f5977b = iArr;
            try {
                iArr[Z4.l.b.TINK.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                f5977b[Z4.l.b.LEGACY.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                f5977b[Z4.l.b.RAW.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                f5977b[Z4.l.b.CRUNCHY.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[l5.EnumC2905I.values().length];
            f5976a = iArr2;
            try {
                iArr2[l5.EnumC2905I.TINK.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                f5976a[l5.EnumC2905I.LEGACY.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
            try {
                f5976a[l5.EnumC2905I.RAW.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused7) {
            }
            try {
                f5976a[l5.EnumC2905I.CRUNCHY.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused8) {
            }
        }
    }

    public enum b {
        TINK,
        LEGACY,
        RAW,
        CRUNCHY
    }

    private l(l5.C2897A c2897a) {
        this.f5975a = c2897a;
    }

    public static Z4.l a(java.lang.String str, byte[] bArr, Z4.l.b bVar) {
        return new Z4.l((l5.C2897A) l5.C2897A.W().t(str).u(com.google.crypto.tink.shaded.protobuf.AbstractC1818h.f(bArr)).s(c(bVar)).c());
    }

    static l5.EnumC2905I c(Z4.l.b bVar) {
        int i9 = Z4.l.a.f5977b[bVar.ordinal()];
        if (i9 == 1) {
            return l5.EnumC2905I.TINK;
        }
        if (i9 == 2) {
            return l5.EnumC2905I.LEGACY;
        }
        if (i9 == 3) {
            return l5.EnumC2905I.RAW;
        }
        if (i9 == 4) {
            return l5.EnumC2905I.CRUNCHY;
        }
        throw new java.lang.IllegalArgumentException("Unknown output prefix type");
    }

    l5.C2897A b() {
        return this.f5975a;
    }
}
