package m5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class r {

    /* renamed from: a, reason: collision with root package name */
    private static final java.util.regex.Pattern f28889a = java.util.regex.Pattern.compile(java.lang.String.format("^projects/%s/locations/%s/keyRings/%s/cryptoKeys/%s$", "([0-9a-zA-Z\\-\\.\\_~])+", "([0-9a-zA-Z\\-\\.\\_~])+", "([0-9a-zA-Z\\-\\.\\_~])+", "([0-9a-zA-Z\\-\\.\\_~])+"), 2);

    /* renamed from: b, reason: collision with root package name */
    private static final java.util.regex.Pattern f28890b = java.util.regex.Pattern.compile(java.lang.String.format("^projects/%s/locations/%s/keyRings/%s/cryptoKeys/%s/cryptoKeyVersions/%s$", "([0-9a-zA-Z\\-\\.\\_~])+", "([0-9a-zA-Z\\-\\.\\_~])+", "([0-9a-zA-Z\\-\\.\\_~])+", "([0-9a-zA-Z\\-\\.\\_~])+", "([0-9a-zA-Z\\-\\.\\_~])+"), 2);

    public static void a(int i9) {
        if (i9 != 16 && i9 != 32) {
            throw new java.security.InvalidAlgorithmParameterException(java.lang.String.format("invalid key size %d; only 128-bit and 256-bit AES keys are supported", java.lang.Integer.valueOf(i9 * 8)));
        }
    }

    public static java.lang.String b(java.lang.String str, java.lang.String str2) {
        if (str2.toLowerCase(java.util.Locale.US).startsWith(str)) {
            return str2.substring(str.length());
        }
        throw new java.lang.IllegalArgumentException(java.lang.String.format("key URI must start with %s", str));
    }

    public static void c(int i9, int i10) {
        if (i9 < 0 || i9 > i10) {
            throw new java.security.GeneralSecurityException(java.lang.String.format("key has version %d; only keys with version in range [0..%d] are supported", java.lang.Integer.valueOf(i9), java.lang.Integer.valueOf(i10)));
        }
    }
}
