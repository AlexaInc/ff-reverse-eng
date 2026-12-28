package f0;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class p {

    public static final class a extends p {

        /* renamed from: a, reason: collision with root package name */
        private final Function2 f18674a;

        /* renamed from: b, reason: collision with root package name */
        private final O7.u f18675b;

        /* renamed from: c, reason: collision with root package name */
        private final v f18676c;

        /* renamed from: d, reason: collision with root package name */
        private final CoroutineContext f18677d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function2 function2, O7.u uVar, v vVar, CoroutineContext coroutineContext) {
            super(null);
            Intrinsics.checkNotNullParameter(function2, "transform");
            Intrinsics.checkNotNullParameter(uVar, "ack");
            Intrinsics.checkNotNullParameter(coroutineContext, "callerContext");
            this.f18674a = function2;
            this.f18675b = uVar;
            this.f18676c = vVar;
            this.f18677d = coroutineContext;
        }

        public final O7.u a() {
            return this.f18675b;
        }

        public final CoroutineContext b() {
            return this.f18677d;
        }

        public v c() {
            return this.f18676c;
        }

        public final Function2 d() {
            return this.f18674a;
        }
    }

    public /* synthetic */ p(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private p() {
    }
}
