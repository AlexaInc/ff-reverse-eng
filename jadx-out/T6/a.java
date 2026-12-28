package T6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class a implements T6.b {

    /* renamed from: a, reason: collision with root package name */
    private s7.InterfaceC3236i f4602a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f4603b;

    /* renamed from: T6.a$a, reason: collision with other inner class name */
    public /* synthetic */ class C0095a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f4604a;

        static {
            int[] iArr = new int[T6.b.EnumC0096b.values().length];
            try {
                iArr[T6.b.EnumC0096b.NONE.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[T6.b.EnumC0096b.VERBOSE.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[T6.b.EnumC0096b.DEBUG.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                iArr[T6.b.EnumC0096b.WARNING.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                iArr[T6.b.EnumC0096b.ERROR.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            f4604a = iArr;
        }
    }

    public a(s7.InterfaceC3236i logLevel, java.lang.String tag) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(logLevel, "logLevel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tag, "tag");
        this.f4602a = logLevel;
        this.f4603b = tag;
    }

    private final boolean c(T6.b.EnumC0096b enumC0096b) {
        return ((T6.b.EnumC0096b) b().getValue()).ordinal() > enumC0096b.ordinal();
    }

    @Override // T6.b
    public void a(T6.b.EnumC0096b level, java.lang.String str, java.lang.Throwable th) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(level, "level");
        if (c(level)) {
            return;
        }
        int i9 = T6.a.C0095a.f4604a[level.ordinal()];
        if (i9 == 2) {
            android.util.Log.v(d(), str, th);
            return;
        }
        if (i9 == 3) {
            android.util.Log.d(d(), str, th);
        } else if (i9 == 4) {
            android.util.Log.w(d(), str, th);
        } else {
            if (i9 != 5) {
                return;
            }
            android.util.Log.e(d(), str, th);
        }
    }

    @Override // T6.b
    public s7.InterfaceC3236i b() {
        return this.f4602a;
    }

    public java.lang.String d() {
        return this.f4603b;
    }
}
