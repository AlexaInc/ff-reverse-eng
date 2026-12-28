package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class G5 extends AbstractC1059r4 implements RandomAccess {

    /* renamed from: d, reason: collision with root package name */
    private static final Object[] f14276d;

    /* renamed from: e, reason: collision with root package name */
    private static final G5 f14277e;

    /* renamed from: b, reason: collision with root package name */
    private Object[] f14278b;

    /* renamed from: c, reason: collision with root package name */
    private int f14279c;

    static {
        Object[] objArr = new Object[0];
        f14276d = objArr;
        f14277e = new G5(objArr, 0, false);
    }

    private G5(Object[] objArr, int i5, boolean z5) {
        super(z5);
        this.f14278b = objArr;
        this.f14279c = i5;
    }

    public static G5 c() {
        return f14277e;
    }

    private static int e(int i5) {
        return Math.max(((i5 * 3) / 2) + 1, 10);
    }

    private final String f(int i5) {
        return "Index:" + i5 + ", Size:" + this.f14279c;
    }

    private final void g(int i5) {
        if (i5 < 0 || i5 >= this.f14279c) {
            throw new IndexOutOfBoundsException(f(i5));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i5, Object obj) {
        int i6;
        b();
        if (i5 < 0 || i5 > (i6 = this.f14279c)) {
            throw new IndexOutOfBoundsException(f(i5));
        }
        int i7 = i5 + 1;
        Object[] objArr = this.f14278b;
        int length = objArr.length;
        if (i6 < length) {
            System.arraycopy(objArr, i5, objArr, i7, i6 - i5);
        } else {
            Object[] objArr2 = new Object[e(length)];
            System.arraycopy(this.f14278b, 0, objArr2, 0, i5);
            System.arraycopy(this.f14278b, i5, objArr2, i7, this.f14279c - i5);
            this.f14278b = objArr2;
        }
        this.f14278b[i5] = obj;
        this.f14279c++;
        ((AbstractList) this).modCount++;
    }

    final void d(int i5) {
        int length = this.f14278b.length;
        if (i5 <= length) {
            return;
        }
        if (length == 0) {
            this.f14278b = new Object[Math.max(i5, 10)];
            return;
        }
        while (length < i5) {
            length = e(length);
        }
        this.f14278b = Arrays.copyOf(this.f14278b, length);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i5) {
        g(i5);
        return this.f14278b[i5];
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0956f5
    public final /* bridge */ /* synthetic */ InterfaceC0956f5 o(int i5) {
        if (i5 >= this.f14279c) {
            return new G5(i5 == 0 ? f14276d : Arrays.copyOf(this.f14278b, i5), this.f14279c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1059r4, java.util.AbstractList, java.util.List
    public final Object remove(int i5) {
        b();
        g(i5);
        Object[] objArr = this.f14278b;
        Object obj = objArr[i5];
        if (i5 < this.f14279c - 1) {
            System.arraycopy(objArr, i5 + 1, objArr, i5, (r2 - i5) - 1);
        }
        this.f14279c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i5, Object obj) {
        b();
        g(i5);
        Object[] objArr = this.f14278b;
        Object obj2 = objArr[i5];
        objArr[i5] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f14279c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        b();
        int i5 = this.f14279c;
        int length = this.f14278b.length;
        if (i5 == length) {
            this.f14278b = Arrays.copyOf(this.f14278b, e(length));
        }
        Object[] objArr = this.f14278b;
        int i6 = this.f14279c;
        this.f14279c = i6 + 1;
        objArr[i6] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
