package m5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class o implements Z4.t {

    /* renamed from: a, reason: collision with root package name */
    private final k5.InterfaceC2674a f28886a;

    /* renamed from: b, reason: collision with root package name */
    private final int f28887b;

    public o(k5.InterfaceC2674a interfaceC2674a, int i9) {
        this.f28886a = interfaceC2674a;
        this.f28887b = i9;
        if (i9 < 10) {
            throw new java.security.InvalidAlgorithmParameterException("tag size too small, need at least 10 bytes");
        }
        interfaceC2674a.a(new byte[0], i9);
    }

    @Override // Z4.t
    public void a(byte[] bArr, byte[] bArr2) {
        if (!m5.AbstractC2953f.b(b(bArr2), bArr)) {
            throw new java.security.GeneralSecurityException("invalid MAC");
        }
    }

    @Override // Z4.t
    public byte[] b(byte[] bArr) {
        return this.f28886a.a(bArr, this.f28887b);
    }
}
