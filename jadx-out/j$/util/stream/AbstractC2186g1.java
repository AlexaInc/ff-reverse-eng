package j$.util.stream;

/* renamed from: j$.util.stream.g1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public abstract class AbstractC2186g1 implements j$.util.Spliterator {

    /* renamed from: a, reason: collision with root package name */
    public j$.util.stream.D0 f25744a;

    /* renamed from: b, reason: collision with root package name */
    public int f25745b;

    /* renamed from: c, reason: collision with root package name */
    public j$.util.Spliterator f25746c;

    /* renamed from: d, reason: collision with root package name */
    public j$.util.Spliterator f25747d;

    /* renamed from: e, reason: collision with root package name */
    public java.util.ArrayDeque f25748e;

    @Override // j$.util.Spliterator
    public final int characteristics() {
        return 64;
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return j$.com.android.tools.r8.a.l(this);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i9) {
        return j$.com.android.tools.r8.a.n(this, i9);
    }

    @Override // j$.util.Spliterator
    public final java.util.Comparator getComparator() {
        throw new java.lang.IllegalStateException();
    }

    public AbstractC2186g1(j$.util.stream.D0 d02) {
        this.f25744a = d02;
    }

    public final java.util.ArrayDeque b() {
        java.util.ArrayDeque arrayDeque = new java.util.ArrayDeque(8);
        int q9 = this.f25744a.q();
        while (true) {
            q9--;
            if (q9 < this.f25745b) {
                return arrayDeque;
            }
            arrayDeque.addFirst(this.f25744a.b(q9));
        }
    }

    public static j$.util.stream.D0 a(java.util.ArrayDeque arrayDeque) {
        while (true) {
            j$.util.stream.D0 d02 = (j$.util.stream.D0) arrayDeque.pollFirst();
            if (d02 == null) {
                return null;
            }
            if (d02.q() != 0) {
                for (int q9 = d02.q() - 1; q9 >= 0; q9--) {
                    arrayDeque.addFirst(d02.b(q9));
                }
            } else if (d02.count() > 0) {
                return d02;
            }
        }
    }

    public final boolean c() {
        if (this.f25744a == null) {
            return false;
        }
        if (this.f25747d != null) {
            return true;
        }
        j$.util.Spliterator spliterator = this.f25746c;
        if (spliterator == null) {
            java.util.ArrayDeque b9 = b();
            this.f25748e = b9;
            j$.util.stream.D0 a9 = a(b9);
            if (a9 != null) {
                this.f25747d = a9.spliterator();
                return true;
            }
            this.f25744a = null;
            return false;
        }
        this.f25747d = spliterator;
        return true;
    }

    @Override // j$.util.Spliterator
    public final j$.util.Spliterator trySplit() {
        j$.util.stream.D0 d02 = this.f25744a;
        if (d02 == null || this.f25747d != null) {
            return null;
        }
        j$.util.Spliterator spliterator = this.f25746c;
        if (spliterator != null) {
            return spliterator.trySplit();
        }
        if (this.f25745b < d02.q() - 1) {
            j$.util.stream.D0 d03 = this.f25744a;
            int i9 = this.f25745b;
            this.f25745b = i9 + 1;
            return d03.b(i9).spliterator();
        }
        j$.util.stream.D0 b9 = this.f25744a.b(this.f25745b);
        this.f25744a = b9;
        if (b9.q() == 0) {
            j$.util.Spliterator spliterator2 = this.f25744a.spliterator();
            this.f25746c = spliterator2;
            return spliterator2.trySplit();
        }
        j$.util.stream.D0 d04 = this.f25744a;
        this.f25745b = 1;
        return d04.b(0).spliterator();
    }

    @Override // j$.util.Spliterator
    public final long estimateSize() {
        long j9 = 0;
        if (this.f25744a == null) {
            return 0L;
        }
        j$.util.Spliterator spliterator = this.f25746c;
        if (spliterator != null) {
            return spliterator.estimateSize();
        }
        for (int i9 = this.f25745b; i9 < this.f25744a.q(); i9++) {
            j9 += this.f25744a.b(i9).count();
        }
        return j9;
    }

    @Override // j$.util.Spliterator
    public /* bridge */ /* synthetic */ j$.util.c0 trySplit() {
        return (j$.util.c0) trySplit();
    }

    @Override // j$.util.Spliterator
    public /* bridge */ /* synthetic */ j$.util.W trySplit() {
        return (j$.util.W) trySplit();
    }

    @Override // j$.util.Spliterator
    public /* bridge */ /* synthetic */ j$.util.Z trySplit() {
        return (j$.util.Z) trySplit();
    }

    @Override // j$.util.Spliterator
    public /* bridge */ /* synthetic */ j$.util.T trySplit() {
        return (j$.util.T) trySplit();
    }
}
