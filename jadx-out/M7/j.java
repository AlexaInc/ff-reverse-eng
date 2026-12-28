package M7;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class j {

    public static final class a implements kotlin.sequences.Sequence {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.functions.Function2 f2660a;

        public a(kotlin.jvm.functions.Function2 function2) {
            this.f2660a = function2;
        }

        @Override // kotlin.sequences.Sequence
        public java.util.Iterator iterator() {
            return M7.j.a(this.f2660a);
        }
    }

    public static final java.util.Iterator a(kotlin.jvm.functions.Function2 block) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(block, "block");
        M7.g gVar = new M7.g();
        gVar.e(w7.b.a(block, gVar, gVar));
        return gVar;
    }

    public static kotlin.sequences.Sequence b(kotlin.jvm.functions.Function2 block) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(block, "block");
        return new M7.j.a(block);
    }
}
