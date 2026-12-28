package m5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class h implements Z4.a {

    /* renamed from: a, reason: collision with root package name */
    private final m5.l f28862a;

    /* renamed from: b, reason: collision with root package name */
    private final Z4.t f28863b;

    /* renamed from: c, reason: collision with root package name */
    private final int f28864c;

    public h(m5.l lVar, Z4.t tVar, int i9) {
        this.f28862a = lVar;
        this.f28863b = tVar;
        this.f28864c = i9;
    }

    @Override // Z4.a
    public byte[] a(byte[] bArr, byte[] bArr2) {
        byte[] a9 = this.f28862a.a(bArr);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        return m5.AbstractC2953f.a(a9, this.f28863b.b(m5.AbstractC2953f.a(bArr2, a9, java.util.Arrays.copyOf(java.nio.ByteBuffer.allocate(8).putLong(bArr2.length * 8).array(), 8))));
    }

    @Override // Z4.a
    public byte[] b(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int i9 = this.f28864c;
        if (length < i9) {
            throw new java.security.GeneralSecurityException("ciphertext too short");
        }
        byte[] copyOfRange = java.util.Arrays.copyOfRange(bArr, 0, bArr.length - i9);
        byte[] copyOfRange2 = java.util.Arrays.copyOfRange(bArr, bArr.length - this.f28864c, bArr.length);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        this.f28863b.a(copyOfRange2, m5.AbstractC2953f.a(bArr2, copyOfRange, java.util.Arrays.copyOf(java.nio.ByteBuffer.allocate(8).putLong(bArr2.length * 8).array(), 8)));
        return this.f28862a.b(copyOfRange);
    }
}
