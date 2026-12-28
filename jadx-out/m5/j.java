package m5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface j {

    public static class a implements m5.j {
        @Override // m5.j
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public javax.crypto.Cipher a(java.lang.String str, java.security.Provider provider) {
            return provider == null ? javax.crypto.Cipher.getInstance(str) : javax.crypto.Cipher.getInstance(str, provider);
        }
    }

    public static class b implements m5.j {
        @Override // m5.j
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public javax.crypto.KeyAgreement a(java.lang.String str, java.security.Provider provider) {
            return provider == null ? javax.crypto.KeyAgreement.getInstance(str) : javax.crypto.KeyAgreement.getInstance(str, provider);
        }
    }

    public static class c implements m5.j {
        @Override // m5.j
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public java.security.KeyFactory a(java.lang.String str, java.security.Provider provider) {
            return provider == null ? java.security.KeyFactory.getInstance(str) : java.security.KeyFactory.getInstance(str, provider);
        }
    }

    public static class d implements m5.j {
        @Override // m5.j
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public java.security.KeyPairGenerator a(java.lang.String str, java.security.Provider provider) {
            return provider == null ? java.security.KeyPairGenerator.getInstance(str) : java.security.KeyPairGenerator.getInstance(str, provider);
        }
    }

    public static class e implements m5.j {
        @Override // m5.j
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public javax.crypto.Mac a(java.lang.String str, java.security.Provider provider) {
            return provider == null ? javax.crypto.Mac.getInstance(str) : javax.crypto.Mac.getInstance(str, provider);
        }
    }

    public static class f implements m5.j {
        @Override // m5.j
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public java.security.MessageDigest a(java.lang.String str, java.security.Provider provider) {
            return provider == null ? java.security.MessageDigest.getInstance(str) : java.security.MessageDigest.getInstance(str, provider);
        }
    }

    public static class g implements m5.j {
        @Override // m5.j
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public java.security.Signature a(java.lang.String str, java.security.Provider provider) {
            return provider == null ? java.security.Signature.getInstance(str) : java.security.Signature.getInstance(str, provider);
        }
    }

    java.lang.Object a(java.lang.String str, java.security.Provider provider);
}
