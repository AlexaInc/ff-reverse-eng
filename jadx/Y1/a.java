package Y1;

import Y1.a;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f3521a = new a();

    /* renamed from: b, reason: collision with root package name */
    private static final String f3522b = a.class.getCanonicalName();

    /* renamed from: c, reason: collision with root package name */
    private static final AtomicBoolean f3523c = new AtomicBoolean(false);

    /* renamed from: d, reason: collision with root package name */
    private static Boolean f3524d;

    /* renamed from: e, reason: collision with root package name */
    private static Boolean f3525e;

    /* renamed from: f, reason: collision with root package name */
    private static ServiceConnection f3526f;

    /* renamed from: g, reason: collision with root package name */
    private static Application.ActivityLifecycleCallbacks f3527g;

    /* renamed from: h, reason: collision with root package name */
    private static Intent f3528h;

    /* renamed from: i, reason: collision with root package name */
    private static Object f3529i;

    /* renamed from: Y1.a$a, reason: collision with other inner class name */
    public static final class ServiceConnectionC0072a implements ServiceConnection {
        ServiceConnectionC0072a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Intrinsics.checkNotNullParameter(componentName, "name");
            Intrinsics.checkNotNullParameter(iBinder, "service");
            a aVar = a.f3521a;
            a.f3529i = i.a(com.facebook.e.l(), iBinder);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            Intrinsics.checkNotNullParameter(componentName, "name");
        }
    }

    public static final class b implements Application.ActivityLifecycleCallbacks {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c() {
            Context l5 = com.facebook.e.l();
            ArrayList i5 = i.i(l5, a.f3529i);
            a aVar = a.f3521a;
            aVar.f(l5, i5, false);
            aVar.f(l5, i.j(l5, a.f3529i), true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void d() {
            Context l5 = com.facebook.e.l();
            ArrayList i5 = i.i(l5, a.f3529i);
            if (i5.isEmpty()) {
                i5 = i.g(l5, a.f3529i);
            }
            a.f3521a.f(l5, i5, false);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            try {
                com.facebook.e.t().execute(new Runnable() { // from class: Y1.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        a.b.c();
                    }
                });
            } catch (Exception unused) {
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(bundle, "outState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            try {
                if (Intrinsics.a(a.f3525e, Boolean.TRUE) && Intrinsics.a(activity.getLocalClassName(), "com.android.billingclient.api.ProxyBillingActivity")) {
                    com.facebook.e.t().execute(new Runnable() { // from class: Y1.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            a.b.d();
                        }
                    });
                }
            } catch (Exception unused) {
            }
        }
    }

    private a() {
    }

    private final void e() {
        if (f3524d != null) {
            return;
        }
        Boolean valueOf = Boolean.valueOf(m.a("com.android.vending.billing.IInAppBillingService$Stub") != null);
        f3524d = valueOf;
        if (Intrinsics.a(valueOf, Boolean.FALSE)) {
            return;
        }
        f3525e = Boolean.valueOf(m.a("com.android.billingclient.api.ProxyBillingActivity") != null);
        i.b();
        Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND").setPackage(GoogleApiAvailabilityLight.GOOGLE_PLAY_STORE_PACKAGE);
        Intrinsics.checkNotNullExpressionValue(intent, "setPackage(...)");
        f3528h = intent;
        f3526f = new ServiceConnectionC0072a();
        f3527g = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(Context context, ArrayList arrayList, boolean z5) {
        if (arrayList.isEmpty()) {
            return;
        }
        HashMap hashMap = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            String str = (String) obj;
            try {
                String string = new JSONObject(str).getString("productId");
                Intrinsics.c(string);
                Intrinsics.c(str);
                hashMap.put(string, str);
                arrayList2.add(string);
            } catch (JSONException e5) {
                Log.e(f3522b, "Error parsing in-app purchase data.", e5);
            }
        }
        for (Map.Entry entry : i.k(context, arrayList2, f3529i, z5).entrySet()) {
            String str2 = (String) entry.getKey();
            String str3 = (String) entry.getValue();
            String str4 = (String) hashMap.get(str2);
            if (str4 != null) {
                a2.i.f(str4, str3, z5);
            }
        }
    }

    public static final void g() {
        a aVar = f3521a;
        aVar.e();
        if (!Intrinsics.a(f3524d, Boolean.FALSE) && a2.i.c()) {
            aVar.h();
        }
    }

    private final void h() {
        if (f3523c.compareAndSet(false, true)) {
            Context l5 = com.facebook.e.l();
            if (l5 instanceof Application) {
                Application application = (Application) l5;
                Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = f3527g;
                ServiceConnection serviceConnection = null;
                if (activityLifecycleCallbacks == null) {
                    Intrinsics.q("callbacks");
                    activityLifecycleCallbacks = null;
                }
                application.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
                Intent intent = f3528h;
                if (intent == null) {
                    Intrinsics.q("intent");
                    intent = null;
                }
                ServiceConnection serviceConnection2 = f3526f;
                if (serviceConnection2 == null) {
                    Intrinsics.q("serviceConnection");
                } else {
                    serviceConnection = serviceConnection2;
                }
                l5.bindService(intent, serviceConnection, 1);
            }
        }
    }
}
