package androidx.lifecycle;

/* renamed from: androidx.lifecycle.k, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC0853k {

    /* renamed from: a, reason: collision with root package name */
    private java.util.concurrent.atomic.AtomicReference f10300a = new java.util.concurrent.atomic.AtomicReference(null);

    /* renamed from: androidx.lifecycle.k$a */
    public enum a {
        ON_CREATE,
        ON_START,
        ON_RESUME,
        ON_PAUSE,
        ON_STOP,
        ON_DESTROY,
        ON_ANY;


        @org.jetbrains.annotations.NotNull
        public static final androidx.lifecycle.AbstractC0853k.a.C0172a Companion = new androidx.lifecycle.AbstractC0853k.a.C0172a(null);

        /* renamed from: androidx.lifecycle.k$a$a, reason: collision with other inner class name */
        public static final class C0172a {

            /* renamed from: androidx.lifecycle.k$a$a$a, reason: collision with other inner class name */
            public /* synthetic */ class C0173a {

                /* renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f10301a;

                static {
                    int[] iArr = new int[androidx.lifecycle.AbstractC0853k.b.values().length];
                    try {
                        iArr[androidx.lifecycle.AbstractC0853k.b.CREATED.ordinal()] = 1;
                    } catch (java.lang.NoSuchFieldError unused) {
                    }
                    try {
                        iArr[androidx.lifecycle.AbstractC0853k.b.STARTED.ordinal()] = 2;
                    } catch (java.lang.NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[androidx.lifecycle.AbstractC0853k.b.RESUMED.ordinal()] = 3;
                    } catch (java.lang.NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[androidx.lifecycle.AbstractC0853k.b.DESTROYED.ordinal()] = 4;
                    } catch (java.lang.NoSuchFieldError unused4) {
                    }
                    try {
                        iArr[androidx.lifecycle.AbstractC0853k.b.INITIALIZED.ordinal()] = 5;
                    } catch (java.lang.NoSuchFieldError unused5) {
                    }
                    f10301a = iArr;
                }
            }

            public /* synthetic */ C0172a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final androidx.lifecycle.AbstractC0853k.a a(androidx.lifecycle.AbstractC0853k.b state) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(state, "state");
                int i9 = androidx.lifecycle.AbstractC0853k.a.C0172a.C0173a.f10301a[state.ordinal()];
                if (i9 == 1) {
                    return androidx.lifecycle.AbstractC0853k.a.ON_DESTROY;
                }
                if (i9 == 2) {
                    return androidx.lifecycle.AbstractC0853k.a.ON_STOP;
                }
                if (i9 != 3) {
                    return null;
                }
                return androidx.lifecycle.AbstractC0853k.a.ON_PAUSE;
            }

            public final androidx.lifecycle.AbstractC0853k.a b(androidx.lifecycle.AbstractC0853k.b state) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(state, "state");
                int i9 = androidx.lifecycle.AbstractC0853k.a.C0172a.C0173a.f10301a[state.ordinal()];
                if (i9 == 1) {
                    return androidx.lifecycle.AbstractC0853k.a.ON_START;
                }
                if (i9 == 2) {
                    return androidx.lifecycle.AbstractC0853k.a.ON_RESUME;
                }
                if (i9 != 5) {
                    return null;
                }
                return androidx.lifecycle.AbstractC0853k.a.ON_CREATE;
            }

            private C0172a() {
            }
        }

        /* renamed from: androidx.lifecycle.k$a$b */
        public /* synthetic */ class b {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f10302a;

            static {
                int[] iArr = new int[androidx.lifecycle.AbstractC0853k.a.values().length];
                try {
                    iArr[androidx.lifecycle.AbstractC0853k.a.ON_CREATE.ordinal()] = 1;
                } catch (java.lang.NoSuchFieldError unused) {
                }
                try {
                    iArr[androidx.lifecycle.AbstractC0853k.a.ON_STOP.ordinal()] = 2;
                } catch (java.lang.NoSuchFieldError unused2) {
                }
                try {
                    iArr[androidx.lifecycle.AbstractC0853k.a.ON_START.ordinal()] = 3;
                } catch (java.lang.NoSuchFieldError unused3) {
                }
                try {
                    iArr[androidx.lifecycle.AbstractC0853k.a.ON_PAUSE.ordinal()] = 4;
                } catch (java.lang.NoSuchFieldError unused4) {
                }
                try {
                    iArr[androidx.lifecycle.AbstractC0853k.a.ON_RESUME.ordinal()] = 5;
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
                f10302a = iArr;
            }
        }

        public final androidx.lifecycle.AbstractC0853k.b b() {
            switch (androidx.lifecycle.AbstractC0853k.a.b.f10302a[ordinal()]) {
                case 1:
                case 2:
                    return androidx.lifecycle.AbstractC0853k.b.CREATED;
                case 3:
                case 4:
                    return androidx.lifecycle.AbstractC0853k.b.STARTED;
                case 5:
                    return androidx.lifecycle.AbstractC0853k.b.RESUMED;
                case 6:
                    return androidx.lifecycle.AbstractC0853k.b.DESTROYED;
                default:
                    throw new java.lang.IllegalArgumentException(this + " has no target state");
            }
        }
    }

    /* renamed from: androidx.lifecycle.k$b */
    public enum b {
        DESTROYED,
        INITIALIZED,
        CREATED,
        STARTED,
        RESUMED;

        public final boolean b(androidx.lifecycle.AbstractC0853k.b state) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(state, "state");
            return compareTo(state) >= 0;
        }
    }

    public abstract void a(androidx.lifecycle.InterfaceC0859q interfaceC0859q);

    public abstract androidx.lifecycle.AbstractC0853k.b b();

    public final java.util.concurrent.atomic.AtomicReference c() {
        return this.f10300a;
    }

    public abstract void d(androidx.lifecycle.InterfaceC0859q interfaceC0859q);
}
