package Z4;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f5963a = new byte[0];

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f5964a;

        static {
            int[] iArr = new int[l5.EnumC2905I.values().length];
            f5964a = iArr;
            try {
                iArr[l5.EnumC2905I.LEGACY.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                f5964a[l5.EnumC2905I.CRUNCHY.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                f5964a[l5.EnumC2905I.TINK.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                f5964a[l5.EnumC2905I.RAW.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
        }
    }

    public static byte[] a(l5.C2899C.c cVar) {
        int i9 = Z4.d.a.f5964a[cVar.V().ordinal()];
        if (i9 == 1 || i9 == 2) {
            return java.nio.ByteBuffer.allocate(5).put((byte) 0).putInt(cVar.U()).array();
        }
        if (i9 == 3) {
            return java.nio.ByteBuffer.allocate(5).put((byte) 1).putInt(cVar.U()).array();
        }
        if (i9 == 4) {
            return f5963a;
        }
        throw new java.security.GeneralSecurityException("unknown output prefix type");
    }
}
