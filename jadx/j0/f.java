package j0;

import java.util.Map;
import kotlin.collections.F;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class f {

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final String f19389a;

        public a(String str) {
            Intrinsics.checkNotNullParameter(str, "name");
            this.f19389a = str;
        }

        public final String a() {
            return this.f19389a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                return Intrinsics.a(this.f19389a, ((a) obj).f19389a);
            }
            return false;
        }

        public int hashCode() {
            return this.f19389a.hashCode();
        }

        public String toString() {
            return this.f19389a;
        }
    }

    public static final class b {
    }

    public abstract Map a();

    public abstract Object b(a aVar);

    public final C1606c c() {
        return new C1606c(F.v(a()), false);
    }

    public final f d() {
        return new C1606c(F.v(a()), true);
    }
}
