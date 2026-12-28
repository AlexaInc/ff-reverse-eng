package com.google.android.gms.internal.play_billing;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* renamed from: com.google.android.gms.internal.play_billing.j2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1174j2 extends X0 implements RandomAccess {

    /* renamed from: d, reason: collision with root package name */
    private static final Object[] f15499d;

    /* renamed from: e, reason: collision with root package name */
    private static final C1174j2 f15500e;

    /* renamed from: b, reason: collision with root package name */
    private Object[] f15501b;

    /* renamed from: c, reason: collision with root package name */
    private int f15502c;

    static {
        Object[] objArr = new Object[0];
        f15499d = objArr;
        f15500e = new C1174j2(objArr, 0, false);
    }

    private C1174j2(Object[] objArr, int i5, boolean z5) {
        super(z5);
        this.f15501b = objArr;
        this.f15502c = i5;
    }

    public static C1174j2 c() {
        return f15500e;
    }

    private static int e(int i5) {
        return Math.max(((i5 * 3) / 2) + 1, 10);
    }

    private final String f(int i5) {
        return "Index:" + i5 + ", Size:" + this.f15502c;
    }

    private final void g(int i5) {
        if (i5 < 0 || i5 >= this.f15502c) {
            throw new IndexOutOfBoundsException(f(i5));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i5, Object obj) {
        int i6;
        b();
        if (i5 < 0 || i5 > (i6 = this.f15502c)) {
            throw new IndexOutOfBoundsException(f(i5));
        }
        int i7 = i5 + 1;
        Object[] objArr = this.f15501b;
        int length = objArr.length;
        if (i6 < length) {
            System.arraycopy(objArr, i5, objArr, i7, i6 - i5);
        } else {
            Object[] objArr2 = new Object[e(length)];
            System.arraycopy(this.f15501b, 0, objArr2, 0, i5);
            System.arraycopy(this.f15501b, i5, objArr2, i7, this.f15502c - i5);
            this.f15501b = objArr2;
        }
        this.f15501b[i5] = obj;
        this.f15502c++;
        ((AbstractList) this).modCount++;
    }

    final void d(int i5) {
        int length = this.f15501b.length;
        if (i5 <= length) {
            return;
        }
        if (length == 0) {
            this.f15501b = new Object[Math.max(i5, 10)];
            return;
        }
        while (length < i5) {
            length = e(length);
        }
        this.f15501b = Arrays.copyOf(this.f15501b, length);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i5) {
        g(i5);
        return this.f15501b[i5];
    }

    @Override // com.google.android.gms.internal.play_billing.K1
    public final /* bridge */ /* synthetic */ K1 o(int i5) {
        if (i5 >= this.f15502c) {
            return new C1174j2(i5 == 0 ? f15499d : Arrays.copyOf(this.f15501b, i5), this.f15502c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.play_billing.X0, java.util.AbstractList, java.util.List
    public final Object remove(int i5) {
        b();
        g(i5);
        Object[] objArr = this.f15501b;
        Object obj = objArr[i5];
        if (i5 < this.f15502c - 1) {
            System.arraycopy(objArr, i5 + 1, objArr, i5, (r2 - i5) - 1);
        }
        this.f15502c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i5, Object obj) {
        b();
        g(i5);
        Object[] objArr = this.f15501b;
        Object obj2 = objArr[i5];
        objArr[i5] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f15502c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        b();
        int i5 = this.f15502c;
        int length = this.f15501b.length;
        if (i5 == length) {
            this.f15501b = Arrays.copyOf(this.f15501b, e(length));
        }
        Object[] objArr = this.f15501b;
        int i6 = this.f15502c;
        this.f15502c = i6 + 1;
        objArr[i6] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
