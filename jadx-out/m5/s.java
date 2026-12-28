package m5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class s implements Z4.a {

    /* renamed from: a, reason: collision with root package name */
    private final b5.h f28891a;

    public s(byte[] bArr) {
        this.f28891a = new b5.h(bArr);
    }

    @Override // Z4.a
    public byte[] a(byte[] bArr, byte[] bArr2) {
        java.nio.ByteBuffer allocate = java.nio.ByteBuffer.allocate(bArr.length + 40);
        byte[] c9 = m5.p.c(24);
        allocate.put(c9);
        this.f28891a.b(allocate, c9, bArr, bArr2);
        return allocate.array();
    }

    @Override // Z4.a
    public byte[] b(byte[] bArr, byte[] bArr2) {
        if (bArr.length < 40) {
            throw new java.security.GeneralSecurityException("ciphertext too short");
        }
        byte[] copyOf = java.util.Arrays.copyOf(bArr, 24);
        return this.f28891a.a(java.nio.ByteBuffer.wrap(bArr, 24, bArr.length - 24), copyOf, bArr2);
    }
}
