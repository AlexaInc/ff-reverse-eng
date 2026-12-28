package com.beetalk.sdk.plugin.impl.fb;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import com.facebook.share.model.ShareLinkContent;
import com.garena.pay.android.l;
import n1.C2199b;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class b extends h {

    class a extends com.beetalk.sdk.plugin.f {

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ Exception f10501e;

        a(Exception exc) {
            this.f10501e = exc;
            this.f10493a = -1;
            this.f10496d = l.UNKNOWN_ERROR.b().intValue();
            this.f10494b = exc.getMessage();
            this.f10495c = "facebook.share.fallback";
        }
    }

    @Override // com.beetalk.sdk.plugin.impl.fb.h, com.beetalk.sdk.plugin.a
    public String d() {
        return "facebook.share.fallback";
    }

    @Override // com.beetalk.sdk.plugin.impl.fb.h, com.beetalk.sdk.plugin.a
    public Integer e() {
        return 2881;
    }

    @Override // com.beetalk.sdk.plugin.impl.fb.h, com.beetalk.sdk.plugin.impl.fb.a
    public void k(Exception exc, Activity activity) {
        com.beetalk.sdk.plugin.c.k().o(new a(exc), activity, d());
    }

    @Override // com.beetalk.sdk.plugin.impl.fb.h, com.beetalk.sdk.plugin.impl.fb.a
    public void m(Activity activity) {
        C2199b c2199b = (C2199b) this.f10497a;
        try {
            t(activity).l(((ShareLinkContent.a) new ShareLinkContent.a().h(!TextUtils.isEmpty(c2199b.f22364d) ? Uri.parse(c2199b.f22364d) : null)).n());
        } catch (Exception unused) {
            com.beetalk.sdk.plugin.c.k().o(c(l.ERROR.b().intValue(), "Error Uri."), activity, d());
        }
    }

    @Override // com.beetalk.sdk.plugin.impl.fb.h
    protected boolean u() {
        return false;
    }
}
