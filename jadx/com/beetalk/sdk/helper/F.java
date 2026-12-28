package com.beetalk.sdk.helper;

import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Random;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class F {

    /* renamed from: a, reason: collision with root package name */
    private static final char[] f10268a;

    static {
        StringBuilder sb = new StringBuilder();
        for (char c5 = '0'; c5 <= '9'; c5 = (char) (c5 + 1)) {
            sb.append(c5);
        }
        for (char c6 = 'a'; c6 <= 'z'; c6 = (char) (c6 + 1)) {
            sb.append(c6);
        }
        for (int i5 = 0; i5 < 10; i5++) {
            sb.append("!@#$%^&*()".charAt(i5));
        }
        f10268a = sb.toString().toCharArray();
    }

    public static String a(String str, String str2) {
        return b(str2, str, "HMACSHA256");
    }

    private static String b(String str, String str2, String str3) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes("UTF-8"), str3);
            Mac mac = Mac.getInstance(str3);
            mac.init(secretKeySpec);
            byte[] doFinal = mac.doFinal(str.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder();
            for (byte b5 : doFinal) {
                String hexString = Integer.toHexString(b5 & 255);
                if (hexString.length() == 1) {
                    sb.append('0');
                }
                sb.append(hexString);
            }
            return sb.toString();
        } catch (UnsupportedEncodingException e5) {
            e5.printStackTrace();
            return null;
        } catch (InvalidKeyException e6) {
            e6.printStackTrace();
            return null;
        } catch (NoSuchAlgorithmException e7) {
            e7.printStackTrace();
            return null;
        }
    }

    public static String c() {
        return u.a(e(d(64)));
    }

    public static String d(int i5) {
        char[] cArr = new char[i5];
        Random random = new Random();
        for (int i6 = 0; i6 < i5; i6++) {
            char[] cArr2 = f10268a;
            cArr[i6] = cArr2[random.nextInt(cArr2.length)];
        }
        return new String(cArr);
    }

    public static byte[] e(String str) {
        try {
            return MessageDigest.getInstance("SHA-256").digest(str.getBytes(StandardCharsets.UTF_8));
        } catch (NoSuchAlgorithmException e5) {
            throw new IllegalStateException("SHA-256 algorithm is not available", e5);
        }
    }

    public static String f(String str) {
        try {
            byte[] digest = MessageDigest.getInstance("MD5").digest(str.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder();
            for (byte b5 : digest) {
                sb.append(Integer.toHexString((b5 & 255) | 256).substring(1, 3));
            }
            return sb.toString();
        } catch (UnsupportedEncodingException e5) {
            C0713k.b(e5);
            return null;
        } catch (NoSuchAlgorithmException e6) {
            C0713k.b(e6);
            return null;
        }
    }
}
