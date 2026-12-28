package S1;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.util.Log;
import android.util.Patterns;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.L;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import n2.W;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class K {

    /* renamed from: c, reason: collision with root package name */
    private static SharedPreferences f2389c;

    /* renamed from: a, reason: collision with root package name */
    public static final K f2387a = new K();

    /* renamed from: b, reason: collision with root package name */
    private static final String f2388b = K.class.getSimpleName();

    /* renamed from: d, reason: collision with root package name */
    private static final AtomicBoolean f2390d = new AtomicBoolean(false);

    /* renamed from: e, reason: collision with root package name */
    private static final ConcurrentHashMap f2391e = new ConcurrentHashMap();

    /* renamed from: f, reason: collision with root package name */
    private static final ConcurrentHashMap f2392f = new ConcurrentHashMap();

    private K() {
    }

    public static final void c() {
        F.f2371b.c().execute(new Runnable() { // from class: S1.I
            @Override // java.lang.Runnable
            public final void run() {
                K.d();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d() {
        if (!f2390d.get()) {
            Log.w(f2388b, "initStore should have been called before calling setUserData");
            f2387a.g();
        }
        f2391e.clear();
        SharedPreferences sharedPreferences = f2389c;
        if (sharedPreferences == null) {
            Intrinsics.q("sharedPreferences");
            sharedPreferences = null;
        }
        sharedPreferences.edit().putString("com.facebook.appevents.UserDataStore.userData", null).apply();
    }

    public static final String e() {
        if (!f2390d.get()) {
            f2387a.g();
        }
        HashMap hashMap = new HashMap();
        hashMap.putAll(f2391e);
        hashMap.putAll(f2387a.f());
        return W.m0(hashMap);
    }

    private final Map f() {
        HashMap hashMap = new HashMap();
        Set b5 = T1.d.f2499d.b();
        for (String str : f2392f.keySet()) {
            if (b5.contains(str)) {
                hashMap.put(str, f2392f.get(str));
            }
        }
        return hashMap;
    }

    private final synchronized void g() {
        try {
            AtomicBoolean atomicBoolean = f2390d;
            if (atomicBoolean.get()) {
                return;
            }
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(com.facebook.e.l());
            Intrinsics.checkNotNullExpressionValue(defaultSharedPreferences, "getDefaultSharedPreferences(...)");
            f2389c = defaultSharedPreferences;
            SharedPreferences sharedPreferences = null;
            if (defaultSharedPreferences == null) {
                Intrinsics.q("sharedPreferences");
                defaultSharedPreferences = null;
            }
            String string = defaultSharedPreferences.getString("com.facebook.appevents.UserDataStore.userData", "");
            if (string == null) {
                string = "";
            }
            SharedPreferences sharedPreferences2 = f2389c;
            if (sharedPreferences2 == null) {
                Intrinsics.q("sharedPreferences");
            } else {
                sharedPreferences = sharedPreferences2;
            }
            String string2 = sharedPreferences.getString("com.facebook.appevents.UserDataStore.internalUserData", "");
            if (string2 == null) {
                string2 = "";
            }
            f2391e.putAll(W.i0(string));
            f2392f.putAll(W.i0(string2));
            atomicBoolean.set(true);
        } catch (Throwable th) {
            throw th;
        }
    }

    public static final void h() {
        if (f2390d.get()) {
            return;
        }
        f2387a.g();
    }

    private final String i(String str, String str2) {
        String str3;
        int length = str2.length() - 1;
        int i5 = 0;
        boolean z5 = false;
        while (i5 <= length) {
            boolean z6 = Intrinsics.f(str2.charAt(!z5 ? i5 : length), 32) <= 0;
            if (z5) {
                if (!z6) {
                    break;
                }
                length--;
            } else if (z6) {
                i5++;
            } else {
                z5 = true;
            }
        }
        String lowerCase = str2.subSequence(i5, length + 1).toString().toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase()");
        if (Intrinsics.a("em", str)) {
            if (!Patterns.EMAIL_ADDRESS.matcher(lowerCase).matches()) {
                Log.e(f2388b, "Setting email failure: this is not a valid email address");
                return "";
            }
        } else {
            if (Intrinsics.a("ph", str)) {
                return new Regex("[^0-9]").replace(lowerCase, "");
            }
            if (Intrinsics.a("ge", str)) {
                if (lowerCase.length() > 0) {
                    str3 = lowerCase.substring(0, 1);
                    Intrinsics.checkNotNullExpressionValue(str3, "this as java.lang.String…ing(startIndex, endIndex)");
                } else {
                    str3 = "";
                }
                if (Intrinsics.a("f", str3) || Intrinsics.a("m", str3)) {
                    return str3;
                }
                Log.e(f2388b, "Setting gender failure: the supported value for gender is f or m");
                return "";
            }
        }
        return lowerCase;
    }

    public static final void j(Map map) {
        String[] strArr;
        List j5;
        Intrinsics.checkNotNullParameter(map, "ud");
        if (!f2390d.get()) {
            f2387a.g();
        }
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            K k5 = f2387a;
            int length = str2.length() - 1;
            int i5 = 0;
            boolean z5 = false;
            while (i5 <= length) {
                boolean z6 = Intrinsics.f(str2.charAt(!z5 ? i5 : length), 32) <= 0;
                if (z5) {
                    if (!z6) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z6) {
                    i5++;
                } else {
                    z5 = true;
                }
            }
            String I02 = W.I0(k5.i(str, str2.subSequence(i5, length + 1).toString()));
            ConcurrentHashMap concurrentHashMap = f2392f;
            if (concurrentHashMap.containsKey(str)) {
                String str3 = (String) concurrentHashMap.get(str);
                if (str3 == null || (j5 = new Regex(",").j(str3, 0)) == null || (strArr = (String[]) j5.toArray(new String[0])) == null) {
                    strArr = new String[0];
                }
                Set g5 = L.g(Arrays.copyOf(strArr, strArr.length));
                if (g5.contains(I02)) {
                    return;
                }
                StringBuilder sb = new StringBuilder();
                if (strArr.length == 0) {
                    sb.append(I02);
                } else if (strArr.length < 5) {
                    sb.append(str3);
                    sb.append(",");
                    sb.append(I02);
                } else {
                    for (int i6 = 1; i6 < 5; i6++) {
                        sb.append(strArr[i6]);
                        sb.append(",");
                    }
                    sb.append(I02);
                    g5.remove(strArr[0]);
                }
                f2392f.put(str, sb.toString());
            } else {
                concurrentHashMap.put(str, I02);
            }
        }
        f2387a.k("com.facebook.appevents.UserDataStore.internalUserData", W.m0(f2392f));
    }

    private final void k(final String str, final String str2) {
        com.facebook.e.t().execute(new Runnable() { // from class: S1.J
            @Override // java.lang.Runnable
            public final void run() {
                K.l(str, str2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "$key");
        Intrinsics.checkNotNullParameter(str2, "$value");
        if (!f2390d.get()) {
            f2387a.g();
        }
        SharedPreferences sharedPreferences = f2389c;
        if (sharedPreferences == null) {
            Intrinsics.q("sharedPreferences");
            sharedPreferences = null;
        }
        sharedPreferences.edit().putString(str, str2).apply();
    }
}
