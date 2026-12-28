package androidx.lifecycle;

/* renamed from: androidx.lifecycle.f, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C0848f implements androidx.lifecycle.InterfaceC0857o {

    /* renamed from: a, reason: collision with root package name */
    private final androidx.lifecycle.InterfaceC0847e f10294a;

    /* renamed from: b, reason: collision with root package name */
    private final androidx.lifecycle.InterfaceC0857o f10295b;

    /* renamed from: androidx.lifecycle.f$a */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f10296a;

        static {
            int[] iArr = new int[androidx.lifecycle.AbstractC0853k.a.values().length];
            try {
                iArr[androidx.lifecycle.AbstractC0853k.a.ON_CREATE.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[androidx.lifecycle.AbstractC0853k.a.ON_START.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[androidx.lifecycle.AbstractC0853k.a.ON_RESUME.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                iArr[androidx.lifecycle.AbstractC0853k.a.ON_PAUSE.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                iArr[androidx.lifecycle.AbstractC0853k.a.ON_STOP.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                iArr[androidx.lifecycle.AbstractC0853k.a.ON_DESTROY.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
            try {
                iArr[androidx.lifecycle.AbstractC0853k.a.ON_ANY.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError unused7) {
            }
            f10296a = iArr;
        }
    }

    public C0848f(androidx.lifecycle.InterfaceC0847e defaultLifecycleObserver, androidx.lifecycle.InterfaceC0857o interfaceC0857o) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(defaultLifecycleObserver, "defaultLifecycleObserver");
        this.f10294a = defaultLifecycleObserver;
        this.f10295b = interfaceC0857o;
    }

    @Override // androidx.lifecycle.InterfaceC0857o
    public void d(androidx.lifecycle.r source, androidx.lifecycle.AbstractC0853k.a event) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(source, "source");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(event, "event");
        switch (androidx.lifecycle.C0848f.a.f10296a[event.ordinal()]) {
            case 1:
                this.f10294a.b(source);
                break;
            case 2:
                this.f10294a.h(source);
                break;
            case 3:
                this.f10294a.a(source);
                break;
            case 4:
                this.f10294a.e(source);
                break;
            case 5:
                this.f10294a.f(source);
                break;
            case 6:
                this.f10294a.g(source);
                break;
            case 7:
                throw new java.lang.IllegalArgumentException("ON_ANY must not been send by anybody");
        }
        androidx.lifecycle.InterfaceC0857o interfaceC0857o = this.f10295b;
        if (interfaceC0857o != null) {
            interfaceC0857o.d(source, event);
        }
    }
}
