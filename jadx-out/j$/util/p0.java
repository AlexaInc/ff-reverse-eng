package j$.util;

/* loaded from: /home/user/ff_apk/classes2.dex */
public class p0 implements j$.util.Spliterator {

    /* renamed from: a, reason: collision with root package name */
    public final java.util.Collection f25464a;

    /* renamed from: b, reason: collision with root package name */
    public java.util.Iterator f25465b = null;

    /* renamed from: c, reason: collision with root package name */
    public final int f25466c;

    /* renamed from: d, reason: collision with root package name */
    public long f25467d;

    /* renamed from: e, reason: collision with root package name */
    public int f25468e;

    @Override // j$.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return j$.com.android.tools.r8.a.l(this);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i9) {
        return j$.com.android.tools.r8.a.n(this, i9);
    }

    public p0(java.util.Collection collection, int i9) {
        this.f25464a = collection;
        this.f25466c = (i9 & 4096) == 0 ? i9 | 16448 : i9;
    }

    @Override // j$.util.Spliterator
    public final j$.util.Spliterator trySplit() {
        long j9;
        java.util.Iterator it = this.f25465b;
        if (it == null) {
            java.util.Collection collection = this.f25464a;
            java.util.Iterator it2 = collection.iterator();
            this.f25465b = it2;
            j9 = collection.size();
            this.f25467d = j9;
            it = it2;
        } else {
            j9 = this.f25467d;
        }
        if (j9 <= 1 || !it.hasNext()) {
            return null;
        }
        int i9 = this.f25468e + 1024;
        if (i9 > j9) {
            i9 = (int) j9;
        }
        if (i9 > 33554432) {
            i9 = 33554432;
        }
        java.lang.Object[] objArr = new java.lang.Object[i9];
        int i10 = 0;
        do {
            objArr[i10] = it.next();
            i10++;
            if (i10 >= i9) {
                break;
            }
        } while (it.hasNext());
        this.f25468e = i10;
        long j10 = this.f25467d;
        if (j10 != Long.MAX_VALUE) {
            this.f25467d = j10 - i10;
        }
        return new j$.util.i0(objArr, 0, i10, this.f25466c);
    }

    @Override // j$.util.Spliterator
    public final void forEachRemaining(java.util.function.Consumer consumer) {
        consumer.getClass();
        java.util.Iterator it = this.f25465b;
        if (it == null) {
            java.util.Iterator it2 = this.f25464a.iterator();
            this.f25465b = it2;
            this.f25467d = r0.size();
            it = it2;
        }
        j$.com.android.tools.r8.a.L(it, consumer);
    }

    @Override // j$.util.Spliterator
    public final boolean tryAdvance(java.util.function.Consumer consumer) {
        consumer.getClass();
        if (this.f25465b == null) {
            this.f25465b = this.f25464a.iterator();
            this.f25467d = r0.size();
        }
        if (!this.f25465b.hasNext()) {
            return false;
        }
        consumer.accept(this.f25465b.next());
        return true;
    }

    @Override // j$.util.Spliterator
    public final long estimateSize() {
        if (this.f25465b == null) {
            java.util.Collection collection = this.f25464a;
            this.f25465b = collection.iterator();
            long size = collection.size();
            this.f25467d = size;
            return size;
        }
        return this.f25467d;
    }

    @Override // j$.util.Spliterator
    public final int characteristics() {
        return this.f25466c;
    }

    @Override // j$.util.Spliterator
    public java.util.Comparator getComparator() {
        if (j$.com.android.tools.r8.a.n(this, 4)) {
            return null;
        }
        throw new java.lang.IllegalStateException();
    }
}
