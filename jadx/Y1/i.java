package Y1;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.IBinder;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public static final i f3561a = new i();

    /* renamed from: b, reason: collision with root package name */
    private static final HashMap f3562b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    private static final HashMap f3563c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    private static final String f3564d = com.facebook.e.l().getPackageName();

    /* renamed from: e, reason: collision with root package name */
    private static final SharedPreferences f3565e = com.facebook.e.l().getSharedPreferences("com.facebook.internal.SKU_DETAILS", 0);

    /* renamed from: f, reason: collision with root package name */
    private static final SharedPreferences f3566f = com.facebook.e.l().getSharedPreferences("com.facebook.internal.PURCHASE", 0);

    private i() {
    }

    public static final Object a(Context context, IBinder iBinder) {
        Intrinsics.checkNotNullParameter(context, "context");
        return f3561a.n(context, "com.android.vending.billing.IInAppBillingService$Stub", "asInterface", null, new Object[]{iBinder});
    }

    public static final void b() {
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        SharedPreferences sharedPreferences = f3565e;
        long j5 = sharedPreferences.getLong("LAST_CLEARED_TIME", 0L);
        if (j5 == 0) {
            sharedPreferences.edit().putLong("LAST_CLEARED_TIME", currentTimeMillis).apply();
        } else if (currentTimeMillis - j5 > 604800) {
            sharedPreferences.edit().clear().putLong("LAST_CLEARED_TIME", currentTimeMillis).apply();
        }
    }

    private final ArrayList c(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        SharedPreferences.Editor edit = f3566f.edit();
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            String str = (String) obj;
            try {
                JSONObject jSONObject = new JSONObject(str);
                String string = jSONObject.getString("productId");
                long j5 = jSONObject.getLong("purchaseTime");
                String string2 = jSONObject.getString("purchaseToken");
                if (currentTimeMillis - (j5 / 1000) <= 86400 && !Intrinsics.a(f3566f.getString(string, ""), string2)) {
                    edit.putString(string, string2);
                    arrayList2.add(str);
                }
            } catch (JSONException unused) {
            }
        }
        edit.apply();
        return arrayList2;
    }

    private final Class d(Context context, String str) {
        HashMap hashMap = f3563c;
        Class cls = (Class) hashMap.get(str);
        if (cls != null) {
            return cls;
        }
        Class b5 = m.b(context, str);
        if (b5 != null) {
            hashMap.put(str, b5);
        }
        return b5;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private final Method e(Class cls, String str) {
        Class[] clsArr;
        HashMap hashMap = f3562b;
        Method method = (Method) hashMap.get(str);
        if (method != null) {
            return method;
        }
        int hashCode = str.hashCode();
        Class cls2 = Integer.TYPE;
        switch (hashCode) {
            case -1801122596:
                if (str.equals("getPurchases")) {
                    Intrinsics.checkNotNullExpressionValue(cls2, "TYPE");
                    clsArr = new Class[]{cls2, String.class, String.class, String.class};
                    break;
                }
                clsArr = null;
                break;
            case -1450694211:
                if (str.equals("isBillingSupported")) {
                    Intrinsics.checkNotNullExpressionValue(cls2, "TYPE");
                    clsArr = new Class[]{cls2, String.class, String.class};
                    break;
                }
                clsArr = null;
                break;
            case -1123215065:
                if (str.equals("asInterface")) {
                    clsArr = new Class[]{IBinder.class};
                    break;
                }
                clsArr = null;
                break;
            case -594356707:
                if (str.equals("getPurchaseHistory")) {
                    Intrinsics.checkNotNullExpressionValue(cls2, "TYPE");
                    clsArr = new Class[]{cls2, String.class, String.class, String.class, Bundle.class};
                    break;
                }
                clsArr = null;
                break;
            case -573310373:
                if (str.equals("getSkuDetails")) {
                    Intrinsics.checkNotNullExpressionValue(cls2, "TYPE");
                    clsArr = new Class[]{cls2, String.class, String.class, Bundle.class};
                    break;
                }
                clsArr = null;
                break;
            default:
                clsArr = null;
                break;
        }
        Method c5 = clsArr == null ? m.c(cls, str, null) : m.c(cls, str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
        if (c5 != null) {
            hashMap.put(str, c5);
        }
        return c5;
    }

    private final ArrayList f(Context context, Object obj, String str) {
        ArrayList<String> stringArrayList;
        char c5 = 0;
        ArrayList arrayList = new ArrayList();
        if (o(context, obj, str)) {
            String str2 = null;
            int i5 = 0;
            boolean z5 = false;
            while (true) {
                Bundle bundle = new Bundle();
                Object[] objArr = new Object[5];
                objArr[c5] = 6;
                objArr[1] = f3564d;
                objArr[2] = str;
                objArr[3] = str2;
                objArr[4] = bundle;
                Object n5 = n(context, "com.android.vending.billing.IInAppBillingService", "getPurchaseHistory", obj, objArr);
                if (n5 != null) {
                    long currentTimeMillis = System.currentTimeMillis() / 1000;
                    Bundle bundle2 = (Bundle) n5;
                    if (bundle2.getInt("RESPONSE_CODE") == 0 && (stringArrayList = bundle2.getStringArrayList("INAPP_PURCHASE_DATA_LIST")) != null) {
                        int size = stringArrayList.size();
                        int i6 = 0;
                        while (true) {
                            if (i6 >= size) {
                                break;
                            }
                            String str3 = stringArrayList.get(i6);
                            i6++;
                            String str4 = str3;
                            if (currentTimeMillis - (new JSONObject(str4).getLong("purchaseTime") / 1000) > 1200) {
                                z5 = true;
                                break;
                            }
                            arrayList.add(str4);
                            i5++;
                        }
                        str2 = bundle2.getString("INAPP_CONTINUATION_TOKEN");
                        if (i5 < 30 || str2 == null || z5) {
                            break;
                            break;
                        }
                        c5 = 0;
                    }
                }
                str2 = null;
                if (i5 < 30) {
                    break;
                }
                c5 = 0;
            }
        }
        return arrayList;
    }

    public static final ArrayList g(Context context, Object obj) {
        i iVar;
        Class d5;
        Intrinsics.checkNotNullParameter(context, "context");
        return (obj == null || (d5 = (iVar = f3561a).d(context, "com.android.vending.billing.IInAppBillingService")) == null || iVar.e(d5, "getPurchaseHistory") == null) ? new ArrayList() : iVar.c(iVar.f(context, obj, "inapp"));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005c A[EDGE_INSN: B:18:0x005c->B:21:0x005c BREAK  A[LOOP:0: B:6:0x0013->B:17:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.ArrayList h(android.content.Context r15, java.lang.Object r16, java.lang.String r17) {
        /*
            r14 = this;
            r0 = 3
            r1 = 0
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            if (r16 != 0) goto La
            goto L5c
        La:
            boolean r3 = r14.o(r15, r16, r17)
            if (r3 == 0) goto L5c
            r3 = 0
            r4 = r3
            r5 = 0
        L13:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
            r7 = 4
            java.lang.Object[] r13 = new java.lang.Object[r7]
            r13[r1] = r6
            java.lang.String r6 = Y1.i.f3564d
            r7 = 1
            r13[r7] = r6
            r6 = 2
            r13[r6] = r17
            r13[r0] = r4
            java.lang.String r10 = "com.android.vending.billing.IInAppBillingService"
            java.lang.String r11 = "getPurchases"
            r8 = r14
            r9 = r15
            r12 = r16
            java.lang.Object r4 = r8.n(r9, r10, r11, r12, r13)
            if (r4 == 0) goto L55
            android.os.Bundle r4 = (android.os.Bundle) r4
            java.lang.String r6 = "RESPONSE_CODE"
            int r6 = r4.getInt(r6)
            if (r6 != 0) goto L55
            java.lang.String r6 = "INAPP_PURCHASE_DATA_LIST"
            java.util.ArrayList r6 = r4.getStringArrayList(r6)
            if (r6 == 0) goto L5c
            int r7 = r6.size()
            int r5 = r5 + r7
            r2.addAll(r6)
            java.lang.String r6 = "INAPP_CONTINUATION_TOKEN"
            java.lang.String r4 = r4.getString(r6)
            goto L56
        L55:
            r4 = r3
        L56:
            r6 = 30
            if (r5 >= r6) goto L5c
            if (r4 != 0) goto L13
        L5c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: Y1.i.h(android.content.Context, java.lang.Object, java.lang.String):java.util.ArrayList");
    }

    public static final ArrayList i(Context context, Object obj) {
        Intrinsics.checkNotNullParameter(context, "context");
        i iVar = f3561a;
        return iVar.c(iVar.h(context, obj, "inapp"));
    }

    public static final ArrayList j(Context context, Object obj) {
        Intrinsics.checkNotNullParameter(context, "context");
        i iVar = f3561a;
        return iVar.c(iVar.h(context, obj, "subs"));
    }

    public static final Map k(Context context, ArrayList arrayList, Object obj, boolean z5) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(arrayList, "skuList");
        Map p5 = f3561a.p(arrayList);
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj2 = arrayList.get(i5);
            i5++;
            String str = (String) obj2;
            if (!p5.containsKey(str)) {
                arrayList2.add(str);
            }
        }
        p5.putAll(f3561a.l(context, arrayList2, obj, z5));
        return p5;
    }

    private final Map l(Context context, ArrayList arrayList, Object obj, boolean z5) {
        Map linkedHashMap = new LinkedHashMap();
        if (obj != null && !arrayList.isEmpty()) {
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("ITEM_ID_LIST", arrayList);
            Object n5 = n(context, "com.android.vending.billing.IInAppBillingService", "getSkuDetails", obj, new Object[]{3, f3564d, z5 ? "subs" : "inapp", bundle});
            if (n5 != null) {
                Bundle bundle2 = (Bundle) n5;
                if (bundle2.getInt("RESPONSE_CODE") == 0) {
                    ArrayList<String> stringArrayList = bundle2.getStringArrayList("DETAILS_LIST");
                    if (stringArrayList != null && arrayList.size() == stringArrayList.size()) {
                        int size = arrayList.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            Object obj2 = arrayList.get(i5);
                            Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                            String str = stringArrayList.get(i5);
                            Intrinsics.checkNotNullExpressionValue(str, "get(...)");
                            linkedHashMap.put(obj2, str);
                        }
                    }
                    q(linkedHashMap);
                }
            }
        }
        return linkedHashMap;
    }

    private final Object n(Context context, String str, String str2, Object obj, Object[] objArr) {
        Method e5;
        Class d5 = d(context, str);
        if (d5 == null || (e5 = e(d5, str2)) == null) {
            return null;
        }
        return m.e(d5, e5, obj, Arrays.copyOf(objArr, objArr.length));
    }

    private final boolean o(Context context, Object obj, String str) {
        Object n5;
        return (obj == null || (n5 = n(context, "com.android.vending.billing.IInAppBillingService", "isBillingSupported", obj, new Object[]{3, f3564d, str})) == null || ((Integer) n5).intValue() != 0) ? false : true;
    }

    private final Map p(ArrayList arrayList) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            String str = (String) obj;
            String string = f3565e.getString(str, null);
            if (string != null) {
                List split$default = StringsKt.split$default(string, new String[]{";"}, false, 2, 2, (Object) null);
                if (currentTimeMillis - Long.parseLong((String) split$default.get(0)) < 43200) {
                    Intrinsics.c(str);
                    linkedHashMap.put(str, split$default.get(1));
                }
            }
        }
        return linkedHashMap;
    }

    private final void q(Map map) {
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        SharedPreferences.Editor edit = f3565e.edit();
        for (Map.Entry entry : map.entrySet()) {
            edit.putString((String) entry.getKey(), currentTimeMillis + ";" + ((String) entry.getValue()));
        }
        edit.apply();
    }

    public final boolean m(String str) {
        Intrinsics.checkNotNullParameter(str, "skuDetail");
        try {
            String optString = new JSONObject(str).optString("freeTrialPeriod");
            if (optString != null) {
                if (optString.length() > 0) {
                    return true;
                }
            }
        } catch (JSONException unused) {
        }
        return false;
    }
}
