package com.beetalk.sdk.helper;

import android.app.Activity;
import android.app.Application;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import androidx.browser.customtabs.d;
import com.beetalk.sdk.X;
import g.AbstractActivityC1498j;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class r {

    /* renamed from: c, reason: collision with root package name */
    public static final a f10300c = new a(null);

    /* renamed from: d, reason: collision with root package name */
    private static int f10301d = 2;

    /* renamed from: a, reason: collision with root package name */
    private final Activity f10302a;

    /* renamed from: b, reason: collision with root package name */
    private c f10303b;

    @Metadata
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String b(Context context) {
            String d5 = androidx.browser.customtabs.c.d(context, null);
            return d5 == null ? c(context) : d5;
        }

        private final String c(Context context) {
            Object obj;
            ActivityInfo activityInfo;
            try {
                PackageManager packageManager = context.getPackageManager();
                Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
                Intent data = new Intent().setAction("android.intent.action.VIEW").addCategory("android.intent.category.BROWSABLE").setData(Uri.fromParts("http", "", null));
                Intrinsics.checkNotNullExpressionValue(data, "setData(...)");
                List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(data, 0);
                Intrinsics.checkNotNullExpressionValue(queryIntentActivities, "queryIntentActivities(...)");
                Iterator<T> it = queryIntentActivities.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    Intent intent = new Intent();
                    intent.setAction("android.support.customtabs.action.CustomTabsService");
                    intent.setPackage(((ResolveInfo) obj).activityInfo.packageName);
                    if (packageManager.resolveService(intent, 0) != null) {
                        break;
                    }
                }
                ResolveInfo resolveInfo = (ResolveInfo) obj;
                if (resolveInfo != null && (activityInfo = resolveInfo.activityInfo) != null) {
                    return activityInfo.packageName;
                }
            } catch (Exception unused) {
            }
            return null;
        }

        public final boolean d(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return b(context) != null;
        }

        private a() {
        }
    }

    @Target({ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE})
    @Metadata
    @Retention(RetentionPolicy.SOURCE)
    private @interface b {
    }

    @Metadata
    public interface c {

        @Metadata
        public static final class a {
            public static void a(c cVar) {
            }
        }

        void a();

        void b(com.garena.pay.android.l lVar);

        void c(String str);

        void onCanceled();
    }

    @Metadata
    public static final class d extends H {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractActivityC1498j f10304a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ r f10305b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Application f10306c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ V.a f10307d;

        d(AbstractActivityC1498j abstractActivityC1498j, r rVar, Application application, V.a aVar) {
            this.f10304a = abstractActivityC1498j;
            this.f10305b = rVar;
            this.f10306c = application;
            this.f10307d = aVar;
        }

        @Override // com.beetalk.sdk.helper.H, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (Intrinsics.a(activity, this.f10304a)) {
                this.f10306c.unregisterActivityLifecycleCallbacks(this);
                this.f10304a.a0(this.f10307d);
            }
        }

        @Override // com.beetalk.sdk.helper.H, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (Intrinsics.a(activity, this.f10304a) && r.f10301d == 0) {
                r.f10301d = 1;
            }
        }

        @Override // com.beetalk.sdk.helper.H, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (Intrinsics.a(activity, this.f10304a) && r.f10301d == 1) {
                c cVar = this.f10305b.f10303b;
                if (cVar != null) {
                    cVar.onCanceled();
                }
                r.f10301d = 2;
            }
        }
    }

    public r(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f10302a = activity;
    }

    private final V.a e() {
        return new V.a() { // from class: com.beetalk.sdk.helper.q
            @Override // V.a
            public final void accept(Object obj) {
                r.f(r.this, (Intent) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(r rVar, Intent intent) {
        Intrinsics.checkNotNullParameter(rVar, "this$0");
        Intrinsics.checkNotNullParameter(intent, "intent");
        String action = intent.getAction();
        Uri data = intent.getData();
        if (!Intrinsics.a("android.intent.action.VIEW", action) || data == null) {
            return;
        }
        f10301d = 3;
        c cVar = rVar.f10303b;
        if (cVar != null) {
            String uri = data.toString();
            Intrinsics.checkNotNullExpressionValue(uri, "toString(...)");
            cVar.c(uri);
        }
    }

    private final d.C0085d g() {
        d.C0085d d5 = new d.C0085d().k(2).e(false).g(false).d(false);
        Intrinsics.checkNotNullExpressionValue(d5, "setBackgroundInteractionEnabled(...)");
        return d5;
    }

    public static /* synthetic */ void j(r rVar, String str, d.C0085d c0085d, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            c0085d = rVar.g();
        }
        rVar.i(str, c0085d);
    }

    private final void k(AbstractActivityC1498j abstractActivityC1498j, V.a aVar) {
        Context M5 = X.M();
        Application application = M5 instanceof Application ? (Application) M5 : null;
        if (application == null) {
            return;
        }
        application.registerActivityLifecycleCallbacks(new d(abstractActivityC1498j, this, application, aVar));
    }

    private final void l(AbstractActivityC1498j abstractActivityC1498j) {
        V.a e5 = e();
        abstractActivityC1498j.Q(e5);
        k(abstractActivityC1498j, e5);
    }

    public final void h(String str) {
        Intrinsics.checkNotNullParameter(str, "url");
        j(this, str, null, 2, null);
    }

    public final void i(String str, d.C0085d c0085d) {
        androidx.browser.customtabs.d b5;
        c cVar;
        Intrinsics.checkNotNullParameter(str, "url");
        String b6 = f10300c.b(this.f10302a);
        if (b6 == null) {
            c cVar2 = this.f10303b;
            if (cVar2 != null) {
                cVar2.b(com.garena.pay.android.l.UNSUPPORTED_API);
            }
            f10301d = 2;
            return;
        }
        if (c0085d != null) {
            try {
                b5 = c0085d.b();
                if (b5 == null) {
                }
                Intrinsics.c(b5);
                b5.f5380a.setPackage(b6);
                b5.a(this.f10302a, Uri.parse(str));
                f10301d = 0;
            } catch (ActivityNotFoundException unused) {
                c cVar3 = this.f10303b;
                if (cVar3 != null) {
                    cVar3.b(com.garena.pay.android.l.CANNOT_START_ACTIVITY);
                }
                f10301d = 2;
            }
            if (f10301d == 0 || (cVar = this.f10303b) == null) {
            }
            cVar.a();
            return;
        }
        b5 = new d.C0085d().b();
        Intrinsics.c(b5);
        b5.f5380a.setPackage(b6);
        b5.a(this.f10302a, Uri.parse(str));
        f10301d = 0;
        if (f10301d == 0) {
        }
    }

    public final void m(c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "listener");
        this.f10303b = cVar;
        Activity activity = this.f10302a;
        AbstractActivityC1498j abstractActivityC1498j = activity instanceof AbstractActivityC1498j ? (AbstractActivityC1498j) activity : null;
        if (abstractActivityC1498j != null) {
            l(abstractActivityC1498j);
        }
    }
}
