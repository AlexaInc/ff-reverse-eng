package P2;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private ByteBuffer f1928a;

    /* renamed from: b, reason: collision with root package name */
    private final ByteOrder f1929b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f1930c;

    public b(int i5) {
        this(i5, ByteOrder.BIG_ENDIAN, false);
    }

    private ByteBuffer a(int i5) {
        return this.f1930c ? ByteBuffer.allocateDirect(i5) : ByteBuffer.allocate(i5);
    }

    private void c(int i5) {
        int position = this.f1928a.position();
        int capacity = this.f1928a.capacity();
        int i6 = i5 + position;
        int i7 = capacity + (capacity >> 1);
        if (i7 >= i6) {
            i6 = i7;
        }
        if (i6 < 64) {
            i6 = 64;
        }
        ByteBuffer order = a(i6).order(this.f1929b);
        ByteBuffer duplicate = this.f1928a.duplicate();
        duplicate.flip();
        order.put(duplicate);
        this.f1928a = order;
        order.position(position);
    }

    public b b(int i5) {
        if (i5 < 0) {
            throw new IllegalArgumentException("n < 0");
        }
        if (this.f1928a.remaining() >= i5) {
            return this;
        }
        c(i5);
        return this;
    }

    public byte[] d() {
        ByteBuffer e5 = e();
        byte[] bArr = new byte[e5.remaining()];
        e5.get(bArr);
        return bArr;
    }

    public ByteBuffer e() {
        ByteBuffer order = this.f1928a.duplicate().order(this.f1929b);
        order.flip();
        return order;
    }

    public b f(int i5) {
        b(1);
        this.f1928a.put((byte) i5);
        return this;
    }

    public b g(byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("src");
        }
        b(bArr.length);
        this.f1928a.put(bArr);
        return this;
    }

    public b h(int i5) {
        b(4);
        this.f1928a.putInt(i5);
        return this;
    }

    public b i(long j5) {
        b(8);
        this.f1928a.putLong(j5);
        return this;
    }

    public b(int i5, ByteOrder byteOrder, boolean z5) {
        if (i5 < 0) {
            throw new IllegalArgumentException("initialCapacity < 0");
        }
        byteOrder = byteOrder == null ? ByteOrder.BIG_ENDIAN : byteOrder;
        this.f1929b = byteOrder;
        this.f1930c = z5;
        this.f1928a = a(Math.max(i5, 0)).order(byteOrder);
    }
}
