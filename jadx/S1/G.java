package S1;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class G implements Serializable {

    /* renamed from: b, reason: collision with root package name */
    public static final a f2373b = new a(null);
    private static final long serialVersionUID = 20160629001L;

    /* renamed from: a, reason: collision with root package name */
    private final HashMap f2374a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public static final class b implements Serializable {

        /* renamed from: b, reason: collision with root package name */
        public static final a f2375b = new a(null);
        private static final long serialVersionUID = 20160629001L;

        /* renamed from: a, reason: collision with root package name */
        private final HashMap f2376a;

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private a() {
            }
        }

        public b(HashMap hashMap) {
            Intrinsics.checkNotNullParameter(hashMap, "proxyEvents");
            this.f2376a = hashMap;
        }

        private final Object readResolve() throws ObjectStreamException {
            return new G(this.f2376a);
        }
    }

    public G() {
        this.f2374a = new HashMap();
    }

    private final Object writeReplace() throws ObjectStreamException {
        return new b(this.f2374a);
    }

    public final void a(C0332a c0332a, List list) {
        Intrinsics.checkNotNullParameter(c0332a, "accessTokenAppIdPair");
        Intrinsics.checkNotNullParameter(list, "appEvents");
        if (!this.f2374a.containsKey(c0332a)) {
            this.f2374a.put(c0332a, CollectionsKt.o0(list));
            return;
        }
        List list2 = (List) this.f2374a.get(c0332a);
        if (list2 != null) {
            list2.addAll(list);
        }
    }

    public final Set b() {
        Set entrySet = this.f2374a.entrySet();
        Intrinsics.checkNotNullExpressionValue(entrySet, "<get-entries>(...)");
        return entrySet;
    }

    public G(HashMap hashMap) {
        Intrinsics.checkNotNullParameter(hashMap, "appEventMap");
        HashMap hashMap2 = new HashMap();
        this.f2374a = hashMap2;
        hashMap2.putAll(hashMap);
    }
}
