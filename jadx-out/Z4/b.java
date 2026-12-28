package Z4;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class b implements Z4.p {

    /* renamed from: a, reason: collision with root package name */
    private final java.io.InputStream f5962a;

    private b(java.io.InputStream inputStream) {
        this.f5962a = inputStream;
    }

    public static Z4.p b(byte[] bArr) {
        return new Z4.b(new java.io.ByteArrayInputStream(bArr));
    }

    @Override // Z4.p
    public l5.t a() {
        try {
            return l5.t.T(this.f5962a, com.google.crypto.tink.shaded.protobuf.C1826p.b());
        } finally {
            this.f5962a.close();
        }
    }

    @Override // Z4.p
    public l5.C2899C read() {
        try {
            return l5.C2899C.Y(this.f5962a, com.google.crypto.tink.shaded.protobuf.C1826p.b());
        } finally {
            this.f5962a.close();
        }
    }
}
