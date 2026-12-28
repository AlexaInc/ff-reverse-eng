package com.beetalk.sdk.plugin.impl.fb;

import android.app.Activity;
import android.os.Bundle;
import com.facebook.AccessToken;
import com.facebook.GraphRequest;
import com.garena.pay.android.l;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class j extends com.beetalk.sdk.plugin.impl.fb.a<Void, com.beetalk.sdk.plugin.f> {

    class a implements GraphRequest.d {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f10526a;

        a(Activity activity) {
            this.f10526a = activity;
        }

        @Override // com.facebook.GraphRequest.d
        public void a(JSONObject jSONObject, com.facebook.h hVar) {
            if (jSONObject == null) {
                j.this.q(this.f10526a, hVar.toString());
            } else {
                j.this.r(this.f10526a, jSONObject);
            }
        }
    }

    class b extends com.beetalk.sdk.plugin.f {

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ JSONObject f10528e;

        b(JSONObject jSONObject) {
            this.f10528e = jSONObject;
            this.f10493a = 0;
            this.f10496d = l.SUCCESS.b().intValue();
            this.f10494b = jSONObject.toString();
            this.f10495c = j.this.d();
        }
    }

    class c extends com.beetalk.sdk.plugin.f {

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f10530e;

        c(String str) {
            this.f10530e = str;
            this.f10493a = -1;
            this.f10496d = l.UNKNOWN_ERROR.b().intValue();
            this.f10494b = str;
            this.f10495c = j.this.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(Activity activity, String str) {
        com.beetalk.sdk.plugin.c.k().o(new c(str), activity, d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(Activity activity, JSONObject jSONObject) {
        com.beetalk.sdk.plugin.c.k().o(new b(jSONObject), activity, d());
    }

    @Override // com.beetalk.sdk.plugin.a
    public String d() {
        return "facebook.request.me";
    }

    @Override // com.beetalk.sdk.plugin.a
    public Integer e() {
        return 2885;
    }

    @Override // com.beetalk.sdk.plugin.impl.fb.a
    public void k(Exception exc, Activity activity) {
        q(activity, exc.getMessage());
    }

    @Override // com.beetalk.sdk.plugin.impl.fb.a
    public void m(Activity activity) {
        GraphRequest B5 = GraphRequest.B(AccessToken.m(), new a(activity));
        Bundle bundle = new Bundle();
        bundle.putString("fields", "id,name,email,birthday,first_name,last_name");
        B5.H(bundle);
        B5.l();
    }
}
