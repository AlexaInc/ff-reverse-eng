package C;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class c extends C.d {

    /* renamed from: k, reason: collision with root package name */
    private static final C.c.a f194k = new C.c.a(null);

    /* renamed from: l, reason: collision with root package name */
    public static final int f195l = 8;

    /* renamed from: m, reason: collision with root package name */
    private static final int[] f196m = new int[0];

    /* renamed from: f, reason: collision with root package name */
    private final kotlin.jvm.functions.Function1 f197f;

    /* renamed from: g, reason: collision with root package name */
    private final kotlin.jvm.functions.Function1 f198g;

    /* renamed from: h, reason: collision with root package name */
    private C.f f199h;

    /* renamed from: i, reason: collision with root package name */
    private int[] f200i;

    /* renamed from: j, reason: collision with root package name */
    private int f201j;

    private static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public c(int i9, C.f fVar, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function1 function12) {
        super(i9, fVar, null);
        this.f197f = function1;
        this.f198g = function12;
        this.f199h = C.f.f212e.a();
        this.f200i = f196m;
        this.f201j = 1;
    }

    @Override // C.d
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public kotlin.jvm.functions.Function1 c() {
        return this.f197f;
    }
}
