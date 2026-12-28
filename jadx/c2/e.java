package c2;

import a2.g;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import n2.C2229p;
import n2.W;
import x2.InterfaceC2453a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f9347a = new e();

    /* renamed from: b, reason: collision with root package name */
    private static final String f9348b = e.class.getSimpleName();

    /* renamed from: c, reason: collision with root package name */
    private static Boolean f9349c;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class a {

        /* renamed from: b, reason: collision with root package name */
        public static final a f9350b = new a("MOBILE_APP_INSTALL", 0, "MOBILE_APP_INSTALL");

        /* renamed from: c, reason: collision with root package name */
        public static final a f9351c = new a("CUSTOM_APP_EVENTS", 1, "CUSTOM_APP_EVENTS");

        /* renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ a[] f9352d;

        /* renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ y7.a f9353e;

        /* renamed from: a, reason: collision with root package name */
        private final String f9354a;

        static {
            a[] a5 = a();
            f9352d = a5;
            f9353e = y7.b.a(a5);
        }

        private a(String str, int i5, String str2) {
            this.f9354a = str2;
        }

        private static final /* synthetic */ a[] a() {
            return new a[]{f9350b, f9351c};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f9352d.clone();
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f9354a;
        }
    }

    private static final class b implements ServiceConnection {

        /* renamed from: a, reason: collision with root package name */
        private final CountDownLatch f9355a = new CountDownLatch(1);

        /* renamed from: b, reason: collision with root package name */
        private IBinder f9356b;

        public final IBinder a() {
            this.f9355a.await(5L, TimeUnit.SECONDS);
            return this.f9356b;
        }

        @Override // android.content.ServiceConnection
        public void onNullBinding(ComponentName componentName) {
            Intrinsics.checkNotNullParameter(componentName, "name");
            this.f9355a.countDown();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Intrinsics.checkNotNullParameter(componentName, "name");
            Intrinsics.checkNotNullParameter(iBinder, "serviceBinder");
            this.f9356b = iBinder;
            this.f9355a.countDown();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            Intrinsics.checkNotNullParameter(componentName, "name");
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        public static final c f9357a = new c("OPERATION_SUCCESS", 0);

        /* renamed from: b, reason: collision with root package name */
        public static final c f9358b = new c("SERVICE_NOT_AVAILABLE", 1);

        /* renamed from: c, reason: collision with root package name */
        public static final c f9359c = new c("SERVICE_ERROR", 2);

        /* renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ c[] f9360d;

        /* renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ y7.a f9361e;

        static {
            c[] a5 = a();
            f9360d = a5;
            f9361e = y7.b.a(a5);
        }

        private c(String str, int i5) {
        }

        private static final /* synthetic */ c[] a() {
            return new c[]{f9357a, f9358b, f9359c};
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) f9360d.clone();
        }
    }

    private e() {
    }

    private final Intent a(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            return null;
        }
        Intent intent = new Intent("ReceiverService");
        intent.setPackage("com.facebook.katana");
        if (packageManager.resolveService(intent, 0) != null && C2229p.a(context, "com.facebook.katana")) {
            return intent;
        }
        Intent intent2 = new Intent("ReceiverService");
        intent2.setPackage("com.facebook.wakizashi");
        if (packageManager.resolveService(intent2, 0) == null || !C2229p.a(context, "com.facebook.wakizashi")) {
            return null;
        }
        return intent2;
    }

    public static final boolean b() {
        if (f9349c == null) {
            f9349c = Boolean.valueOf(f9347a.a(com.facebook.e.l()) != null);
        }
        Boolean bool = f9349c;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final c c(String str, List list) {
        Intrinsics.checkNotNullParameter(str, "applicationId");
        Intrinsics.checkNotNullParameter(list, "appEvents");
        return f9347a.d(a.f9351c, str, list);
    }

    private final c d(a aVar, String str, List list) {
        c cVar;
        String str2;
        c cVar2 = c.f9358b;
        g.b();
        Context l5 = com.facebook.e.l();
        Intent a5 = a(l5);
        if (a5 == null) {
            return cVar2;
        }
        b bVar = new b();
        try {
            if (!l5.bindService(a5, bVar, 1)) {
                return c.f9359c;
            }
            try {
                try {
                    IBinder a6 = bVar.a();
                    if (a6 != null) {
                        InterfaceC2453a f5 = InterfaceC2453a.AbstractBinderC0261a.f(a6);
                        Bundle a7 = d.a(aVar, str, list);
                        if (a7 != null) {
                            f5.z(a7);
                            W.k0(f9348b, "Successfully sent events to the remote service: " + a7);
                        }
                        cVar2 = c.f9357a;
                    }
                    l5.unbindService(bVar);
                    W.k0(f9348b, "Unbound from the remote service");
                    return cVar2;
                } catch (RemoteException e5) {
                    cVar = c.f9359c;
                    str2 = f9348b;
                    W.j0(str2, e5);
                    l5.unbindService(bVar);
                    W.k0(str2, "Unbound from the remote service");
                    return cVar;
                }
            } catch (InterruptedException e6) {
                cVar = c.f9359c;
                str2 = f9348b;
                W.j0(str2, e6);
                l5.unbindService(bVar);
                W.k0(str2, "Unbound from the remote service");
                return cVar;
            }
        } catch (Throwable th) {
            l5.unbindService(bVar);
            W.k0(f9348b, "Unbound from the remote service");
            throw th;
        }
    }

    public static final c e(String str) {
        Intrinsics.checkNotNullParameter(str, "applicationId");
        return f9347a.d(a.f9350b, str, CollectionsKt.k());
    }
}
