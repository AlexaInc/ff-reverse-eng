package com.beetalk.sdk.plugin.impl.fb;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.beetalk.sdk.helper.C0713k;
import com.beetalk.sdk.helper.t;
import com.facebook.share.model.SharePhoto;
import com.facebook.share.model.SharePhotoContent;
import com.garena.pay.android.l;
import n1.C2199b;
import y2.C2511a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class h extends com.beetalk.sdk.plugin.impl.fb.a<C2199b, com.beetalk.sdk.plugin.f> {

    class a implements R1.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f10524a;

        a(Activity activity) {
            this.f10524a = activity;
        }

        @Override // R1.g
        public void a() {
            com.beetalk.sdk.plugin.c.k().o(h.this.c(l.USER_CANCELLED.b().intValue(), "User cancelled"), this.f10524a, h.this.d());
        }

        @Override // R1.g
        public void b(R1.j jVar) {
            if (jVar instanceof R1.l) {
                com.beetalk.sdk.plugin.c.k().o(h.this.c(l.USER_CANCELLED.b().intValue(), "User cancelled"), this.f10524a, h.this.d());
            } else {
                com.beetalk.sdk.plugin.c.k().o(h.this.c(l.UNKNOWN_ERROR.b().intValue(), jVar.getMessage()), this.f10524a, h.this.d());
            }
        }

        @Override // R1.g
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onSuccess(C2511a c2511a) {
            com.beetalk.sdk.plugin.c.k().o(h.this.c(l.SUCCESS.b().intValue(), "Success"), this.f10524a, h.this.d());
        }
    }

    @Override // com.beetalk.sdk.plugin.a
    public String d() {
        return "facebook.share";
    }

    @Override // com.beetalk.sdk.plugin.a
    public Integer e() {
        return 2880;
    }

    @Override // com.beetalk.sdk.plugin.impl.fb.a
    public void k(Exception exc, Activity activity) {
        com.beetalk.sdk.plugin.f fVar = new com.beetalk.sdk.plugin.f();
        fVar.f10495c = d();
        fVar.f10496d = l.UNKNOWN_ERROR.b().intValue();
        fVar.f10493a = -1;
        fVar.f10494b = exc.getMessage();
        com.beetalk.sdk.plugin.c.k().o(fVar, activity, d());
    }

    @Override // com.beetalk.sdk.plugin.impl.fb.a
    public void m(Activity activity) {
        Bitmap bitmap;
        if (!A2.b.p(SharePhotoContent.class)) {
            com.beetalk.sdk.plugin.c.k().o(c(l.UNSUPPORTED_API.b().intValue(), "Facebook App is not installed."), activity, d());
            return;
        }
        A2.b t5 = t(activity);
        try {
            Object obj = this.f10497a;
            bitmap = BitmapFactory.decodeByteArray(((C2199b) obj).f22366f, 0, ((C2199b) obj).f22366f.length);
        } catch (Exception e5) {
            C0713k.b(e5);
            bitmap = null;
        } catch (OutOfMemoryError unused) {
            C0713k.c("Failed to create bitmap: out of memory", new Object[0]);
            com.beetalk.sdk.plugin.c.k().o(c(l.DECODE_IMAGE_FAILED.b().intValue(), "Failed to create bitmap: out of memory"), activity, d());
            return;
        }
        if (bitmap == null) {
            com.beetalk.sdk.plugin.c.k().o(c(l.DECODE_IMAGE_FAILED.b().intValue(), "Failed to create bitmap"), activity, d());
        } else {
            t5.l(new SharePhotoContent.a().n(new SharePhoto.a().k(bitmap).d()).p());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.beetalk.sdk.plugin.impl.fb.a, com.beetalk.sdk.plugin.a
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public void b(Activity activity, C2199b c2199b) {
        if (c2199b == null) {
            g(activity, l.ERROR_IN_PARAMS.b().intValue());
        } else if (!u() || t.u("com.facebook.katana", activity)) {
            super.b(activity, c2199b);
        } else {
            com.beetalk.sdk.plugin.c.k().o(c(l.UNSUPPORTED_API.b().intValue(), "Facebook App is not installed."), activity, d());
        }
    }

    protected A2.b t(Activity activity) {
        A2.b bVar = new A2.b(activity);
        bVar.j(this.f10498b, new a(activity));
        return bVar;
    }

    protected boolean u() {
        return true;
    }
}
