package com.beetalk.sdk.plugin;

import com.beetalk.sdk.helper.C0713k;
import com.beetalk.sdk.networking.model.FriendGroup;
import java.math.BigInteger;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;
import k1.b;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class g {
    public static Vector a(List list) {
        Vector vector = new Vector();
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                FriendGroup friendGroup = (FriendGroup) it.next();
                b.a aVar = new b.a();
                aVar.f19582a = friendGroup.b();
                List a5 = friendGroup.a();
                List c5 = friendGroup.c();
                int size = a5.size();
                int size2 = c5.size();
                aVar.f19583b = new Vector(size);
                aVar.f19584c = new Vector(size);
                for (int i5 = 0; i5 < size; i5++) {
                    b.d dVar = new b.d();
                    dVar.f19587a = (String) a5.get(i5);
                    if (i5 < size2) {
                        dVar.f19588b = new BigInteger((String) c5.get(i5)).toString();
                    }
                    aVar.f19583b.add(dVar.f19587a);
                    aVar.f19584c.add(dVar);
                }
                vector.add(aVar);
            }
            return vector;
        } catch (Exception e5) {
            C0713k.b(e5);
            return null;
        }
    }

    public static Vector b(JSONObject jSONObject) {
        Vector vector = new Vector();
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("friends");
            for (int i5 = 0; i5 < jSONArray.length(); i5++) {
                b.g gVar = new b.g();
                JSONObject jSONObject2 = jSONArray.getJSONObject(i5);
                gVar.f19592a = jSONObject2.optString("open_id");
                gVar.f19591f = jSONObject2.optInt("platform");
                gVar.f19595d = jSONObject2.optInt("gender");
                gVar.f19593b = jSONObject2.optString("nickname");
                gVar.f19594c = jSONObject2.optString("icon");
                vector.add(gVar);
            }
            return vector;
        } catch (JSONException e5) {
            C0713k.b(e5);
            return null;
        }
    }
}
