package P2;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private java.nio.ByteBuffer f3316a;

    /* renamed from: b, reason: collision with root package name */
    private final java.nio.ByteOrder f3317b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f3318c;

    public b(int i9) {
        this(i9, java.nio.ByteOrder.BIG_ENDIAN, false);
    }

    private java.nio.ByteBuffer a(int i9) {
        return this.f3318c ? java.nio.ByteBuffer.allocateDirect(i9) : java.nio.ByteBuffer.allocate(i9);
    }

    private void c(int i9) {
        int position = this.f3316a.position();
        int capacity = this.f3316a.capacity();
        int i10 = i9 + position;
        int i11 = capacity + (capacity >> 1);
        if (i11 >= i10) {
            i10 = i11;
        }
        if (i10 < 64) {
            i10 = 64;
        }
        java.nio.ByteBuffer order = a(i10).order(this.f3317b);
        java.nio.ByteBuffer duplicate = this.f3316a.duplicate();
        duplicate.flip();
        order.put(duplicate);
        this.f3316a = order;
        order.position(position);
    }

    public P2.b b(int i9) {
        if (i9 < 0) {
            throw new java.lang.IllegalArgumentException("n < 0");
        }
        if (this.f3316a.remaining() >= i9) {
            return this;
        }
        c(i9);
        return this;
    }

    public byte[] d() {
        java.nio.ByteBuffer e9 = e();
        byte[] bArr = new byte[e9.remaining()];
        e9.get(bArr);
        return bArr;
    }

    public java.nio.ByteBuffer e() {
        java.nio.ByteBuffer order = this.f3316a.duplicate().order(this.f3317b);
        order.flip();
        return order;
    }

    public P2.b f(int i9) {
        b(1);
        this.f3316a.put((byte) i9);
        return this;
    }

    public P2.b g(byte[] bArr) {
        if (bArr == null) {
            throw new java.lang.NullPointerException("src");
        }
        b(bArr.length);
        this.f3316a.put(bArr);
        return this;
    }

    public P2.b h(int i9) {
        b(4);
        this.f3316a.putInt(i9);
        return this;
    }

    public P2.b i(long j9) {
        b(8);
        this.f3316a.putLong(j9);
        return this;
    }

    public b(int i9, java.nio.ByteOrder byteOrder, boolean z9) {
        if (i9 < 0) {
            throw new java.lang.IllegalArgumentException("initialCapacity < 0");
        }
        byteOrder = byteOrder == null ? java.nio.ByteOrder.BIG_ENDIAN : byteOrder;
        this.f3317b = byteOrder;
        this.f3318c = z9;
        this.f3316a = a(java.lang.Math.max(i9, 0)).order(byteOrder);
    }
}
