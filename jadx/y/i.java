package y;

import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import z.AbstractC2517a;
import z.AbstractC2520d;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    private int[] f24054a;

    /* renamed from: b, reason: collision with root package name */
    private Object[] f24055b;

    /* renamed from: c, reason: collision with root package name */
    private int f24056c;

    public i() {
        this(0, 1, null);
    }

    private final int e(Object obj, int i5) {
        int i6 = this.f24056c;
        if (i6 == 0) {
            return -1;
        }
        int a5 = AbstractC2517a.a(this.f24054a, i6, i5);
        if (a5 < 0 || Intrinsics.a(obj, this.f24055b[a5 << 1])) {
            return a5;
        }
        int i7 = a5 + 1;
        while (i7 < i6 && this.f24054a[i7] == i5) {
            if (Intrinsics.a(obj, this.f24055b[i7 << 1])) {
                return i7;
            }
            i7++;
        }
        for (int i8 = a5 - 1; i8 >= 0 && this.f24054a[i8] == i5; i8--) {
            if (Intrinsics.a(obj, this.f24055b[i8 << 1])) {
                return i8;
            }
        }
        return ~i7;
    }

    private final int g() {
        int i5 = this.f24056c;
        if (i5 == 0) {
            return -1;
        }
        int a5 = AbstractC2517a.a(this.f24054a, i5, 0);
        if (a5 < 0 || this.f24055b[a5 << 1] == null) {
            return a5;
        }
        int i6 = a5 + 1;
        while (i6 < i5 && this.f24054a[i6] == 0) {
            if (this.f24055b[i6 << 1] == null) {
                return i6;
            }
            i6++;
        }
        for (int i7 = a5 - 1; i7 >= 0 && this.f24054a[i7] == 0; i7--) {
            if (this.f24055b[i7 << 1] == null) {
                return i7;
            }
        }
        return ~i6;
    }

    public final int c(Object obj) {
        int i5 = this.f24056c * 2;
        Object[] objArr = this.f24055b;
        if (obj == null) {
            for (int i6 = 1; i6 < i5; i6 += 2) {
                if (objArr[i6] == null) {
                    return i6 >> 1;
                }
            }
            return -1;
        }
        for (int i7 = 1; i7 < i5; i7 += 2) {
            if (Intrinsics.a(obj, objArr[i7])) {
                return i7 >> 1;
            }
        }
        return -1;
    }

    public void clear() {
        if (this.f24056c > 0) {
            this.f24054a = AbstractC2517a.f24073a;
            this.f24055b = AbstractC2517a.f24075c;
            this.f24056c = 0;
        }
        if (this.f24056c > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return f(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return c(obj) >= 0;
    }

    public void d(int i5) {
        int i6 = this.f24056c;
        int[] iArr = this.f24054a;
        if (iArr.length < i5) {
            int[] copyOf = Arrays.copyOf(iArr, i5);
            Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(this, newSize)");
            this.f24054a = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f24055b, i5 * 2);
            Intrinsics.checkNotNullExpressionValue(copyOf2, "copyOf(this, newSize)");
            this.f24055b = copyOf2;
        }
        if (this.f24056c != i6) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof i) {
                if (size() != ((i) obj).size()) {
                    return false;
                }
                i iVar = (i) obj;
                int i5 = this.f24056c;
                for (int i6 = 0; i6 < i5; i6++) {
                    Object h5 = h(i6);
                    Object l5 = l(i6);
                    Object obj2 = iVar.get(h5);
                    if (l5 == null) {
                        if (obj2 != null || !iVar.containsKey(h5)) {
                            return false;
                        }
                    } else if (!Intrinsics.a(l5, obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || size() != ((Map) obj).size()) {
                return false;
            }
            int i7 = this.f24056c;
            for (int i8 = 0; i8 < i7; i8++) {
                Object h6 = h(i8);
                Object l6 = l(i8);
                Object obj3 = ((Map) obj).get(h6);
                if (l6 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(h6)) {
                        return false;
                    }
                } else if (!Intrinsics.a(l6, obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public int f(Object obj) {
        return obj == null ? g() : e(obj, obj.hashCode());
    }

    public Object get(Object obj) {
        int f5 = f(obj);
        if (f5 >= 0) {
            return this.f24055b[(f5 << 1) + 1];
        }
        return null;
    }

    public Object getOrDefault(Object obj, Object obj2) {
        int f5 = f(obj);
        return f5 >= 0 ? this.f24055b[(f5 << 1) + 1] : obj2;
    }

    public Object h(int i5) {
        boolean z5 = false;
        if (i5 >= 0 && i5 < this.f24056c) {
            z5 = true;
        }
        if (!z5) {
            AbstractC2520d.a("Expected index to be within 0..size()-1, but was " + i5);
        }
        return this.f24055b[i5 << 1];
    }

    public int hashCode() {
        int[] iArr = this.f24054a;
        Object[] objArr = this.f24055b;
        int i5 = this.f24056c;
        int i6 = 1;
        int i7 = 0;
        int i8 = 0;
        while (i7 < i5) {
            Object obj = objArr[i6];
            i8 += (obj != null ? obj.hashCode() : 0) ^ iArr[i7];
            i7++;
            i6 += 2;
        }
        return i8;
    }

    public void i(i iVar) {
        Intrinsics.checkNotNullParameter(iVar, "map");
        int i5 = iVar.f24056c;
        d(this.f24056c + i5);
        if (this.f24056c != 0) {
            for (int i6 = 0; i6 < i5; i6++) {
                put(iVar.h(i6), iVar.l(i6));
            }
        } else if (i5 > 0) {
            kotlin.collections.j.g(iVar.f24054a, this.f24054a, 0, 0, i5);
            kotlin.collections.j.i(iVar.f24055b, this.f24055b, 0, 0, i5 << 1);
            this.f24056c = i5;
        }
    }

    public boolean isEmpty() {
        return this.f24056c <= 0;
    }

    public Object j(int i5) {
        if (!(i5 >= 0 && i5 < this.f24056c)) {
            AbstractC2520d.a("Expected index to be within 0..size()-1, but was " + i5);
        }
        Object[] objArr = this.f24055b;
        int i6 = i5 << 1;
        Object obj = objArr[i6 + 1];
        int i7 = this.f24056c;
        if (i7 <= 1) {
            clear();
            return obj;
        }
        int i8 = i7 - 1;
        int[] iArr = this.f24054a;
        if (iArr.length <= 8 || i7 >= iArr.length / 3) {
            if (i5 < i8) {
                int i9 = i5 + 1;
                kotlin.collections.j.g(iArr, iArr, i5, i9, i7);
                Object[] objArr2 = this.f24055b;
                kotlin.collections.j.i(objArr2, objArr2, i6, i9 << 1, i7 << 1);
            }
            Object[] objArr3 = this.f24055b;
            int i10 = i8 << 1;
            objArr3[i10] = null;
            objArr3[i10 + 1] = null;
        } else {
            int i11 = i7 > 8 ? i7 + (i7 >> 1) : 8;
            int[] copyOf = Arrays.copyOf(iArr, i11);
            Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(this, newSize)");
            this.f24054a = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f24055b, i11 << 1);
            Intrinsics.checkNotNullExpressionValue(copyOf2, "copyOf(this, newSize)");
            this.f24055b = copyOf2;
            if (i7 != this.f24056c) {
                throw new ConcurrentModificationException();
            }
            if (i5 > 0) {
                kotlin.collections.j.g(iArr, this.f24054a, 0, 0, i5);
                kotlin.collections.j.i(objArr, this.f24055b, 0, 0, i6);
            }
            if (i5 < i8) {
                int i12 = i5 + 1;
                kotlin.collections.j.g(iArr, this.f24054a, i5, i12, i7);
                kotlin.collections.j.i(objArr, this.f24055b, i6, i12 << 1, i7 << 1);
            }
        }
        if (i7 != this.f24056c) {
            throw new ConcurrentModificationException();
        }
        this.f24056c = i8;
        return obj;
    }

    public Object k(int i5, Object obj) {
        boolean z5 = false;
        if (i5 >= 0 && i5 < this.f24056c) {
            z5 = true;
        }
        if (!z5) {
            AbstractC2520d.a("Expected index to be within 0..size()-1, but was " + i5);
        }
        int i6 = (i5 << 1) + 1;
        Object[] objArr = this.f24055b;
        Object obj2 = objArr[i6];
        objArr[i6] = obj;
        return obj2;
    }

    public Object l(int i5) {
        boolean z5 = false;
        if (i5 >= 0 && i5 < this.f24056c) {
            z5 = true;
        }
        if (!z5) {
            AbstractC2520d.a("Expected index to be within 0..size()-1, but was " + i5);
        }
        return this.f24055b[(i5 << 1) + 1];
    }

    public Object put(Object obj, Object obj2) {
        int i5 = this.f24056c;
        int hashCode = obj != null ? obj.hashCode() : 0;
        int e5 = obj != null ? e(obj, hashCode) : g();
        if (e5 >= 0) {
            int i6 = (e5 << 1) + 1;
            Object[] objArr = this.f24055b;
            Object obj3 = objArr[i6];
            objArr[i6] = obj2;
            return obj3;
        }
        int i7 = ~e5;
        int[] iArr = this.f24054a;
        if (i5 >= iArr.length) {
            int i8 = 8;
            if (i5 >= 8) {
                i8 = (i5 >> 1) + i5;
            } else if (i5 < 4) {
                i8 = 4;
            }
            int[] copyOf = Arrays.copyOf(iArr, i8);
            Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(this, newSize)");
            this.f24054a = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f24055b, i8 << 1);
            Intrinsics.checkNotNullExpressionValue(copyOf2, "copyOf(this, newSize)");
            this.f24055b = copyOf2;
            if (i5 != this.f24056c) {
                throw new ConcurrentModificationException();
            }
        }
        if (i7 < i5) {
            int[] iArr2 = this.f24054a;
            int i9 = i7 + 1;
            kotlin.collections.j.g(iArr2, iArr2, i9, i7, i5);
            Object[] objArr2 = this.f24055b;
            kotlin.collections.j.i(objArr2, objArr2, i9 << 1, i7 << 1, this.f24056c << 1);
        }
        int i10 = this.f24056c;
        if (i5 == i10) {
            int[] iArr3 = this.f24054a;
            if (i7 < iArr3.length) {
                iArr3[i7] = hashCode;
                Object[] objArr3 = this.f24055b;
                int i11 = i7 << 1;
                objArr3[i11] = obj;
                objArr3[i11 + 1] = obj2;
                this.f24056c = i10 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 == null ? put(obj, obj2) : obj3;
    }

    public Object remove(Object obj) {
        int f5 = f(obj);
        if (f5 >= 0) {
            return j(f5);
        }
        return null;
    }

    public Object replace(Object obj, Object obj2) {
        int f5 = f(obj);
        if (f5 >= 0) {
            return k(f5, obj2);
        }
        return null;
    }

    public int size() {
        return this.f24056c;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f24056c * 28);
        sb.append('{');
        int i5 = this.f24056c;
        for (int i6 = 0; i6 < i5; i6++) {
            if (i6 > 0) {
                sb.append(", ");
            }
            Object h5 = h(i6);
            if (h5 != sb) {
                sb.append(h5);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object l5 = l(i6);
            if (l5 != sb) {
                sb.append(l5);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "StringBuilder(capacity).…builderAction).toString()");
        return sb2;
    }

    public i(int i5) {
        this.f24054a = i5 == 0 ? AbstractC2517a.f24073a : new int[i5];
        this.f24055b = i5 == 0 ? AbstractC2517a.f24075c : new Object[i5 << 1];
    }

    public boolean remove(Object obj, Object obj2) {
        int f5 = f(obj);
        if (f5 < 0 || !Intrinsics.a(obj2, l(f5))) {
            return false;
        }
        j(f5);
        return true;
    }

    public boolean replace(Object obj, Object obj2, Object obj3) {
        int f5 = f(obj);
        if (f5 < 0 || !Intrinsics.a(obj2, l(f5))) {
            return false;
        }
        k(f5, obj3);
        return true;
    }

    public /* synthetic */ i(int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? 0 : i5);
    }

    public i(i iVar) {
        this(0, 1, null);
        if (iVar != null) {
            i(iVar);
        }
    }
}
