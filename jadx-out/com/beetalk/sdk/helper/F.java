package com.beetalk.sdk.helper;

/* loaded from: /home/user/ff_apk/classes.dex */
public class F {

    /* renamed from: a, reason: collision with root package name */
    private static final char[] f13351a;

    static {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        for (char c9 = '0'; c9 <= '9'; c9 = (char) (c9 + 1)) {
            sb.append(c9);
        }
        for (char c10 = 'a'; c10 <= 'z'; c10 = (char) (c10 + 1)) {
            sb.append(c10);
        }
        for (int i9 = 0; i9 < 10; i9++) {
            sb.append("!@#$%^&*()".charAt(i9));
        }
        f13351a = sb.toString().toCharArray();
    }

    public static java.lang.String a(java.lang.String str, java.lang.String str2) {
        return b(str2, str, "HMACSHA256");
    }

    private static java.lang.String b(java.lang.String str, java.lang.String str2, java.lang.String str3) {
        try {
            javax.crypto.spec.SecretKeySpec secretKeySpec = new javax.crypto.spec.SecretKeySpec(str2.getBytes("UTF-8"), str3);
            javax.crypto.Mac mac = javax.crypto.Mac.getInstance(str3);
            mac.init(secretKeySpec);
            byte[] doFinal = mac.doFinal(str.getBytes("UTF-8"));
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            for (byte b9 : doFinal) {
                java.lang.String hexString = java.lang.Integer.toHexString(b9 & 255);
                if (hexString.length() == 1) {
                    sb.append('0');
                }
                sb.append(hexString);
            }
            return sb.toString();
        } catch (java.io.UnsupportedEncodingException e9) {
            e9.printStackTrace();
            return null;
        } catch (java.security.InvalidKeyException e10) {
            e10.printStackTrace();
            return null;
        } catch (java.security.NoSuchAlgorithmException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public static java.lang.String c() {
        return com.beetalk.sdk.helper.u.a(e(d(64)));
    }

    public static java.lang.String d(int i9) {
        char[] cArr = new char[i9];
        java.util.Random random = new java.util.Random();
        for (int i10 = 0; i10 < i9; i10++) {
            char[] cArr2 = f13351a;
            cArr[i10] = cArr2[random.nextInt(cArr2.length)];
        }
        return new java.lang.String(cArr);
    }

    public static byte[] e(java.lang.String str) {
        try {
            return java.security.MessageDigest.getInstance("SHA-256").digest(str.getBytes(java.nio.charset.StandardCharsets.UTF_8));
        } catch (java.security.NoSuchAlgorithmException e9) {
            throw new java.lang.IllegalStateException("SHA-256 algorithm is not available", e9);
        }
    }

    public static java.lang.String f(java.lang.String str) {
        try {
            byte[] digest = java.security.MessageDigest.getInstance("MD5").digest(str.getBytes("UTF-8"));
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            for (byte b9 : digest) {
                sb.append(java.lang.Integer.toHexString((b9 & 255) | 256).substring(1, 3));
            }
            return sb.toString();
        } catch (java.io.UnsupportedEncodingException e9) {
            com.beetalk.sdk.helper.C1073k.b(e9);
            return null;
        } catch (java.security.NoSuchAlgorithmException e10) {
            com.beetalk.sdk.helper.C1073k.b(e10);
            return null;
        }
    }
}
