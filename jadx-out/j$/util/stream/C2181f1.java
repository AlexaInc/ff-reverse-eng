package j$.util.stream;

/* renamed from: j$.util.stream.f1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public final class C2181f1 extends j$.util.stream.AbstractC2186g1 {
    @Override // j$.util.Spliterator
    public final boolean tryAdvance(java.util.function.Consumer consumer) {
        j$.util.stream.D0 a9;
        if (!c()) {
            return false;
        }
        boolean tryAdvance = this.f25747d.tryAdvance(consumer);
        if (!tryAdvance) {
            if (this.f25746c == null && (a9 = j$.util.stream.AbstractC2186g1.a(this.f25748e)) != null) {
                j$.util.Spliterator spliterator = a9.spliterator();
                this.f25747d = spliterator;
                return spliterator.tryAdvance(consumer);
            }
            this.f25744a = null;
        }
        return tryAdvance;
    }

    @Override // j$.util.Spliterator
    public final void forEachRemaining(java.util.function.Consumer consumer) {
        if (this.f25744a == null) {
            return;
        }
        if (this.f25747d == null) {
            j$.util.Spliterator spliterator = this.f25746c;
            if (spliterator == null) {
                java.util.ArrayDeque b9 = b();
                while (true) {
                    j$.util.stream.D0 a9 = j$.util.stream.AbstractC2186g1.a(b9);
                    if (a9 != null) {
                        a9.forEach(consumer);
                    } else {
                        this.f25744a = null;
                        return;
                    }
                }
            } else {
                spliterator.forEachRemaining(consumer);
            }
        } else {
            while (tryAdvance(consumer)) {
            }
        }
    }
}
