package f5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class c implements Z4.w {

    /* renamed from: a, reason: collision with root package name */
    private static final java.util.logging.Logger f23898a = java.util.logging.Logger.getLogger(f5.c.class.getName());

    /* renamed from: b, reason: collision with root package name */
    private static final f5.c f23899b = new f5.c();

    private static class a implements Z4.e {

        /* renamed from: a, reason: collision with root package name */
        private final Z4.v f23900a;

        /* renamed from: b, reason: collision with root package name */
        private final j5.InterfaceC2364b.a f23901b;

        /* renamed from: c, reason: collision with root package name */
        private final j5.InterfaceC2364b.a f23902c;

        public a(Z4.v vVar) {
            this.f23900a = vVar;
            if (!vVar.i()) {
                j5.InterfaceC2364b.a aVar = com.google.crypto.tink.internal.f.f21457a;
                this.f23901b = aVar;
                this.f23902c = aVar;
            } else {
                j5.InterfaceC2364b a9 = com.google.crypto.tink.internal.g.b().a();
                j5.C2365c a10 = com.google.crypto.tink.internal.f.a(vVar);
                this.f23901b = a9.a(a10, "daead", "encrypt");
                this.f23902c = a9.a(a10, "daead", "decrypt");
            }
        }

        @Override // Z4.e
        public byte[] a(byte[] bArr, byte[] bArr2) {
            try {
                byte[] a9 = m5.AbstractC2953f.a(this.f23900a.e().b(), ((Z4.e) this.f23900a.e().g()).a(bArr, bArr2));
                this.f23901b.b(this.f23900a.e().d(), bArr.length);
                return a9;
            } catch (java.security.GeneralSecurityException e9) {
                this.f23901b.a();
                throw e9;
            }
        }

        @Override // Z4.e
        public byte[] b(byte[] bArr, byte[] bArr2) {
            if (bArr.length > 5) {
                byte[] copyOf = java.util.Arrays.copyOf(bArr, 5);
                byte[] copyOfRange = java.util.Arrays.copyOfRange(bArr, 5, bArr.length);
                for (Z4.v.c cVar : this.f23900a.f(copyOf)) {
                    try {
                        byte[] b9 = ((Z4.e) cVar.g()).b(copyOfRange, bArr2);
                        this.f23902c.b(cVar.d(), copyOfRange.length);
                        return b9;
                    } catch (java.security.GeneralSecurityException e9) {
                        f5.c.f23898a.info("ciphertext prefix matches a key, but cannot decrypt: " + e9);
                    }
                }
            }
            for (Z4.v.c cVar2 : this.f23900a.h()) {
                try {
                    byte[] b10 = ((Z4.e) cVar2.g()).b(bArr, bArr2);
                    this.f23902c.b(cVar2.d(), bArr.length);
                    return b10;
                } catch (java.security.GeneralSecurityException unused) {
                }
            }
            this.f23902c.a();
            throw new java.security.GeneralSecurityException("decryption failed");
        }
    }

    c() {
    }

    public static void e() {
        Z4.x.n(f23899b);
    }

    @Override // Z4.w
    public java.lang.Class a() {
        return Z4.e.class;
    }

    @Override // Z4.w
    public java.lang.Class c() {
        return Z4.e.class;
    }

    @Override // Z4.w
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public Z4.e b(Z4.v vVar) {
        return new f5.c.a(vVar);
    }
}
