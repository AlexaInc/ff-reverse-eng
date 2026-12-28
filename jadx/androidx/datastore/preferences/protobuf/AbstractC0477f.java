package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;
import java.util.NoSuchElementException;

/* renamed from: androidx.datastore.preferences.protobuf.f, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC0477f implements Serializable, Iterable {

    /* renamed from: b, reason: collision with root package name */
    public static final AbstractC0477f f6500b = new i(AbstractC0491u.f6716d);

    /* renamed from: c, reason: collision with root package name */
    private static final InterfaceC0099f f6501c;

    /* renamed from: d, reason: collision with root package name */
    private static final Comparator f6502d;
    private static final long serialVersionUID = 1;

    /* renamed from: a, reason: collision with root package name */
    private int f6503a = 0;

    /* renamed from: androidx.datastore.preferences.protobuf.f$a */
    class a extends c {

        /* renamed from: a, reason: collision with root package name */
        private int f6504a = 0;

        /* renamed from: b, reason: collision with root package name */
        private final int f6505b;

        a() {
            this.f6505b = AbstractC0477f.this.size();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f6504a < this.f6505b;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0477f.g
        public byte nextByte() {
            int i5 = this.f6504a;
            if (i5 >= this.f6505b) {
                throw new NoSuchElementException();
            }
            this.f6504a = i5 + 1;
            return AbstractC0477f.this.k(i5);
        }
    }

    /* renamed from: androidx.datastore.preferences.protobuf.f$b */
    class b implements Comparator {
        b() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(AbstractC0477f abstractC0477f, AbstractC0477f abstractC0477f2) {
            g l5 = abstractC0477f.l();
            g l6 = abstractC0477f2.l();
            while (l5.hasNext() && l6.hasNext()) {
                int compareTo = Integer.valueOf(AbstractC0477f.r(l5.nextByte())).compareTo(Integer.valueOf(AbstractC0477f.r(l6.nextByte())));
                if (compareTo != 0) {
                    return compareTo;
                }
            }
            return Integer.valueOf(abstractC0477f.size()).compareTo(Integer.valueOf(abstractC0477f2.size()));
        }
    }

    /* renamed from: androidx.datastore.preferences.protobuf.f$c */
    static abstract class c implements g {
        c() {
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Byte next() {
            return Byte.valueOf(nextByte());
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: androidx.datastore.preferences.protobuf.f$d */
    private static final class d implements InterfaceC0099f {
        private d() {
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0477f.InterfaceC0099f
        public byte[] copyFrom(byte[] bArr, int i5, int i6) {
            return Arrays.copyOfRange(bArr, i5, i6 + i5);
        }

        /* synthetic */ d(a aVar) {
            this();
        }
    }

    /* renamed from: androidx.datastore.preferences.protobuf.f$e */
    private static final class e extends i {
        private static final long serialVersionUID = 1;

        /* renamed from: f, reason: collision with root package name */
        private final int f6507f;

        /* renamed from: g, reason: collision with root package name */
        private final int f6508g;

        e(byte[] bArr, int i5, int i6) {
            super(bArr);
            AbstractC0477f.e(i5, i5 + i6, bArr.length);
            this.f6507f = i5;
            this.f6508g = i6;
        }

        private void readObject(ObjectInputStream objectInputStream) throws IOException {
            throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0477f.i, androidx.datastore.preferences.protobuf.AbstractC0477f
        public byte c(int i5) {
            AbstractC0477f.d(i5, size());
            return this.f6509e[this.f6507f + i5];
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0477f.i, androidx.datastore.preferences.protobuf.AbstractC0477f
        protected void j(byte[] bArr, int i5, int i6, int i7) {
            System.arraycopy(this.f6509e, x() + i5, bArr, i6, i7);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0477f.i, androidx.datastore.preferences.protobuf.AbstractC0477f
        byte k(int i5) {
            return this.f6509e[this.f6507f + i5];
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0477f.i, androidx.datastore.preferences.protobuf.AbstractC0477f
        public int size() {
            return this.f6508g;
        }

        Object writeReplace() {
            return AbstractC0477f.t(q());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0477f.i
        protected int x() {
            return this.f6507f;
        }
    }

    /* renamed from: androidx.datastore.preferences.protobuf.f$f, reason: collision with other inner class name */
    private interface InterfaceC0099f {
        byte[] copyFrom(byte[] bArr, int i5, int i6);
    }

    /* renamed from: androidx.datastore.preferences.protobuf.f$g */
    public interface g extends Iterator {
        byte nextByte();
    }

    /* renamed from: androidx.datastore.preferences.protobuf.f$h */
    static abstract class h extends AbstractC0477f {
        private static final long serialVersionUID = 1;

        /* synthetic */ h(a aVar) {
            this();
        }

        @Override // java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.l();
        }

        private h() {
        }
    }

    /* renamed from: androidx.datastore.preferences.protobuf.f$i */
    private static class i extends h {
        private static final long serialVersionUID = 1;

        /* renamed from: e, reason: collision with root package name */
        protected final byte[] f6509e;

        i(byte[] bArr) {
            super(null);
            bArr.getClass();
            this.f6509e = bArr;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0477f
        public byte c(int i5) {
            return this.f6509e[i5];
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0477f
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof AbstractC0477f) || size() != ((AbstractC0477f) obj).size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof i)) {
                return obj.equals(this);
            }
            i iVar = (i) obj;
            int n5 = n();
            int n6 = iVar.n();
            if (n5 == 0 || n6 == 0 || n5 == n6) {
                return w(iVar, 0, size());
            }
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0477f
        protected void j(byte[] bArr, int i5, int i6, int i7) {
            System.arraycopy(this.f6509e, i5, bArr, i6, i7);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0477f
        byte k(int i5) {
            return this.f6509e[i5];
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0477f
        protected final int m(int i5, int i6, int i7) {
            return AbstractC0491u.g(i5, this.f6509e, x() + i6, i7);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0477f
        public final AbstractC0477f p(int i5, int i6) {
            int e5 = AbstractC0477f.e(i5, i6, size());
            return e5 == 0 ? AbstractC0477f.f6500b : new e(this.f6509e, x() + i5, e5);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0477f
        public int size() {
            return this.f6509e.length;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0477f
        final void v(AbstractC0476e abstractC0476e) {
            abstractC0476e.a(this.f6509e, x(), size());
        }

        final boolean w(AbstractC0477f abstractC0477f, int i5, int i6) {
            if (i6 > abstractC0477f.size()) {
                throw new IllegalArgumentException("Length too large: " + i6 + size());
            }
            int i7 = i5 + i6;
            if (i7 > abstractC0477f.size()) {
                throw new IllegalArgumentException("Ran off end of other: " + i5 + ", " + i6 + ", " + abstractC0477f.size());
            }
            if (!(abstractC0477f instanceof i)) {
                return abstractC0477f.p(i5, i7).equals(p(0, i6));
            }
            i iVar = (i) abstractC0477f;
            byte[] bArr = this.f6509e;
            byte[] bArr2 = iVar.f6509e;
            int x5 = x() + i6;
            int x6 = x();
            int x7 = iVar.x() + i5;
            while (x6 < x5) {
                if (bArr[x6] != bArr2[x7]) {
                    return false;
                }
                x6++;
                x7++;
            }
            return true;
        }

        protected int x() {
            return 0;
        }
    }

    /* renamed from: androidx.datastore.preferences.protobuf.f$j */
    private static final class j implements InterfaceC0099f {
        private j() {
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0477f.InterfaceC0099f
        public byte[] copyFrom(byte[] bArr, int i5, int i6) {
            byte[] bArr2 = new byte[i6];
            System.arraycopy(bArr, i5, bArr2, 0, i6);
            return bArr2;
        }

        /* synthetic */ j(a aVar) {
            this();
        }
    }

    static {
        a aVar = null;
        f6501c = AbstractC0475d.c() ? new j(aVar) : new d(aVar);
        f6502d = new b();
    }

    AbstractC0477f() {
    }

    static void d(int i5, int i6) {
        if (((i6 - (i5 + 1)) | i5) < 0) {
            if (i5 < 0) {
                throw new ArrayIndexOutOfBoundsException("Index < 0: " + i5);
            }
            throw new ArrayIndexOutOfBoundsException("Index > length: " + i5 + ", " + i6);
        }
    }

    static int e(int i5, int i6, int i7) {
        int i8 = i6 - i5;
        if ((i5 | i6 | i8 | (i7 - i6)) >= 0) {
            return i8;
        }
        if (i5 < 0) {
            throw new IndexOutOfBoundsException("Beginning index: " + i5 + " < 0");
        }
        if (i6 < i5) {
            throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + i5 + ", " + i6);
        }
        throw new IndexOutOfBoundsException("End index: " + i6 + " >= " + i7);
    }

    public static AbstractC0477f f(byte[] bArr) {
        return g(bArr, 0, bArr.length);
    }

    public static AbstractC0477f g(byte[] bArr, int i5, int i6) {
        e(i5, i5 + i6, bArr.length);
        return new i(f6501c.copyFrom(bArr, i5, i6));
    }

    public static AbstractC0477f h(String str) {
        return new i(str.getBytes(AbstractC0491u.f6714b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int r(byte b5) {
        return b5 & 255;
    }

    private String s() {
        if (size() <= 50) {
            return d0.a(this);
        }
        return d0.a(p(0, 47)) + "...";
    }

    static AbstractC0477f t(byte[] bArr) {
        return new i(bArr);
    }

    static AbstractC0477f u(byte[] bArr, int i5, int i6) {
        return new e(bArr, i5, i6);
    }

    public abstract byte c(int i5);

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int i5 = this.f6503a;
        if (i5 == 0) {
            int size = size();
            i5 = m(size, 0, size);
            if (i5 == 0) {
                i5 = 1;
            }
            this.f6503a = i5;
        }
        return i5;
    }

    protected abstract void j(byte[] bArr, int i5, int i6, int i7);

    abstract byte k(int i5);

    public g l() {
        return new a();
    }

    protected abstract int m(int i5, int i6, int i7);

    protected final int n() {
        return this.f6503a;
    }

    public abstract AbstractC0477f p(int i5, int i6);

    public final byte[] q() {
        int size = size();
        if (size == 0) {
            return AbstractC0491u.f6716d;
        }
        byte[] bArr = new byte[size];
        j(bArr, 0, 0, size);
        return bArr;
    }

    public abstract int size();

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()), s());
    }

    abstract void v(AbstractC0476e abstractC0476e);
}
