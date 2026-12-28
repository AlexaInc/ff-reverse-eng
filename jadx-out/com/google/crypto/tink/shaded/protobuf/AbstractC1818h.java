package com.google.crypto.tink.shaded.protobuf;

/* renamed from: com.google.crypto.tink.shaded.protobuf.h, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC1818h implements java.lang.Iterable, java.io.Serializable {

    /* renamed from: b, reason: collision with root package name */
    public static final com.google.crypto.tink.shaded.protobuf.AbstractC1818h f21582b = new com.google.crypto.tink.shaded.protobuf.AbstractC1818h.j(com.google.crypto.tink.shaded.protobuf.AbstractC1835z.f21800d);

    /* renamed from: c, reason: collision with root package name */
    private static final com.google.crypto.tink.shaded.protobuf.AbstractC1818h.f f21583c;

    /* renamed from: d, reason: collision with root package name */
    private static final java.util.Comparator f21584d;

    /* renamed from: a, reason: collision with root package name */
    private int f21585a = 0;

    /* renamed from: com.google.crypto.tink.shaded.protobuf.h$a */
    class a extends com.google.crypto.tink.shaded.protobuf.AbstractC1818h.c {

        /* renamed from: a, reason: collision with root package name */
        private int f21586a = 0;

        /* renamed from: b, reason: collision with root package name */
        private final int f21587b;

        a() {
            this.f21587b = com.google.crypto.tink.shaded.protobuf.AbstractC1818h.this.size();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f21586a < this.f21587b;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1818h.g
        public byte nextByte() {
            int i9 = this.f21586a;
            if (i9 >= this.f21587b) {
                throw new java.util.NoSuchElementException();
            }
            this.f21586a = i9 + 1;
            return com.google.crypto.tink.shaded.protobuf.AbstractC1818h.this.k(i9);
        }
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.h$b */
    class b implements java.util.Comparator {
        b() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(com.google.crypto.tink.shaded.protobuf.AbstractC1818h abstractC1818h, com.google.crypto.tink.shaded.protobuf.AbstractC1818h abstractC1818h2) {
            com.google.crypto.tink.shaded.protobuf.AbstractC1818h.g m9 = abstractC1818h.m();
            com.google.crypto.tink.shaded.protobuf.AbstractC1818h.g m10 = abstractC1818h2.m();
            while (m9.hasNext() && m10.hasNext()) {
                int compareTo = java.lang.Integer.valueOf(com.google.crypto.tink.shaded.protobuf.AbstractC1818h.u(m9.nextByte())).compareTo(java.lang.Integer.valueOf(com.google.crypto.tink.shaded.protobuf.AbstractC1818h.u(m10.nextByte())));
                if (compareTo != 0) {
                    return compareTo;
                }
            }
            return java.lang.Integer.valueOf(abstractC1818h.size()).compareTo(java.lang.Integer.valueOf(abstractC1818h2.size()));
        }
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.h$c */
    static abstract class c implements com.google.crypto.tink.shaded.protobuf.AbstractC1818h.g {
        c() {
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final java.lang.Byte next() {
            return java.lang.Byte.valueOf(nextByte());
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new java.lang.UnsupportedOperationException();
        }
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.h$d */
    private static final class d implements com.google.crypto.tink.shaded.protobuf.AbstractC1818h.f {
        private d() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1818h.f
        public byte[] copyFrom(byte[] bArr, int i9, int i10) {
            return java.util.Arrays.copyOfRange(bArr, i9, i10 + i9);
        }

        /* synthetic */ d(com.google.crypto.tink.shaded.protobuf.AbstractC1818h.a aVar) {
            this();
        }
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.h$e */
    private static final class e extends com.google.crypto.tink.shaded.protobuf.AbstractC1818h.j {
        private static final long serialVersionUID = 1;

        /* renamed from: f, reason: collision with root package name */
        private final int f21589f;

        /* renamed from: g, reason: collision with root package name */
        private final int f21590g;

        e(byte[] bArr, int i9, int i10) {
            super(bArr);
            com.google.crypto.tink.shaded.protobuf.AbstractC1818h.e(i9, i9 + i10, bArr.length);
            this.f21589f = i9;
            this.f21590g = i10;
        }

        private void readObject(java.io.ObjectInputStream objectInputStream) throws java.io.IOException {
            throw new java.io.InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1818h.j
        protected int D() {
            return this.f21589f;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1818h.j, com.google.crypto.tink.shaded.protobuf.AbstractC1818h
        public byte c(int i9) {
            com.google.crypto.tink.shaded.protobuf.AbstractC1818h.d(i9, size());
            return this.f21593e[this.f21589f + i9];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1818h.j, com.google.crypto.tink.shaded.protobuf.AbstractC1818h
        protected void j(byte[] bArr, int i9, int i10, int i11) {
            java.lang.System.arraycopy(this.f21593e, D() + i9, bArr, i10, i11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1818h.j, com.google.crypto.tink.shaded.protobuf.AbstractC1818h
        byte k(int i9) {
            return this.f21593e[this.f21589f + i9];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1818h.j, com.google.crypto.tink.shaded.protobuf.AbstractC1818h
        public int size() {
            return this.f21590g;
        }

        java.lang.Object writeReplace() {
            return com.google.crypto.tink.shaded.protobuf.AbstractC1818h.z(t());
        }
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.h$f */
    private interface f {
        byte[] copyFrom(byte[] bArr, int i9, int i10);
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.h$g */
    public interface g extends java.util.Iterator {
        byte nextByte();
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.h$h, reason: collision with other inner class name */
    static final class C0269h {

        /* renamed from: a, reason: collision with root package name */
        private final com.google.crypto.tink.shaded.protobuf.AbstractC1821k f21591a;

        /* renamed from: b, reason: collision with root package name */
        private final byte[] f21592b;

        /* synthetic */ C0269h(int i9, com.google.crypto.tink.shaded.protobuf.AbstractC1818h.a aVar) {
            this(i9);
        }

        public com.google.crypto.tink.shaded.protobuf.AbstractC1818h a() {
            this.f21591a.c();
            return new com.google.crypto.tink.shaded.protobuf.AbstractC1818h.j(this.f21592b);
        }

        public com.google.crypto.tink.shaded.protobuf.AbstractC1821k b() {
            return this.f21591a;
        }

        private C0269h(int i9) {
            byte[] bArr = new byte[i9];
            this.f21592b = bArr;
            this.f21591a = com.google.crypto.tink.shaded.protobuf.AbstractC1821k.U(bArr);
        }
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.h$i */
    static abstract class i extends com.google.crypto.tink.shaded.protobuf.AbstractC1818h {
        i() {
        }

        @Override // java.lang.Iterable
        public /* bridge */ /* synthetic */ java.util.Iterator iterator() {
            return super.m();
        }
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.h$j */
    private static class j extends com.google.crypto.tink.shaded.protobuf.AbstractC1818h.i {
        private static final long serialVersionUID = 1;

        /* renamed from: e, reason: collision with root package name */
        protected final byte[] f21593e;

        j(byte[] bArr) {
            bArr.getClass();
            this.f21593e = bArr;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1818h
        final void B(com.google.crypto.tink.shaded.protobuf.AbstractC1817g abstractC1817g) {
            abstractC1817g.a(this.f21593e, D(), size());
        }

        final boolean C(com.google.crypto.tink.shaded.protobuf.AbstractC1818h abstractC1818h, int i9, int i10) {
            if (i10 > abstractC1818h.size()) {
                throw new java.lang.IllegalArgumentException("Length too large: " + i10 + size());
            }
            int i11 = i9 + i10;
            if (i11 > abstractC1818h.size()) {
                throw new java.lang.IllegalArgumentException("Ran off end of other: " + i9 + ", " + i10 + ", " + abstractC1818h.size());
            }
            if (!(abstractC1818h instanceof com.google.crypto.tink.shaded.protobuf.AbstractC1818h.j)) {
                return abstractC1818h.s(i9, i11).equals(s(0, i10));
            }
            com.google.crypto.tink.shaded.protobuf.AbstractC1818h.j jVar = (com.google.crypto.tink.shaded.protobuf.AbstractC1818h.j) abstractC1818h;
            byte[] bArr = this.f21593e;
            byte[] bArr2 = jVar.f21593e;
            int D9 = D() + i10;
            int D10 = D();
            int D11 = jVar.D() + i9;
            while (D10 < D9) {
                if (bArr[D10] != bArr2[D11]) {
                    return false;
                }
                D10++;
                D11++;
            }
            return true;
        }

        protected int D() {
            return 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1818h
        public byte c(int i9) {
            return this.f21593e[i9];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1818h
        public final boolean equals(java.lang.Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof com.google.crypto.tink.shaded.protobuf.AbstractC1818h) || size() != ((com.google.crypto.tink.shaded.protobuf.AbstractC1818h) obj).size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof com.google.crypto.tink.shaded.protobuf.AbstractC1818h.j)) {
                return obj.equals(this);
            }
            com.google.crypto.tink.shaded.protobuf.AbstractC1818h.j jVar = (com.google.crypto.tink.shaded.protobuf.AbstractC1818h.j) obj;
            int r9 = r();
            int r10 = jVar.r();
            if (r9 == 0 || r10 == 0 || r9 == r10) {
                return C(jVar, 0, size());
            }
            return false;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1818h
        protected void j(byte[] bArr, int i9, int i10, int i11) {
            java.lang.System.arraycopy(this.f21593e, i9, bArr, i10, i11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1818h
        byte k(int i9) {
            return this.f21593e[i9];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1818h
        public final boolean l() {
            int D9 = D();
            return com.google.crypto.tink.shaded.protobuf.p0.n(this.f21593e, D9, size() + D9);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1818h
        public final com.google.crypto.tink.shaded.protobuf.AbstractC1819i p() {
            return com.google.crypto.tink.shaded.protobuf.AbstractC1819i.j(this.f21593e, D(), size(), true);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1818h
        protected final int q(int i9, int i10, int i11) {
            return com.google.crypto.tink.shaded.protobuf.AbstractC1835z.h(i9, this.f21593e, D() + i10, i11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1818h
        public final com.google.crypto.tink.shaded.protobuf.AbstractC1818h s(int i9, int i10) {
            int e9 = com.google.crypto.tink.shaded.protobuf.AbstractC1818h.e(i9, i10, size());
            return e9 == 0 ? com.google.crypto.tink.shaded.protobuf.AbstractC1818h.f21582b : new com.google.crypto.tink.shaded.protobuf.AbstractC1818h.e(this.f21593e, D() + i9, e9);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1818h
        public int size() {
            return this.f21593e.length;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1818h
        protected final java.lang.String w(java.nio.charset.Charset charset) {
            return new java.lang.String(this.f21593e, D(), size(), charset);
        }
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.h$k */
    private static final class k implements com.google.crypto.tink.shaded.protobuf.AbstractC1818h.f {
        private k() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1818h.f
        public byte[] copyFrom(byte[] bArr, int i9, int i10) {
            byte[] bArr2 = new byte[i10];
            java.lang.System.arraycopy(bArr, i9, bArr2, 0, i10);
            return bArr2;
        }

        /* synthetic */ k(com.google.crypto.tink.shaded.protobuf.AbstractC1818h.a aVar) {
            this();
        }
    }

    static {
        com.google.crypto.tink.shaded.protobuf.AbstractC1818h.a aVar = null;
        f21583c = com.google.crypto.tink.shaded.protobuf.AbstractC1814d.c() ? new com.google.crypto.tink.shaded.protobuf.AbstractC1818h.k(aVar) : new com.google.crypto.tink.shaded.protobuf.AbstractC1818h.d(aVar);
        f21584d = new com.google.crypto.tink.shaded.protobuf.AbstractC1818h.b();
    }

    AbstractC1818h() {
    }

    static com.google.crypto.tink.shaded.protobuf.AbstractC1818h A(byte[] bArr, int i9, int i10) {
        return new com.google.crypto.tink.shaded.protobuf.AbstractC1818h.e(bArr, i9, i10);
    }

    static void d(int i9, int i10) {
        if (((i10 - (i9 + 1)) | i9) < 0) {
            if (i9 < 0) {
                throw new java.lang.ArrayIndexOutOfBoundsException("Index < 0: " + i9);
            }
            throw new java.lang.ArrayIndexOutOfBoundsException("Index > length: " + i9 + ", " + i10);
        }
    }

    static int e(int i9, int i10, int i11) {
        int i12 = i10 - i9;
        if ((i9 | i10 | i12 | (i11 - i10)) >= 0) {
            return i12;
        }
        if (i9 < 0) {
            throw new java.lang.IndexOutOfBoundsException("Beginning index: " + i9 + " < 0");
        }
        if (i10 < i9) {
            throw new java.lang.IndexOutOfBoundsException("Beginning index larger than ending index: " + i9 + ", " + i10);
        }
        throw new java.lang.IndexOutOfBoundsException("End index: " + i10 + " >= " + i11);
    }

    public static com.google.crypto.tink.shaded.protobuf.AbstractC1818h f(byte[] bArr) {
        return g(bArr, 0, bArr.length);
    }

    public static com.google.crypto.tink.shaded.protobuf.AbstractC1818h g(byte[] bArr, int i9, int i10) {
        e(i9, i9 + i10, bArr.length);
        return new com.google.crypto.tink.shaded.protobuf.AbstractC1818h.j(f21583c.copyFrom(bArr, i9, i10));
    }

    public static com.google.crypto.tink.shaded.protobuf.AbstractC1818h h(java.lang.String str) {
        return new com.google.crypto.tink.shaded.protobuf.AbstractC1818h.j(str.getBytes(com.google.crypto.tink.shaded.protobuf.AbstractC1835z.f21798b));
    }

    static com.google.crypto.tink.shaded.protobuf.AbstractC1818h.C0269h n(int i9) {
        return new com.google.crypto.tink.shaded.protobuf.AbstractC1818h.C0269h(i9, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int u(byte b9) {
        return b9 & 255;
    }

    private java.lang.String y() {
        if (size() <= 50) {
            return com.google.crypto.tink.shaded.protobuf.i0.a(this);
        }
        return com.google.crypto.tink.shaded.protobuf.i0.a(s(0, 47)) + "...";
    }

    static com.google.crypto.tink.shaded.protobuf.AbstractC1818h z(byte[] bArr) {
        return new com.google.crypto.tink.shaded.protobuf.AbstractC1818h.j(bArr);
    }

    abstract void B(com.google.crypto.tink.shaded.protobuf.AbstractC1817g abstractC1817g);

    public abstract byte c(int i9);

    public abstract boolean equals(java.lang.Object obj);

    public final int hashCode() {
        int i9 = this.f21585a;
        if (i9 == 0) {
            int size = size();
            i9 = q(size, 0, size);
            if (i9 == 0) {
                i9 = 1;
            }
            this.f21585a = i9;
        }
        return i9;
    }

    protected abstract void j(byte[] bArr, int i9, int i10, int i11);

    abstract byte k(int i9);

    public abstract boolean l();

    public com.google.crypto.tink.shaded.protobuf.AbstractC1818h.g m() {
        return new com.google.crypto.tink.shaded.protobuf.AbstractC1818h.a();
    }

    public abstract com.google.crypto.tink.shaded.protobuf.AbstractC1819i p();

    protected abstract int q(int i9, int i10, int i11);

    protected final int r() {
        return this.f21585a;
    }

    public abstract com.google.crypto.tink.shaded.protobuf.AbstractC1818h s(int i9, int i10);

    public abstract int size();

    public final byte[] t() {
        int size = size();
        if (size == 0) {
            return com.google.crypto.tink.shaded.protobuf.AbstractC1835z.f21800d;
        }
        byte[] bArr = new byte[size];
        j(bArr, 0, 0, size);
        return bArr;
    }

    public final java.lang.String toString() {
        return java.lang.String.format(java.util.Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", java.lang.Integer.toHexString(java.lang.System.identityHashCode(this)), java.lang.Integer.valueOf(size()), y());
    }

    public final java.lang.String v(java.nio.charset.Charset charset) {
        return size() == 0 ? "" : w(charset);
    }

    protected abstract java.lang.String w(java.nio.charset.Charset charset);

    public final java.lang.String x() {
        return v(com.google.crypto.tink.shaded.protobuf.AbstractC1835z.f21798b);
    }
}
