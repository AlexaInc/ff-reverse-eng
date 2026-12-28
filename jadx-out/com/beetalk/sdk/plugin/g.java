package com.beetalk.sdk.plugin;

/* loaded from: /home/user/ff_apk/classes.dex */
public class g {
    public static java.util.Vector a(java.util.List list) {
        java.util.Vector vector = new java.util.Vector();
        try {
            java.util.Iterator it = list.iterator();
            while (it.hasNext()) {
                com.beetalk.sdk.networking.model.FriendGroup friendGroup = (com.beetalk.sdk.networking.model.FriendGroup) it.next();
                k1.b.a aVar = new k1.b.a();
                aVar.f26158a = friendGroup.b();
                java.util.List a9 = friendGroup.a();
                java.util.List c9 = friendGroup.c();
                int size = a9.size();
                int size2 = c9.size();
                aVar.f26159b = new java.util.Vector(size);
                aVar.f26160c = new java.util.Vector(size);
                for (int i9 = 0; i9 < size; i9++) {
                    k1.b.d dVar = new k1.b.d();
                    dVar.f26163a = (java.lang.String) a9.get(i9);
                    if (i9 < size2) {
                        dVar.f26164b = new java.math.BigInteger((java.lang.String) c9.get(i9)).toString();
                    }
                    aVar.f26159b.add(dVar.f26163a);
                    aVar.f26160c.add(dVar);
                }
                vector.add(aVar);
            }
            return vector;
        } catch (java.lang.Exception e9) {
            com.beetalk.sdk.helper.C1073k.b(e9);
            return null;
        }
    }

    public static java.util.Vector b(org.json.JSONObject jSONObject) {
        java.util.Vector vector = new java.util.Vector();
        try {
            org.json.JSONArray jSONArray = jSONObject.getJSONArray("friends");
            for (int i9 = 0; i9 < jSONArray.length(); i9++) {
                k1.b.g gVar = new k1.b.g();
                org.json.JSONObject jSONObject2 = jSONArray.getJSONObject(i9);
                gVar.f26168a = jSONObject2.optString("open_id");
                gVar.f26167f = jSONObject2.optInt("platform");
                gVar.f26171d = jSONObject2.optInt("gender");
                gVar.f26169b = jSONObject2.optString("nickname");
                gVar.f26170c = jSONObject2.optString("icon");
                vector.add(gVar);
            }
            return vector;
        } catch (org.json.JSONException e9) {
            com.beetalk.sdk.helper.C1073k.b(e9);
            return null;
        }
    }
}
