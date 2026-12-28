package w5;

/* renamed from: w5.h, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
class C3376h implements java.io.Closeable, java.lang.AutoCloseable {

    /* renamed from: g, reason: collision with root package name */
    private static final java.util.logging.Logger f31913g = java.util.logging.Logger.getLogger(w5.C3376h.class.getName());

    /* renamed from: a, reason: collision with root package name */
    private final java.io.RandomAccessFile f31914a;

    /* renamed from: b, reason: collision with root package name */
    int f31915b;

    /* renamed from: c, reason: collision with root package name */
    private int f31916c;

    /* renamed from: d, reason: collision with root package name */
    private w5.C3376h.b f31917d;

    /* renamed from: e, reason: collision with root package name */
    private w5.C3376h.b f31918e;

    /* renamed from: f, reason: collision with root package name */
    private final byte[] f31919f = new byte[16];

    /* renamed from: w5.h$a */
    class a implements w5.C3376h.d {

        /* renamed from: a, reason: collision with root package name */
        boolean f31920a = true;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ java.lang.StringBuilder f31921b;

        a(java.lang.StringBuilder sb) {
            this.f31921b = sb;
        }

        @Override // w5.C3376h.d
        public void a(java.io.InputStream inputStream, int i9) {
            if (this.f31920a) {
                this.f31920a = false;
            } else {
                this.f31921b.append(", ");
            }
            this.f31921b.append(i9);
        }
    }

    /* renamed from: w5.h$b */
    static class b {

        /* renamed from: c, reason: collision with root package name */
        static final w5.C3376h.b f31923c = new w5.C3376h.b(0, 0);

        /* renamed from: a, reason: collision with root package name */
        final int f31924a;

        /* renamed from: b, reason: collision with root package name */
        final int f31925b;

        b(int i9, int i10) {
            this.f31924a = i9;
            this.f31925b = i10;
        }

        public java.lang.String toString() {
            return getClass().getSimpleName() + "[position = " + this.f31924a + ", length = " + this.f31925b + "]";
        }
    }

    /* renamed from: w5.h$c */
    private final class c extends java.io.InputStream {

        /* renamed from: a, reason: collision with root package name */
        private int f31926a;

        /* renamed from: b, reason: collision with root package name */
        private int f31927b;

        /* synthetic */ c(w5.C3376h c3376h, w5.C3376h.b bVar, w5.C3376h.a aVar) {
            this(bVar);
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i9, int i10) {
            w5.C3376h.l(bArr, "buffer");
            if ((i9 | i10) < 0 || i10 > bArr.length - i9) {
                throw new java.lang.ArrayIndexOutOfBoundsException();
            }
            int i11 = this.f31927b;
            if (i11 <= 0) {
                return -1;
            }
            if (i10 > i11) {
                i10 = i11;
            }
            w5.C3376h.this.u(this.f31926a, bArr, i9, i10);
            this.f31926a = w5.C3376h.this.C(this.f31926a + i10);
            this.f31927b -= i10;
            return i10;
        }

        private c(w5.C3376h.b bVar) {
            this.f31926a = w5.C3376h.this.C(bVar.f31924a + 4);
            this.f31927b = bVar.f31925b;
        }

        @Override // java.io.InputStream
        public int read() {
            if (this.f31927b == 0) {
                return -1;
            }
            w5.C3376h.this.f31914a.seek(this.f31926a);
            int read = w5.C3376h.this.f31914a.read();
            this.f31926a = w5.C3376h.this.C(this.f31926a + 1);
            this.f31927b--;
            return read;
        }
    }

    /* renamed from: w5.h$d */
    public interface d {
        void a(java.io.InputStream inputStream, int i9);
    }

    public C3376h(java.io.File file) {
        if (!file.exists()) {
            j(file);
        }
        this.f31914a = m(file);
        o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int C(int i9) {
        int i10 = this.f31915b;
        return i9 < i10 ? i9 : (i9 + 16) - i10;
    }

    private void E(int i9, int i10, int i11, int i12) {
        H(this.f31919f, i9, i10, i11, i12);
        this.f31914a.seek(0L);
        this.f31914a.write(this.f31919f);
    }

    private static void G(byte[] bArr, int i9, int i10) {
        bArr[i9] = (byte) (i10 >> 24);
        bArr[i9 + 1] = (byte) (i10 >> 16);
        bArr[i9 + 2] = (byte) (i10 >> 8);
        bArr[i9 + 3] = (byte) i10;
    }

    private static void H(byte[] bArr, int... iArr) {
        int i9 = 0;
        for (int i10 : iArr) {
            G(bArr, i9, i10);
            i9 += 4;
        }
    }

    private void h(int i9) {
        int i10 = i9 + 4;
        int s9 = s();
        if (s9 >= i10) {
            return;
        }
        int i11 = this.f31915b;
        do {
            s9 += i11;
            i11 <<= 1;
        } while (s9 < i10);
        z(i11);
        w5.C3376h.b bVar = this.f31918e;
        int C9 = C(bVar.f31924a + 4 + bVar.f31925b);
        if (C9 < this.f31917d.f31924a) {
            java.nio.channels.FileChannel channel = this.f31914a.getChannel();
            channel.position(this.f31915b);
            long j9 = C9 - 4;
            if (channel.transferTo(16L, j9, channel) != j9) {
                throw new java.lang.AssertionError("Copied insufficient number of bytes!");
            }
        }
        int i12 = this.f31918e.f31924a;
        int i13 = this.f31917d.f31924a;
        if (i12 < i13) {
            int i14 = (this.f31915b + i12) - 16;
            E(i11, this.f31916c, i13, i14);
            this.f31918e = new w5.C3376h.b(i14, this.f31918e.f31925b);
        } else {
            E(i11, this.f31916c, i13, i12);
        }
        this.f31915b = i11;
    }

    private static void j(java.io.File file) {
        java.io.File file2 = new java.io.File(file.getPath() + ".tmp");
        java.io.RandomAccessFile m9 = m(file2);
        try {
            m9.setLength(4096L);
            m9.seek(0L);
            byte[] bArr = new byte[16];
            H(bArr, 4096, 0, 0, 0);
            m9.write(bArr);
            m9.close();
            if (!file2.renameTo(file)) {
                throw new java.io.IOException("Rename failed!");
            }
        } catch (java.lang.Throwable th) {
            m9.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static java.lang.Object l(java.lang.Object obj, java.lang.String str) {
        if (obj != null) {
            return obj;
        }
        throw new java.lang.NullPointerException(str);
    }

    private static java.io.RandomAccessFile m(java.io.File file) {
        return new java.io.RandomAccessFile(file, "rwd");
    }

    private w5.C3376h.b n(int i9) {
        if (i9 == 0) {
            return w5.C3376h.b.f31923c;
        }
        this.f31914a.seek(i9);
        return new w5.C3376h.b(i9, this.f31914a.readInt());
    }

    private void o() {
        this.f31914a.seek(0L);
        this.f31914a.readFully(this.f31919f);
        int r9 = r(this.f31919f, 0);
        this.f31915b = r9;
        if (r9 <= this.f31914a.length()) {
            this.f31916c = r(this.f31919f, 4);
            int r10 = r(this.f31919f, 8);
            int r11 = r(this.f31919f, 12);
            this.f31917d = n(r10);
            this.f31918e = n(r11);
            return;
        }
        throw new java.io.IOException("File is truncated. Expected length: " + this.f31915b + ", Actual length: " + this.f31914a.length());
    }

    private static int r(byte[] bArr, int i9) {
        return ((bArr[i9] & 255) << 24) + ((bArr[i9 + 1] & 255) << 16) + ((bArr[i9 + 2] & 255) << 8) + (bArr[i9 + 3] & 255);
    }

    private int s() {
        return this.f31915b - A();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u(int i9, byte[] bArr, int i10, int i11) {
        int C9 = C(i9);
        int i12 = C9 + i11;
        int i13 = this.f31915b;
        if (i12 <= i13) {
            this.f31914a.seek(C9);
            this.f31914a.readFully(bArr, i10, i11);
            return;
        }
        int i14 = i13 - C9;
        this.f31914a.seek(C9);
        this.f31914a.readFully(bArr, i10, i14);
        this.f31914a.seek(16L);
        this.f31914a.readFully(bArr, i10 + i14, i11 - i14);
    }

    private void x(int i9, byte[] bArr, int i10, int i11) {
        int C9 = C(i9);
        int i12 = C9 + i11;
        int i13 = this.f31915b;
        if (i12 <= i13) {
            this.f31914a.seek(C9);
            this.f31914a.write(bArr, i10, i11);
            return;
        }
        int i14 = i13 - C9;
        this.f31914a.seek(C9);
        this.f31914a.write(bArr, i10, i14);
        this.f31914a.seek(16L);
        this.f31914a.write(bArr, i10 + i14, i11 - i14);
    }

    private void z(int i9) {
        this.f31914a.setLength(i9);
        this.f31914a.getChannel().force(true);
    }

    public int A() {
        if (this.f31916c == 0) {
            return 16;
        }
        w5.C3376h.b bVar = this.f31918e;
        int i9 = bVar.f31924a;
        int i10 = this.f31917d.f31924a;
        return i9 >= i10 ? (i9 - i10) + 4 + bVar.f31925b + 16 : (((i9 + 4) + bVar.f31925b) + this.f31915b) - i10;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f31914a.close();
    }

    public void e(byte[] bArr) {
        f(bArr, 0, bArr.length);
    }

    public synchronized void f(byte[] bArr, int i9, int i10) {
        int C9;
        try {
            l(bArr, "buffer");
            if ((i9 | i10) < 0 || i10 > bArr.length - i9) {
                throw new java.lang.IndexOutOfBoundsException();
            }
            h(i10);
            boolean k9 = k();
            if (k9) {
                C9 = 16;
            } else {
                w5.C3376h.b bVar = this.f31918e;
                C9 = C(bVar.f31924a + 4 + bVar.f31925b);
            }
            w5.C3376h.b bVar2 = new w5.C3376h.b(C9, i10);
            G(this.f31919f, 0, i10);
            x(bVar2.f31924a, this.f31919f, 0, 4);
            x(bVar2.f31924a + 4, bArr, i9, i10);
            E(this.f31915b, this.f31916c + 1, k9 ? bVar2.f31924a : this.f31917d.f31924a, bVar2.f31924a);
            this.f31918e = bVar2;
            this.f31916c++;
            if (k9) {
                this.f31917d = bVar2;
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
    }

    public synchronized void g() {
        try {
            E(4096, 0, 0, 0);
            this.f31916c = 0;
            w5.C3376h.b bVar = w5.C3376h.b.f31923c;
            this.f31917d = bVar;
            this.f31918e = bVar;
            if (this.f31915b > 4096) {
                z(4096);
            }
            this.f31915b = 4096;
        } catch (java.lang.Throwable th) {
            throw th;
        }
    }

    public synchronized void i(w5.C3376h.d dVar) {
        int i9 = this.f31917d.f31924a;
        for (int i10 = 0; i10 < this.f31916c; i10++) {
            w5.C3376h.b n9 = n(i9);
            dVar.a(new w5.C3376h.c(this, n9, null), n9.f31925b);
            i9 = C(n9.f31924a + 4 + n9.f31925b);
        }
    }

    public synchronized boolean k() {
        return this.f31916c == 0;
    }

    public synchronized void t() {
        try {
            if (k()) {
                throw new java.util.NoSuchElementException();
            }
            if (this.f31916c == 1) {
                g();
            } else {
                w5.C3376h.b bVar = this.f31917d;
                int C9 = C(bVar.f31924a + 4 + bVar.f31925b);
                u(C9, this.f31919f, 0, 4);
                int r9 = r(this.f31919f, 0);
                E(this.f31915b, this.f31916c - 1, C9, this.f31918e.f31924a);
                this.f31916c--;
                this.f31917d = new w5.C3376h.b(C9, r9);
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append('[');
        sb.append("fileLength=");
        sb.append(this.f31915b);
        sb.append(", size=");
        sb.append(this.f31916c);
        sb.append(", first=");
        sb.append(this.f31917d);
        sb.append(", last=");
        sb.append(this.f31918e);
        sb.append(", element lengths=[");
        try {
            i(new w5.C3376h.a(sb));
        } catch (java.io.IOException e9) {
            f31913g.log(java.util.logging.Level.WARNING, "read error", (java.lang.Throwable) e9);
        }
        sb.append("]]");
        return sb.toString();
    }
}
