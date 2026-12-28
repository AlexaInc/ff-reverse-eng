package m5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class n implements k5.InterfaceC2674a {

    /* renamed from: e, reason: collision with root package name */
    public static final e5.AbstractC1933b.EnumC0299b f28880e = e5.AbstractC1933b.EnumC0299b.f23542b;

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.ThreadLocal f28881a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f28882b;

    /* renamed from: c, reason: collision with root package name */
    private final java.security.Key f28883c;

    /* renamed from: d, reason: collision with root package name */
    private final int f28884d;

    class a extends java.lang.ThreadLocal {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public javax.crypto.Mac initialValue() {
            try {
                javax.crypto.Mac mac = (javax.crypto.Mac) m5.i.f28866c.a(m5.n.this.f28882b);
                mac.init(m5.n.this.f28883c);
                return mac;
            } catch (java.security.GeneralSecurityException e9) {
                throw new java.lang.IllegalStateException(e9);
            }
        }
    }

    public n(java.lang.String str, java.security.Key key) {
        m5.n.a aVar = new m5.n.a();
        this.f28881a = aVar;
        if (!f28880e.a()) {
            throw new java.security.GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
        }
        this.f28882b = str;
        this.f28883c = key;
        if (key.getEncoded().length < 16) {
            throw new java.security.InvalidAlgorithmParameterException("key size too small, need at least 16 bytes");
        }
        str.getClass();
        switch (str) {
            case "HMACSHA1":
                this.f28884d = 20;
                break;
            case "HMACSHA224":
                this.f28884d = 28;
                break;
            case "HMACSHA256":
                this.f28884d = 32;
                break;
            case "HMACSHA384":
                this.f28884d = 48;
                break;
            case "HMACSHA512":
                this.f28884d = 64;
                break;
            default:
                throw new java.security.NoSuchAlgorithmException("unknown Hmac algorithm: " + str);
        }
        aVar.get();
    }

    @Override // k5.InterfaceC2674a
    public byte[] a(byte[] bArr, int i9) {
        if (i9 > this.f28884d) {
            throw new java.security.InvalidAlgorithmParameterException("tag size too big");
        }
        ((javax.crypto.Mac) this.f28881a.get()).update(bArr);
        return java.util.Arrays.copyOf(((javax.crypto.Mac) this.f28881a.get()).doFinal(), i9);
    }
}
