package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* renamed from: com.google.android.gms.internal.measurement.m5, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1019m5 extends AbstractC1059r4 implements E5, InterfaceC0947e5, RandomAccess {

    /* renamed from: d, reason: collision with root package name */
    private static final long[] f14728d;

    /* renamed from: e, reason: collision with root package name */
    private static final C1019m5 f14729e;

    /* renamed from: b, reason: collision with root package name */
    private long[] f14730b;

    /* renamed from: c, reason: collision with root package name */
    private int f14731c;

    static {
        long[] jArr = new long[0];
        f14728d = jArr;
        f14729e = new C1019m5(jArr, 0, false);
    }

    private C1019m5(long[] jArr, int i5, boolean z5) {
        super(z5);
        this.f14730b = jArr;
        this.f14731c = i5;
    }

    public static C1019m5 c() {
        return f14729e;
    }

    private static int f(int i5) {
        return Math.max(((i5 * 3) / 2) + 1, 10);
    }

    private final String g(int i5) {
        return "Index:" + i5 + ", Size:" + this.f14731c;
    }

    private final void h(int i5) {
        if (i5 < 0 || i5 >= this.f14731c) {
            throw new IndexOutOfBoundsException(g(i5));
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0956f5
    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public final InterfaceC0947e5 o(int i5) {
        if (i5 >= this.f14731c) {
            return new C1019m5(i5 == 0 ? f14728d : Arrays.copyOf(this.f14730b, i5), this.f14731c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i5, Object obj) {
        int i6;
        long longValue = ((Long) obj).longValue();
        b();
        if (i5 < 0 || i5 > (i6 = this.f14731c)) {
            throw new IndexOutOfBoundsException(g(i5));
        }
        int i7 = i5 + 1;
        long[] jArr = this.f14730b;
        int length = jArr.length;
        if (i6 < length) {
            System.arraycopy(jArr, i5, jArr, i7, i6 - i5);
        } else {
            long[] jArr2 = new long[f(length)];
            System.arraycopy(this.f14730b, 0, jArr2, 0, i5);
            System.arraycopy(this.f14730b, i5, jArr2, i7, this.f14731c - i5);
            this.f14730b = jArr2;
        }
        this.f14730b[i5] = longValue;
        this.f14731c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1059r4, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        b();
        byte[] bArr = AbstractC0965g5.f14634b;
        collection.getClass();
        if (!(collection instanceof C1019m5)) {
            return super.addAll(collection);
        }
        C1019m5 c1019m5 = (C1019m5) collection;
        int i5 = c1019m5.f14731c;
        if (i5 == 0) {
            return false;
        }
        int i6 = this.f14731c;
        if (Integer.MAX_VALUE - i6 < i5) {
            throw new OutOfMemoryError();
        }
        int i7 = i6 + i5;
        long[] jArr = this.f14730b;
        if (i7 > jArr.length) {
            this.f14730b = Arrays.copyOf(jArr, i7);
        }
        System.arraycopy(c1019m5.f14730b, 0, this.f14730b, this.f14731c, c1019m5.f14731c);
        this.f14731c = i7;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(long j5) {
        b();
        int i5 = this.f14731c;
        int length = this.f14730b.length;
        if (i5 == length) {
            long[] jArr = new long[f(length)];
            System.arraycopy(this.f14730b, 0, jArr, 0, this.f14731c);
            this.f14730b = jArr;
        }
        long[] jArr2 = this.f14730b;
        int i6 = this.f14731c;
        this.f14731c = i6 + 1;
        jArr2[i6] = j5;
    }

    final void e(int i5) {
        int length = this.f14730b.length;
        if (i5 <= length) {
            return;
        }
        if (length == 0) {
            this.f14730b = new long[Math.max(i5, 10)];
            return;
        }
        while (length < i5) {
            length = f(length);
        }
        this.f14730b = Arrays.copyOf(this.f14730b, length);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1059r4, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1019m5)) {
            return super.equals(obj);
        }
        C1019m5 c1019m5 = (C1019m5) obj;
        if (this.f14731c != c1019m5.f14731c) {
            return false;
        }
        long[] jArr = c1019m5.f14730b;
        for (int i5 = 0; i5 < this.f14731c; i5++) {
            if (this.f14730b[i5] != jArr[i5]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i5) {
        h(i5);
        return Long.valueOf(this.f14730b[i5]);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1059r4, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i5 = 1;
        for (int i6 = 0; i6 < this.f14731c; i6++) {
            long j5 = this.f14730b[i6];
            byte[] bArr = AbstractC0965g5.f14634b;
            i5 = (i5 * 31) + ((int) (j5 ^ (j5 >>> 32)));
        }
        return i5;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0947e5
    public final long i(int i5) {
        h(i5);
        return this.f14730b[i5];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long longValue = ((Long) obj).longValue();
        int i5 = this.f14731c;
        for (int i6 = 0; i6 < i5; i6++) {
            if (this.f14730b[i6] == longValue) {
                return i6;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1059r4, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i5) {
        b();
        h(i5);
        long[] jArr = this.f14730b;
        long j5 = jArr[i5];
        if (i5 < this.f14731c - 1) {
            System.arraycopy(jArr, i5 + 1, jArr, i5, (r3 - i5) - 1);
        }
        this.f14731c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j5);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i5, int i6) {
        b();
        if (i6 < i5) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f14730b;
        System.arraycopy(jArr, i6, jArr, i5, this.f14731c - i6);
        this.f14731c -= i6 - i5;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i5, Object obj) {
        long longValue = ((Long) obj).longValue();
        b();
        h(i5);
        long[] jArr = this.f14730b;
        long j5 = jArr[i5];
        jArr[i5] = longValue;
        return Long.valueOf(j5);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f14731c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        d(((Long) obj).longValue());
        return true;
    }
}
