package C;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class c extends d {

    /* renamed from: k, reason: collision with root package name */
    private static final a f119k = new a(null);

    /* renamed from: l, reason: collision with root package name */
    public static final int f120l = 8;

    /* renamed from: m, reason: collision with root package name */
    private static final int[] f121m = new int[0];

    /* renamed from: f, reason: collision with root package name */
    private final Function1 f122f;

    /* renamed from: g, reason: collision with root package name */
    private final Function1 f123g;

    /* renamed from: h, reason: collision with root package name */
    private f f124h;

    /* renamed from: i, reason: collision with root package name */
    private int[] f125i;

    /* renamed from: j, reason: collision with root package name */
    private int f126j;

    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public c(int i5, f fVar, Function1 function1, Function1 function12) {
        super(i5, fVar, null);
        this.f122f = function1;
        this.f123g = function12;
        this.f124h = f.f137e.a();
        this.f125i = f121m;
        this.f126j = 1;
    }

    @Override // C.d
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Function1 c() {
        return this.f122f;
    }
}
