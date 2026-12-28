package m5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class p {

    /* renamed from: a, reason: collision with root package name */
    private static final java.lang.ThreadLocal f28888a = new m5.p.a();

    class a extends java.lang.ThreadLocal {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public java.security.SecureRandom initialValue() {
            return m5.p.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static java.security.SecureRandom b() {
        java.security.SecureRandom secureRandom = new java.security.SecureRandom();
        secureRandom.nextLong();
        return secureRandom;
    }

    public static byte[] c(int i9) {
        byte[] bArr = new byte[i9];
        ((java.security.SecureRandom) f28888a.get()).nextBytes(bArr);
        return bArr;
    }
}
