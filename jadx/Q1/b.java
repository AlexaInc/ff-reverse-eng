package Q1;

import java.security.MessageDigest;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private static final char[] f2101a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static String a(String str) {
        try {
            return b(str.getBytes());
        } catch (Exception e5) {
            e5.printStackTrace();
            return null;
        }
    }

    public static String b(byte[] bArr) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bArr);
            byte[] digest = messageDigest.digest();
            char[] cArr = new char[32];
            int i5 = 0;
            for (int i6 = 0; i6 < 16; i6++) {
                byte b5 = digest[i6];
                int i7 = i5 + 1;
                char[] cArr2 = f2101a;
                cArr[i5] = cArr2[(b5 >>> 4) & 15];
                i5 += 2;
                cArr[i7] = cArr2[b5 & 15];
            }
            return new String(cArr);
        } catch (Exception e5) {
            e5.printStackTrace();
            return null;
        }
    }
}
