package y;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import z.AbstractC2517a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class b implements H7.a, Collection, Set {

    /* renamed from: a, reason: collision with root package name */
    private int[] f24033a;

    /* renamed from: b, reason: collision with root package name */
    private Object[] f24034b;

    /* renamed from: c, reason: collision with root package name */
    private int f24035c;

    private final class a extends e {
        public a() {
            super(b.this.f());
        }

        @Override // y.e
        protected Object a(int i5) {
            return b.this.l(i5);
        }

        @Override // y.e
        protected void b(int i5) {
            b.this.g(i5);
        }
    }

    public b() {
        this(0, 1, null);
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        int i5;
        int c5;
        int f5 = f();
        if (obj == null) {
            c5 = d.d(this);
            i5 = 0;
        } else {
            int hashCode = obj.hashCode();
            i5 = hashCode;
            c5 = d.c(this, obj, hashCode);
        }
        if (c5 >= 0) {
            return false;
        }
        int i6 = ~c5;
        if (f5 >= d().length) {
            int i7 = 8;
            if (f5 >= 8) {
                i7 = (f5 >> 1) + f5;
            } else if (f5 < 4) {
                i7 = 4;
            }
            int[] d5 = d();
            Object[] c6 = c();
            d.a(this, i7);
            if (f5 != f()) {
                throw new ConcurrentModificationException();
            }
            if (!(d().length == 0)) {
                kotlin.collections.j.k(d5, d(), 0, 0, d5.length, 6, (Object) null);
                kotlin.collections.j.l(c6, c(), 0, 0, c6.length, 6, (Object) null);
            }
        }
        if (i6 < f5) {
            int i8 = i6 + 1;
            kotlin.collections.j.g(d(), d(), i8, i6, f5);
            kotlin.collections.j.i(c(), c(), i8, i6, f5);
        }
        if (f5 != f() || i6 >= d().length) {
            throw new ConcurrentModificationException();
        }
        d()[i6] = i5;
        c()[i6] = obj;
        k(f() + 1);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection collection) {
        Intrinsics.checkNotNullParameter(collection, "elements");
        b(f() + collection.size());
        Iterator it = collection.iterator();
        boolean z5 = false;
        while (it.hasNext()) {
            z5 |= add(it.next());
        }
        return z5;
    }

    public final void b(int i5) {
        int f5 = f();
        if (d().length < i5) {
            int[] d5 = d();
            Object[] c5 = c();
            d.a(this, i5);
            if (f() > 0) {
                kotlin.collections.j.k(d5, d(), 0, 0, f(), 6, (Object) null);
                kotlin.collections.j.l(c5, c(), 0, 0, f(), 6, (Object) null);
            }
        }
        if (f() != f5) {
            throw new ConcurrentModificationException();
        }
    }

    public final Object[] c() {
        return this.f24034b;
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        if (f() != 0) {
            j(AbstractC2517a.f24073a);
            h(AbstractC2517a.f24075c);
            k(0);
        }
        if (f() != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        Intrinsics.checkNotNullParameter(collection, "elements");
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final int[] d() {
        return this.f24033a;
    }

    public int e() {
        return this.f24035c;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set) || size() != ((Set) obj).size()) {
            return false;
        }
        try {
            int f5 = f();
            for (int i5 = 0; i5 < f5; i5++) {
                if (!((Set) obj).contains(l(i5))) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public final int f() {
        return this.f24035c;
    }

    public final Object g(int i5) {
        int i6;
        Object[] objArr;
        int f5 = f();
        Object obj = c()[i5];
        if (f5 <= 1) {
            clear();
            return obj;
        }
        int i7 = f5 - 1;
        if (d().length <= 8 || f() >= d().length / 3) {
            if (i5 < i7) {
                int i8 = i5 + 1;
                kotlin.collections.j.g(d(), d(), i5, i8, f5);
                kotlin.collections.j.i(c(), c(), i5, i8, f5);
            }
            c()[i7] = null;
        } else {
            int f6 = f() > 8 ? f() + (f() >> 1) : 8;
            int[] d5 = d();
            Object[] c5 = c();
            d.a(this, f6);
            if (i5 > 0) {
                kotlin.collections.j.k(d5, d(), 0, 0, i5, 6, (Object) null);
                objArr = c5;
                kotlin.collections.j.l(objArr, c(), 0, 0, i5, 6, (Object) null);
                i6 = i5;
            } else {
                i6 = i5;
                objArr = c5;
            }
            if (i6 < i7) {
                int i9 = i6 + 1;
                kotlin.collections.j.g(d5, d(), i6, i9, f5);
                kotlin.collections.j.i(objArr, c(), i6, i9, f5);
            }
        }
        if (f5 != f()) {
            throw new ConcurrentModificationException();
        }
        k(i7);
        return obj;
    }

    public final void h(Object[] objArr) {
        Intrinsics.checkNotNullParameter(objArr, "<set-?>");
        this.f24034b = objArr;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] d5 = d();
        int f5 = f();
        int i5 = 0;
        for (int i6 = 0; i6 < f5; i6++) {
            i5 += d5[i6];
        }
        return i5;
    }

    public final int indexOf(Object obj) {
        return obj == null ? d.d(this) : d.c(this, obj, obj.hashCode());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return f() <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new a();
    }

    public final void j(int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "<set-?>");
        this.f24033a = iArr;
    }

    public final void k(int i5) {
        this.f24035c = i5;
    }

    public final Object l(int i5) {
        return c()[i5];
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf < 0) {
            return false;
        }
        g(indexOf);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        Intrinsics.checkNotNullParameter(collection, "elements");
        Iterator it = collection.iterator();
        boolean z5 = false;
        while (it.hasNext()) {
            z5 |= remove(it.next());
        }
        return z5;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        Intrinsics.checkNotNullParameter(collection, "elements");
        boolean z5 = false;
        for (int f5 = f() - 1; -1 < f5; f5--) {
            if (!CollectionsKt.F(collection, c()[f5])) {
                g(f5);
                z5 = true;
            }
        }
        return z5;
    }

    @Override // java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return e();
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return kotlin.collections.j.n(this.f24034b, 0, this.f24035c);
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(f() * 14);
        sb.append('{');
        int f5 = f();
        for (int i5 = 0; i5 < f5; i5++) {
            if (i5 > 0) {
                sb.append(", ");
            }
            Object l5 = l(i5);
            if (l5 != this) {
                sb.append(l5);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "StringBuilder(capacity).…builderAction).toString()");
        return sb2;
    }

    public b(int i5) {
        this.f24033a = AbstractC2517a.f24073a;
        this.f24034b = AbstractC2517a.f24075c;
        if (i5 > 0) {
            d.a(this, i5);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        Intrinsics.checkNotNullParameter(objArr, "array");
        Object[] a5 = c.a(objArr, this.f24035c);
        kotlin.collections.j.i(this.f24034b, a5, 0, 0, this.f24035c);
        Intrinsics.checkNotNullExpressionValue(a5, "result");
        return a5;
    }

    public /* synthetic */ b(int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? 0 : i5);
    }
}
