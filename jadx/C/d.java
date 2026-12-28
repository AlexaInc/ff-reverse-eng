package C;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class d {

    /* renamed from: d, reason: collision with root package name */
    public static final a f127d = new a(null);

    /* renamed from: e, reason: collision with root package name */
    public static final int f128e = 8;

    /* renamed from: a, reason: collision with root package name */
    private f f129a;

    /* renamed from: b, reason: collision with root package name */
    private int f130b;

    /* renamed from: c, reason: collision with root package name */
    private int f131c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final d a() {
            return h.d();
        }

        public final boolean b() {
            A.l lVar;
            lVar = h.f150b;
            return lVar.a() != null;
        }

        private a() {
        }
    }

    public /* synthetic */ d(int i5, f fVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(i5, fVar);
    }

    public int a() {
        return this.f130b;
    }

    public f b() {
        return this.f129a;
    }

    public abstract Function1 c();

    private d(int i5, f fVar) {
        this.f129a = fVar;
        this.f130b = i5;
        this.f131c = i5 != 0 ? h.i(i5, b()) : -1;
    }
}
