package com.beetalk.sdk.cache;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.beetalk.sdk.X;
import com.beetalk.sdk.helper.C0713k;
import com.beetalk.sdk.helper.t;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class a extends l {

    /* renamed from: c, reason: collision with root package name */
    private static volatile a f10151c;

    /* renamed from: d, reason: collision with root package name */
    private static final String f10152d = "com.garena.msdk" + t.f(X.M()) + t.i(X.M());

    /* renamed from: a, reason: collision with root package name */
    private final AccountManager f10153a = AccountManager.get(X.M());

    /* renamed from: b, reason: collision with root package name */
    private final k f10154b = new k(X.M(), "com.garena.msdk.persist.fallback");

    private a() {
    }

    private Account r() {
        try {
            Account[] accountsByType = this.f10153a.getAccountsByType(f10152d);
            if (accountsByType.length > 0) {
                return accountsByType[0];
            }
            return null;
        } catch (Exception e5) {
            C0713k.b(e5);
            return null;
        }
    }

    public static a s() {
        if (f10151c == null) {
            synchronized (a.class) {
                try {
                    if (f10151c == null) {
                        f10151c = new a();
                    }
                } finally {
                }
            }
        }
        return f10151c;
    }

    private Map t() {
        HashMap hashMap = new HashMap();
        try {
            Account r5 = r();
            if (r5 != null && f10152d.equals(r5.type)) {
                String g5 = g();
                String d5 = d();
                String userData = this.f10153a.getUserData(r5, g5);
                String userData2 = this.f10153a.getUserData(r5, d5);
                if (!TextUtils.isEmpty(userData) && !TextUtils.isEmpty(userData2)) {
                    hashMap.put(g5, userData);
                    hashMap.put(d5, userData2);
                    return hashMap;
                }
            }
        } catch (Exception e5) {
            C0713k.b(e5);
        }
        return hashMap;
    }

    private Map u() {
        HashMap hashMap = new HashMap();
        Map i5 = this.f10154b.i();
        if (i5 != null) {
            String g5 = g();
            String d5 = d();
            String str = (String) i5.get(g5);
            String str2 = (String) i5.get(d5);
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                hashMap.put(g5, str);
                hashMap.put(d5, str2);
            }
        }
        return hashMap;
    }

    private void v(Map map) {
        if (map == null) {
            return;
        }
        try {
            Account r5 = r();
            if (r5 != null && f10152d.equals(r5.type) && map.entrySet() != null) {
                for (Map.Entry entry : map.entrySet()) {
                    this.f10153a.setUserData(r5, (String) entry.getKey(), (String) entry.getValue());
                }
                return;
            }
            if (map.containsKey(g())) {
                String str = (String) map.get(g());
                String d5 = d();
                String str2 = map.containsKey(d5) ? (String) map.get(d5) : null;
                Account account = new Account(str, f10152d);
                Bundle bundle = new Bundle();
                for (Map.Entry entry2 : map.entrySet()) {
                    this.f10153a.setUserData(account, (String) entry2.getKey(), (String) entry2.getValue());
                }
                this.f10153a.addAccountExplicitly(account, str2, bundle);
            }
        } catch (Exception e5) {
            C0713k.b(e5);
        }
    }

    private void w(Map map, Map map2) {
        String g5 = g();
        String str = (String) map2.get(g5);
        String str2 = (String) map.get(g5);
        long parseLong = str != null ? Long.parseLong(str) : 0L;
        if (str2 != null) {
            Long.parseLong(str2);
        }
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        for (Map.Entry entry : map2.entrySet()) {
            if (entry != null && entry.getKey() != null && entry.getValue() != null && !map.containsKey(entry.getKey())) {
                hashMap3.put((String) entry.getKey(), (String) entry.getValue());
            }
        }
        for (Map.Entry entry2 : map.entrySet()) {
            if (entry2 != null && entry2.getKey() != null && entry2.getValue() != null) {
                if (!map2.containsKey(entry2.getKey())) {
                    hashMap2.put((String) entry2.getKey(), (String) entry2.getValue());
                } else if (!((String) entry2.getValue()).equals(map2.get(entry2.getKey()))) {
                    hashMap.put((String) entry2.getKey(), (String) map2.get(entry2.getKey()));
                }
            }
        }
        map.putAll(hashMap3);
        if (parseLong <= 0) {
            if (!hashMap.isEmpty() || !hashMap2.isEmpty()) {
                v(map);
            }
            if (hashMap3.isEmpty()) {
                return;
            }
            this.f10154b.o(map);
            return;
        }
        if (!hashMap.isEmpty() || !hashMap3.isEmpty()) {
            map.putAll(hashMap);
            this.f10154b.o(map);
        }
        if (hashMap2.isEmpty()) {
            return;
        }
        v(map);
    }

    @Override // com.beetalk.sdk.cache.l
    public Map i() {
        Map u5 = u();
        w(u5, t());
        return u5;
    }

    @Override // com.beetalk.sdk.cache.l
    public void j(String str, String str2) {
        try {
            Account r5 = r();
            if (r5 != null && f10152d.equals(r5.type)) {
                this.f10153a.setUserData(r5, g(), str);
                this.f10153a.setUserData(r5, d(), str2);
                return;
            }
            String g5 = g();
            String d5 = d();
            Account account = new Account(str, f10152d);
            Bundle bundle = new Bundle();
            bundle.putString(g5, str);
            bundle.putString(d5, str2);
            this.f10153a.addAccountExplicitly(account, str2, bundle);
        } catch (Exception e5) {
            C0713k.b(e5);
        }
    }

    @Override // com.beetalk.sdk.cache.l
    public void m(String str) {
        this.f10154b.m(str);
    }

    @Override // com.beetalk.sdk.cache.l
    public void o(Map map) {
        this.f10154b.o(map);
        HashMap hashMap = (HashMap) i();
        for (String str : map.keySet()) {
            hashMap.put(str, (String) map.get(str));
        }
        v(hashMap);
    }

    public void p() {
        this.f10154b.p();
        try {
            Account r5 = r();
            if (r5 == null || !f10152d.equals(r5.type)) {
                return;
            }
            this.f10153a.removeAccount(r5, null, null);
        } catch (Exception e5) {
            C0713k.b(e5);
        }
    }

    public String q() {
        Map i5 = this.f10154b.i();
        Map t5 = t();
        if (t5 == null) {
            return super.b();
        }
        String g5 = g();
        String d5 = d();
        String str = (String) t5.get(g5);
        String str2 = (String) i5.get(g5);
        String str3 = (String) t5.get(d5);
        String str4 = (String) i5.get(d5);
        if ((TextUtils.isEmpty(str2) || V.b.a(str2, str)) && (TextUtils.isEmpty(str4) || V.b.a(str4, str3))) {
            p();
            return str;
        }
        this.f10154b.m(g5);
        this.f10154b.m(d5);
        return str2;
    }
}
