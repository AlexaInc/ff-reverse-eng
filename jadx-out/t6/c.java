package t6;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class c extends t6.d {
    c() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // t6.d
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public s6.C3225g b(org.json.JSONObject jSONObject) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        org.json.JSONArray jSONArray = jSONObject.getJSONArray("keys");
        for (int i9 = 0; i9 < jSONArray.length(); i9++) {
            org.json.JSONObject jSONObject2 = jSONArray.getJSONObject(i9);
            arrayList.add(new s6.C3225g.c.a().l(jSONObject2.getString("kty")).h(jSONObject2.getString(io.jsonwebtoken.JwsHeader.ALGORITHM)).m(jSONObject2.getString("use")).k(jSONObject2.getString(io.jsonwebtoken.JwsHeader.KEY_ID)).j(jSONObject2.getString("crv")).n(jSONObject2.getString("x")).o(jSONObject2.getString("y")).i());
        }
        return new s6.C3225g.b().c(arrayList).b();
    }
}
