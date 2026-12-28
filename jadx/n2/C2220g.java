package n2;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: n2.g, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2220g {

    /* renamed from: a, reason: collision with root package name */
    public static final C2220g f22543a = new C2220g();

    /* renamed from: b, reason: collision with root package name */
    private static final String[] f22544b = {"com.android.chrome", "com.chrome.beta", "com.chrome.dev"};

    private C2220g() {
    }

    public static final String a() {
        Context l5 = com.facebook.e.l();
        List<ResolveInfo> queryIntentServices = l5.getPackageManager().queryIntentServices(new Intent("android.support.customtabs.action.CustomTabsService"), 0);
        Intrinsics.checkNotNullExpressionValue(queryIntentServices, "queryIntentServices(...)");
        HashSet R5 = kotlin.collections.j.R(f22544b);
        Iterator<ResolveInfo> it = queryIntentServices.iterator();
        while (it.hasNext()) {
            ServiceInfo serviceInfo = it.next().serviceInfo;
            if (serviceInfo != null && R5.contains(serviceInfo.packageName)) {
                return serviceInfo.packageName;
            }
        }
        return null;
    }

    public static final String b() {
        return "fbconnect://cct." + com.facebook.e.l().getPackageName();
    }

    public static final String c(String str) {
        Intrinsics.checkNotNullParameter(str, "developerDefinedRedirectURI");
        return X.e(com.facebook.e.l(), str) ? str : X.e(com.facebook.e.l(), b()) ? b() : "";
    }
}
