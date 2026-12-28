package s6;

/* renamed from: s6.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC3221c {

    /* renamed from: a, reason: collision with root package name */
    private static final n6.C3019b f30670a = new n6.C3019b("com.linecorp.linesdk.sharedpreference.encryptionsalt", 5000, true);

    /* renamed from: b, reason: collision with root package name */
    private static volatile boolean f30671b = false;

    /* renamed from: s6.c$a */
    private static class a implements java.lang.Runnable {

        /* renamed from: a, reason: collision with root package name */
        private final android.content.Context f30672a;

        a(android.content.Context context) {
            this.f30672a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            s6.AbstractC3221c.f30670a.f(this.f30672a);
        }
    }

    public static n6.C3019b b() {
        return f30670a;
    }

    public static void c(android.content.Context context) {
        if (f30671b) {
            return;
        }
        f30671b = true;
        java.util.concurrent.Executors.newSingleThreadExecutor().execute(new s6.AbstractC3221c.a(context.getApplicationContext()));
    }
}
