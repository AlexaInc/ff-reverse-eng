package j$.util.stream;

/* loaded from: /home/user/ff_apk/classes2.dex */
public abstract class Q2 extends j$.util.stream.AbstractC2164c implements java.lang.Iterable {

    /* renamed from: e, reason: collision with root package name */
    public java.lang.Object f25610e;

    /* renamed from: f, reason: collision with root package name */
    public java.lang.Object[] f25611f;

    public abstract java.lang.Object c(int i9);

    public abstract void s(java.lang.Object obj, int i9, int i10, java.lang.Object obj2);

    public abstract j$.util.Spliterator spliterator();

    @Override // java.lang.Iterable
    public final /* synthetic */ java.util.Spliterator spliterator() {
        return j$.util.Spliterator.Wrapper.convert(spliterator());
    }

    public abstract int t(java.lang.Object obj);

    public abstract java.lang.Object[] w();

    public Q2(int i9) {
        super(i9);
        this.f25610e = c(1 << this.f25716a);
    }

    public Q2() {
        this.f25610e = c(16);
    }

    public final void v(long j9) {
        long t9;
        int i9 = this.f25718c;
        if (i9 == 0) {
            t9 = t(this.f25610e);
        } else {
            t9 = t(this.f25611f[i9]) + this.f25719d[i9];
        }
        if (j9 > t9) {
            if (this.f25611f == null) {
                java.lang.Object[] w9 = w();
                this.f25611f = w9;
                this.f25719d = new long[8];
                w9[0] = this.f25610e;
            }
            int i10 = this.f25718c + 1;
            while (j9 > t9) {
                java.lang.Object[] objArr = this.f25611f;
                if (i10 >= objArr.length) {
                    int length = objArr.length * 2;
                    this.f25611f = java.util.Arrays.copyOf(objArr, length);
                    this.f25719d = java.util.Arrays.copyOf(this.f25719d, length);
                }
                int i11 = this.f25716a;
                if (i10 != 0 && i10 != 1) {
                    i11 = java.lang.Math.min((i11 + i10) - 1, 30);
                }
                int i12 = 1 << i11;
                this.f25611f[i10] = c(i12);
                long[] jArr = this.f25719d;
                jArr[i10] = jArr[i10 - 1] + t(this.f25611f[r6]);
                t9 += i12;
                i10++;
            }
        }
    }

    public final int u(long j9) {
        if (this.f25718c == 0) {
            if (j9 < this.f25717b) {
                return 0;
            }
            throw new java.lang.IndexOutOfBoundsException(java.lang.Long.toString(j9));
        }
        if (j9 >= count()) {
            throw new java.lang.IndexOutOfBoundsException(java.lang.Long.toString(j9));
        }
        for (int i9 = 0; i9 <= this.f25718c; i9++) {
            if (j9 < this.f25719d[i9] + t(this.f25611f[i9])) {
                return i9;
            }
        }
        throw new java.lang.IndexOutOfBoundsException(java.lang.Long.toString(j9));
    }

    public void r(int i9, java.lang.Object obj) {
        long j9 = i9;
        long count = count() + j9;
        if (count > t(obj) || count < j9) {
            throw new java.lang.IndexOutOfBoundsException("does not fit");
        }
        if (this.f25718c == 0) {
            java.lang.System.arraycopy(this.f25610e, 0, obj, i9, this.f25717b);
            return;
        }
        for (int i10 = 0; i10 < this.f25718c; i10++) {
            java.lang.Object obj2 = this.f25611f[i10];
            java.lang.System.arraycopy(obj2, 0, obj, i9, t(obj2));
            i9 += t(this.f25611f[i10]);
        }
        int i11 = this.f25717b;
        if (i11 > 0) {
            java.lang.System.arraycopy(this.f25610e, 0, obj, i9, i11);
        }
    }

    public java.lang.Object d() {
        long count = count();
        if (count >= 2147483639) {
            throw new java.lang.IllegalArgumentException("Stream size exceeds max array size");
        }
        java.lang.Object c9 = c((int) count);
        r(0, c9);
        return c9;
    }

    public final void x() {
        long t9;
        if (this.f25717b == t(this.f25610e)) {
            if (this.f25611f == null) {
                java.lang.Object[] w9 = w();
                this.f25611f = w9;
                this.f25719d = new long[8];
                w9[0] = this.f25610e;
            }
            int i9 = this.f25718c;
            int i10 = i9 + 1;
            java.lang.Object[] objArr = this.f25611f;
            if (i10 >= objArr.length || objArr[i10] == null) {
                if (i9 == 0) {
                    t9 = t(this.f25610e);
                } else {
                    t9 = t(objArr[i9]) + this.f25719d[i9];
                }
                v(t9 + 1);
            }
            this.f25717b = 0;
            int i11 = this.f25718c + 1;
            this.f25718c = i11;
            this.f25610e = this.f25611f[i11];
        }
    }

    @Override // j$.util.stream.AbstractC2164c
    public final void clear() {
        java.lang.Object[] objArr = this.f25611f;
        if (objArr != null) {
            this.f25610e = objArr[0];
            this.f25611f = null;
            this.f25719d = null;
        }
        this.f25717b = 0;
        this.f25718c = 0;
    }

    public void e(java.lang.Object obj) {
        for (int i9 = 0; i9 < this.f25718c; i9++) {
            java.lang.Object obj2 = this.f25611f[i9];
            s(obj2, 0, t(obj2), obj);
        }
        s(this.f25610e, 0, this.f25717b, obj);
    }
}
