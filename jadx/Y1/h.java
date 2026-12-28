package Y1;

import android.content.Context;
import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class h {

    /* renamed from: u, reason: collision with root package name */
    private static h f3535u;

    /* renamed from: a, reason: collision with root package name */
    private final Context f3539a;

    /* renamed from: b, reason: collision with root package name */
    private final Object f3540b;

    /* renamed from: c, reason: collision with root package name */
    private final Class f3541c;

    /* renamed from: d, reason: collision with root package name */
    private final Class f3542d;

    /* renamed from: e, reason: collision with root package name */
    private final Class f3543e;

    /* renamed from: f, reason: collision with root package name */
    private final Class f3544f;

    /* renamed from: g, reason: collision with root package name */
    private final Class f3545g;

    /* renamed from: h, reason: collision with root package name */
    private final Class f3546h;

    /* renamed from: i, reason: collision with root package name */
    private final Class f3547i;

    /* renamed from: j, reason: collision with root package name */
    private final Method f3548j;

    /* renamed from: k, reason: collision with root package name */
    private final Method f3549k;

    /* renamed from: l, reason: collision with root package name */
    private final Method f3550l;

    /* renamed from: m, reason: collision with root package name */
    private final Method f3551m;

    /* renamed from: n, reason: collision with root package name */
    private final Method f3552n;

    /* renamed from: o, reason: collision with root package name */
    private final Method f3553o;

    /* renamed from: p, reason: collision with root package name */
    private final Method f3554p;

    /* renamed from: q, reason: collision with root package name */
    private final l f3555q;

    /* renamed from: r, reason: collision with root package name */
    private final Set f3556r;

    /* renamed from: s, reason: collision with root package name */
    public static final b f3533s = new b(null);

    /* renamed from: t, reason: collision with root package name */
    private static final AtomicBoolean f3534t = new AtomicBoolean(false);

    /* renamed from: v, reason: collision with root package name */
    private static final AtomicBoolean f3536v = new AtomicBoolean(false);

    /* renamed from: w, reason: collision with root package name */
    private static final Map f3537w = new ConcurrentHashMap();

    /* renamed from: x, reason: collision with root package name */
    private static final Map f3538x = new ConcurrentHashMap();

    public static final class a implements InvocationHandler {
        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            Intrinsics.checkNotNullParameter(obj, "proxy");
            Intrinsics.checkNotNullParameter(method, "m");
            if (Intrinsics.a(method.getName(), "onBillingSetupFinished")) {
                h.f3533s.f().set(true);
            } else {
                String name = method.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                if (StringsKt.x(name, "onBillingServiceDisconnected", false, 2, (Object) null)) {
                    h.f3533s.f().set(false);
                }
            }
            return null;
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Object a(Context context, Class cls) {
            Object e5;
            Object e6;
            Object e7;
            Class a5 = m.a("com.android.billingclient.api.BillingClient$Builder");
            Class a6 = m.a("com.android.billingclient.api.PurchasesUpdatedListener");
            if (a5 != null && a6 != null) {
                Method d5 = m.d(cls, "newBuilder", Context.class);
                Method d6 = m.d(a5, "enablePendingPurchases", new Class[0]);
                Method d7 = m.d(a5, "setListener", a6);
                Method d8 = m.d(a5, "build", new Class[0]);
                if (d5 == null || d6 == null || d7 == null || d8 == null || (e5 = m.e(cls, d5, null, context)) == null || (e6 = m.e(a5, d7, e5, Proxy.newProxyInstance(a6.getClassLoader(), new Class[]{a6}, new d()))) == null || (e7 = m.e(a5, d6, e6, new Object[0])) == null) {
                    return null;
                }
                return m.e(a5, d8, e7, new Object[0]);
            }
            return null;
        }

        private final void b(Context context) {
            l b5 = l.f3573g.b();
            if (b5 != null) {
                Class a5 = m.a("com.android.billingclient.api.BillingClient");
                Class a6 = m.a("com.android.billingclient.api.Purchase");
                Class a7 = m.a("com.android.billingclient.api.Purchase$PurchasesResult");
                Class a8 = m.a("com.android.billingclient.api.SkuDetails");
                Class a9 = m.a("com.android.billingclient.api.PurchaseHistoryRecord");
                Class a10 = m.a("com.android.billingclient.api.SkuDetailsResponseListener");
                Class a11 = m.a("com.android.billingclient.api.PurchaseHistoryResponseListener");
                if (a5 != null && a7 != null && a6 != null && a8 != null && a10 != null && a9 != null && a11 != null) {
                    Method d5 = m.d(a5, "queryPurchases", String.class);
                    Method d6 = m.d(a7, "getPurchasesList", new Class[0]);
                    Method d7 = m.d(a6, "getOriginalJson", new Class[0]);
                    Method d8 = m.d(a8, "getOriginalJson", new Class[0]);
                    Method d9 = m.d(a9, "getOriginalJson", new Class[0]);
                    Method d10 = m.d(a5, "querySkuDetailsAsync", b5.e(), a10);
                    Method d11 = m.d(a5, "queryPurchaseHistoryAsync", String.class, a11);
                    if (d5 != null && d6 != null && d7 != null && d8 != null && d9 != null && d10 != null && d11 != null) {
                        Object a12 = a(context, a5);
                        if (a12 == null) {
                            return;
                        }
                        h.f3535u = new h(context, a12, a5, a7, a6, a8, a9, a10, a11, d5, d6, d7, d8, d9, d10, d11, b5, null);
                        h hVar = h.f3535u;
                        Intrinsics.d(hVar, "null cannot be cast to non-null type com.facebook.appevents.iap.InAppPurchaseBillingClientWrapper");
                        hVar.t();
                    }
                }
            }
        }

        public final synchronized h c(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (h.f3534t.get()) {
                return h.f3535u;
            }
            b(context);
            h.f3534t.set(true);
            return h.f3535u;
        }

        public final Map d() {
            return h.f3537w;
        }

        public final Map e() {
            return h.f3538x;
        }

        public final AtomicBoolean f() {
            return h.f3536v;
        }

        private b() {
        }
    }

    public final class c implements InvocationHandler {

        /* renamed from: a, reason: collision with root package name */
        private Runnable f3557a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ h f3558b;

        public c(h hVar, Runnable runnable) {
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            this.f3558b = hVar;
            this.f3557a = runnable;
        }

        private final void a(List list) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                try {
                    Object e5 = m.e(this.f3558b.f3545g, this.f3558b.f3552n, it.next(), new Object[0]);
                    String str = e5 instanceof String ? (String) e5 : null;
                    if (str != null) {
                        JSONObject jSONObject = new JSONObject(str);
                        jSONObject.put("packageName", this.f3558b.f3539a.getPackageName());
                        if (jSONObject.has("productId")) {
                            String string = jSONObject.getString("productId");
                            this.f3558b.f3556r.add(string);
                            Map d5 = h.f3533s.d();
                            Intrinsics.c(string);
                            d5.put(string, jSONObject);
                        }
                    }
                } catch (Exception unused) {
                }
            }
            this.f3557a.run();
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            Intrinsics.checkNotNullParameter(obj, "proxy");
            Intrinsics.checkNotNullParameter(method, "method");
            if (Intrinsics.a(method.getName(), "onPurchaseHistoryResponse")) {
                Object obj2 = objArr != null ? objArr[1] : null;
                if (obj2 != null && (obj2 instanceof List)) {
                    a((List) obj2);
                }
            }
            return null;
        }
    }

    public static final class d implements InvocationHandler {
        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            Intrinsics.checkNotNullParameter(obj, "proxy");
            Intrinsics.checkNotNullParameter(method, "m");
            return null;
        }
    }

    public final class e implements InvocationHandler {

        /* renamed from: a, reason: collision with root package name */
        private Runnable f3559a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ h f3560b;

        public e(h hVar, Runnable runnable) {
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            this.f3560b = hVar;
            this.f3559a = runnable;
        }

        public final void a(List list) {
            Intrinsics.checkNotNullParameter(list, "skuDetailsObjectList");
            Iterator it = list.iterator();
            while (it.hasNext()) {
                try {
                    Object e5 = m.e(this.f3560b.f3544f, this.f3560b.f3551m, it.next(), new Object[0]);
                    String str = e5 instanceof String ? (String) e5 : null;
                    if (str != null) {
                        JSONObject jSONObject = new JSONObject(str);
                        if (jSONObject.has("productId")) {
                            String string = jSONObject.getString("productId");
                            Map e6 = h.f3533s.e();
                            Intrinsics.c(string);
                            e6.put(string, jSONObject);
                        }
                    }
                } catch (Exception unused) {
                }
            }
            this.f3559a.run();
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            Intrinsics.checkNotNullParameter(obj, "proxy");
            Intrinsics.checkNotNullParameter(method, "m");
            if (Intrinsics.a(method.getName(), "onSkuDetailsResponse")) {
                Object obj2 = objArr != null ? objArr[1] : null;
                if (obj2 != null && (obj2 instanceof List)) {
                    a((List) obj2);
                }
            }
            return null;
        }
    }

    public /* synthetic */ h(Context context, Object obj, Class cls, Class cls2, Class cls3, Class cls4, Class cls5, Class cls6, Class cls7, Method method, Method method2, Method method3, Method method4, Method method5, Method method6, Method method7, l lVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, obj, cls, cls2, cls3, cls4, cls5, cls6, cls7, method, method2, method3, method4, method5, method6, method7, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(h hVar, Runnable runnable) {
        Intrinsics.checkNotNullParameter(hVar, "this$0");
        Intrinsics.checkNotNullParameter(runnable, "$queryPurchaseHistoryRunnable");
        hVar.s("inapp", new ArrayList(hVar.f3556r), runnable);
    }

    private final void r(String str, Runnable runnable) {
        m.e(this.f3541c, this.f3554p, this.f3540b, str, Proxy.newProxyInstance(this.f3547i.getClassLoader(), new Class[]{this.f3547i}, new c(this, runnable)));
    }

    private final void s(String str, List list, Runnable runnable) {
        Object newProxyInstance = Proxy.newProxyInstance(this.f3546h.getClassLoader(), new Class[]{this.f3546h}, new e(this, runnable));
        m.e(this.f3541c, this.f3553o, this.f3540b, this.f3555q.d(str, list), newProxyInstance);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t() {
        Method d5;
        Class a5 = m.a("com.android.billingclient.api.BillingClientStateListener");
        if (a5 == null || (d5 = m.d(this.f3541c, "startConnection", a5)) == null) {
            return;
        }
        m.e(this.f3541c, d5, this.f3540b, Proxy.newProxyInstance(a5.getClassLoader(), new Class[]{a5}, new a()));
    }

    public final void o(String str, Runnable runnable) {
        Intrinsics.checkNotNullParameter(str, "skuType");
        Intrinsics.checkNotNullParameter(runnable, "querySkuRunnable");
        Object e5 = m.e(this.f3542d, this.f3549k, m.e(this.f3541c, this.f3548j, this.f3540b, "inapp"), new Object[0]);
        List list = e5 instanceof List ? (List) e5 : null;
        if (list == null) {
            return;
        }
        try {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Object e6 = m.e(this.f3543e, this.f3550l, it.next(), new Object[0]);
                String str2 = e6 instanceof String ? (String) e6 : null;
                if (str2 != null) {
                    JSONObject jSONObject = new JSONObject(str2);
                    if (jSONObject.has("productId")) {
                        String string = jSONObject.getString("productId");
                        arrayList.add(string);
                        Map map = f3537w;
                        Intrinsics.c(string);
                        map.put(string, jSONObject);
                    }
                }
            }
            s(str, arrayList, runnable);
        } catch (JSONException unused) {
        }
    }

    public final void p(String str, final Runnable runnable) {
        Intrinsics.checkNotNullParameter(str, "skuType");
        Intrinsics.checkNotNullParameter(runnable, "queryPurchaseHistoryRunnable");
        r(str, new Runnable() { // from class: Y1.g
            @Override // java.lang.Runnable
            public final void run() {
                h.q(h.this, runnable);
            }
        });
    }

    private h(Context context, Object obj, Class cls, Class cls2, Class cls3, Class cls4, Class cls5, Class cls6, Class cls7, Method method, Method method2, Method method3, Method method4, Method method5, Method method6, Method method7, l lVar) {
        this.f3539a = context;
        this.f3540b = obj;
        this.f3541c = cls;
        this.f3542d = cls2;
        this.f3543e = cls3;
        this.f3544f = cls4;
        this.f3545g = cls5;
        this.f3546h = cls6;
        this.f3547i = cls7;
        this.f3548j = method;
        this.f3549k = method2;
        this.f3550l = method3;
        this.f3551m = method4;
        this.f3552n = method5;
        this.f3553o = method6;
        this.f3554p = method7;
        this.f3555q = lVar;
        this.f3556r = new CopyOnWriteArraySet();
    }
}
