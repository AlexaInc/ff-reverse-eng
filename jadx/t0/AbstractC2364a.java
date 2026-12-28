package t0;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: t0.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC2364a {

    /* renamed from: a, reason: collision with root package name */
    private final Map f23064a = new LinkedHashMap();

    /* renamed from: t0.a$a, reason: collision with other inner class name */
    public static final class C0251a extends AbstractC2364a {

        /* renamed from: b, reason: collision with root package name */
        public static final C0251a f23065b = new C0251a();

        private C0251a() {
        }

        @Override // t0.AbstractC2364a
        public Object a(b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "key");
            return null;
        }
    }

    /* renamed from: t0.a$b */
    public interface b {
    }

    public abstract Object a(b bVar);

    public final Map b() {
        return this.f23064a;
    }
}
