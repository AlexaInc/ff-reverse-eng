package j$.util.stream;

/* renamed from: j$.util.stream.e1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public abstract class AbstractC2176e1 extends j$.util.stream.AbstractC2186g1 implements j$.util.c0 {
    @Override // j$.util.c0
    public final boolean tryAdvance(java.lang.Object obj) {
        j$.util.stream.C0 c02;
        if (!c()) {
            return false;
        }
        boolean tryAdvance = ((j$.util.c0) this.f25747d).tryAdvance(obj);
        if (!tryAdvance) {
            if (this.f25746c == null && (c02 = (j$.util.stream.C0) j$.util.stream.AbstractC2186g1.a(this.f25748e)) != null) {
                j$.util.c0 spliterator = c02.spliterator();
                this.f25747d = spliterator;
                return spliterator.tryAdvance(obj);
            }
            this.f25744a = null;
        }
        return tryAdvance;
    }

    @Override // j$.util.c0
    public final void forEachRemaining(java.lang.Object obj) {
        if (this.f25744a == null) {
            return;
        }
        if (this.f25747d == null) {
            j$.util.Spliterator spliterator = this.f25746c;
            if (spliterator == null) {
                java.util.ArrayDeque b9 = b();
                while (true) {
                    j$.util.stream.C0 c02 = (j$.util.stream.C0) j$.util.stream.AbstractC2186g1.a(b9);
                    if (c02 != null) {
                        c02.e(obj);
                    } else {
                        this.f25744a = null;
                        return;
                    }
                }
            } else {
                ((j$.util.c0) spliterator).forEachRemaining(obj);
            }
        } else {
            while (tryAdvance(obj)) {
            }
        }
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(java.util.function.IntConsumer intConsumer) {
        forEachRemaining((java.lang.Object) intConsumer);
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(java.util.function.IntConsumer intConsumer) {
        return tryAdvance((java.lang.Object) intConsumer);
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(java.util.function.LongConsumer longConsumer) {
        forEachRemaining((java.lang.Object) longConsumer);
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(java.util.function.LongConsumer longConsumer) {
        return tryAdvance((java.lang.Object) longConsumer);
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(java.util.function.DoubleConsumer doubleConsumer) {
        forEachRemaining((java.lang.Object) doubleConsumer);
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(java.util.function.DoubleConsumer doubleConsumer) {
        return tryAdvance((java.lang.Object) doubleConsumer);
    }
}
