package j$.util.stream;

/* renamed from: j$.util.stream.p3, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public abstract class AbstractC2233p3 {

    /* renamed from: a, reason: collision with root package name */
    public final long f25808a;

    /* renamed from: b, reason: collision with root package name */
    public final long f25809b;

    /* renamed from: c, reason: collision with root package name */
    public j$.util.Spliterator f25810c;

    /* renamed from: d, reason: collision with root package name */
    public long f25811d;

    /* renamed from: e, reason: collision with root package name */
    public long f25812e;

    public abstract j$.util.Spliterator a(j$.util.Spliterator spliterator, long j9, long j10, long j11, long j12);

    public AbstractC2233p3(j$.util.Spliterator spliterator, long j9, long j10, long j11, long j12) {
        this.f25810c = spliterator;
        this.f25808a = j9;
        this.f25809b = j10;
        this.f25811d = j11;
        this.f25812e = j12;
    }

    public final j$.util.Spliterator trySplit() {
        long j9 = this.f25812e;
        if (this.f25808a >= j9 || this.f25811d >= j9) {
            return null;
        }
        while (true) {
            j$.util.Spliterator trySplit = this.f25810c.trySplit();
            if (trySplit == null) {
                return null;
            }
            long estimateSize = trySplit.estimateSize() + this.f25811d;
            long min = java.lang.Math.min(estimateSize, this.f25809b);
            long j10 = this.f25808a;
            if (j10 >= min) {
                this.f25811d = min;
            } else {
                long j11 = this.f25809b;
                if (min >= j11) {
                    this.f25810c = trySplit;
                    this.f25812e = min;
                } else {
                    long j12 = this.f25811d;
                    if (j12 >= j10 && estimateSize <= j11) {
                        this.f25811d = min;
                        return trySplit;
                    }
                    this.f25811d = min;
                    return a(trySplit, j10, j11, j12, min);
                }
            }
        }
    }

    public final long estimateSize() {
        long j9 = this.f25812e;
        long j10 = this.f25808a;
        if (j10 < j9) {
            return j9 - java.lang.Math.max(j10, this.f25811d);
        }
        return 0L;
    }

    public final int characteristics() {
        return this.f25810c.characteristics();
    }

    /* renamed from: trySplit, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ j$.util.c0 m10trySplit() {
        return (j$.util.c0) trySplit();
    }

    /* renamed from: trySplit, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ j$.util.W m8trySplit() {
        return (j$.util.W) trySplit();
    }

    /* renamed from: trySplit, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ j$.util.Z m9trySplit() {
        return (j$.util.Z) trySplit();
    }

    /* renamed from: trySplit, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ j$.util.T m7trySplit() {
        return (j$.util.T) trySplit();
    }
}
