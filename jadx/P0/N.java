package P0;

import android.os.Build;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class N {

    /* renamed from: d, reason: collision with root package name */
    public static final b f1823d = new b(null);

    /* renamed from: a, reason: collision with root package name */
    private final UUID f1824a;

    /* renamed from: b, reason: collision with root package name */
    private final Y0.w f1825b;

    /* renamed from: c, reason: collision with root package name */
    private final Set f1826c;

    public static abstract class a {

        /* renamed from: a, reason: collision with root package name */
        private final Class f1827a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f1828b;

        /* renamed from: c, reason: collision with root package name */
        private UUID f1829c;

        /* renamed from: d, reason: collision with root package name */
        private Y0.w f1830d;

        /* renamed from: e, reason: collision with root package name */
        private final Set f1831e;

        public a(Class cls) {
            Intrinsics.checkNotNullParameter(cls, "workerClass");
            this.f1827a = cls;
            UUID randomUUID = UUID.randomUUID();
            Intrinsics.checkNotNullExpressionValue(randomUUID, "randomUUID()");
            this.f1829c = randomUUID;
            String uuid = this.f1829c.toString();
            Intrinsics.checkNotNullExpressionValue(uuid, "id.toString()");
            String name = cls.getName();
            Intrinsics.checkNotNullExpressionValue(name, "workerClass.name");
            this.f1830d = new Y0.w(uuid, name);
            String name2 = cls.getName();
            Intrinsics.checkNotNullExpressionValue(name2, "workerClass.name");
            this.f1831e = kotlin.collections.L.g(new String[]{name2});
        }

        public final N a() {
            N b5 = b();
            C0283d c0283d = this.f1830d.f3467j;
            int i5 = Build.VERSION.SDK_INT;
            boolean z5 = (i5 >= 24 && c0283d.g()) || c0283d.h() || c0283d.i() || (i5 >= 23 && c0283d.j());
            Y0.w wVar = this.f1830d;
            if (wVar.f3474q) {
                if (z5) {
                    throw new IllegalArgumentException("Expedited jobs only support network and storage constraints");
                }
                if (wVar.f3464g > 0) {
                    throw new IllegalArgumentException("Expedited jobs cannot be delayed");
                }
            }
            if (wVar.k() == null) {
                Y0.w wVar2 = this.f1830d;
                wVar2.o(N.f1823d.b(wVar2.f3460c));
            }
            UUID randomUUID = UUID.randomUUID();
            Intrinsics.checkNotNullExpressionValue(randomUUID, "randomUUID()");
            h(randomUUID);
            return b5;
        }

        public abstract N b();

        public final boolean c() {
            return this.f1828b;
        }

        public final UUID d() {
            return this.f1829c;
        }

        public final Set e() {
            return this.f1831e;
        }

        public abstract a f();

        public final Y0.w g() {
            return this.f1830d;
        }

        public final a h(UUID uuid) {
            Intrinsics.checkNotNullParameter(uuid, "id");
            this.f1829c = uuid;
            String uuid2 = uuid.toString();
            Intrinsics.checkNotNullExpressionValue(uuid2, "id.toString()");
            this.f1830d = new Y0.w(uuid2, this.f1830d);
            return f();
        }

        public final a i(androidx.work.b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "inputData");
            this.f1830d.f3462e = bVar;
            return f();
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String b(String str) {
            List split$default = StringsKt.split$default(str, new String[]{"."}, false, 0, 6, (Object) null);
            String str2 = split$default.size() == 1 ? (String) split$default.get(0) : (String) CollectionsKt.X(split$default);
            return str2.length() <= 127 ? str2 : StringsKt.R0(str2, 127);
        }

        private b() {
        }
    }

    public N(UUID uuid, Y0.w wVar, Set set) {
        Intrinsics.checkNotNullParameter(uuid, "id");
        Intrinsics.checkNotNullParameter(wVar, "workSpec");
        Intrinsics.checkNotNullParameter(set, "tags");
        this.f1824a = uuid;
        this.f1825b = wVar;
        this.f1826c = set;
    }

    public UUID a() {
        return this.f1824a;
    }

    public final String b() {
        String uuid = a().toString();
        Intrinsics.checkNotNullExpressionValue(uuid, "id.toString()");
        return uuid;
    }

    public final Set c() {
        return this.f1826c;
    }

    public final Y0.w d() {
        return this.f1825b;
    }
}
