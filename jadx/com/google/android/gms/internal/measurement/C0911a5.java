package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* renamed from: com.google.android.gms.internal.measurement.a5, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C0911a5 extends AbstractC1059r4 implements E5, InterfaceC0938d5, RandomAccess {

    /* renamed from: d, reason: collision with root package name */
    private static final int[] f14571d;

    /* renamed from: e, reason: collision with root package name */
    private static final C0911a5 f14572e;

    /* renamed from: b, reason: collision with root package name */
    private int[] f14573b;

    /* renamed from: c, reason: collision with root package name */
    private int f14574c;

    static {
        int[] iArr = new int[0];
        f14571d = iArr;
        f14572e = new C0911a5(iArr, 0, false);
    }

    private C0911a5(int[] iArr, int i5, boolean z5) {
        super(z5);
        this.f14573b = iArr;
        this.f14574c = i5;
    }

    public static C0911a5 d() {
        return f14572e;
    }

    private static int g(int i5) {
        return Math.max(((i5 * 3) / 2) + 1, 10);
    }

    private final String h(int i5) {
        return "Index:" + i5 + ", Size:" + this.f14574c;
    }

    private final void j(int i5) {
        if (i5 < 0 || i5 >= this.f14574c) {
            throw new IndexOutOfBoundsException(h(i5));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i5, Object obj) {
        int i6;
        int intValue = ((Integer) obj).intValue();
        b();
        if (i5 < 0 || i5 > (i6 = this.f14574c)) {
            throw new IndexOutOfBoundsException(h(i5));
        }
        int i7 = i5 + 1;
        int[] iArr = this.f14573b;
        int length = iArr.length;
        if (i6 < length) {
            System.arraycopy(iArr, i5, iArr, i7, i6 - i5);
        } else {
            int[] iArr2 = new int[g(length)];
            System.arraycopy(this.f14573b, 0, iArr2, 0, i5);
            System.arraycopy(this.f14573b, i5, iArr2, i7, this.f14574c - i5);
            this.f14573b = iArr2;
        }
        this.f14573b[i5] = intValue;
        this.f14574c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1059r4, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        b();
        byte[] bArr = AbstractC0965g5.f14634b;
        collection.getClass();
        if (!(collection instanceof C0911a5)) {
            return super.addAll(collection);
        }
        C0911a5 c0911a5 = (C0911a5) collection;
        int i5 = c0911a5.f14574c;
        if (i5 == 0) {
            return false;
        }
        int i6 = this.f14574c;
        if (Integer.MAX_VALUE - i6 < i5) {
            throw new OutOfMemoryError();
        }
        int i7 = i6 + i5;
        int[] iArr = this.f14573b;
        if (i7 > iArr.length) {
            this.f14573b = Arrays.copyOf(iArr, i7);
        }
        System.arraycopy(c0911a5.f14573b, 0, this.f14573b, this.f14574c, c0911a5.f14574c);
        this.f14574c = i7;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final int c(int i5) {
        j(i5);
        return this.f14573b[i5];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void e(int i5) {
        b();
        int i6 = this.f14574c;
        int length = this.f14573b.length;
        if (i6 == length) {
            int[] iArr = new int[g(length)];
            System.arraycopy(this.f14573b, 0, iArr, 0, this.f14574c);
            this.f14573b = iArr;
        }
        int[] iArr2 = this.f14573b;
        int i7 = this.f14574c;
        this.f14574c = i7 + 1;
        iArr2[i7] = i5;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1059r4, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0911a5)) {
            return super.equals(obj);
        }
        C0911a5 c0911a5 = (C0911a5) obj;
        if (this.f14574c != c0911a5.f14574c) {
            return false;
        }
        int[] iArr = c0911a5.f14573b;
        for (int i5 = 0; i5 < this.f14574c; i5++) {
            if (this.f14573b[i5] != iArr[i5]) {
                return false;
            }
        }
        return true;
    }

    final void f(int i5) {
        int length = this.f14573b.length;
        if (i5 <= length) {
            return;
        }
        if (length == 0) {
            this.f14573b = new int[Math.max(i5, 10)];
            return;
        }
        while (length < i5) {
            length = g(length);
        }
        this.f14573b = Arrays.copyOf(this.f14573b, length);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i5) {
        j(i5);
        return Integer.valueOf(this.f14573b[i5]);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1059r4, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i5 = 1;
        for (int i6 = 0; i6 < this.f14574c; i6++) {
            i5 = (i5 * 31) + this.f14573b[i6];
        }
        return i5;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0956f5
    /* renamed from: i2, reason: merged with bridge method [inline-methods] */
    public final InterfaceC0938d5 o(int i5) {
        if (i5 >= this.f14574c) {
            return new C0911a5(i5 == 0 ? f14571d : Arrays.copyOf(this.f14573b, i5), this.f14574c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int intValue = ((Integer) obj).intValue();
        int i5 = this.f14574c;
        for (int i6 = 0; i6 < i5; i6++) {
            if (this.f14573b[i6] == intValue) {
                return i6;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1059r4, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i5) {
        b();
        j(i5);
        int[] iArr = this.f14573b;
        int i6 = iArr[i5];
        if (i5 < this.f14574c - 1) {
            System.arraycopy(iArr, i5 + 1, iArr, i5, (r2 - i5) - 1);
        }
        this.f14574c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i6);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i5, int i6) {
        b();
        if (i6 < i5) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f14573b;
        System.arraycopy(iArr, i6, iArr, i5, this.f14574c - i6);
        this.f14574c -= i6 - i5;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i5, Object obj) {
        int intValue = ((Integer) obj).intValue();
        b();
        j(i5);
        int[] iArr = this.f14573b;
        int i6 = iArr[i5];
        iArr[i5] = intValue;
        return Integer.valueOf(i6);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f14574c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        e(((Integer) obj).intValue());
        return true;
    }
}
