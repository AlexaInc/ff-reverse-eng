package U1;

import R1.A;
import R1.B;
import android.content.SharedPreferences;
import com.facebook.GraphRequest;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import n2.C2207H;
import n2.W;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f2719a = new d();

    /* renamed from: b, reason: collision with root package name */
    private static final String f2720b = d.class.getCanonicalName();

    /* renamed from: c, reason: collision with root package name */
    private static boolean f2721c;

    private d() {
    }

    public static final void b() {
        try {
            GraphRequest graphRequest = new GraphRequest(null, com.facebook.e.m() + "/cloudbridge_settings", null, A.f2201a, new GraphRequest.b() { // from class: U1.c
                @Override // com.facebook.GraphRequest.b
                public final void a(com.facebook.h hVar) {
                    d.c(hVar);
                }
            }, null, 32, null);
            C2207H.a aVar = C2207H.f22397e;
            B b5 = B.f2210e;
            String str = f2720b;
            Intrinsics.d(str, "null cannot be cast to non-null type kotlin.String");
            aVar.c(b5, str, " \n\nCreating Graph Request: \n=============\n%s\n\n ", graphRequest);
            graphRequest.l();
        } catch (JSONException e5) {
            C2207H.a aVar2 = C2207H.f22397e;
            B b6 = B.f2210e;
            String str2 = f2720b;
            Intrinsics.d(str2, "null cannot be cast to non-null type kotlin.String");
            aVar2.c(b6, str2, " \n\nGraph Request Exception: \n=============\n%s\n\n ", s7.a.b(e5));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(com.facebook.h hVar) {
        Intrinsics.checkNotNullParameter(hVar, "response");
        f2719a.d(hVar);
    }

    public static final Map e() {
        SharedPreferences sharedPreferences = com.facebook.e.l().getSharedPreferences("com.facebook.sdk.CloudBridgeSavedCredentials", 0);
        if (sharedPreferences == null) {
            return null;
        }
        o oVar = o.f2854d;
        String string = sharedPreferences.getString(oVar.b(), null);
        o oVar2 = o.f2852b;
        String string2 = sharedPreferences.getString(oVar2.b(), null);
        o oVar3 = o.f2855e;
        String string3 = sharedPreferences.getString(oVar3.b(), null);
        if (string == null || StringsKt.b0(string) || string2 == null || StringsKt.b0(string2) || string3 == null || StringsKt.b0(string3)) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(oVar2.b(), string2);
        linkedHashMap.put(oVar.b(), string);
        linkedHashMap.put(oVar3.b(), string3);
        C2207H.f22397e.c(B.f2210e, f2720b.toString(), " \n\nLoading Cloudbridge settings from saved Prefs: \n================\n DATASETID: %s\n URL: %s \n ACCESSKEY: %s \n\n ", string, string2, string3);
        return linkedHashMap;
    }

    public final void d(com.facebook.h hVar) {
        Object obj;
        boolean z5 = false;
        Intrinsics.checkNotNullParameter(hVar, "response");
        if (hVar.b() != null) {
            C2207H.a aVar = C2207H.f22397e;
            B b5 = B.f2210e;
            String str = f2720b;
            Intrinsics.d(str, "null cannot be cast to non-null type kotlin.String");
            aVar.c(b5, str, " \n\nGraph Response Error: \n================\nResponse Error: %s\nResponse Error Exception: %s\n\n ", hVar.b().toString(), String.valueOf(hVar.b().o()));
            Map e5 = e();
            if (e5 != null) {
                URL url = new URL(String.valueOf(e5.get(o.f2852b.b())));
                g.d(String.valueOf(e5.get(o.f2854d.b())), url.getProtocol() + "://" + url.getHost(), String.valueOf(e5.get(o.f2855e.b())));
                f2721c = true;
                return;
            }
            return;
        }
        C2207H.a aVar2 = C2207H.f22397e;
        B b6 = B.f2210e;
        String str2 = f2720b;
        Intrinsics.d(str2, "null cannot be cast to non-null type kotlin.String");
        aVar2.c(b6, str2, " \n\nGraph Response Received: \n================\n%s\n\n ", hVar);
        JSONObject c5 = hVar.c();
        if (c5 != null) {
            try {
                obj = c5.get("data");
            } catch (NullPointerException e6) {
                C2207H.a aVar3 = C2207H.f22397e;
                B b7 = B.f2210e;
                String str3 = f2720b;
                Intrinsics.checkNotNullExpressionValue(str3, "TAG");
                aVar3.c(b7, str3, "CloudBridge Settings API response is not a valid json: \n%s ", s7.a.b(e6));
                return;
            } catch (JSONException e7) {
                C2207H.a aVar4 = C2207H.f22397e;
                B b8 = B.f2210e;
                String str4 = f2720b;
                Intrinsics.checkNotNullExpressionValue(str4, "TAG");
                aVar4.c(b8, str4, "CloudBridge Settings API response is not a valid json: \n%s ", s7.a.b(e7));
                return;
            }
        } else {
            obj = null;
        }
        Intrinsics.d(obj, "null cannot be cast to non-null type org.json.JSONArray");
        Map n5 = W.n(new JSONObject((String) CollectionsKt.firstOrNull(W.m((JSONArray) obj))));
        String str5 = (String) n5.get(o.f2852b.b());
        String str6 = (String) n5.get(o.f2854d.b());
        String str7 = (String) n5.get(o.f2855e.b());
        if (str5 == null || str6 == null || str7 == null) {
            Intrinsics.checkNotNullExpressionValue(str2, "TAG");
            aVar2.b(b6, str2, "CloudBridge Settings API response doesn't have valid data");
            return;
        }
        try {
            g.d(str6, str5, str7);
            g(n5);
            o oVar = o.f2853c;
            if (n5.get(oVar.b()) != null) {
                Object obj2 = n5.get(oVar.b());
                Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                z5 = ((Boolean) obj2).booleanValue();
            }
            f2721c = z5;
        } catch (MalformedURLException e8) {
            C2207H.a aVar5 = C2207H.f22397e;
            B b9 = B.f2210e;
            String str8 = f2720b;
            Intrinsics.checkNotNullExpressionValue(str8, "TAG");
            aVar5.c(b9, str8, "CloudBridge Settings API response doesn't have valid url\n %s ", s7.a.b(e8));
        }
    }

    public final boolean f() {
        return f2721c;
    }

    public final void g(Map map) {
        SharedPreferences sharedPreferences = com.facebook.e.l().getSharedPreferences("com.facebook.sdk.CloudBridgeSavedCredentials", 0);
        if (sharedPreferences == null) {
            return;
        }
        if (map == null) {
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.clear();
            edit.apply();
            return;
        }
        o oVar = o.f2854d;
        Object obj = map.get(oVar.b());
        o oVar2 = o.f2852b;
        Object obj2 = map.get(oVar2.b());
        o oVar3 = o.f2855e;
        Object obj3 = map.get(oVar3.b());
        if (obj == null || obj2 == null || obj3 == null) {
            return;
        }
        SharedPreferences.Editor edit2 = sharedPreferences.edit();
        edit2.putString(oVar.b(), obj.toString());
        edit2.putString(oVar2.b(), obj2.toString());
        edit2.putString(oVar3.b(), obj3.toString());
        edit2.apply();
        C2207H.f22397e.c(B.f2210e, f2720b.toString(), " \n\nSaving Cloudbridge settings from saved Prefs: \n================\n DATASETID: %s\n URL: %s \n ACCESSKEY: %s \n\n ", obj, obj2, obj3);
    }
}
