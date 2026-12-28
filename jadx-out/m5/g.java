package m5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class g implements Z4.a {

    /* renamed from: a, reason: collision with root package name */
    private final b5.C0905e f28861a;

    public g(byte[] bArr) {
        this.f28861a = new b5.C0905e(bArr);
    }

    @Override // Z4.a
    public byte[] a(byte[] bArr, byte[] bArr2) {
        java.nio.ByteBuffer allocate = java.nio.ByteBuffer.allocate(bArr.length + 28);
        byte[] c9 = m5.p.c(12);
        allocate.put(c9);
        this.f28861a.b(allocate, c9, bArr, bArr2);
        return allocate.array();
    }

    @Override // Z4.a
    public byte[] b(byte[] bArr, byte[] bArr2) {
        if (bArr.length < 28) {
            throw new java.security.GeneralSecurityException("ciphertext too short");
        }
        byte[] copyOf = java.util.Arrays.copyOf(bArr, 12);
        return this.f28861a.a(java.nio.ByteBuffer.wrap(bArr, 12, bArr.length - 12), copyOf, bArr2);
    }
}
