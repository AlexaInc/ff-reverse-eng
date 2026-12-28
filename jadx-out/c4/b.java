package c4;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private static final java.security.SecureRandom f12384a = new java.security.SecureRandom();

    public static java.lang.String a() {
        byte[] bArr = new byte[16];
        f12384a.nextBytes(bArr);
        return android.util.Base64.encodeToString(bArr, 11);
    }
}
