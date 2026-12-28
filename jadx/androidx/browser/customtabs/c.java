package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import e.InterfaceC1460a;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    private final e.b f5340a;

    /* renamed from: b, reason: collision with root package name */
    private final ComponentName f5341b;

    /* renamed from: c, reason: collision with root package name */
    private final Context f5342c;

    class a extends e {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f5343a;

        a(Context context) {
            this.f5343a = context;
        }

        @Override // androidx.browser.customtabs.e
        public final void onCustomTabsServiceConnected(ComponentName componentName, c cVar) {
            cVar.h(0L);
            this.f5343a.unbindService(this);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    class b extends InterfaceC1460a.AbstractBinderC0199a {

        /* renamed from: g, reason: collision with root package name */
        private Handler f5344g = new Handler(Looper.getMainLooper());

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ androidx.browser.customtabs.b f5345h;

        class a implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ Bundle f5347a;

            a(Bundle bundle) {
                this.f5347a = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.f5345h.onUnminimized(this.f5347a);
            }
        }

        /* renamed from: androidx.browser.customtabs.c$b$b, reason: collision with other inner class name */
        class RunnableC0083b implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f5349a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ Bundle f5350b;

            RunnableC0083b(int i5, Bundle bundle) {
                this.f5349a = i5;
                this.f5350b = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.f5345h.onNavigationEvent(this.f5349a, this.f5350b);
            }
        }

        /* renamed from: androidx.browser.customtabs.c$b$c, reason: collision with other inner class name */
        class RunnableC0084c implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f5352a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ Bundle f5353b;

            RunnableC0084c(String str, Bundle bundle) {
                this.f5352a = str;
                this.f5353b = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.f5345h.extraCallback(this.f5352a, this.f5353b);
            }
        }

        class d implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ Bundle f5355a;

            d(Bundle bundle) {
                this.f5355a = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.f5345h.onMessageChannelReady(this.f5355a);
            }
        }

        class e implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f5357a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ Bundle f5358b;

            e(String str, Bundle bundle) {
                this.f5357a = str;
                this.f5358b = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.f5345h.onPostMessage(this.f5357a, this.f5358b);
            }
        }

        class f implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f5360a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ Uri f5361b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ boolean f5362c;

            /* renamed from: d, reason: collision with root package name */
            final /* synthetic */ Bundle f5363d;

            f(int i5, Uri uri, boolean z5, Bundle bundle) {
                this.f5360a = i5;
                this.f5361b = uri;
                this.f5362c = z5;
                this.f5363d = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.f5345h.onRelationshipValidationResult(this.f5360a, this.f5361b, this.f5362c, this.f5363d);
            }
        }

        class g implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f5365a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f5366b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ Bundle f5367c;

            g(int i5, int i6, Bundle bundle) {
                this.f5365a = i5;
                this.f5366b = i6;
                this.f5367c = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.f5345h.onActivityResized(this.f5365a, this.f5366b, this.f5367c);
            }
        }

        class h implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ Bundle f5369a;

            h(Bundle bundle) {
                this.f5369a = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.f5345h.onWarmupCompleted(this.f5369a);
            }
        }

        class i implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f5371a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f5372b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ int f5373c;

            /* renamed from: d, reason: collision with root package name */
            final /* synthetic */ int f5374d;

            /* renamed from: e, reason: collision with root package name */
            final /* synthetic */ int f5375e;

            /* renamed from: f, reason: collision with root package name */
            final /* synthetic */ Bundle f5376f;

            i(int i5, int i6, int i7, int i8, int i9, Bundle bundle) {
                this.f5371a = i5;
                this.f5372b = i6;
                this.f5373c = i7;
                this.f5374d = i8;
                this.f5375e = i9;
                this.f5376f = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.f5345h.onActivityLayout(this.f5371a, this.f5372b, this.f5373c, this.f5374d, this.f5375e, this.f5376f);
            }
        }

        class j implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ Bundle f5378a;

            j(Bundle bundle) {
                this.f5378a = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.f5345h.onMinimized(this.f5378a);
            }
        }

        b(androidx.browser.customtabs.b bVar) {
            this.f5345h = bVar;
        }

        @Override // e.InterfaceC1460a
        public void D(int i5, int i6, int i7, int i8, int i9, Bundle bundle) {
            if (this.f5345h == null) {
                return;
            }
            this.f5344g.post(new i(i5, i6, i7, i8, i9, bundle));
        }

        @Override // e.InterfaceC1460a
        public void E0(int i5, int i6, Bundle bundle) {
            if (this.f5345h == null) {
                return;
            }
            this.f5344g.post(new g(i5, i6, bundle));
        }

        @Override // e.InterfaceC1460a
        public void M0(String str, Bundle bundle) {
            if (this.f5345h == null) {
                return;
            }
            this.f5344g.post(new RunnableC0084c(str, bundle));
        }

        @Override // e.InterfaceC1460a
        public void Q0(Bundle bundle) {
            if (this.f5345h == null) {
                return;
            }
            this.f5344g.post(new h(bundle));
        }

        @Override // e.InterfaceC1460a
        public void T0(int i5, Bundle bundle) {
            if (this.f5345h == null) {
                return;
            }
            this.f5344g.post(new RunnableC0083b(i5, bundle));
        }

        @Override // e.InterfaceC1460a
        public Bundle X(String str, Bundle bundle) {
            androidx.browser.customtabs.b bVar = this.f5345h;
            if (bVar == null) {
                return null;
            }
            return bVar.extraCallbackWithResult(str, bundle);
        }

        @Override // e.InterfaceC1460a
        public void m1(String str, Bundle bundle) {
            if (this.f5345h == null) {
                return;
            }
            this.f5344g.post(new e(str, bundle));
        }

        @Override // e.InterfaceC1460a
        public void n0(Bundle bundle) {
            if (this.f5345h == null) {
                return;
            }
            this.f5344g.post(new j(bundle));
        }

        @Override // e.InterfaceC1460a
        public void t0(Bundle bundle) {
            if (this.f5345h == null) {
                return;
            }
            this.f5344g.post(new a(bundle));
        }

        @Override // e.InterfaceC1460a
        public void t1(Bundle bundle) {
            if (this.f5345h == null) {
                return;
            }
            this.f5344g.post(new d(bundle));
        }

        @Override // e.InterfaceC1460a
        public void x1(int i5, Uri uri, boolean z5, Bundle bundle) {
            if (this.f5345h == null) {
                return;
            }
            this.f5344g.post(new f(i5, uri, z5, bundle));
        }
    }

    c(e.b bVar, ComponentName componentName, Context context) {
        this.f5340a = bVar;
        this.f5341b = componentName;
        this.f5342c = context;
    }

    public static boolean a(Context context, String str, e eVar) {
        eVar.setApplicationContext(context.getApplicationContext());
        Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
        if (!TextUtils.isEmpty(str)) {
            intent.setPackage(str);
        }
        return context.bindService(intent, eVar, 33);
    }

    public static boolean b(Context context, String str) {
        if (str == null) {
            return false;
        }
        Context applicationContext = context.getApplicationContext();
        try {
            return a(applicationContext, str, new a(applicationContext));
        } catch (SecurityException unused) {
            return false;
        }
    }

    private InterfaceC1460a.AbstractBinderC0199a c(androidx.browser.customtabs.b bVar) {
        return new b(bVar);
    }

    public static String d(Context context, List list) {
        return e(context, list, false);
    }

    public static String e(Context context, List list, boolean z5) {
        ResolveInfo resolveActivity;
        PackageManager packageManager = context.getPackageManager();
        List<String> arrayList = list == null ? new ArrayList() : list;
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("http://"));
        if (!z5 && (resolveActivity = packageManager.resolveActivity(intent, 0)) != null) {
            String str = resolveActivity.activityInfo.packageName;
            ArrayList arrayList2 = new ArrayList(arrayList.size() + 1);
            arrayList2.add(str);
            if (list != null) {
                arrayList2.addAll(list);
            }
            arrayList = arrayList2;
        }
        Intent intent2 = new Intent("android.support.customtabs.action.CustomTabsService");
        for (String str2 : arrayList) {
            intent2.setPackage(str2);
            if (packageManager.resolveService(intent2, 0) != null) {
                return str2;
            }
        }
        if (Build.VERSION.SDK_INT < 30) {
            return null;
        }
        Log.w("CustomTabsClient", "Unable to find any Custom Tabs packages, you may need to add a <queries> element to your manifest. See the docs for CustomTabsClient#getPackageName.");
        return null;
    }

    private f g(androidx.browser.customtabs.b bVar, PendingIntent pendingIntent) {
        boolean Z02;
        InterfaceC1460a.AbstractBinderC0199a c5 = c(bVar);
        try {
            if (pendingIntent != null) {
                Bundle bundle = new Bundle();
                bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
                Z02 = this.f5340a.g1(c5, bundle);
            } else {
                Z02 = this.f5340a.Z0(c5);
            }
            if (Z02) {
                return new f(this.f5340a, c5, this.f5341b, pendingIntent);
            }
            return null;
        } catch (RemoteException unused) {
            return null;
        }
    }

    public f f(androidx.browser.customtabs.b bVar) {
        return g(bVar, null);
    }

    public boolean h(long j5) {
        try {
            return this.f5340a.l0(j5);
        } catch (RemoteException unused) {
            return false;
        }
    }
}
