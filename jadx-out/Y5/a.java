package Y5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    java.nio.ByteBuffer f5841a;

    /* renamed from: b, reason: collision with root package name */
    int f5842b;

    /* renamed from: c, reason: collision with root package name */
    int f5843c;

    /* renamed from: d, reason: collision with root package name */
    int[] f5844d;

    /* renamed from: e, reason: collision with root package name */
    int f5845e;

    /* renamed from: f, reason: collision with root package name */
    boolean f5846f;

    /* renamed from: g, reason: collision with root package name */
    boolean f5847g;

    /* renamed from: h, reason: collision with root package name */
    int f5848h;

    /* renamed from: i, reason: collision with root package name */
    int[] f5849i;

    /* renamed from: j, reason: collision with root package name */
    int f5850j;

    /* renamed from: k, reason: collision with root package name */
    int f5851k;

    /* renamed from: l, reason: collision with root package name */
    boolean f5852l;

    /* renamed from: m, reason: collision with root package name */
    Y5.a.AbstractC0127a f5853m;

    /* renamed from: n, reason: collision with root package name */
    final Y5.c f5854n;

    public static final class b extends Y5.a.AbstractC0127a {

        /* renamed from: a, reason: collision with root package name */
        public static final Y5.a.b f5855a = new Y5.a.b();

        @Override // Y5.a.AbstractC0127a
        public java.nio.ByteBuffer a(int i9) {
            return java.nio.ByteBuffer.allocate(i9).order(java.nio.ByteOrder.LITTLE_ENDIAN);
        }
    }

    public a(int i9, Y5.a.AbstractC0127a abstractC0127a, java.nio.ByteBuffer byteBuffer, Y5.c cVar) {
        this.f5843c = 1;
        this.f5844d = null;
        this.f5845e = 0;
        this.f5846f = false;
        this.f5847g = false;
        this.f5849i = new int[16];
        this.f5850j = 0;
        this.f5851k = 0;
        this.f5852l = false;
        i9 = i9 <= 0 ? 1 : i9;
        this.f5853m = abstractC0127a;
        if (byteBuffer != null) {
            this.f5841a = byteBuffer;
            byteBuffer.clear();
            this.f5841a.order(java.nio.ByteOrder.LITTLE_ENDIAN);
        } else {
            this.f5841a = abstractC0127a.a(i9);
        }
        this.f5854n = cVar;
        this.f5842b = this.f5841a.capacity();
    }

    static java.nio.ByteBuffer s(java.nio.ByteBuffer byteBuffer, Y5.a.AbstractC0127a abstractC0127a) {
        int capacity = byteBuffer.capacity();
        if (((-1073741824) & capacity) != 0) {
            throw new java.lang.AssertionError("FlatBuffers: cannot grow buffer beyond 2 gigabytes.");
        }
        int i9 = capacity == 0 ? 1 : capacity << 1;
        byteBuffer.position(0);
        java.nio.ByteBuffer a9 = abstractC0127a.a(i9);
        a9.position(a9.clear().capacity() - capacity);
        a9.put(byteBuffer);
        return a9;
    }

    public void A(long j9) {
        java.nio.ByteBuffer byteBuffer = this.f5841a;
        int i9 = this.f5842b - 8;
        this.f5842b = i9;
        byteBuffer.putLong(i9, j9);
    }

    public void B(short s9) {
        java.nio.ByteBuffer byteBuffer = this.f5841a;
        int i9 = this.f5842b - 2;
        this.f5842b = i9;
        byteBuffer.putShort(i9, s9);
    }

    public byte[] C() {
        return D(this.f5842b, this.f5841a.capacity() - this.f5842b);
    }

    public byte[] D(int i9, int i10) {
        r();
        byte[] bArr = new byte[i10];
        this.f5841a.position(i9);
        this.f5841a.get(bArr);
        return bArr;
    }

    public void E(int i9) {
        this.f5844d[i9] = u();
    }

    public void F(int i9) {
        t();
        int[] iArr = this.f5844d;
        if (iArr == null || iArr.length < i9) {
            this.f5844d = new int[i9];
        }
        this.f5845e = i9;
        java.util.Arrays.fill(this.f5844d, 0, i9, 0);
        this.f5846f = true;
        this.f5848h = u();
    }

    public void G(int i9, int i10, int i11) {
        t();
        this.f5851k = i10;
        int i12 = i9 * i10;
        w(4, i12);
        w(i11, i12);
        this.f5846f = true;
    }

    public void a(int i9, boolean z9, boolean z10) {
        if (this.f5852l || z9 != z10) {
            b(z9);
            E(i9);
        }
    }

    public void b(boolean z9) {
        w(1, 0);
        x(z9);
    }

    public void c(byte b9) {
        w(1, 0);
        y(b9);
    }

    public void d(int i9, byte b9, int i10) {
        if (this.f5852l || b9 != i10) {
            c(b9);
            E(i9);
        }
    }

    public void e(int i9) {
        w(4, 0);
        z(i9);
    }

    public void f(int i9, int i10, int i11) {
        if (this.f5852l || i10 != i11) {
            e(i10);
            E(i9);
        }
    }

    public void g(int i9, long j9, long j10) {
        if (this.f5852l || j9 != j10) {
            h(j9);
            E(i9);
        }
    }

    public void h(long j9) {
        w(8, 0);
        A(j9);
    }

    public void i(int i9) {
        w(4, 0);
        z((u() - i9) + 4);
    }

    public void j(int i9, int i10, int i11) {
        if (this.f5852l || i10 != i11) {
            i(i10);
            E(i9);
        }
    }

    public void k(short s9) {
        w(2, 0);
        B(s9);
    }

    public int l(byte[] bArr) {
        int length = bArr.length;
        G(1, length, 1);
        java.nio.ByteBuffer byteBuffer = this.f5841a;
        int i9 = this.f5842b - length;
        this.f5842b = i9;
        byteBuffer.position(i9);
        this.f5841a.put(bArr);
        return o();
    }

    public int m(java.lang.CharSequence charSequence) {
        int b9 = this.f5854n.b(charSequence);
        c((byte) 0);
        G(1, b9, 1);
        java.nio.ByteBuffer byteBuffer = this.f5841a;
        int i9 = this.f5842b - b9;
        this.f5842b = i9;
        byteBuffer.position(i9);
        this.f5854n.a(charSequence, this.f5841a);
        return o();
    }

    public int n() {
        int i9;
        if (this.f5844d == null || !this.f5846f) {
            throw new java.lang.AssertionError("FlatBuffers: endTable called without startTable");
        }
        e(0);
        int u9 = u();
        int i10 = this.f5845e - 1;
        while (i10 >= 0 && this.f5844d[i10] == 0) {
            i10--;
        }
        for (int i11 = i10; i11 >= 0; i11--) {
            int i12 = this.f5844d[i11];
            k((short) (i12 != 0 ? u9 - i12 : 0));
        }
        k((short) (u9 - this.f5848h));
        k((short) ((i10 + 3) * 2));
        int i13 = 0;
        loop2: while (true) {
            if (i13 >= this.f5850j) {
                i9 = 0;
                break;
            }
            int capacity = this.f5841a.capacity() - this.f5849i[i13];
            int i14 = this.f5842b;
            short s9 = this.f5841a.getShort(capacity);
            if (s9 == this.f5841a.getShort(i14)) {
                for (int i15 = 2; i15 < s9; i15 += 2) {
                    if (this.f5841a.getShort(capacity + i15) != this.f5841a.getShort(i14 + i15)) {
                        break;
                    }
                }
                i9 = this.f5849i[i13];
                break loop2;
            }
            i13++;
        }
        if (i9 != 0) {
            int capacity2 = this.f5841a.capacity() - u9;
            this.f5842b = capacity2;
            this.f5841a.putInt(capacity2, i9 - u9);
        } else {
            int i16 = this.f5850j;
            int[] iArr = this.f5849i;
            if (i16 == iArr.length) {
                this.f5849i = java.util.Arrays.copyOf(iArr, i16 * 2);
            }
            int[] iArr2 = this.f5849i;
            int i17 = this.f5850j;
            this.f5850j = i17 + 1;
            iArr2[i17] = u();
            java.nio.ByteBuffer byteBuffer = this.f5841a;
            byteBuffer.putInt(byteBuffer.capacity() - u9, u() - u9);
        }
        this.f5846f = false;
        return u9;
    }

    public int o() {
        if (!this.f5846f) {
            throw new java.lang.AssertionError("FlatBuffers: endVector called without startVector");
        }
        this.f5846f = false;
        z(this.f5851k);
        return u();
    }

    public void p(int i9) {
        q(i9, false);
    }

    protected void q(int i9, boolean z9) {
        w(this.f5843c, (z9 ? 4 : 0) + 4);
        i(i9);
        if (z9) {
            e(this.f5841a.capacity() - this.f5842b);
        }
        this.f5841a.position(this.f5842b);
        this.f5847g = true;
    }

    public void r() {
        if (!this.f5847g) {
            throw new java.lang.AssertionError("FlatBuffers: you can only access the serialized buffer after it has been finished by FlatBufferBuilder.finish().");
        }
    }

    public void t() {
        if (this.f5846f) {
            throw new java.lang.AssertionError("FlatBuffers: object serialization must not be nested.");
        }
    }

    public int u() {
        return this.f5841a.capacity() - this.f5842b;
    }

    public void v(int i9) {
        for (int i10 = 0; i10 < i9; i10++) {
            java.nio.ByteBuffer byteBuffer = this.f5841a;
            int i11 = this.f5842b - 1;
            this.f5842b = i11;
            byteBuffer.put(i11, (byte) 0);
        }
    }

    public void w(int i9, int i10) {
        if (i9 > this.f5843c) {
            this.f5843c = i9;
        }
        int i11 = ((~((this.f5841a.capacity() - this.f5842b) + i10)) + 1) & (i9 - 1);
        while (this.f5842b < i11 + i9 + i10) {
            int capacity = this.f5841a.capacity();
            java.nio.ByteBuffer byteBuffer = this.f5841a;
            java.nio.ByteBuffer s9 = s(byteBuffer, this.f5853m);
            this.f5841a = s9;
            if (byteBuffer != s9) {
                this.f5853m.b(byteBuffer);
            }
            this.f5842b += this.f5841a.capacity() - capacity;
        }
        v(i11);
    }

    public void x(boolean z9) {
        java.nio.ByteBuffer byteBuffer = this.f5841a;
        int i9 = this.f5842b - 1;
        this.f5842b = i9;
        byteBuffer.put(i9, z9 ? (byte) 1 : (byte) 0);
    }

    public void y(byte b9) {
        java.nio.ByteBuffer byteBuffer = this.f5841a;
        int i9 = this.f5842b - 1;
        this.f5842b = i9;
        byteBuffer.put(i9, b9);
    }

    public void z(int i9) {
        java.nio.ByteBuffer byteBuffer = this.f5841a;
        int i10 = this.f5842b - 4;
        this.f5842b = i10;
        byteBuffer.putInt(i10, i9);
    }

    public a(int i9) {
        this(i9, Y5.a.b.f5855a, null, Y5.c.c());
    }

    /* renamed from: Y5.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0127a {
        public abstract java.nio.ByteBuffer a(int i9);

        public void b(java.nio.ByteBuffer byteBuffer) {
        }
    }
}
