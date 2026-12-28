package b5;

/* loaded from: /home/user/ff_apk/classes3.dex */
abstract class f {

    /* renamed from: c, reason: collision with root package name */
    public static final e5.AbstractC1933b.EnumC0299b f12041c = e5.AbstractC1933b.EnumC0299b.f23541a;

    /* renamed from: a, reason: collision with root package name */
    private final b5.AbstractC0904d f12042a;

    /* renamed from: b, reason: collision with root package name */
    private final b5.AbstractC0904d f12043b;

    public f(byte[] bArr) {
        if (!f12041c.a()) {
            throw new java.security.GeneralSecurityException("Can not use ChaCha20Poly1305 in FIPS-mode.");
        }
        this.f12042a = e(bArr, 1);
        this.f12043b = e(bArr, 0);
    }

    private byte[] c(byte[] bArr) {
        byte[] bArr2 = new byte[32];
        this.f12043b.a(bArr, 0).get(bArr2);
        return bArr2;
    }

    private static byte[] d(byte[] bArr, java.nio.ByteBuffer byteBuffer) {
        int length = bArr.length % 16 == 0 ? bArr.length : (bArr.length + 16) - (bArr.length % 16);
        int remaining = byteBuffer.remaining();
        int i9 = remaining % 16;
        int i10 = (i9 == 0 ? remaining : (remaining + 16) - i9) + length;
        java.nio.ByteBuffer order = java.nio.ByteBuffer.allocate(i10 + 16).order(java.nio.ByteOrder.LITTLE_ENDIAN);
        order.put(bArr);
        order.position(length);
        order.put(byteBuffer);
        order.position(i10);
        order.putLong(bArr.length);
        order.putLong(remaining);
        return order.array();
    }

    public byte[] a(java.nio.ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2) {
        if (byteBuffer.remaining() < 16) {
            throw new java.security.GeneralSecurityException("ciphertext too short");
        }
        int position = byteBuffer.position();
        byte[] bArr3 = new byte[16];
        byteBuffer.position(byteBuffer.limit() - 16);
        byteBuffer.get(bArr3);
        byteBuffer.position(position);
        byteBuffer.limit(byteBuffer.limit() - 16);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        try {
            b5.i.f(c(bArr), d(bArr2, byteBuffer), bArr3);
            byteBuffer.position(position);
            return this.f12042a.c(bArr, byteBuffer);
        } catch (java.security.GeneralSecurityException e9) {
            throw new javax.crypto.AEADBadTagException(e9.toString());
        }
    }

    public void b(java.nio.ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (byteBuffer.remaining() < bArr2.length + 16) {
            throw new java.lang.IllegalArgumentException("Given ByteBuffer output is too small");
        }
        int position = byteBuffer.position();
        this.f12042a.d(byteBuffer, bArr, bArr2);
        byteBuffer.position(position);
        byteBuffer.limit(byteBuffer.limit() - 16);
        if (bArr3 == null) {
            bArr3 = new byte[0];
        }
        byte[] a9 = b5.i.a(c(bArr), d(bArr3, byteBuffer));
        byteBuffer.limit(byteBuffer.limit() + 16);
        byteBuffer.put(a9);
    }

    abstract b5.AbstractC0904d e(byte[] bArr, int i9);
}
