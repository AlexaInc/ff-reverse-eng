package g4;

import java.util.Iterator;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class u extends r {

    /* renamed from: h, reason: collision with root package name */
    private static final Object[] f18974h;

    /* renamed from: i, reason: collision with root package name */
    static final u f18975i;

    /* renamed from: c, reason: collision with root package name */
    final transient Object[] f18976c;

    /* renamed from: d, reason: collision with root package name */
    private final transient int f18977d;

    /* renamed from: e, reason: collision with root package name */
    final transient Object[] f18978e;

    /* renamed from: f, reason: collision with root package name */
    private final transient int f18979f;

    /* renamed from: g, reason: collision with root package name */
    private final transient int f18980g;

    static {
        Object[] objArr = new Object[0];
        f18974h = objArr;
        f18975i = new u(objArr, 0, objArr, 0, 0);
    }

    u(Object[] objArr, int i5, Object[] objArr2, int i6, int i7) {
        this.f18976c = objArr;
        this.f18977d = i5;
        this.f18978e = objArr2;
        this.f18979f = i6;
        this.f18980g = i7;
    }

    @Override // g4.n
    final int b(Object[] objArr, int i5) {
        System.arraycopy(this.f18976c, 0, objArr, 0, this.f18980g);
        return this.f18980g;
    }

    @Override // g4.n
    final int c() {
        return this.f18980g;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        Object[] objArr = this.f18978e;
        if (obj == null || objArr.length == 0) {
            return false;
        }
        int a5 = m.a(obj.hashCode());
        while (true) {
            int i5 = a5 & this.f18979f;
            Object obj2 = objArr[i5];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            a5 = i5 + 1;
        }
    }

    @Override // g4.n
    final int d() {
        return 0;
    }

    @Override // g4.n
    final Object[] e() {
        return this.f18976c;
    }

    @Override // g4.r
    final q h() {
        return q.g(this.f18976c, this.f18980g);
    }

    @Override // g4.r, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f18977d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return g().listIterator(0);
    }

    @Override // g4.r
    final boolean k() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f18980g;
    }
}
