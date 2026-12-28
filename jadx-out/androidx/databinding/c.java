package androidx.databinding;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class c implements java.lang.Cloneable {

    /* renamed from: a, reason: collision with root package name */
    private java.util.List f9333a = new java.util.ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private long f9334b = 0;

    /* renamed from: c, reason: collision with root package name */
    private long[] f9335c;

    /* renamed from: d, reason: collision with root package name */
    private int f9336d;

    /* renamed from: e, reason: collision with root package name */
    private final androidx.databinding.c.a f9337e;

    public static abstract class a {
        public abstract void a(java.lang.Object obj, java.lang.Object obj2, int i9, java.lang.Object obj3);
    }

    public c(androidx.databinding.c.a aVar) {
        this.f9337e = aVar;
    }

    private boolean c(int i9) {
        int i10;
        if (i9 < 64) {
            return ((1 << i9) & this.f9334b) != 0;
        }
        long[] jArr = this.f9335c;
        if (jArr != null && (i10 = (i9 / 64) - 1) < jArr.length) {
            return ((1 << (i9 % 64)) & jArr[i10]) != 0;
        }
        return false;
    }

    private void f(java.lang.Object obj, int i9, java.lang.Object obj2, int i10, int i11, long j9) {
        long j10 = 1;
        while (i10 < i11) {
            if ((j9 & j10) == 0) {
                this.f9337e.a(this.f9333a.get(i10), obj, i9, obj2);
            }
            j10 <<= 1;
            i10++;
        }
    }

    private void g(java.lang.Object obj, int i9, java.lang.Object obj2) {
        f(obj, i9, obj2, 0, java.lang.Math.min(64, this.f9333a.size()), this.f9334b);
    }

    private void h(java.lang.Object obj, int i9, java.lang.Object obj2) {
        int size = this.f9333a.size();
        int length = this.f9335c == null ? -1 : r0.length - 1;
        j(obj, i9, obj2, length);
        f(obj, i9, obj2, (length + 2) * 64, size, 0L);
    }

    private void j(java.lang.Object obj, int i9, java.lang.Object obj2, int i10) {
        if (i10 < 0) {
            g(obj, i9, obj2);
            return;
        }
        long j9 = this.f9335c[i10];
        int i11 = (i10 + 1) * 64;
        int min = java.lang.Math.min(this.f9333a.size(), i11 + 64);
        j(obj, i9, obj2, i10 - 1);
        f(obj, i9, obj2, i11, min, j9);
    }

    private void p(int i9, long j9) {
        long j10 = Long.MIN_VALUE;
        for (int i10 = i9 + 63; i10 >= i9; i10--) {
            if ((j9 & j10) != 0) {
                this.f9333a.remove(i10);
            }
            j10 >>>= 1;
        }
    }

    private void q(int i9) {
        if (i9 < 64) {
            this.f9334b = (1 << i9) | this.f9334b;
            return;
        }
        int i10 = (i9 / 64) - 1;
        long[] jArr = this.f9335c;
        if (jArr == null) {
            this.f9335c = new long[this.f9333a.size() / 64];
        } else if (jArr.length <= i10) {
            long[] jArr2 = new long[this.f9333a.size() / 64];
            long[] jArr3 = this.f9335c;
            java.lang.System.arraycopy(jArr3, 0, jArr2, 0, jArr3.length);
            this.f9335c = jArr2;
        }
        long j9 = 1 << (i9 % 64);
        long[] jArr4 = this.f9335c;
        jArr4[i10] = j9 | jArr4[i10];
    }

    public synchronized void a(java.lang.Object obj) {
        try {
            if (obj == null) {
                throw new java.lang.IllegalArgumentException("callback cannot be null");
            }
            int lastIndexOf = this.f9333a.lastIndexOf(obj);
            if (lastIndexOf >= 0) {
                if (c(lastIndexOf)) {
                }
            }
            this.f9333a.add(obj);
        } catch (java.lang.Throwable th) {
            throw th;
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public synchronized androidx.databinding.c clone() {
        androidx.databinding.c cVar;
        java.lang.CloneNotSupportedException e9;
        try {
            cVar = (androidx.databinding.c) super.clone();
        } catch (java.lang.CloneNotSupportedException e10) {
            cVar = null;
            e9 = e10;
        }
        try {
            cVar.f9334b = 0L;
            cVar.f9335c = null;
            cVar.f9336d = 0;
            cVar.f9333a = new java.util.ArrayList();
            int size = this.f9333a.size();
            for (int i9 = 0; i9 < size; i9++) {
                if (!c(i9)) {
                    cVar.f9333a.add(this.f9333a.get(i9));
                }
            }
        } catch (java.lang.CloneNotSupportedException e11) {
            e9 = e11;
            e9.printStackTrace();
            return cVar;
        }
        return cVar;
    }

    public synchronized void d(java.lang.Object obj, int i9, java.lang.Object obj2) {
        try {
            this.f9336d++;
            h(obj, i9, obj2);
            int i10 = this.f9336d - 1;
            this.f9336d = i10;
            if (i10 == 0) {
                long[] jArr = this.f9335c;
                if (jArr != null) {
                    for (int length = jArr.length - 1; length >= 0; length--) {
                        long j9 = this.f9335c[length];
                        if (j9 != 0) {
                            p((length + 1) * 64, j9);
                            this.f9335c[length] = 0;
                        }
                    }
                }
                long j10 = this.f9334b;
                if (j10 != 0) {
                    p(0, j10);
                    this.f9334b = 0L;
                }
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
    }

    public synchronized void k(java.lang.Object obj) {
        try {
            if (this.f9336d == 0) {
                this.f9333a.remove(obj);
            } else {
                int lastIndexOf = this.f9333a.lastIndexOf(obj);
                if (lastIndexOf >= 0) {
                    q(lastIndexOf);
                }
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
    }
}
