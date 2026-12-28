package n2;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: n2.L, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractServiceConnectionC2211L implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    private final Context f22424a;

    /* renamed from: b, reason: collision with root package name */
    private final Handler f22425b;

    /* renamed from: c, reason: collision with root package name */
    private b f22426c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f22427d;

    /* renamed from: e, reason: collision with root package name */
    private Messenger f22428e;

    /* renamed from: f, reason: collision with root package name */
    private final int f22429f;

    /* renamed from: g, reason: collision with root package name */
    private final int f22430g;

    /* renamed from: h, reason: collision with root package name */
    private final String f22431h;

    /* renamed from: i, reason: collision with root package name */
    private final int f22432i;

    /* renamed from: j, reason: collision with root package name */
    private final String f22433j;

    /* renamed from: n2.L$a */
    public static final class a extends Handler {
        a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Intrinsics.checkNotNullParameter(message, "message");
            AbstractServiceConnectionC2211L.this.c(message);
        }
    }

    /* renamed from: n2.L$b */
    public interface b {
        void a(Bundle bundle);
    }

    public AbstractServiceConnectionC2211L(Context context, int i5, int i6, int i7, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "applicationId");
        Context applicationContext = context.getApplicationContext();
        this.f22424a = applicationContext != null ? applicationContext : context;
        this.f22429f = i5;
        this.f22430g = i6;
        this.f22431h = str;
        this.f22432i = i7;
        this.f22433j = str2;
        this.f22425b = new a();
    }

    private final void a(Bundle bundle) {
        if (this.f22427d) {
            this.f22427d = false;
            b bVar = this.f22426c;
            if (bVar != null) {
                bVar.a(bundle);
            }
        }
    }

    private final void e() {
        Bundle bundle = new Bundle();
        bundle.putString("com.facebook.platform.extra.APPLICATION_ID", this.f22431h);
        String str = this.f22433j;
        if (str != null) {
            bundle.putString("com.facebook.platform.extra.NONCE", str);
        }
        d(bundle);
        Message obtain = Message.obtain((Handler) null, this.f22429f);
        obtain.arg1 = this.f22432i;
        obtain.setData(bundle);
        obtain.replyTo = new Messenger(this.f22425b);
        try {
            Messenger messenger = this.f22428e;
            if (messenger != null) {
                messenger.send(obtain);
            }
        } catch (RemoteException unused) {
            a(null);
        }
    }

    public final void b() {
        this.f22427d = false;
    }

    protected final void c(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.what == this.f22430g) {
            Bundle data = message.getData();
            if (data.getString("com.facebook.platform.status.ERROR_TYPE") != null) {
                a(null);
            } else {
                a(data);
            }
            try {
                this.f22424a.unbindService(this);
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    protected abstract void d(Bundle bundle);

    public final void f(b bVar) {
        this.f22426c = bVar;
    }

    public final boolean g() {
        synchronized (this) {
            boolean z5 = false;
            if (this.f22427d) {
                return false;
            }
            if (C2210K.w(this.f22432i) == -1) {
                return false;
            }
            Intent m5 = C2210K.m(this.f22424a);
            if (m5 != null) {
                z5 = true;
                this.f22427d = true;
                this.f22424a.bindService(m5, this, 1);
            }
            return z5;
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Intrinsics.checkNotNullParameter(componentName, "name");
        Intrinsics.checkNotNullParameter(iBinder, "service");
        this.f22428e = new Messenger(iBinder);
        e();
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        Intrinsics.checkNotNullParameter(componentName, "name");
        this.f22428e = null;
        try {
            this.f22424a.unbindService(this);
        } catch (IllegalArgumentException unused) {
        }
        a(null);
    }
}
