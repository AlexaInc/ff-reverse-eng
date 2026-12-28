package P2;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private final ByteBuffer f1927a;

    public a(ByteBuffer byteBuffer) {
        this(byteBuffer, ByteOrder.BIG_ENDIAN);
    }

    private void a(int i5) {
        if (this.f1927a.remaining() >= i5) {
            return;
        }
        throw new IllegalArgumentException("Not enough bytes. need=" + i5 + ", remaining=" + this.f1927a.remaining());
    }

    public byte b() {
        a(1);
        return this.f1927a.get();
    }

    public byte[] c(int i5) {
        if (i5 < 0) {
            throw new IllegalArgumentException("len < 0");
        }
        a(i5);
        byte[] bArr = new byte[i5];
        this.f1927a.get(bArr);
        return bArr;
    }

    public int d() {
        a(4);
        return this.f1927a.getInt();
    }

    public long e() {
        a(8);
        return this.f1927a.getLong();
    }

    public byte[] f() {
        return c(this.f1927a.remaining());
    }

    public String g(int i5, Charset charset) {
        if (charset != null) {
            return new String(c(i5), charset);
        }
        throw new NullPointerException("charset");
    }

    public String h(int i5) {
        return g(i5, StandardCharsets.UTF_8);
    }

    public int i() {
        return this.f1927a.remaining();
    }

    public a(ByteBuffer byteBuffer, ByteOrder byteOrder) {
        if (byteBuffer == null) {
            throw new NullPointerException("src");
        }
        this.f1927a = byteBuffer.duplicate().order(byteOrder);
    }
}
