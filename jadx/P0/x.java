package P0;

import P0.N;
import android.os.Build;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class x extends N {

    /* renamed from: e, reason: collision with root package name */
    public static final b f1900e = new b(null);

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final x a(Class cls) {
            Intrinsics.checkNotNullParameter(cls, "workerClass");
            return (x) new a(cls).a();
        }

        private b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(a aVar) {
        super(aVar.d(), aVar.g(), aVar.e());
        Intrinsics.checkNotNullParameter(aVar, "builder");
    }

    public static final x e(Class cls) {
        return f1900e.a(cls);
    }

    public static final class a extends N.a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Class cls) {
            super(cls);
            Intrinsics.checkNotNullParameter(cls, "workerClass");
        }

        @Override // P0.N.a
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public x b() {
            if (c() && Build.VERSION.SDK_INT >= 23 && g().f3467j.j()) {
                throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
            }
            return new x(this);
        }

        @Override // P0.N.a
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public a f() {
            return this;
        }
    }
}
