package n2;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.login.EnumC0784d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: n2.K, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2210K {

    /* renamed from: a, reason: collision with root package name */
    public static final C2210K f22413a;

    /* renamed from: b, reason: collision with root package name */
    private static final String f22414b;

    /* renamed from: c, reason: collision with root package name */
    private static final List f22415c;

    /* renamed from: d, reason: collision with root package name */
    private static final List f22416d;

    /* renamed from: e, reason: collision with root package name */
    private static final Map f22417e;

    /* renamed from: f, reason: collision with root package name */
    private static final AtomicBoolean f22418f;

    /* renamed from: g, reason: collision with root package name */
    private static final Integer[] f22419g;

    /* renamed from: n2.K$a */
    private static final class a extends e {
        @Override // n2.C2210K.e
        public /* bridge */ /* synthetic */ String c() {
            return (String) g();
        }

        @Override // n2.C2210K.e
        public String d() {
            return "com.facebook.arstudio.player";
        }

        public Void g() {
            return null;
        }
    }

    /* renamed from: n2.K$b */
    private static final class b extends e {
        @Override // n2.C2210K.e
        public String c() {
            return "com.instagram.platform.AppAuthorizeActivity";
        }

        @Override // n2.C2210K.e
        public String d() {
            return "com.instagram.android";
        }

        @Override // n2.C2210K.e
        public String e() {
            return "token,signed_request,graph_domain,granted_scopes";
        }
    }

    /* renamed from: n2.K$c */
    private static final class c extends e {
        private final boolean g() {
            return com.facebook.e.l().getApplicationInfo().targetSdkVersion >= 30;
        }

        @Override // n2.C2210K.e
        public String c() {
            return "com.facebook.katana.ProxyAuth";
        }

        @Override // n2.C2210K.e
        public String d() {
            return "com.facebook.katana";
        }

        @Override // n2.C2210K.e
        public void f() {
            if (g()) {
                Log.w(C2210K.f22414b, "Apps that target Android API 30+ (Android 11+) cannot call Facebook native apps unless the package visibility needs are declared. Please follow https://developers.facebook.com/docs/android/troubleshooting/#faq_267321845055988 to make the declaration.");
            }
        }
    }

    /* renamed from: n2.K$d */
    private static final class d extends e {
        @Override // n2.C2210K.e
        public /* bridge */ /* synthetic */ String c() {
            return (String) g();
        }

        @Override // n2.C2210K.e
        public String d() {
            return "com.facebook.orca";
        }

        public Void g() {
            return null;
        }
    }

    /* renamed from: n2.K$f */
    public static final class f {

        /* renamed from: c, reason: collision with root package name */
        public static final a f22421c = new a(null);

        /* renamed from: a, reason: collision with root package name */
        private e f22422a;

        /* renamed from: b, reason: collision with root package name */
        private int f22423b;

        /* renamed from: n2.K$f$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final f a(e eVar, int i5) {
                f fVar = new f(null);
                fVar.f22422a = eVar;
                fVar.f22423b = i5;
                return fVar;
            }

            public final f b() {
                f fVar = new f(null);
                fVar.f22423b = -1;
                return fVar;
            }

            private a() {
            }
        }

        public /* synthetic */ f(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final e c() {
            return this.f22422a;
        }

        public final int d() {
            return this.f22423b;
        }

        private f() {
        }
    }

    /* renamed from: n2.K$g */
    private static final class g extends e {
        @Override // n2.C2210K.e
        public String c() {
            return "com.facebook.katana.ProxyAuth";
        }

        @Override // n2.C2210K.e
        public String d() {
            return "com.facebook.wakizashi";
        }
    }

    static {
        C2210K c2210k = new C2210K();
        f22413a = c2210k;
        f22414b = C2210K.class.getName();
        f22415c = c2210k.f();
        f22416d = c2210k.e();
        f22417e = c2210k.d();
        f22418f = new AtomicBoolean(false);
        f22419g = new Integer[]{20210906, 20171115, 20170417, 20170411, 20170213, 20161017, 20160327, 20150702, 20150401, 20141218, 20141107, 20141028, 20141001, 20140701, 20140324, 20140313, 20140204, 20131107, 20131024, 20130618, 20130502, 20121101};
    }

    private C2210K() {
    }

    public static final Bundle A(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "resultIntent");
        int z5 = z(intent);
        Bundle extras = intent.getExtras();
        return (!C(z5) || extras == null) ? extras : extras.getBundle("com.facebook.platform.protocol.RESULT_ARGS");
    }

    public static final boolean B(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "resultIntent");
        Bundle q5 = q(intent);
        return q5 != null ? q5.containsKey("error") : intent.hasExtra("com.facebook.platform.status.ERROR_TYPE");
    }

    public static final boolean C(int i5) {
        return kotlin.collections.j.w(f22419g, Integer.valueOf(i5)) && i5 >= 20140701;
    }

    public static final void D(Intent intent, String str, String str2, int i5, Bundle bundle) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        String m5 = com.facebook.e.m();
        String n5 = com.facebook.e.n();
        intent.putExtra("com.facebook.platform.protocol.PROTOCOL_VERSION", i5).putExtra("com.facebook.platform.protocol.PROTOCOL_ACTION", str2).putExtra("com.facebook.platform.extra.APPLICATION_ID", m5);
        if (!C(i5)) {
            intent.putExtra("com.facebook.platform.protocol.CALL_ID", str);
            if (!W.d0(n5)) {
                intent.putExtra("com.facebook.platform.extra.APPLICATION_NAME", n5);
            }
            if (bundle != null) {
                intent.putExtras(bundle);
                return;
            }
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("action_id", str);
        W.s0(bundle2, "app_name", n5);
        intent.putExtra("com.facebook.platform.protocol.BRIDGE_ARGS", bundle2);
        if (bundle == null) {
            bundle = new Bundle();
        }
        intent.putExtra("com.facebook.platform.protocol.METHOD_ARGS", bundle);
    }

    public static final void E() {
        if (f22418f.compareAndSet(false, true)) {
            com.facebook.e.t().execute(new Runnable() { // from class: n2.J
                @Override // java.lang.Runnable
                public final void run() {
                    C2210K.F();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F() {
        try {
            Iterator it = f22415c.iterator();
            while (it.hasNext()) {
                ((e) it.next()).a(true);
            }
        } finally {
            f22418f.set(false);
        }
    }

    public static final Intent G(Context context, Intent intent, e eVar) {
        ResolveInfo resolveActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        if (intent == null || (resolveActivity = context.getPackageManager().resolveActivity(intent, 0)) == null) {
            return null;
        }
        String str = resolveActivity.activityInfo.packageName;
        Intrinsics.checkNotNullExpressionValue(str, "packageName");
        if (C2229p.a(context, str)) {
            return intent;
        }
        return null;
    }

    public static final Intent H(Context context, Intent intent, e eVar) {
        ResolveInfo resolveService;
        Intrinsics.checkNotNullParameter(context, "context");
        if (intent == null || (resolveService = context.getPackageManager().resolveService(intent, 0)) == null) {
            return null;
        }
        String str = resolveService.serviceInfo.packageName;
        Intrinsics.checkNotNullExpressionValue(str, "packageName");
        if (C2229p.a(context, str)) {
            return intent;
        }
        return null;
    }

    private final Map d() {
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new d());
        List list = f22415c;
        hashMap.put("com.facebook.platform.action.request.OGACTIONPUBLISH_DIALOG", list);
        hashMap.put("com.facebook.platform.action.request.FEED_DIALOG", list);
        hashMap.put("com.facebook.platform.action.request.LIKE_DIALOG", list);
        hashMap.put("com.facebook.platform.action.request.APPINVITES_DIALOG", list);
        hashMap.put("com.facebook.platform.action.request.MESSAGE_DIALOG", arrayList);
        hashMap.put("com.facebook.platform.action.request.OGMESSAGEPUBLISH_DIALOG", arrayList);
        hashMap.put("com.facebook.platform.action.request.CAMERA_EFFECT", f22416d);
        hashMap.put("com.facebook.platform.action.request.SHARE_STORY", list);
        return hashMap;
    }

    private final List e() {
        ArrayList g5 = CollectionsKt.g(new e[]{new a()});
        g5.addAll(f());
        return g5;
    }

    private final List f() {
        return CollectionsKt.g(new e[]{new c(), new g()});
    }

    private final Uri g(e eVar) {
        Uri parse = Uri.parse("content://" + eVar.d() + ".provider.PlatformProvider/versions");
        Intrinsics.checkNotNullExpressionValue(parse, "parse(...)");
        return parse;
    }

    public static final int h(TreeSet treeSet, int i5, int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "versionSpec");
        if (treeSet == null) {
            return -1;
        }
        int length = iArr.length - 1;
        Iterator descendingIterator = treeSet.descendingIterator();
        int i6 = -1;
        while (true) {
            if (!descendingIterator.hasNext()) {
                break;
            }
            Integer num = (Integer) descendingIterator.next();
            Intrinsics.c(num);
            i6 = Math.max(i6, num.intValue());
            while (length >= 0 && iArr[length] > num.intValue()) {
                length--;
            }
            if (length < 0) {
                return -1;
            }
            if (iArr[length] == num.intValue()) {
                if (length % 2 == 0) {
                    return Math.min(i6, i5);
                }
            }
        }
        return -1;
    }

    public static final Bundle i(R1.j jVar) {
        if (jVar == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("error_description", jVar.toString());
        if (jVar instanceof R1.l) {
            bundle.putString("error_type", "UserCanceled");
        }
        return bundle;
    }

    public static final Intent j(Context context, String str, Collection collection, String str2, boolean z5, boolean z6, EnumC0784d enumC0784d, String str3, String str4, String str5, boolean z7, boolean z8, boolean z9) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "applicationId");
        Intrinsics.checkNotNullParameter(collection, "permissions");
        Intrinsics.checkNotNullParameter(str2, "e2e");
        Intrinsics.checkNotNullParameter(enumC0784d, "defaultAudience");
        Intrinsics.checkNotNullParameter(str3, "clientState");
        Intrinsics.checkNotNullParameter(str4, "authType");
        b bVar = new b();
        return G(context, f22413a.k(bVar, str, collection, str2, z6, enumC0784d, str3, str4, false, str5, z7, com.facebook.login.z.f11415d, z8, z9, "", null, null), bVar);
    }

    private final Intent k(e eVar, String str, Collection collection, String str2, boolean z5, EnumC0784d enumC0784d, String str3, String str4, boolean z6, String str5, boolean z7, com.facebook.login.z zVar, boolean z8, boolean z9, String str6, String str7, String str8) {
        String c5 = eVar.c();
        if (c5 == null) {
            return null;
        }
        Intent putExtra = new Intent().setClassName(eVar.d(), c5).putExtra("client_id", str);
        Intrinsics.checkNotNullExpressionValue(putExtra, "putExtra(...)");
        putExtra.putExtra("facebook_sdk_version", com.facebook.e.B());
        if (!W.e0(collection)) {
            putExtra.putExtra("scope", TextUtils.join(",", collection));
        }
        if (!W.d0(str2)) {
            putExtra.putExtra("e2e", str2);
        }
        putExtra.putExtra("state", str3);
        putExtra.putExtra("response_type", eVar.e());
        putExtra.putExtra("nonce", str6);
        putExtra.putExtra("return_scopes", "true");
        if (z5) {
            putExtra.putExtra("default_audience", enumC0784d.b());
        }
        putExtra.putExtra("legacy_override", com.facebook.e.w());
        putExtra.putExtra("auth_type", str4);
        if (z6) {
            putExtra.putExtra("fail_on_logged_out", true);
        }
        putExtra.putExtra("messenger_page_id", str5);
        putExtra.putExtra("reset_messenger_state", z7);
        if (z8) {
            putExtra.putExtra("fx_app", zVar.toString());
        }
        if (z9) {
            putExtra.putExtra("skip_dedupe", true);
        }
        return putExtra;
    }

    public static final Intent l(Context context, String str, String str2, f fVar, Bundle bundle) {
        e c5;
        Intent G5;
        Intrinsics.checkNotNullParameter(context, "context");
        if (fVar == null || (c5 = fVar.c()) == null || (G5 = G(context, new Intent().setAction("com.facebook.platform.PLATFORM_ACTIVITY").setPackage(c5.d()).addCategory("android.intent.category.DEFAULT"), c5)) == null) {
            return null;
        }
        D(G5, str, str2, fVar.d(), bundle);
        return G5;
    }

    public static final Intent m(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        for (e eVar : f22415c) {
            Intent H5 = H(context, new Intent("com.facebook.platform.PLATFORM_SERVICE").setPackage(eVar.d()).addCategory("android.intent.category.DEFAULT"), eVar);
            if (H5 != null) {
                return H5;
            }
        }
        return null;
    }

    public static final Intent n(Intent intent, Bundle bundle, R1.j jVar) {
        Intrinsics.checkNotNullParameter(intent, "requestIntent");
        UUID r5 = r(intent);
        if (r5 == null) {
            return null;
        }
        Intent intent2 = new Intent();
        intent2.putExtra("com.facebook.platform.protocol.PROTOCOL_VERSION", z(intent));
        Bundle bundle2 = new Bundle();
        bundle2.putString("action_id", r5.toString());
        if (jVar != null) {
            bundle2.putBundle("error", i(jVar));
        }
        intent2.putExtra("com.facebook.platform.protocol.BRIDGE_ARGS", bundle2);
        if (bundle != null) {
            intent2.putExtra("com.facebook.platform.protocol.RESULT_ARGS", bundle);
        }
        return intent2;
    }

    public static final List o(Context context, String str, Collection collection, String str2, boolean z5, boolean z6, EnumC0784d enumC0784d, String str3, String str4, boolean z7, String str5, boolean z8, boolean z9, boolean z10, String str6, String str7, String str8) {
        String str9 = str;
        Intrinsics.checkNotNullParameter(str9, "applicationId");
        Collection collection2 = collection;
        Intrinsics.checkNotNullParameter(collection2, "permissions");
        String str10 = str2;
        Intrinsics.checkNotNullParameter(str10, "e2e");
        EnumC0784d enumC0784d2 = enumC0784d;
        Intrinsics.checkNotNullParameter(enumC0784d2, "defaultAudience");
        String str11 = str3;
        Intrinsics.checkNotNullParameter(str11, "clientState");
        String str12 = str4;
        Intrinsics.checkNotNullParameter(str12, "authType");
        List list = f22415c;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ArrayList arrayList2 = arrayList;
            Iterator it2 = it;
            Intent k5 = f22413a.k((e) it.next(), str9, collection2, str10, z6, enumC0784d2, str11, str12, z7, str5, z8, com.facebook.login.z.f11414c, z9, z10, str6, str7, str8);
            if (k5 != null) {
                arrayList2.add(k5);
            }
            str9 = str;
            collection2 = collection;
            str10 = str2;
            enumC0784d2 = enumC0784d;
            str11 = str3;
            str12 = str4;
            arrayList = arrayList2;
            it = it2;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TreeSet p(e eVar) {
        ProviderInfo providerInfo;
        TreeSet treeSet = new TreeSet();
        ContentResolver contentResolver = com.facebook.e.l().getContentResolver();
        String[] strArr = {"version"};
        Uri g5 = g(eVar);
        Cursor cursor = null;
        try {
            try {
                providerInfo = com.facebook.e.l().getPackageManager().resolveContentProvider(eVar.d() + ".provider.PlatformProvider", 0);
            } catch (RuntimeException e5) {
                Log.e(f22414b, "Failed to query content resolver.", e5);
                providerInfo = null;
            }
            if (providerInfo != null) {
                try {
                    cursor = contentResolver.query(g5, strArr, null, null, null);
                } catch (IllegalArgumentException unused) {
                    Log.e(f22414b, "Failed to query content resolver.");
                } catch (NullPointerException unused2) {
                    Log.e(f22414b, "Failed to query content resolver.");
                } catch (SecurityException unused3) {
                    Log.e(f22414b, "Failed to query content resolver.");
                }
                if (cursor != null) {
                    while (cursor.moveToNext()) {
                        treeSet.add(Integer.valueOf(cursor.getInt(cursor.getColumnIndex("version"))));
                    }
                }
            }
            if (cursor != null) {
                cursor.close();
            }
            return treeSet;
        } finally {
        }
    }

    public static final Bundle q(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (C(z(intent))) {
            return intent.getBundleExtra("com.facebook.platform.protocol.BRIDGE_ARGS");
        }
        return null;
    }

    public static final UUID r(Intent intent) {
        String stringExtra;
        if (intent == null) {
            return null;
        }
        if (C(z(intent))) {
            Bundle bundleExtra = intent.getBundleExtra("com.facebook.platform.protocol.BRIDGE_ARGS");
            stringExtra = bundleExtra != null ? bundleExtra.getString("action_id") : null;
        } else {
            stringExtra = intent.getStringExtra("com.facebook.platform.protocol.CALL_ID");
        }
        if (stringExtra != null) {
            try {
                return UUID.fromString(stringExtra);
            } catch (IllegalArgumentException unused) {
            }
        }
        return null;
    }

    public static final Bundle s(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "resultIntent");
        if (!B(intent)) {
            return null;
        }
        Bundle q5 = q(intent);
        return q5 != null ? q5.getBundle("error") : intent.getExtras();
    }

    public static final R1.j t(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        String string = bundle.getString("error_type");
        if (string == null) {
            string = bundle.getString("com.facebook.platform.status.ERROR_TYPE");
        }
        String string2 = bundle.getString("error_description");
        if (string2 == null) {
            string2 = bundle.getString("com.facebook.platform.status.ERROR_DESCRIPTION");
        }
        return (string == null || !StringsKt.y(string, "UserCanceled", true)) ? new R1.j(string2) : new R1.l(string2);
    }

    public static final f u(String str, int[] iArr) {
        Intrinsics.checkNotNullParameter(str, "action");
        Intrinsics.checkNotNullParameter(iArr, "versionSpec");
        List list = (List) f22417e.get(str);
        if (list == null) {
            list = CollectionsKt.k();
        }
        return f22413a.v(list, iArr);
    }

    private final f v(List list, int[] iArr) {
        E();
        if (list == null) {
            return f.f22421c.b();
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            e eVar = (e) it.next();
            int h5 = h(eVar.b(), x(), iArr);
            if (h5 != -1) {
                return f.f22421c.a(eVar, h5);
            }
        }
        return f.f22421c.b();
    }

    public static final int w(int i5) {
        return f22413a.v(f22415c, new int[]{i5}).d();
    }

    public static final int x() {
        return f22419g[0].intValue();
    }

    public static final Bundle y(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        return !C(z(intent)) ? intent.getExtras() : intent.getBundleExtra("com.facebook.platform.protocol.METHOD_ARGS");
    }

    public static final int z(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        return intent.getIntExtra("com.facebook.platform.protocol.PROTOCOL_VERSION", 0);
    }

    /* renamed from: n2.K$e */
    public static abstract class e {

        /* renamed from: a, reason: collision with root package name */
        private TreeSet f22420a;

        public final synchronized void a(boolean z5) {
            TreeSet treeSet;
            if (!z5) {
                try {
                    TreeSet treeSet2 = this.f22420a;
                    if (treeSet2 != null && treeSet2 != null && !treeSet2.isEmpty()) {
                        treeSet = this.f22420a;
                        if (treeSet != null || treeSet.isEmpty()) {
                            f();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f22420a = C2210K.f22413a.p(this);
            treeSet = this.f22420a;
            if (treeSet != null) {
            }
            f();
        }

        public final TreeSet b() {
            TreeSet treeSet = this.f22420a;
            if (treeSet == null || treeSet == null || treeSet.isEmpty()) {
                a(false);
            }
            return this.f22420a;
        }

        public abstract String c();

        public abstract String d();

        public String e() {
            return "id_token,token,signed_request,graph_domain";
        }

        public void f() {
        }
    }
}
