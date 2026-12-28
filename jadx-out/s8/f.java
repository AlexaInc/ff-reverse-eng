package s8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class f extends s8.j {

    /* renamed from: c, reason: collision with root package name */
    private static final java.util.concurrent.ConcurrentMap f30752c = new j$.util.concurrent.ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f30753a;

    /* renamed from: b, reason: collision with root package name */
    private byte[] f30754b;

    public f(java.lang.String str) {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("'identifier' cannot be null");
        }
        if (m(str)) {
            this.f30753a = str;
            return;
        }
        throw new java.lang.IllegalArgumentException("string " + str + " not an OID");
    }

    private void h(java.io.ByteArrayOutputStream byteArrayOutputStream) {
        s8.p pVar = new s8.p(this.f30753a);
        int parseInt = java.lang.Integer.parseInt(pVar.b()) * 40;
        java.lang.String b9 = pVar.b();
        if (b9.length() <= 18) {
            n(byteArrayOutputStream, parseInt + java.lang.Long.parseLong(b9));
        } else {
            p(byteArrayOutputStream, new java.math.BigInteger(b9).add(java.math.BigInteger.valueOf(parseInt)));
        }
        while (pVar.a()) {
            java.lang.String b10 = pVar.b();
            if (b10.length() <= 18) {
                n(byteArrayOutputStream, java.lang.Long.parseLong(b10));
            } else {
                p(byteArrayOutputStream, new java.math.BigInteger(b10));
            }
        }
    }

    private synchronized byte[] j() {
        try {
            if (this.f30754b == null) {
                java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
                h(byteArrayOutputStream);
                this.f30754b = byteArrayOutputStream.toByteArray();
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
        return this.f30754b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001a, code lost:
    
        if (r3 != '.') goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean l(java.lang.String r5, int r6) {
        /*
            int r0 = r5.length()
            r1 = 0
        L5:
            r2 = 0
        L6:
            int r0 = r0 + (-1)
            if (r0 < r6) goto L1f
            char r3 = r5.charAt(r0)
            r4 = 48
            if (r4 > r3) goto L18
            r4 = 57
            if (r3 > r4) goto L18
            r2 = 1
            goto L6
        L18:
            r4 = 46
            if (r3 != r4) goto L1e
            if (r2 != 0) goto L5
        L1e:
            return r1
        L1f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: s8.f.l(java.lang.String, int):boolean");
    }

    private static boolean m(java.lang.String str) {
        char charAt;
        if (str.length() < 3 || str.charAt(1) != '.' || (charAt = str.charAt(0)) < '0' || charAt > '2') {
            return false;
        }
        return l(str, 2);
    }

    private void n(java.io.ByteArrayOutputStream byteArrayOutputStream, long j9) {
        byte[] bArr = new byte[9];
        int i9 = 8;
        bArr[8] = (byte) (((int) j9) & 127);
        while (j9 >= 128) {
            j9 >>= 7;
            i9--;
            bArr[i9] = (byte) ((((int) j9) & 127) | 128);
        }
        byteArrayOutputStream.write(bArr, i9, 9 - i9);
    }

    private void p(java.io.ByteArrayOutputStream byteArrayOutputStream, java.math.BigInteger bigInteger) {
        int bitLength = (bigInteger.bitLength() + 6) / 7;
        if (bitLength == 0) {
            byteArrayOutputStream.write(0);
            return;
        }
        byte[] bArr = new byte[bitLength];
        int i9 = bitLength - 1;
        for (int i10 = i9; i10 >= 0; i10--) {
            bArr[i10] = (byte) ((bigInteger.intValue() & 127) | 128);
            bigInteger = bigInteger.shiftRight(7);
        }
        bArr[i9] = (byte) (bArr[i9] & Byte.MAX_VALUE);
        byteArrayOutputStream.write(bArr, 0, bitLength);
    }

    @Override // s8.j
    boolean c(s8.j jVar) {
        if (jVar == this) {
            return true;
        }
        if (jVar instanceof s8.f) {
            return this.f30753a.equals(((s8.f) jVar).f30753a);
        }
        return false;
    }

    @Override // s8.j
    void d(s8.h hVar) {
        byte[] j9 = j();
        hVar.b(6);
        hVar.e(j9.length);
        hVar.c(j9);
    }

    @Override // s8.j
    int e() {
        int length = j().length;
        return s8.q.a(length) + 1 + length;
    }

    public s8.f g(java.lang.String str) {
        return new s8.f(this, str);
    }

    @Override // s8.j, s8.e
    public int hashCode() {
        return this.f30753a.hashCode();
    }

    public java.lang.String k() {
        return this.f30753a;
    }

    public java.lang.String toString() {
        return k();
    }

    f(s8.f fVar, java.lang.String str) {
        if (l(str, 0)) {
            this.f30753a = fVar.k() + "." + str;
            return;
        }
        throw new java.lang.IllegalArgumentException("string " + str + " not a valid OID branch");
    }
}
