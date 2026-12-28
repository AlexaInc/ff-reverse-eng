package f0;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class p {

    public static final class a extends f0.p {

        /* renamed from: a, reason: collision with root package name */
        private final kotlin.jvm.functions.Function2 f23831a;

        /* renamed from: b, reason: collision with root package name */
        private final O7.InterfaceC0555u f23832b;

        /* renamed from: c, reason: collision with root package name */
        private final f0.v f23833c;

        /* renamed from: d, reason: collision with root package name */
        private final kotlin.coroutines.CoroutineContext f23834d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(kotlin.jvm.functions.Function2 transform, O7.InterfaceC0555u ack, f0.v vVar, kotlin.coroutines.CoroutineContext callerContext) {
            super(null);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(transform, "transform");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(ack, "ack");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(callerContext, "callerContext");
            this.f23831a = transform;
            this.f23832b = ack;
            this.f23833c = vVar;
            this.f23834d = callerContext;
        }

        public final O7.InterfaceC0555u a() {
            return this.f23832b;
        }

        public final kotlin.coroutines.CoroutineContext b() {
            return this.f23834d;
        }

        public f0.v c() {
            return this.f23833c;
        }

        public final kotlin.jvm.functions.Function2 d() {
            return this.f23831a;
        }
    }

    public /* synthetic */ p(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private p() {
    }
}
