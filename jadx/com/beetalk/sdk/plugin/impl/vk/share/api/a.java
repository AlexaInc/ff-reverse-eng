package com.beetalk.sdk.plugin.impl.vk.share.api;

import H6.i;
import H6.o;
import H6.p;
import H6.x;
import K6.h;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import w1.C2434a;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class a extends M6.a {

    @Metadata
    /* renamed from: com.beetalk.sdk.plugin.impl.vk.share.api.a$a, reason: collision with other inner class name */
    private static final class C0163a implements o {
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public C2434a a(JSONObject jSONObject) {
            Intrinsics.checkNotNullParameter(jSONObject, "responseJson");
            try {
                JSONObject jSONObject2 = jSONObject.getJSONArray("response").getJSONObject(0);
                String string = jSONObject2.getString("photo_100");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = jSONObject2.getString("first_name");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String string3 = jSONObject2.getString("last_name");
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                String string4 = jSONObject2.getString("screen_name");
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                return new C2434a(string, string2, string3, string4);
            } catch (JSONException e5) {
                throw new h(e5);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C2434a onExecute(p pVar) {
        Intrinsics.checkNotNullParameter(pVar, "manager");
        return (C2434a) pVar.f(new x.a().v("users.get").b("user_ids", Long.valueOf(i.o().getValue())).c("fields", "photo_100,screen_name,first_name,last_name").z(pVar.h().u()).e(), new C0163a());
    }
}
