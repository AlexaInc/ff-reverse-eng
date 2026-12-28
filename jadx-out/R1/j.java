package R1;

/* loaded from: /home/user/ff_apk/classes.dex */
public class j extends java.lang.RuntimeException {

    /* renamed from: a, reason: collision with root package name */
    public static final R1.j.a f3777a = new R1.j.a(null);
    public static final long serialVersionUID = 1;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public j() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(java.lang.String str, boolean z9) {
        if (z9) {
            try {
                t2.C3264e.g(str);
            } catch (java.lang.Exception unused) {
            }
        }
    }

    @Override // java.lang.Throwable
    public java.lang.String toString() {
        java.lang.String message = getMessage();
        return message == null ? "" : message;
    }

    public j(final java.lang.String str) {
        super(str);
        java.util.Random random = new java.util.Random();
        if (str == null || !com.facebook.e.F() || random.nextInt(100) <= 50) {
            return;
        }
        n2.C3005s.a(n2.C3005s.b.f29595b1, new n2.C3005s.a() { // from class: R1.i
            @Override // n2.C3005s.a
            public final void a(boolean z9) {
                R1.j.b(str, z9);
            }
        });
    }

    public j(java.lang.String str, java.lang.Throwable th) {
        super(str, th);
    }

    public j(java.lang.Throwable th) {
        super(th);
    }
}
