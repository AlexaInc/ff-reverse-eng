package M7;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class m extends M7.k {

    public static final class a implements kotlin.sequences.Sequence {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ java.util.Iterator f2662a;

        public a(java.util.Iterator it) {
            this.f2662a = it;
        }

        @Override // kotlin.sequences.Sequence
        public java.util.Iterator iterator() {
            return this.f2662a;
        }
    }

    public static kotlin.sequences.Sequence d(java.util.Iterator it) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(it, "<this>");
        return e(new M7.m.a(it));
    }

    public static kotlin.sequences.Sequence e(kotlin.sequences.Sequence sequence) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sequence, "<this>");
        return sequence instanceof M7.a ? sequence : new M7.a(sequence);
    }

    public static kotlin.sequences.Sequence f() {
        return M7.d.f2643a;
    }

    public static kotlin.sequences.Sequence g(final kotlin.jvm.functions.Function0 nextFunction) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(nextFunction, "nextFunction");
        return e(new M7.f(nextFunction, new kotlin.jvm.functions.Function1() { // from class: M7.l
            @Override // kotlin.jvm.functions.Function1
            public final java.lang.Object invoke(java.lang.Object obj) {
                java.lang.Object i9;
                i9 = M7.m.i(kotlin.jvm.functions.Function0.this, obj);
                return i9;
            }
        }));
    }

    public static kotlin.sequences.Sequence h(kotlin.jvm.functions.Function0 seedFunction, kotlin.jvm.functions.Function1 nextFunction) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(seedFunction, "seedFunction");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(nextFunction, "nextFunction");
        return new M7.f(seedFunction, nextFunction);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Object i(kotlin.jvm.functions.Function0 function0, java.lang.Object it) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(it, "it");
        return function0.invoke();
    }
}
