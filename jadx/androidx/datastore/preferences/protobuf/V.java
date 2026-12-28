package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class V extends AbstractC0474c implements RandomAccess {

    /* renamed from: d, reason: collision with root package name */
    private static final V f6465d = new V(new Object[0], 0, false);

    /* renamed from: b, reason: collision with root package name */
    private Object[] f6466b;

    /* renamed from: c, reason: collision with root package name */
    private int f6467c;

    private V(Object[] objArr, int i5, boolean z5) {
        super(z5);
        this.f6466b = objArr;
        this.f6467c = i5;
    }

    private static Object[] c(int i5) {
        return new Object[i5];
    }

    public static V d() {
        return f6465d;
    }

    private void e(int i5) {
        if (i5 < 0 || i5 >= this.f6467c) {
            throw new IndexOutOfBoundsException(f(i5));
        }
    }

    private String f(int i5) {
        return "Index:" + i5 + ", Size:" + this.f6467c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        b();
        int i5 = this.f6467c;
        Object[] objArr = this.f6466b;
        if (i5 == objArr.length) {
            this.f6466b = Arrays.copyOf(objArr, ((i5 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f6466b;
        int i6 = this.f6467c;
        this.f6467c = i6 + 1;
        objArr2[i6] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0491u.b
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public V mutableCopyWithCapacity(int i5) {
        if (i5 >= this.f6467c) {
            return new V(Arrays.copyOf(this.f6466b, i5), this.f6467c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i5) {
        e(i5);
        return this.f6466b[i5];
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0474c, java.util.AbstractList, java.util.List
    public Object remove(int i5) {
        b();
        e(i5);
        Object[] objArr = this.f6466b;
        Object obj = objArr[i5];
        if (i5 < this.f6467c - 1) {
            System.arraycopy(objArr, i5 + 1, objArr, i5, (r2 - i5) - 1);
        }
        this.f6467c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i5, Object obj) {
        b();
        e(i5);
        Object[] objArr = this.f6466b;
        Object obj2 = objArr[i5];
        objArr[i5] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f6467c;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i5, Object obj) {
        int i6;
        b();
        if (i5 >= 0 && i5 <= (i6 = this.f6467c)) {
            Object[] objArr = this.f6466b;
            if (i6 < objArr.length) {
                System.arraycopy(objArr, i5, objArr, i5 + 1, i6 - i5);
            } else {
                Object[] c5 = c(((i6 * 3) / 2) + 1);
                System.arraycopy(this.f6466b, 0, c5, 0, i5);
                System.arraycopy(this.f6466b, i5, c5, i5 + 1, this.f6467c - i5);
                this.f6466b = c5;
            }
            this.f6466b[i5] = obj;
            this.f6467c++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(f(i5));
    }
}
