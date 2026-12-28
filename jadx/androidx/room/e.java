package androidx.room;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import androidx.room.b;
import androidx.room.c;
import androidx.room.d;
import androidx.room.e;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    private final String f8246a;

    /* renamed from: b, reason: collision with root package name */
    private final d f8247b;

    /* renamed from: c, reason: collision with root package name */
    private final Executor f8248c;

    /* renamed from: d, reason: collision with root package name */
    private final Context f8249d;

    /* renamed from: e, reason: collision with root package name */
    private int f8250e;

    /* renamed from: f, reason: collision with root package name */
    public d.c f8251f;

    /* renamed from: g, reason: collision with root package name */
    private androidx.room.c f8252g;

    /* renamed from: h, reason: collision with root package name */
    private final androidx.room.b f8253h;

    /* renamed from: i, reason: collision with root package name */
    private final AtomicBoolean f8254i;

    /* renamed from: j, reason: collision with root package name */
    private final ServiceConnection f8255j;

    /* renamed from: k, reason: collision with root package name */
    private final Runnable f8256k;

    /* renamed from: l, reason: collision with root package name */
    private final Runnable f8257l;

    public static final class a extends d.c {
        a(String[] strArr) {
            super(strArr);
        }

        @Override // androidx.room.d.c
        public boolean b() {
            return true;
        }

        @Override // androidx.room.d.c
        public void c(Set set) {
            Intrinsics.checkNotNullParameter(set, "tables");
            if (e.this.j().get()) {
                return;
            }
            try {
                androidx.room.c h5 = e.this.h();
                if (h5 != null) {
                    h5.q1(e.this.c(), (String[]) set.toArray(new String[0]));
                }
            } catch (RemoteException e5) {
                Log.w("ROOM", "Cannot broadcast invalidation", e5);
            }
        }
    }

    public static final class b extends b.a {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void k(e eVar, String[] strArr) {
            Intrinsics.checkNotNullParameter(eVar, "this$0");
            Intrinsics.checkNotNullParameter(strArr, "$tables");
            eVar.e().k((String[]) Arrays.copyOf(strArr, strArr.length));
        }

        @Override // androidx.room.b
        public void G(final String[] strArr) {
            Intrinsics.checkNotNullParameter(strArr, "tables");
            Executor d5 = e.this.d();
            final e eVar = e.this;
            d5.execute(new Runnable() { // from class: C0.p
                @Override // java.lang.Runnable
                public final void run() {
                    e.b.k(androidx.room.e.this, strArr);
                }
            });
        }
    }

    public static final class c implements ServiceConnection {
        c() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Intrinsics.checkNotNullParameter(componentName, "name");
            Intrinsics.checkNotNullParameter(iBinder, "service");
            e.this.m(c.a.f(iBinder));
            e.this.d().execute(e.this.i());
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            Intrinsics.checkNotNullParameter(componentName, "name");
            e.this.d().execute(e.this.g());
            e.this.m(null);
        }
    }

    public e(Context context, String str, Intent intent, d dVar, Executor executor) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(intent, "serviceIntent");
        Intrinsics.checkNotNullParameter(dVar, "invalidationTracker");
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.f8246a = str;
        this.f8247b = dVar;
        this.f8248c = executor;
        Context applicationContext = context.getApplicationContext();
        this.f8249d = applicationContext;
        this.f8253h = new b();
        this.f8254i = new AtomicBoolean(false);
        c cVar = new c();
        this.f8255j = cVar;
        this.f8256k = new Runnable() { // from class: C0.n
            @Override // java.lang.Runnable
            public final void run() {
                androidx.room.e.n(androidx.room.e.this);
            }
        };
        this.f8257l = new Runnable() { // from class: C0.o
            @Override // java.lang.Runnable
            public final void run() {
                androidx.room.e.k(androidx.room.e.this);
            }
        };
        l(new a((String[]) dVar.i().keySet().toArray(new String[0])));
        applicationContext.bindService(intent, cVar, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "this$0");
        eVar.f8247b.n(eVar.f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "this$0");
        try {
            androidx.room.c cVar = eVar.f8252g;
            if (cVar != null) {
                eVar.f8250e = cVar.U(eVar.f8253h, eVar.f8246a);
                eVar.f8247b.c(eVar.f());
            }
        } catch (RemoteException e5) {
            Log.w("ROOM", "Cannot register multi-instance invalidation callback", e5);
        }
    }

    public final int c() {
        return this.f8250e;
    }

    public final Executor d() {
        return this.f8248c;
    }

    public final d e() {
        return this.f8247b;
    }

    public final d.c f() {
        d.c cVar = this.f8251f;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.q("observer");
        return null;
    }

    public final Runnable g() {
        return this.f8257l;
    }

    public final androidx.room.c h() {
        return this.f8252g;
    }

    public final Runnable i() {
        return this.f8256k;
    }

    public final AtomicBoolean j() {
        return this.f8254i;
    }

    public final void l(d.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.f8251f = cVar;
    }

    public final void m(androidx.room.c cVar) {
        this.f8252g = cVar;
    }
}
