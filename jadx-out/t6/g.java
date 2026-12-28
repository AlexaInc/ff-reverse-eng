package t6;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class g extends t6.d {
    g() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // t6.d
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public s6.C3226h b(org.json.JSONObject jSONObject) {
        return new s6.C3226h.b().k(jSONObject.getString("issuer")).h(jSONObject.getString("authorization_endpoint")).o(jSONObject.getString("token_endpoint")).l(jSONObject.getString("jwks_uri")).m(y6.AbstractC3483b.a(jSONObject.getJSONArray("response_types_supported"))).n(y6.AbstractC3483b.a(jSONObject.getJSONArray("subject_types_supported"))).j(y6.AbstractC3483b.a(jSONObject.getJSONArray("id_token_signing_alg_values_supported"))).i();
    }
}
