package T6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface b {

    public static final class a {
        public static /* synthetic */ void a(T6.b bVar, T6.b.EnumC0096b enumC0096b, java.lang.String str, java.lang.Throwable th, int i9, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: log");
            }
            if ((i9 & 2) != 0) {
                str = null;
            }
            if ((i9 & 4) != 0) {
                th = null;
            }
            bVar.a(enumC0096b, str, th);
        }
    }

    /* renamed from: T6.b$b, reason: collision with other inner class name */
    public enum EnumC0096b {
        VERBOSE(4),
        DEBUG(3),
        WARNING(2),
        ERROR(1),
        NONE(0);


        /* renamed from: a, reason: collision with root package name */
        private final int f4611a;

        EnumC0096b(int i9) {
            this.f4611a = i9;
        }

        public final int b() {
            return this.f4611a;
        }
    }

    void a(T6.b.EnumC0096b enumC0096b, java.lang.String str, java.lang.Throwable th);

    s7.InterfaceC3236i b();
}
