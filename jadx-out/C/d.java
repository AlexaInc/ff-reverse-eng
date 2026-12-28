package C;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class d {

    /* renamed from: d, reason: collision with root package name */
    public static final C.d.a f202d = new C.d.a(null);

    /* renamed from: e, reason: collision with root package name */
    public static final int f203e = 8;

    /* renamed from: a, reason: collision with root package name */
    private C.f f204a;

    /* renamed from: b, reason: collision with root package name */
    private int f205b;

    /* renamed from: c, reason: collision with root package name */
    private int f206c;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final C.d a() {
            return C.h.d();
        }

        public final boolean b() {
            A.l lVar;
            lVar = C.h.f225b;
            return lVar.a() != null;
        }

        private a() {
        }
    }

    public /* synthetic */ d(int i9, C.f fVar, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(i9, fVar);
    }

    public int a() {
        return this.f205b;
    }

    public C.f b() {
        return this.f204a;
    }

    public abstract kotlin.jvm.functions.Function1 c();

    private d(int i9, C.f fVar) {
        this.f204a = fVar;
        this.f205b = i9;
        this.f206c = i9 != 0 ? C.h.i(i9, b()) : -1;
    }
}
