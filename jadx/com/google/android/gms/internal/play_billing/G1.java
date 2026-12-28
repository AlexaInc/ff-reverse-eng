package com.google.android.gms.internal.play_billing;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class G1 extends X0 implements J1, RandomAccess {

    /* renamed from: d, reason: collision with root package name */
    private static final int[] f15207d;

    /* renamed from: e, reason: collision with root package name */
    private static final G1 f15208e;

    /* renamed from: b, reason: collision with root package name */
    private int[] f15209b;

    /* renamed from: c, reason: collision with root package name */
    private int f15210c;

    static {
        int[] iArr = new int[0];
        f15207d = iArr;
        f15208e = new G1(iArr, 0, false);
    }

    private G1(int[] iArr, int i5, boolean z5) {
        super(z5);
        this.f15209b = iArr;
        this.f15210c = i5;
    }

    public static G1 d() {
        return f15208e;
    }

    private static int g(int i5) {
        return Math.max(((i5 * 3) / 2) + 1, 10);
    }

    private final String h(int i5) {
        return "Index:" + i5 + ", Size:" + this.f15210c;
    }

    private final void j(int i5) {
        if (i5 < 0 || i5 >= this.f15210c) {
            throw new IndexOutOfBoundsException(h(i5));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i5, Object obj) {
        int i6;
        int intValue = ((Integer) obj).intValue();
        b();
        if (i5 < 0 || i5 > (i6 = this.f15210c)) {
            throw new IndexOutOfBoundsException(h(i5));
        }
        int i7 = i5 + 1;
        int[] iArr = this.f15209b;
        int length = iArr.length;
        if (i6 < length) {
            System.arraycopy(iArr, i5, iArr, i7, i6 - i5);
        } else {
            int[] iArr2 = new int[g(length)];
            System.arraycopy(this.f15209b, 0, iArr2, 0, i5);
            System.arraycopy(this.f15209b, i5, iArr2, i7, this.f15210c - i5);
            this.f15209b = iArr2;
        }
        this.f15209b[i5] = intValue;
        this.f15210c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.play_billing.X0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        b();
        byte[] bArr = L1.f15241b;
        collection.getClass();
        if (!(collection instanceof G1)) {
            return super.addAll(collection);
        }
        G1 g12 = (G1) collection;
        int i5 = g12.f15210c;
        if (i5 == 0) {
            return false;
        }
        int i6 = this.f15210c;
        if (Integer.MAX_VALUE - i6 < i5) {
            throw new OutOfMemoryError();
        }
        int i7 = i6 + i5;
        int[] iArr = this.f15209b;
        if (i7 > iArr.length) {
            this.f15209b = Arrays.copyOf(iArr, i7);
        }
        System.arraycopy(g12.f15209b, 0, this.f15209b, this.f15210c, g12.f15210c);
        this.f15210c = i7;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final int c(int i5) {
        j(i5);
        return this.f15209b[i5];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void e(int i5) {
        b();
        int i6 = this.f15210c;
        int length = this.f15209b.length;
        if (i6 == length) {
            int[] iArr = new int[g(length)];
            System.arraycopy(this.f15209b, 0, iArr, 0, this.f15210c);
            this.f15209b = iArr;
        }
        int[] iArr2 = this.f15209b;
        int i7 = this.f15210c;
        this.f15210c = i7 + 1;
        iArr2[i7] = i5;
    }

    @Override // com.google.android.gms.internal.play_billing.X0, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof G1)) {
            return super.equals(obj);
        }
        G1 g12 = (G1) obj;
        if (this.f15210c != g12.f15210c) {
            return false;
        }
        int[] iArr = g12.f15209b;
        for (int i5 = 0; i5 < this.f15210c; i5++) {
            if (this.f15209b[i5] != iArr[i5]) {
                return false;
            }
        }
        return true;
    }

    final void f(int i5) {
        int length = this.f15209b.length;
        if (i5 <= length) {
            return;
        }
        if (length == 0) {
            this.f15209b = new int[Math.max(i5, 10)];
            return;
        }
        while (length < i5) {
            length = g(length);
        }
        this.f15209b = Arrays.copyOf(this.f15209b, length);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i5) {
        j(i5);
        return Integer.valueOf(this.f15209b[i5]);
    }

    @Override // com.google.android.gms.internal.play_billing.X0, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i5 = 1;
        for (int i6 = 0; i6 < this.f15210c; i6++) {
            i5 = (i5 * 31) + this.f15209b[i6];
        }
        return i5;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int intValue = ((Integer) obj).intValue();
        int i5 = this.f15210c;
        for (int i6 = 0; i6 < i5; i6++) {
            if (this.f15209b[i6] == intValue) {
                return i6;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.play_billing.K1
    public final /* bridge */ /* synthetic */ K1 o(int i5) {
        if (i5 >= this.f15210c) {
            return new G1(i5 == 0 ? f15207d : Arrays.copyOf(this.f15209b, i5), this.f15210c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.play_billing.X0, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i5) {
        b();
        j(i5);
        int[] iArr = this.f15209b;
        int i6 = iArr[i5];
        if (i5 < this.f15210c - 1) {
            System.arraycopy(iArr, i5 + 1, iArr, i5, (r2 - i5) - 1);
        }
        this.f15210c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i6);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i5, int i6) {
        b();
        if (i6 < i5) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f15209b;
        System.arraycopy(iArr, i6, iArr, i5, this.f15210c - i6);
        this.f15210c -= i6 - i5;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i5, Object obj) {
        int intValue = ((Integer) obj).intValue();
        b();
        j(i5);
        int[] iArr = this.f15209b;
        int i6 = iArr[i5];
        iArr[i5] = intValue;
        return Integer.valueOf(i6);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f15210c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        e(((Integer) obj).intValue());
        return true;
    }
}
