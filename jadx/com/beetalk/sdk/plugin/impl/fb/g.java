package com.beetalk.sdk.plugin.impl.fb;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.beetalk.sdk.helper.C0713k;
import com.facebook.share.model.SharePhoto;
import com.facebook.share.model.SharePhotoContent;
import com.garena.pay.android.l;
import y2.C2511a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class g extends com.beetalk.sdk.plugin.impl.fb.a<byte[], com.beetalk.sdk.plugin.f> {

    class a extends com.beetalk.sdk.plugin.f {

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ Exception f10520e;

        a(Exception exc) {
            this.f10520e = exc;
            this.f10495c = g.this.d();
            this.f10493a = -1;
            this.f10496d = l.UNKNOWN_ERROR.b().intValue();
            this.f10494b = exc.getMessage();
        }
    }

    class b implements R1.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f10522a;

        b(Activity activity) {
            this.f10522a = activity;
        }

        @Override // R1.g
        public void a() {
            com.beetalk.sdk.plugin.f fVar = new com.beetalk.sdk.plugin.f();
            fVar.f10495c = g.this.d();
            fVar.f10496d = l.USER_CANCELLED.b().intValue();
            fVar.f10493a = -1;
            fVar.f10494b = "Send msg cancelled";
            com.beetalk.sdk.plugin.c.k().o(fVar, this.f10522a, g.this.d());
        }

        @Override // R1.g
        public void b(R1.j jVar) {
            com.beetalk.sdk.plugin.f fVar = new com.beetalk.sdk.plugin.f();
            fVar.f10495c = g.this.d();
            fVar.f10496d = l.UNKNOWN_ERROR.b().intValue();
            fVar.f10493a = -1;
            fVar.f10494b = jVar.getMessage();
            com.beetalk.sdk.plugin.c.k().o(fVar, this.f10522a, g.this.d());
        }

        @Override // R1.g
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onSuccess(C2511a c2511a) {
            com.beetalk.sdk.plugin.f fVar = new com.beetalk.sdk.plugin.f();
            fVar.f10495c = g.this.d();
            fVar.f10493a = 0;
            fVar.f10496d = l.SUCCESS.b().intValue();
            fVar.f10494b = "Successfully send msg";
            com.beetalk.sdk.plugin.c.k().o(fVar, this.f10522a, g.this.d());
        }
    }

    @Override // com.beetalk.sdk.plugin.a
    public String d() {
        return "facebook.messenger.send.image";
    }

    @Override // com.beetalk.sdk.plugin.a
    public Integer e() {
        return 2902;
    }

    @Override // com.beetalk.sdk.plugin.impl.fb.a
    public void k(Exception exc, Activity activity) {
        com.beetalk.sdk.plugin.c.k().o(new a(exc), activity, d());
    }

    @Override // com.beetalk.sdk.plugin.impl.fb.a
    public void m(Activity activity) {
        Bitmap bitmap;
        if (this.f10497a == null) {
            com.beetalk.sdk.plugin.f fVar = new com.beetalk.sdk.plugin.f();
            fVar.f10495c = d();
            fVar.f10496d = l.ERROR_IN_PARAMS.b().intValue();
            fVar.f10493a = -1;
            fVar.f10494b = "The content url is empty";
            com.beetalk.sdk.plugin.c.k().o(fVar, activity, d());
            return;
        }
        if (!A2.a.p(SharePhotoContent.class)) {
            com.beetalk.sdk.plugin.c.k().o(c(l.UNSUPPORTED_API.b().intValue(), "Cannot show Messenger dialog"), activity, d());
            return;
        }
        try {
            Object obj = this.f10497a;
            bitmap = BitmapFactory.decodeByteArray((byte[]) obj, 0, ((byte[]) obj).length);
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
            return;
        }
        SharePhotoContent.a n5 = new SharePhotoContent.a().n(new SharePhoto.a().k(bitmap).d());
        A2.a aVar = new A2.a(activity);
        aVar.j(this.f10498b, new b(activity));
        aVar.l(n5.p());
    }
}
