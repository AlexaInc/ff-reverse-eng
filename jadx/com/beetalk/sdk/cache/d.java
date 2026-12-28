package com.beetalk.sdk.cache;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.android.billingclient.api.Purchase;
import com.beetalk.sdk.A0;
import com.beetalk.sdk.X;
import com.beetalk.sdk.helper.C0713k;
import com.garena.pay.android.E;
import com.garena.pay.android.data.UserTransactionInfo;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class d {

    /* renamed from: d, reason: collision with root package name */
    private static volatile d f10165d;

    /* renamed from: a, reason: collision with root package name */
    private final SharedPreferences f10166a;

    /* renamed from: b, reason: collision with root package name */
    private long f10167b;

    /* renamed from: c, reason: collision with root package name */
    private Set f10168c;

    private d(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.garena.android.msdk.PayCachePreference", 0);
        this.f10166a = sharedPreferences;
        this.f10167b = sharedPreferences.getLong("TIME_CREATED", 0L);
    }

    public static void a(Context context, Purchase purchase) {
        if (purchase == null) {
            return;
        }
        ArrayList j5 = purchase.j();
        if (j5.isEmpty() || "9999".equals(j5.get(0)) || "android.test.purchased".equals(j5.get(0))) {
            return;
        }
        if (b(context)) {
            l(context);
        }
        String g5 = purchase.g();
        Set c5 = c(context);
        if (c5.contains(g5)) {
            return;
        }
        c5.add(g5);
        i(context, c5);
    }

    private static boolean b(Context context) {
        if (!h(context)) {
            return false;
        }
        e(context).f10167b = 0L;
        e(context).f10168c = null;
        SharedPreferences.Editor edit = e(context).f10166a.edit();
        edit.putString("COMMIT_CACHE", "[]");
        edit.putLong("TIME_CREATED", 0L);
        edit.apply();
        return true;
    }

    private static Set c(Context context) {
        JSONArray jSONArray;
        if (e(context).f10168c != null && !e(context).f10168c.isEmpty()) {
            return e(context).f10168c;
        }
        try {
            jSONArray = new JSONArray(e(context).f10166a.getString("COMMIT_CACHE", "[]"));
        } catch (JSONException e5) {
            C0713k.b(e5);
            jSONArray = null;
        }
        HashSet hashSet = new HashSet();
        if (jSONArray != null) {
            for (int i5 = 0; i5 < jSONArray.length(); i5++) {
                hashSet.add(jSONArray.optString(i5));
            }
        }
        e(context).f10168c = hashSet;
        return hashSet;
    }

    public static d d() {
        return e(X.M());
    }

    public static d e(Context context) {
        if (f10165d == null) {
            synchronized (d.class) {
                try {
                    if (f10165d == null) {
                        f10165d = new d(context);
                    }
                } finally {
                }
            }
        }
        return f10165d;
    }

    public static UserTransactionInfo f(String str, String str2) {
        try {
            UserTransactionInfo userTransactionInfo = (UserTransactionInfo) com.beetalk.sdk.networking.h.f10358f.fromJson(d().f10166a.getString("TRANSACTION_INFO_" + str + "_" + str2, "{}"), UserTransactionInfo.class);
            if (TextUtils.equals(str, userTransactionInfo.accountId)) {
                if (userTransactionInfo.a()) {
                    return userTransactionInfo;
                }
            }
        } catch (Exception e5) {
            C0713k.b(e5);
        }
        return new UserTransactionInfo();
    }

    public static boolean g(Context context, Purchase purchase) {
        if (purchase == null || b(context)) {
            return false;
        }
        return c(context).contains(purchase.g());
    }

    private static boolean h(Context context) {
        return System.currentTimeMillis() - k(context) > A0.o();
    }

    private static void i(Context context, Set set) {
        SharedPreferences.Editor edit = e(context).f10166a.edit();
        JSONArray jSONArray = new JSONArray();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            jSONArray.put((String) it.next());
        }
        edit.putString("COMMIT_CACHE", jSONArray.toString());
        edit.apply();
        e(context).f10168c = set;
    }

    public static void j(String str, String str2, String str3, E e5) {
        String d5 = e5.d();
        long c5 = e5.c();
        String str4 = "TRANSACTION_INFO_" + str + "_" + e5.f();
        String b5 = new UserTransactionInfo(str, str2, str3, d5, c5).b();
        SharedPreferences.Editor edit = d().f10166a.edit();
        edit.putString(str4, b5);
        edit.apply();
    }

    private static long k(Context context) {
        long j5 = e(context).f10167b;
        if (j5 > 0) {
            return j5;
        }
        e(context).f10167b = e(context).f10166a.getLong("TIME_CREATED", 0L);
        return e(context).f10167b;
    }

    private static void l(Context context) {
        long currentTimeMillis = System.currentTimeMillis();
        SharedPreferences.Editor edit = e(context).f10166a.edit();
        edit.putLong("TIME_CREATED", currentTimeMillis);
        edit.apply();
        e(context).f10167b = currentTimeMillis;
    }
}
