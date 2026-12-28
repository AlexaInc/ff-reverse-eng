package P2;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private final java.nio.ByteBuffer f3315a;

    public a(java.nio.ByteBuffer byteBuffer) {
        this(byteBuffer, java.nio.ByteOrder.BIG_ENDIAN);
    }

    private void a(int i9) {
        if (this.f3315a.remaining() >= i9) {
            return;
        }
        throw new java.lang.IllegalArgumentException("Not enough bytes. need=" + i9 + ", remaining=" + this.f3315a.remaining());
    }

    public byte b() {
        a(1);
        return this.f3315a.get();
    }

    public byte[] c(int i9) {
        if (i9 < 0) {
            throw new java.lang.IllegalArgumentException("len < 0");
        }
        a(i9);
        byte[] bArr = new byte[i9];
        this.f3315a.get(bArr);
        return bArr;
    }

    public int d() {
        a(4);
        return this.f3315a.getInt();
    }

    public long e() {
        a(8);
        return this.f3315a.getLong();
    }

    public byte[] f() {
        return c(this.f3315a.remaining());
    }

    public java.lang.String g(int i9, java.nio.charset.Charset charset) {
        if (charset != null) {
            return new java.lang.String(c(i9), charset);
        }
        throw new java.lang.NullPointerException("charset");
    }

    public java.lang.String h(int i9) {
        return g(i9, java.nio.charset.StandardCharsets.UTF_8);
    }

    public int i() {
        return this.f3315a.remaining();
    }

    public a(java.nio.ByteBuffer byteBuffer, java.nio.ByteOrder byteOrder) {
        if (byteBuffer == null) {
            throw new java.lang.NullPointerException("src");
        }
        this.f3315a = byteBuffer.duplicate().order(byteOrder);
    }
}
