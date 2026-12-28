package j$.util.stream;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final class W3 extends j$.util.stream.X3 implements java.util.function.Consumer {

    /* renamed from: e, reason: collision with root package name */
    public final java.util.function.Predicate f25680e;

    /* renamed from: f, reason: collision with root package name */
    public java.lang.Object f25681f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f25682g;

    public final /* synthetic */ java.util.function.Consumer andThen(java.util.function.Consumer consumer) {
        return j$.util.function.Consumer$CC.$default$andThen(this, consumer);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W3(j$.util.Spliterator spliterator, java.util.function.Predicate predicate, int i9) {
        super(spliterator);
        this.f25682g = i9;
        this.f25680e = predicate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W3(j$.util.Spliterator spliterator, j$.util.stream.W3 w32, int i9) {
        super(spliterator, w32);
        this.f25682g = i9;
        this.f25680e = w32.f25680e;
    }

    @Override // java.util.function.Consumer
    public final void accept(java.lang.Object obj) {
        this.f25688d = (this.f25688d + 1) & 63;
        this.f25681f = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0059, code lost:
    
        if (r0 == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005b, code lost:
    
        r6.f25686b.set(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0060, code lost:
    
        r7.accept(r6.f25681f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:?, code lost:
    
        return r2;
     */
    @Override // j$.util.Spliterator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean tryAdvance(java.util.function.Consumer r7) {
        /*
            r6 = this;
            int r0 = r6.f25682g
            switch(r0) {
                case 0: goto L35;
                default: goto L5;
            }
        L5:
            boolean r0 = r6.f25687c
            r1 = 1
            if (r0 == 0) goto L28
            boolean r0 = r6.b()
            if (r0 == 0) goto L28
            j$.util.Spliterator r0 = r6.f25685a
            boolean r0 = r0.tryAdvance(r6)
            if (r0 == 0) goto L28
            java.util.function.Predicate r0 = r6.f25680e
            java.lang.Object r2 = r6.f25681f
            boolean r0 = r0.test(r2)
            if (r0 == 0) goto L29
            java.lang.Object r0 = r6.f25681f
            r7.accept(r0)
            goto L34
        L28:
            r0 = 1
        L29:
            r7 = 0
            r6.f25687c = r7
            if (r0 != 0) goto L33
            java.util.concurrent.atomic.AtomicBoolean r0 = r6.f25686b
            r0.set(r1)
        L33:
            r1 = 0
        L34:
            return r1
        L35:
            boolean r0 = r6.f25687c
            j$.util.Spliterator r1 = r6.f25685a
            if (r0 == 0) goto L66
            r0 = 0
            r6.f25687c = r0
        L3e:
            boolean r2 = r1.tryAdvance(r6)
            r3 = 1
            if (r2 == 0) goto L57
            boolean r4 = r6.b()
            if (r4 == 0) goto L57
            java.util.function.Predicate r4 = r6.f25680e
            java.lang.Object r5 = r6.f25681f
            boolean r4 = r4.test(r5)
            if (r4 == 0) goto L57
            r0 = 1
            goto L3e
        L57:
            if (r2 == 0) goto L6a
            if (r0 == 0) goto L60
            java.util.concurrent.atomic.AtomicBoolean r0 = r6.f25686b
            r0.set(r3)
        L60:
            java.lang.Object r0 = r6.f25681f
            r7.accept(r0)
            goto L6a
        L66:
            boolean r2 = r1.tryAdvance(r7)
        L6a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: j$.util.stream.W3.tryAdvance(java.util.function.Consumer):boolean");
    }

    @Override // j$.util.stream.X3, j$.util.Spliterator
    public j$.util.Spliterator trySplit() {
        switch (this.f25682g) {
            case 1:
                if (!this.f25686b.get()) {
                    break;
                }
                break;
        }
        return super.trySplit();
    }

    @Override // j$.util.stream.X3
    public final j$.util.Spliterator c(j$.util.Spliterator spliterator) {
        switch (this.f25682g) {
            case 0:
                return new j$.util.stream.W3(spliterator, this, 0);
            default:
                return new j$.util.stream.W3(spliterator, this, 1);
        }
    }
}
