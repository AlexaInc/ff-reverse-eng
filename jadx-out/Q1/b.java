package Q1;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private static final char[] f3501a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static java.lang.String a(java.lang.String str) {
        try {
            return b(str.getBytes());
        } catch (java.lang.Exception e9) {
            e9.printStackTrace();
            return null;
        }
    }

    public static java.lang.String b(byte[] bArr) {
        try {
            java.security.MessageDigest messageDigest = java.security.MessageDigest.getInstance("MD5");
            messageDigest.update(bArr);
            byte[] digest = messageDigest.digest();
            char[] cArr = new char[32];
            int i9 = 0;
            for (int i10 = 0; i10 < 16; i10++) {
                byte b9 = digest[i10];
                int i11 = i9 + 1;
                char[] cArr2 = f3501a;
                cArr[i9] = cArr2[(b9 >>> 4) & 15];
                i9 += 2;
                cArr[i11] = cArr2[b9 & 15];
            }
            return new java.lang.String(cArr);
        } catch (java.lang.Exception e9) {
            e9.printStackTrace();
            return null;
        }
    }
}
