package Z0;

import P0.AbstractC0299u;
import android.net.NetworkRequest;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class x {

    /* renamed from: b, reason: collision with root package name */
    public static final a f3651b = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private static final String f3652c;

    /* renamed from: a, reason: collision with root package name */
    private final Object f3653a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a() {
            return x.f3652c;
        }

        private a() {
        }
    }

    static {
        String i5 = AbstractC0299u.i("NetworkRequestCompat");
        Intrinsics.checkNotNullExpressionValue(i5, "tagWithPrefix(\"NetworkRequestCompat\")");
        f3652c = i5;
    }

    public x(Object obj) {
        this.f3653a = obj;
    }

    public final NetworkRequest b() {
        return (NetworkRequest) this.f3653a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x) && Intrinsics.a(this.f3653a, ((x) obj).f3653a);
    }

    public int hashCode() {
        Object obj = this.f3653a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        return "NetworkRequestCompat(wrapped=" + this.f3653a + ')';
    }

    public /* synthetic */ x(Object obj, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? null : obj);
    }
}
