package androidx.databinding;

import java.util.ArrayList;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class c implements Cloneable {

    /* renamed from: a, reason: collision with root package name */
    private List f6367a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private long f6368b = 0;

    /* renamed from: c, reason: collision with root package name */
    private long[] f6369c;

    /* renamed from: d, reason: collision with root package name */
    private int f6370d;

    /* renamed from: e, reason: collision with root package name */
    private final a f6371e;

    public static abstract class a {
        public abstract void a(Object obj, Object obj2, int i5, Object obj3);
    }

    public c(a aVar) {
        this.f6371e = aVar;
    }

    private boolean c(int i5) {
        int i6;
        if (i5 < 64) {
            return ((1 << i5) & this.f6368b) != 0;
        }
        long[] jArr = this.f6369c;
        if (jArr != null && (i6 = (i5 / 64) - 1) < jArr.length) {
            return ((1 << (i5 % 64)) & jArr[i6]) != 0;
        }
        return false;
    }

    private void f(Object obj, int i5, Object obj2, int i6, int i7, long j5) {
        long j6 = 1;
        while (i6 < i7) {
            if ((j5 & j6) == 0) {
                this.f6371e.a(this.f6367a.get(i6), obj, i5, obj2);
            }
            j6 <<= 1;
            i6++;
        }
    }

    private void g(Object obj, int i5, Object obj2) {
        f(obj, i5, obj2, 0, Math.min(64, this.f6367a.size()), this.f6368b);
    }

    private void h(Object obj, int i5, Object obj2) {
        int size = this.f6367a.size();
        int length = this.f6369c == null ? -1 : r0.length - 1;
        j(obj, i5, obj2, length);
        f(obj, i5, obj2, (length + 2) * 64, size, 0L);
    }

    private void j(Object obj, int i5, Object obj2, int i6) {
        if (i6 < 0) {
            g(obj, i5, obj2);
            return;
        }
        long j5 = this.f6369c[i6];
        int i7 = (i6 + 1) * 64;
        int min = Math.min(this.f6367a.size(), i7 + 64);
        j(obj, i5, obj2, i6 - 1);
        f(obj, i5, obj2, i7, min, j5);
    }

    private void p(int i5, long j5) {
        long j6 = Long.MIN_VALUE;
        for (int i6 = i5 + 63; i6 >= i5; i6--) {
            if ((j5 & j6) != 0) {
                this.f6367a.remove(i6);
            }
            j6 >>>= 1;
        }
    }

    private void q(int i5) {
        if (i5 < 64) {
            this.f6368b = (1 << i5) | this.f6368b;
            return;
        }
        int i6 = (i5 / 64) - 1;
        long[] jArr = this.f6369c;
        if (jArr == null) {
            this.f6369c = new long[this.f6367a.size() / 64];
        } else if (jArr.length <= i6) {
            long[] jArr2 = new long[this.f6367a.size() / 64];
            long[] jArr3 = this.f6369c;
            System.arraycopy(jArr3, 0, jArr2, 0, jArr3.length);
            this.f6369c = jArr2;
        }
        long j5 = 1 << (i5 % 64);
        long[] jArr4 = this.f6369c;
        jArr4[i6] = j5 | jArr4[i6];
    }

    public synchronized void a(Object obj) {
        try {
            if (obj == null) {
                throw new IllegalArgumentException("callback cannot be null");
            }
            int lastIndexOf = this.f6367a.lastIndexOf(obj);
            if (lastIndexOf >= 0) {
                if (c(lastIndexOf)) {
                }
            }
            this.f6367a.add(obj);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public synchronized c clone() {
        c cVar;
        CloneNotSupportedException e5;
        try {
            cVar = (c) super.clone();
        } catch (CloneNotSupportedException e6) {
            cVar = null;
            e5 = e6;
        }
        try {
            cVar.f6368b = 0L;
            cVar.f6369c = null;
            cVar.f6370d = 0;
            cVar.f6367a = new ArrayList();
            int size = this.f6367a.size();
            for (int i5 = 0; i5 < size; i5++) {
                if (!c(i5)) {
                    cVar.f6367a.add(this.f6367a.get(i5));
                }
            }
        } catch (CloneNotSupportedException e7) {
            e5 = e7;
            e5.printStackTrace();
            return cVar;
        }
        return cVar;
    }

    public synchronized void d(Object obj, int i5, Object obj2) {
        try {
            this.f6370d++;
            h(obj, i5, obj2);
            int i6 = this.f6370d - 1;
            this.f6370d = i6;
            if (i6 == 0) {
                long[] jArr = this.f6369c;
                if (jArr != null) {
                    for (int length = jArr.length - 1; length >= 0; length--) {
                        long j5 = this.f6369c[length];
                        if (j5 != 0) {
                            p((length + 1) * 64, j5);
                            this.f6369c[length] = 0;
                        }
                    }
                }
                long j6 = this.f6368b;
                if (j6 != 0) {
                    p(0, j6);
                    this.f6368b = 0L;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void k(Object obj) {
        try {
            if (this.f6370d == 0) {
                this.f6367a.remove(obj);
            } else {
                int lastIndexOf = this.f6367a.lastIndexOf(obj);
                if (lastIndexOf >= 0) {
                    q(lastIndexOf);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
