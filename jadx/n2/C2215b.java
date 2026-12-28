package n2;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.lang.reflect.Method;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: n2.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2215b {

    /* renamed from: f, reason: collision with root package name */
    public static final a f22468f = new a(null);

    /* renamed from: g, reason: collision with root package name */
    private static final String f22469g = C2215b.class.getCanonicalName();

    /* renamed from: h, reason: collision with root package name */
    public static C2215b f22470h;

    /* renamed from: a, reason: collision with root package name */
    private String f22471a;

    /* renamed from: b, reason: collision with root package name */
    private long f22472b;

    /* renamed from: c, reason: collision with root package name */
    private String f22473c;

    /* renamed from: d, reason: collision with root package name */
    private String f22474d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f22475e;

    /* renamed from: n2.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final C2215b a(C2215b c2215b) {
            c2215b.f22472b = System.currentTimeMillis();
            C2215b.f22470h = c2215b;
            return c2215b;
        }

        private final C2215b b(Context context) {
            C2215b c5 = c(context);
            if (c5 != null) {
                return c5;
            }
            C2215b d5 = d(context);
            return d5 == null ? new C2215b() : d5;
        }

        private final C2215b c(Context context) {
            Method L5;
            Object U5;
            try {
                if (!g(context) || (L5 = W.L("com.google.android.gms.ads.identifier.AdvertisingIdClient", "getAdvertisingIdInfo", Context.class)) == null || (U5 = W.U(null, L5, context)) == null) {
                    return null;
                }
                Method K5 = W.K(U5.getClass(), "getId", new Class[0]);
                Method K6 = W.K(U5.getClass(), "isLimitAdTrackingEnabled", new Class[0]);
                if (K5 != null && K6 != null) {
                    C2215b c2215b = new C2215b();
                    c2215b.f22471a = (String) W.U(U5, K5, new Object[0]);
                    Boolean bool = (Boolean) W.U(U5, K6, new Object[0]);
                    c2215b.f22475e = bool != null ? bool.booleanValue() : false;
                    return c2215b;
                }
                return null;
            } catch (Exception e5) {
                W.j0("android_id", e5);
                return null;
            }
        }

        private final C2215b d(Context context) {
            if (!g(context)) {
                return null;
            }
            c cVar = new c();
            Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
            intent.setPackage("com.google.android.gms");
            try {
                try {
                    if (context.bindService(intent, cVar, 1)) {
                        C0236b c0236b = new C0236b(cVar.a());
                        C2215b c2215b = new C2215b();
                        c2215b.f22471a = c0236b.f();
                        c2215b.f22475e = c0236b.g();
                        return c2215b;
                    }
                } catch (Exception e5) {
                    W.j0("android_id", e5);
                } finally {
                    context.unbindService(cVar);
                }
            } catch (SecurityException unused) {
            }
            return null;
        }

        private final String f(Context context) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                return packageManager.getInstallerPackageName(context.getPackageName());
            }
            return null;
        }

        private final boolean g(Context context) {
            Method L5 = W.L("com.google.android.gms.common.GooglePlayServicesUtil", "isGooglePlayServicesAvailable", Context.class);
            if (L5 == null) {
                return false;
            }
            Object U5 = W.U(null, L5, context);
            return (U5 instanceof Integer) && Intrinsics.a(U5, 0);
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x0087 A[Catch: all -> 0x0033, Exception -> 0x0037, TryCatch #5 {Exception -> 0x0037, all -> 0x0033, blocks: (B:3:0x0010, B:5:0x001e, B:7:0x0022, B:11:0x003c, B:14:0x0059, B:16:0x0064, B:18:0x0081, B:20:0x0087, B:22:0x008c, B:24:0x0091, B:60:0x006e, B:62:0x0079, B:64:0x00ef, B:65:0x00f6), top: B:2:0x0010 }] */
        /* JADX WARN: Removed duplicated region for block: B:22:0x008c A[Catch: all -> 0x0033, Exception -> 0x0037, TryCatch #5 {Exception -> 0x0037, all -> 0x0033, blocks: (B:3:0x0010, B:5:0x001e, B:7:0x0022, B:11:0x003c, B:14:0x0059, B:16:0x0064, B:18:0x0081, B:20:0x0087, B:22:0x008c, B:24:0x0091, B:60:0x006e, B:62:0x0079, B:64:0x00ef, B:65:0x00f6), top: B:2:0x0010 }] */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0091 A[Catch: all -> 0x0033, Exception -> 0x0037, TRY_LEAVE, TryCatch #5 {Exception -> 0x0037, all -> 0x0033, blocks: (B:3:0x0010, B:5:0x001e, B:7:0x0022, B:11:0x003c, B:14:0x0059, B:16:0x0064, B:18:0x0081, B:20:0x0087, B:22:0x008c, B:24:0x0091, B:60:0x006e, B:62:0x0079, B:64:0x00ef, B:65:0x00f6), top: B:2:0x0010 }] */
        /* JADX WARN: Removed duplicated region for block: B:53:0x011a  */
        /* JADX WARN: Removed duplicated region for block: B:55:? A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final n2.C2215b e(android.content.Context r12) {
            /*
                Method dump skipped, instructions count: 286
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: n2.C2215b.a.e(android.content.Context):n2.b");
        }

        public final boolean h(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            C2215b e5 = e(context);
            return e5 != null && e5.k();
        }

        private a() {
        }
    }

    /* renamed from: n2.b$b, reason: collision with other inner class name */
    private static final class C0236b implements IInterface {

        /* renamed from: h, reason: collision with root package name */
        public static final a f22476h = new a(null);

        /* renamed from: g, reason: collision with root package name */
        private final IBinder f22477g;

        /* renamed from: n2.b$b$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private a() {
            }
        }

        public C0236b(IBinder iBinder) {
            Intrinsics.checkNotNullParameter(iBinder, "binder");
            this.f22477g = iBinder;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.f22477g;
        }

        public final String f() {
            Parcel obtain = Parcel.obtain();
            Intrinsics.checkNotNullExpressionValue(obtain, "obtain(...)");
            Parcel obtain2 = Parcel.obtain();
            Intrinsics.checkNotNullExpressionValue(obtain2, "obtain(...)");
            try {
                obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.f22477g.transact(1, obtain, obtain2, 0);
                obtain2.readException();
                return obtain2.readString();
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }

        public final boolean g() {
            Parcel obtain = Parcel.obtain();
            Intrinsics.checkNotNullExpressionValue(obtain, "obtain(...)");
            Parcel obtain2 = Parcel.obtain();
            Intrinsics.checkNotNullExpressionValue(obtain2, "obtain(...)");
            try {
                obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                obtain.writeInt(1);
                this.f22477g.transact(2, obtain, obtain2, 0);
                obtain2.readException();
                return obtain2.readInt() != 0;
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }
    }

    public final String h() {
        if (com.facebook.e.F() && com.facebook.e.k()) {
            return this.f22471a;
        }
        return null;
    }

    public final String i() {
        return this.f22474d;
    }

    public final String j() {
        return this.f22473c;
    }

    public final boolean k() {
        return this.f22475e;
    }

    /* renamed from: n2.b$c */
    private static final class c implements ServiceConnection {

        /* renamed from: a, reason: collision with root package name */
        private final AtomicBoolean f22478a = new AtomicBoolean(false);

        /* renamed from: b, reason: collision with root package name */
        private final BlockingQueue f22479b = new LinkedBlockingDeque();

        public final IBinder a() {
            if (this.f22478a.compareAndSet(true, true)) {
                throw new IllegalStateException("Binder already consumed");
            }
            Object take = this.f22479b.take();
            Intrinsics.checkNotNullExpressionValue(take, "take(...)");
            return (IBinder) take;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder != null) {
                try {
                    this.f22479b.put(iBinder);
                } catch (InterruptedException unused) {
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }
}
