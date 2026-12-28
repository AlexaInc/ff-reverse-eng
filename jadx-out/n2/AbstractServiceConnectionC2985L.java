package n2;

/* renamed from: n2.L, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractServiceConnectionC2985L implements android.content.ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    private final android.content.Context f29432a;

    /* renamed from: b, reason: collision with root package name */
    private final android.os.Handler f29433b;

    /* renamed from: c, reason: collision with root package name */
    private n2.AbstractServiceConnectionC2985L.b f29434c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f29435d;

    /* renamed from: e, reason: collision with root package name */
    private android.os.Messenger f29436e;

    /* renamed from: f, reason: collision with root package name */
    private final int f29437f;

    /* renamed from: g, reason: collision with root package name */
    private final int f29438g;

    /* renamed from: h, reason: collision with root package name */
    private final java.lang.String f29439h;

    /* renamed from: i, reason: collision with root package name */
    private final int f29440i;

    /* renamed from: j, reason: collision with root package name */
    private final java.lang.String f29441j;

    /* renamed from: n2.L$a */
    public static final class a extends android.os.Handler {
        a() {
        }

        @Override // android.os.Handler
        public void handleMessage(android.os.Message message) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, "message");
            n2.AbstractServiceConnectionC2985L.this.c(message);
        }
    }

    /* renamed from: n2.L$b */
    public interface b {
        void a(android.os.Bundle bundle);
    }

    public AbstractServiceConnectionC2985L(android.content.Context context, int i9, int i10, int i11, java.lang.String applicationId, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        android.content.Context applicationContext = context.getApplicationContext();
        this.f29432a = applicationContext != null ? applicationContext : context;
        this.f29437f = i9;
        this.f29438g = i10;
        this.f29439h = applicationId;
        this.f29440i = i11;
        this.f29441j = str;
        this.f29433b = new n2.AbstractServiceConnectionC2985L.a();
    }

    private final void a(android.os.Bundle bundle) {
        if (this.f29435d) {
            this.f29435d = false;
            n2.AbstractServiceConnectionC2985L.b bVar = this.f29434c;
            if (bVar != null) {
                bVar.a(bundle);
            }
        }
    }

    private final void e() {
        android.os.Bundle bundle = new android.os.Bundle();
        bundle.putString("com.facebook.platform.extra.APPLICATION_ID", this.f29439h);
        java.lang.String str = this.f29441j;
        if (str != null) {
            bundle.putString("com.facebook.platform.extra.NONCE", str);
        }
        d(bundle);
        android.os.Message obtain = android.os.Message.obtain((android.os.Handler) null, this.f29437f);
        obtain.arg1 = this.f29440i;
        obtain.setData(bundle);
        obtain.replyTo = new android.os.Messenger(this.f29433b);
        try {
            android.os.Messenger messenger = this.f29436e;
            if (messenger != null) {
                messenger.send(obtain);
            }
        } catch (android.os.RemoteException unused) {
            a(null);
        }
    }

    public final void b() {
        this.f29435d = false;
    }

    protected final void c(android.os.Message message) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, "message");
        if (message.what == this.f29438g) {
            android.os.Bundle data = message.getData();
            if (data.getString("com.facebook.platform.status.ERROR_TYPE") != null) {
                a(null);
            } else {
                a(data);
            }
            try {
                this.f29432a.unbindService(this);
            } catch (java.lang.IllegalArgumentException unused) {
            }
        }
    }

    protected abstract void d(android.os.Bundle bundle);

    public final void f(n2.AbstractServiceConnectionC2985L.b bVar) {
        this.f29434c = bVar;
    }

    public final boolean g() {
        synchronized (this) {
            boolean z9 = false;
            if (this.f29435d) {
                return false;
            }
            if (n2.C2984K.w(this.f29440i) == -1) {
                return false;
            }
            android.content.Intent m9 = n2.C2984K.m(this.f29432a);
            if (m9 != null) {
                z9 = true;
                this.f29435d = true;
                this.f29432a.bindService(m9, this, 1);
            }
            return z9;
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(android.content.ComponentName name, android.os.IBinder service) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(service, "service");
        this.f29436e = new android.os.Messenger(service);
        e();
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(android.content.ComponentName name) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        this.f29436e = null;
        try {
            this.f29432a.unbindService(this);
        } catch (java.lang.IllegalArgumentException unused) {
        }
        a(null);
    }
}
