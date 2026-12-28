package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.f, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC0815f implements java.io.Serializable, java.lang.Iterable {

    /* renamed from: b, reason: collision with root package name */
    public static final androidx.datastore.preferences.protobuf.AbstractC0815f f9466b = new androidx.datastore.preferences.protobuf.AbstractC0815f.i(androidx.datastore.preferences.protobuf.AbstractC0829u.f9682d);

    /* renamed from: c, reason: collision with root package name */
    private static final androidx.datastore.preferences.protobuf.AbstractC0815f.InterfaceC0163f f9467c;

    /* renamed from: d, reason: collision with root package name */
    private static final java.util.Comparator f9468d;
    private static final long serialVersionUID = 1;

    /* renamed from: a, reason: collision with root package name */
    private int f9469a = 0;

    /* renamed from: androidx.datastore.preferences.protobuf.f$a */
    class a extends androidx.datastore.preferences.protobuf.AbstractC0815f.c {

        /* renamed from: a, reason: collision with root package name */
        private int f9470a = 0;

        /* renamed from: b, reason: collision with root package name */
        private final int f9471b;

        a() {
            this.f9471b = androidx.datastore.preferences.protobuf.AbstractC0815f.this.size();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f9470a < this.f9471b;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0815f.g
        public byte nextByte() {
            int i9 = this.f9470a;
            if (i9 >= this.f9471b) {
                throw new java.util.NoSuchElementException();
            }
            this.f9470a = i9 + 1;
            return androidx.datastore.preferences.protobuf.AbstractC0815f.this.k(i9);
        }
    }

    /* renamed from: androidx.datastore.preferences.protobuf.f$b */
    class b implements java.util.Comparator {
        b() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(androidx.datastore.preferences.protobuf.AbstractC0815f abstractC0815f, androidx.datastore.preferences.protobuf.AbstractC0815f abstractC0815f2) {
            androidx.datastore.preferences.protobuf.AbstractC0815f.g l9 = abstractC0815f.l();
            androidx.datastore.preferences.protobuf.AbstractC0815f.g l10 = abstractC0815f2.l();
            while (l9.hasNext() && l10.hasNext()) {
                int compareTo = java.lang.Integer.valueOf(androidx.datastore.preferences.protobuf.AbstractC0815f.r(l9.nextByte())).compareTo(java.lang.Integer.valueOf(androidx.datastore.preferences.protobuf.AbstractC0815f.r(l10.nextByte())));
                if (compareTo != 0) {
                    return compareTo;
                }
            }
            return java.lang.Integer.valueOf(abstractC0815f.size()).compareTo(java.lang.Integer.valueOf(abstractC0815f2.size()));
        }
    }

    /* renamed from: androidx.datastore.preferences.protobuf.f$c */
    static abstract class c implements androidx.datastore.preferences.protobuf.AbstractC0815f.g {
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

    /* renamed from: androidx.datastore.preferences.protobuf.f$d */
    private static final class d implements androidx.datastore.preferences.protobuf.AbstractC0815f.InterfaceC0163f {
        private d() {
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0815f.InterfaceC0163f
        public byte[] copyFrom(byte[] bArr, int i9, int i10) {
            return java.util.Arrays.copyOfRange(bArr, i9, i10 + i9);
        }

        /* synthetic */ d(androidx.datastore.preferences.protobuf.AbstractC0815f.a aVar) {
            this();
        }
    }

    /* renamed from: androidx.datastore.preferences.protobuf.f$e */
    private static final class e extends androidx.datastore.preferences.protobuf.AbstractC0815f.i {
        private static final long serialVersionUID = 1;

        /* renamed from: f, reason: collision with root package name */
        private final int f9473f;

        /* renamed from: g, reason: collision with root package name */
        private final int f9474g;

        e(byte[] bArr, int i9, int i10) {
            super(bArr);
            androidx.datastore.preferences.protobuf.AbstractC0815f.e(i9, i9 + i10, bArr.length);
            this.f9473f = i9;
            this.f9474g = i10;
        }

        private void readObject(java.io.ObjectInputStream objectInputStream) throws java.io.IOException {
            throw new java.io.InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0815f.i, androidx.datastore.preferences.protobuf.AbstractC0815f
        public byte c(int i9) {
            androidx.datastore.preferences.protobuf.AbstractC0815f.d(i9, size());
            return this.f9475e[this.f9473f + i9];
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0815f.i, androidx.datastore.preferences.protobuf.AbstractC0815f
        protected void j(byte[] bArr, int i9, int i10, int i11) {
            java.lang.System.arraycopy(this.f9475e, x() + i9, bArr, i10, i11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0815f.i, androidx.datastore.preferences.protobuf.AbstractC0815f
        byte k(int i9) {
            return this.f9475e[this.f9473f + i9];
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0815f.i, androidx.datastore.preferences.protobuf.AbstractC0815f
        public int size() {
            return this.f9474g;
        }

        java.lang.Object writeReplace() {
            return androidx.datastore.preferences.protobuf.AbstractC0815f.t(q());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0815f.i
        protected int x() {
            return this.f9473f;
        }
    }

    /* renamed from: androidx.datastore.preferences.protobuf.f$f, reason: collision with other inner class name */
    private interface InterfaceC0163f {
        byte[] copyFrom(byte[] bArr, int i9, int i10);
    }

    /* renamed from: androidx.datastore.preferences.protobuf.f$g */
    public interface g extends java.util.Iterator {
        byte nextByte();
    }

    /* renamed from: androidx.datastore.preferences.protobuf.f$h */
    static abstract class h extends androidx.datastore.preferences.protobuf.AbstractC0815f {
        private static final long serialVersionUID = 1;

        /* synthetic */ h(androidx.datastore.preferences.protobuf.AbstractC0815f.a aVar) {
            this();
        }

        @Override // java.lang.Iterable
        public /* bridge */ /* synthetic */ java.util.Iterator iterator() {
            return super.l();
        }

        private h() {
        }
    }

    /* renamed from: androidx.datastore.preferences.protobuf.f$i */
    private static class i extends androidx.datastore.preferences.protobuf.AbstractC0815f.h {
        private static final long serialVersionUID = 1;

        /* renamed from: e, reason: collision with root package name */
        protected final byte[] f9475e;

        i(byte[] bArr) {
            super(null);
            bArr.getClass();
            this.f9475e = bArr;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0815f
        public byte c(int i9) {
            return this.f9475e[i9];
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0815f
        public final boolean equals(java.lang.Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof androidx.datastore.preferences.protobuf.AbstractC0815f) || size() != ((androidx.datastore.preferences.protobuf.AbstractC0815f) obj).size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof androidx.datastore.preferences.protobuf.AbstractC0815f.i)) {
                return obj.equals(this);
            }
            androidx.datastore.preferences.protobuf.AbstractC0815f.i iVar = (androidx.datastore.preferences.protobuf.AbstractC0815f.i) obj;
            int n9 = n();
            int n10 = iVar.n();
            if (n9 == 0 || n10 == 0 || n9 == n10) {
                return w(iVar, 0, size());
            }
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0815f
        protected void j(byte[] bArr, int i9, int i10, int i11) {
            java.lang.System.arraycopy(this.f9475e, i9, bArr, i10, i11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0815f
        byte k(int i9) {
            return this.f9475e[i9];
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0815f
        protected final int m(int i9, int i10, int i11) {
            return androidx.datastore.preferences.protobuf.AbstractC0829u.g(i9, this.f9475e, x() + i10, i11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0815f
        public final androidx.datastore.preferences.protobuf.AbstractC0815f p(int i9, int i10) {
            int e9 = androidx.datastore.preferences.protobuf.AbstractC0815f.e(i9, i10, size());
            return e9 == 0 ? androidx.datastore.preferences.protobuf.AbstractC0815f.f9466b : new androidx.datastore.preferences.protobuf.AbstractC0815f.e(this.f9475e, x() + i9, e9);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0815f
        public int size() {
            return this.f9475e.length;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0815f
        final void v(androidx.datastore.preferences.protobuf.AbstractC0814e abstractC0814e) {
            abstractC0814e.a(this.f9475e, x(), size());
        }

        final boolean w(androidx.datastore.preferences.protobuf.AbstractC0815f abstractC0815f, int i9, int i10) {
            if (i10 > abstractC0815f.size()) {
                throw new java.lang.IllegalArgumentException("Length too large: " + i10 + size());
            }
            int i11 = i9 + i10;
            if (i11 > abstractC0815f.size()) {
                throw new java.lang.IllegalArgumentException("Ran off end of other: " + i9 + ", " + i10 + ", " + abstractC0815f.size());
            }
            if (!(abstractC0815f instanceof androidx.datastore.preferences.protobuf.AbstractC0815f.i)) {
                return abstractC0815f.p(i9, i11).equals(p(0, i10));
            }
            androidx.datastore.preferences.protobuf.AbstractC0815f.i iVar = (androidx.datastore.preferences.protobuf.AbstractC0815f.i) abstractC0815f;
            byte[] bArr = this.f9475e;
            byte[] bArr2 = iVar.f9475e;
            int x9 = x() + i10;
            int x10 = x();
            int x11 = iVar.x() + i9;
            while (x10 < x9) {
                if (bArr[x10] != bArr2[x11]) {
                    return false;
                }
                x10++;
                x11++;
            }
            return true;
        }

        protected int x() {
            return 0;
        }
    }

    /* renamed from: androidx.datastore.preferences.protobuf.f$j */
    private static final class j implements androidx.datastore.preferences.protobuf.AbstractC0815f.InterfaceC0163f {
        private j() {
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0815f.InterfaceC0163f
        public byte[] copyFrom(byte[] bArr, int i9, int i10) {
            byte[] bArr2 = new byte[i10];
            java.lang.System.arraycopy(bArr, i9, bArr2, 0, i10);
            return bArr2;
        }

        /* synthetic */ j(androidx.datastore.preferences.protobuf.AbstractC0815f.a aVar) {
            this();
        }
    }

    static {
        androidx.datastore.preferences.protobuf.AbstractC0815f.a aVar = null;
        f9467c = androidx.datastore.preferences.protobuf.AbstractC0813d.c() ? new androidx.datastore.preferences.protobuf.AbstractC0815f.j(aVar) : new androidx.datastore.preferences.protobuf.AbstractC0815f.d(aVar);
        f9468d = new androidx.datastore.preferences.protobuf.AbstractC0815f.b();
    }

    AbstractC0815f() {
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

    public static androidx.datastore.preferences.protobuf.AbstractC0815f f(byte[] bArr) {
        return g(bArr, 0, bArr.length);
    }

    public static androidx.datastore.preferences.protobuf.AbstractC0815f g(byte[] bArr, int i9, int i10) {
        e(i9, i9 + i10, bArr.length);
        return new androidx.datastore.preferences.protobuf.AbstractC0815f.i(f9467c.copyFrom(bArr, i9, i10));
    }

    public static androidx.datastore.preferences.protobuf.AbstractC0815f h(java.lang.String str) {
        return new androidx.datastore.preferences.protobuf.AbstractC0815f.i(str.getBytes(androidx.datastore.preferences.protobuf.AbstractC0829u.f9680b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int r(byte b9) {
        return b9 & 255;
    }

    private java.lang.String s() {
        if (size() <= 50) {
            return androidx.datastore.preferences.protobuf.d0.a(this);
        }
        return androidx.datastore.preferences.protobuf.d0.a(p(0, 47)) + "...";
    }

    static androidx.datastore.preferences.protobuf.AbstractC0815f t(byte[] bArr) {
        return new androidx.datastore.preferences.protobuf.AbstractC0815f.i(bArr);
    }

    static androidx.datastore.preferences.protobuf.AbstractC0815f u(byte[] bArr, int i9, int i10) {
        return new androidx.datastore.preferences.protobuf.AbstractC0815f.e(bArr, i9, i10);
    }

    public abstract byte c(int i9);

    public abstract boolean equals(java.lang.Object obj);

    public final int hashCode() {
        int i9 = this.f9469a;
        if (i9 == 0) {
            int size = size();
            i9 = m(size, 0, size);
            if (i9 == 0) {
                i9 = 1;
            }
            this.f9469a = i9;
        }
        return i9;
    }

    protected abstract void j(byte[] bArr, int i9, int i10, int i11);

    abstract byte k(int i9);

    public androidx.datastore.preferences.protobuf.AbstractC0815f.g l() {
        return new androidx.datastore.preferences.protobuf.AbstractC0815f.a();
    }

    protected abstract int m(int i9, int i10, int i11);

    protected final int n() {
        return this.f9469a;
    }

    public abstract androidx.datastore.preferences.protobuf.AbstractC0815f p(int i9, int i10);

    public final byte[] q() {
        int size = size();
        if (size == 0) {
            return androidx.datastore.preferences.protobuf.AbstractC0829u.f9682d;
        }
        byte[] bArr = new byte[size];
        j(bArr, 0, 0, size);
        return bArr;
    }

    public abstract int size();

    public final java.lang.String toString() {
        return java.lang.String.format(java.util.Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", java.lang.Integer.toHexString(java.lang.System.identityHashCode(this)), java.lang.Integer.valueOf(size()), s());
    }

    abstract void v(androidx.datastore.preferences.protobuf.AbstractC0814e abstractC0814e);
}
