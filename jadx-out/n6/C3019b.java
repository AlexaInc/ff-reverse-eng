package n6;

/* renamed from: n6.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C3019b {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Object f29676a = new java.lang.Object();

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f29677b;

    /* renamed from: c, reason: collision with root package name */
    private final int f29678c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f29679d;

    /* renamed from: e, reason: collision with root package name */
    private final java.security.SecureRandom f29680e;

    /* renamed from: f, reason: collision with root package name */
    private final javax.crypto.SecretKeyFactory f29681f;

    /* renamed from: g, reason: collision with root package name */
    private final javax.crypto.Cipher f29682g;

    /* renamed from: h, reason: collision with root package name */
    private final javax.crypto.Mac f29683h;

    /* renamed from: i, reason: collision with root package name */
    private n6.C3019b.a f29684i;

    /* renamed from: n6.b$a */
    private static class a {

        /* renamed from: a, reason: collision with root package name */
        private final javax.crypto.SecretKey f29685a;

        /* renamed from: b, reason: collision with root package name */
        private final javax.crypto.SecretKey f29686b;

        a(javax.crypto.SecretKey secretKey, javax.crypto.SecretKey secretKey2) {
            this.f29685a = secretKey;
            this.f29686b = secretKey2;
        }
    }

    public C3019b(java.lang.String str, int i9, boolean z9) {
        this.f29677b = str;
        this.f29678c = i9;
        this.f29679d = z9;
        try {
            this.f29680e = new java.security.SecureRandom();
            this.f29681f = javax.crypto.SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1");
            this.f29682g = javax.crypto.Cipher.getInstance("AES/CBC/PKCS5Padding");
            this.f29683h = javax.crypto.Mac.getInstance("HmacSHA256");
        } catch (java.security.NoSuchAlgorithmException | javax.crypto.NoSuchPaddingException e9) {
            throw new java.lang.RuntimeException(e9);
        }
    }

    private java.lang.String c(android.content.Context context) {
        java.lang.String string = android.provider.Settings.Secure.getString(context.getContentResolver(), "android_id");
        return android.os.Build.MODEL + android.os.Build.MANUFACTURER + (this.f29679d ? android.os.Build.SERIAL : "") + string + context.getPackageName();
    }

    private byte[] d(android.content.Context context) {
        android.content.SharedPreferences sharedPreferences = context.getSharedPreferences(this.f29677b, 0);
        java.lang.String string = sharedPreferences.getString("salt", null);
        if (!android.text.TextUtils.isEmpty(string)) {
            return android.util.Base64.decode(string, 0);
        }
        byte[] bArr = new byte[16];
        this.f29680e.nextBytes(bArr);
        sharedPreferences.edit().putString("salt", android.util.Base64.encodeToString(bArr, 0)).apply();
        return bArr;
    }

    private n6.C3019b.a e(android.content.Context context) {
        java.lang.String c9 = c(context);
        try {
            byte[] encoded = this.f29681f.generateSecret(new javax.crypto.spec.PBEKeySpec(c9.toCharArray(), d(context), this.f29678c, 512)).getEncoded();
            return new n6.C3019b.a(new javax.crypto.spec.SecretKeySpec(java.util.Arrays.copyOfRange(encoded, 0, 32), "AES"), new javax.crypto.spec.SecretKeySpec(java.util.Arrays.copyOfRange(encoded, 32, encoded.length), "HmacSHA256"));
        } catch (java.security.spec.InvalidKeySpecException e9) {
            throw new java.lang.RuntimeException(e9);
        }
    }

    public java.lang.String a(android.content.Context context, java.lang.String str) {
        java.lang.String str2;
        synchronized (this.f29676a) {
            f(context);
            try {
                byte[] decode = android.util.Base64.decode(str, 0);
                byte[] copyOfRange = java.util.Arrays.copyOfRange(decode, decode.length - 32, decode.length);
                this.f29683h.init(this.f29684i.f29686b);
                this.f29683h.update(decode, 0, decode.length - 32);
                if (!java.security.MessageDigest.isEqual(this.f29683h.doFinal(), copyOfRange)) {
                    throw new n6.C3018a("Cipher text has been tampered with.");
                }
                this.f29682g.init(2, this.f29684i.f29685a, new javax.crypto.spec.IvParameterSpec(decode, 0, 16));
                str2 = new java.lang.String(this.f29682g.doFinal(decode, 16, decode.length - 48), "UTF-8");
            } catch (java.io.UnsupportedEncodingException e9) {
                e = e9;
                throw new java.lang.RuntimeException(e);
            } catch (java.security.InvalidAlgorithmParameterException e10) {
                e = e10;
                throw new java.lang.RuntimeException(e);
            } catch (java.security.InvalidKeyException e11) {
                e = e11;
                throw new java.lang.RuntimeException(e);
            } catch (javax.crypto.BadPaddingException e12) {
                throw new n6.C3018a(e12);
            } catch (javax.crypto.IllegalBlockSizeException e13) {
                e = e13;
                throw new java.lang.RuntimeException(e);
            }
        }
        return str2;
    }

    public java.lang.String b(android.content.Context context, java.lang.String str) {
        java.lang.String encodeToString;
        synchronized (this.f29676a) {
            try {
                f(context);
                try {
                    int blockSize = this.f29682g.getBlockSize();
                    byte[] bArr = new byte[blockSize];
                    this.f29680e.nextBytes(bArr);
                    this.f29682g.init(1, this.f29684i.f29685a, new javax.crypto.spec.IvParameterSpec(bArr));
                    byte[] doFinal = this.f29682g.doFinal(str.getBytes("UTF-8"));
                    byte[] bArr2 = new byte[doFinal.length + blockSize + 32];
                    java.lang.System.arraycopy(bArr, 0, bArr2, 0, blockSize);
                    java.lang.System.arraycopy(doFinal, 0, bArr2, blockSize, doFinal.length);
                    this.f29683h.init(this.f29684i.f29686b);
                    this.f29683h.update(bArr2, 0, doFinal.length + blockSize);
                    byte[] doFinal2 = this.f29683h.doFinal();
                    java.lang.System.arraycopy(doFinal2, 0, bArr2, blockSize + doFinal.length, doFinal2.length);
                    encodeToString = android.util.Base64.encodeToString(bArr2, 0);
                } catch (java.io.UnsupportedEncodingException e9) {
                    e = e9;
                    throw new java.lang.RuntimeException(e);
                } catch (java.security.InvalidAlgorithmParameterException e10) {
                    e = e10;
                    throw new java.lang.RuntimeException(e);
                } catch (java.security.InvalidKeyException e11) {
                    e = e11;
                    throw new java.lang.RuntimeException(e);
                } catch (javax.crypto.BadPaddingException e12) {
                    throw new n6.C3018a(e12);
                } catch (javax.crypto.IllegalBlockSizeException e13) {
                    e = e13;
                    throw new java.lang.RuntimeException(e);
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return encodeToString;
    }

    public void f(android.content.Context context) {
        synchronized (this.f29676a) {
            try {
                if (this.f29684i == null) {
                    this.f29684i = e(context);
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }
}
