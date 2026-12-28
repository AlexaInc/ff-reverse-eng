package a5;

/* renamed from: a5.E, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C0759E implements Z4.a {

    /* renamed from: c, reason: collision with root package name */
    private static final byte[] f6797c = new byte[0];

    /* renamed from: a, reason: collision with root package name */
    private final l5.C2897A f6798a;

    /* renamed from: b, reason: collision with root package name */
    private final Z4.a f6799b;

    public C0759E(l5.C2897A c2897a, Z4.a aVar) {
        this.f6798a = c2897a;
        this.f6799b = aVar;
    }

    private byte[] c(byte[] bArr, byte[] bArr2) {
        return java.nio.ByteBuffer.allocate(bArr.length + 4 + bArr2.length).putInt(bArr.length).put(bArr).put(bArr2).array();
    }

    @Override // Z4.a
    public byte[] a(byte[] bArr, byte[] bArr2) {
        byte[] byteArray = Z4.x.j(this.f6798a).toByteArray();
        return c(this.f6799b.a(byteArray, f6797c), ((Z4.a) Z4.x.f(this.f6798a.U(), byteArray, Z4.a.class)).a(bArr, bArr2));
    }

    @Override // Z4.a
    public byte[] b(byte[] bArr, byte[] bArr2) {
        try {
            java.nio.ByteBuffer wrap = java.nio.ByteBuffer.wrap(bArr);
            int i9 = wrap.getInt();
            if (i9 <= 0 || i9 > bArr.length - 4) {
                throw new java.security.GeneralSecurityException("invalid ciphertext");
            }
            byte[] bArr3 = new byte[i9];
            wrap.get(bArr3, 0, i9);
            byte[] bArr4 = new byte[wrap.remaining()];
            wrap.get(bArr4, 0, wrap.remaining());
            return ((Z4.a) Z4.x.f(this.f6798a.U(), this.f6799b.b(bArr3, f6797c), Z4.a.class)).b(bArr4, bArr2);
        } catch (java.lang.IndexOutOfBoundsException e9) {
            e = e9;
            throw new java.security.GeneralSecurityException("invalid ciphertext", e);
        } catch (java.lang.NegativeArraySizeException e10) {
            e = e10;
            throw new java.security.GeneralSecurityException("invalid ciphertext", e);
        } catch (java.nio.BufferUnderflowException e11) {
            e = e11;
            throw new java.security.GeneralSecurityException("invalid ciphertext", e);
        }
    }
}
