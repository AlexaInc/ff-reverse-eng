package com.beetalk.sdk.plugin.impl.tiktok;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import c1.g;
import c1.i;
import com.beetalk.sdk.X;
import com.beetalk.sdk.helper.C0704b;
import com.beetalk.sdk.helper.H;
import com.beetalk.sdk.tiktok.TiktokGreenScreenImageShareContent;
import com.beetalk.sdk.tiktok.TiktokGreenScreenVideoShareContent;
import com.beetalk.sdk.tiktok.TiktokImageShareContent;
import com.beetalk.sdk.tiktok.TiktokVideoShareContent;
import com.bytedance.sdk.open.tiktok.base.h;
import com.garena.android.share.model.ShareContent;
import com.garena.android.share.model.ShareImageContent;
import com.garena.android.share.model.ShareVideoContent;
import com.garena.pay.android.l;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class f extends com.beetalk.sdk.plugin.impl.tiktok.a<ShareContent> {

    /* renamed from: a, reason: collision with root package name */
    private a f10558a = null;

    /* JADX INFO: Access modifiers changed from: private */
    static class a {

        /* renamed from: a, reason: collision with root package name */
        private final WeakReference f10559a;

        /* renamed from: b, reason: collision with root package name */
        private b f10560b;

        /* renamed from: com.beetalk.sdk.plugin.impl.tiktok.f$a$a, reason: collision with other inner class name */
        class C0161a extends H {
            C0161a() {
            }

            @Override // com.beetalk.sdk.helper.H, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
                super.onActivityDestroyed(activity);
                activity.getApplication().unregisterActivityLifecycleCallbacks(this);
                a.this.b(activity);
            }
        }

        public a(Activity activity, b bVar) {
            this.f10559a = new WeakReference(activity);
            this.f10560b = bVar;
            activity.getApplication().registerActivityLifecycleCallbacks(new C0161a());
        }

        public void b(Activity activity) {
            b bVar = this.f10560b;
            if (bVar != null) {
                activity.unregisterReceiver(bVar);
                this.f10560b = null;
            }
        }
    }

    public static /* synthetic */ List k(f fVar, ShareContent shareContent) {
        fVar.getClass();
        return shareContent instanceof TiktokImageShareContent ? fVar.x((TiktokImageShareContent) shareContent) : shareContent instanceof TiktokGreenScreenImageShareContent ? fVar.v((TiktokGreenScreenImageShareContent) shareContent) : shareContent instanceof TiktokVideoShareContent ? fVar.y((TiktokVideoShareContent) shareContent) : shareContent instanceof TiktokGreenScreenVideoShareContent ? fVar.w((TiktokGreenScreenVideoShareContent) shareContent) : Collections.EMPTY_LIST;
    }

    public static /* synthetic */ Object l(f fVar, ShareContent shareContent, Activity activity, G1.a aVar, i iVar) {
        fVar.getClass();
        if (iVar.z()) {
            fVar.h(activity, l.ERROR.b().intValue(), iVar.u().getMessage());
            return null;
        }
        P1.b m5 = fVar.m(shareContent, new ArrayList((Collection) iVar.v()));
        fVar.f10558a = new a(activity, b.b(activity));
        if (aVar.b(m5)) {
            return null;
        }
        fVar.i(activity, l.APP_NOT_INSTALLED);
        return null;
    }

    private P1.b m(ShareContent shareContent, ArrayList arrayList) {
        P1.a aVar = P1.a.DEFAULT;
        com.bytedance.sdk.open.tiktok.base.f fVar = new com.bytedance.sdk.open.tiktok.base.f();
        boolean z5 = shareContent instanceof TiktokGreenScreenImageShareContent;
        if (z5 || (shareContent instanceof TiktokGreenScreenVideoShareContent)) {
            aVar = P1.a.GREEN_SCREEN;
        }
        if ((shareContent instanceof TiktokImageShareContent) || z5) {
            fVar.f10938a = new com.bytedance.sdk.open.tiktok.base.e(arrayList);
        } else {
            h hVar = new h();
            hVar.f10939a = arrayList;
            fVar.f10938a = hVar;
        }
        P1.b bVar = new P1.b();
        bVar.f1913h = fVar;
        bVar.f1302d = TiktokShareResponseActivity.class.getCanonicalName();
        bVar.f1912g = aVar;
        return bVar;
    }

    private Activity o() {
        a aVar = this.f10558a;
        if (aVar != null) {
            return (Activity) aVar.f10559a.get();
        }
        return null;
    }

    private static void p(Context context, Uri uri) {
        context.grantUriPermission("com.zhiliaoapp.musically", uri, 1);
        context.grantUriPermission("com.ss.android.ugc.trill", uri, 1);
    }

    private List v(TiktokGreenScreenImageShareContent tiktokGreenScreenImageShareContent) {
        Uri c5 = H2.b.c(tiktokGreenScreenImageShareContent.i(), "tiktok_share");
        p(X.M(), c5);
        return Collections.singletonList(c5.toString());
    }

    private List w(TiktokGreenScreenVideoShareContent tiktokGreenScreenVideoShareContent) {
        Uri e5 = H2.b.e(tiktokGreenScreenVideoShareContent.i(), "tiktok_share");
        p(X.M(), e5);
        return Collections.singletonList(e5.toString());
    }

    private List x(TiktokImageShareContent tiktokImageShareContent) {
        List<ShareImageContent> i5 = tiktokImageShareContent.i();
        ArrayList arrayList = new ArrayList(i5.size());
        int i6 = 0;
        for (ShareImageContent shareImageContent : i5) {
            StringBuilder sb = new StringBuilder();
            sb.append("tiktok_share");
            int i7 = i6 + 1;
            sb.append(i6);
            Uri c5 = H2.b.c(shareImageContent, sb.toString());
            p(X.M(), c5);
            arrayList.add(c5.toString());
            i6 = i7;
        }
        return arrayList;
    }

    private List y(TiktokVideoShareContent tiktokVideoShareContent) {
        List<ShareVideoContent> i5 = tiktokVideoShareContent.i();
        ArrayList arrayList = new ArrayList(i5.size());
        int i6 = 0;
        for (ShareVideoContent shareVideoContent : i5) {
            StringBuilder sb = new StringBuilder();
            sb.append("tiktok_share");
            int i7 = i6 + 1;
            sb.append(i6);
            Uri e5 = H2.b.e(shareVideoContent, sb.toString());
            p(X.M(), e5);
            arrayList.add(e5.toString());
            i6 = i7;
        }
        return arrayList;
    }

    @Override // com.beetalk.sdk.plugin.a
    public String d() {
        return "tiktok.share";
    }

    @Override // com.beetalk.sdk.plugin.a
    protected void h(Activity activity, int i5, String str) {
        super.h(activity, i5, str);
        a aVar = this.f10558a;
        if (aVar != null) {
            aVar.b(activity);
            this.f10558a = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.beetalk.sdk.plugin.a
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public void b(final Activity activity, final ShareContent shareContent) {
        a aVar = this.f10558a;
        if (aVar != null) {
            aVar.b(activity);
        }
        this.f10558a = null;
        final G1.a a5 = F1.d.a(activity);
        if (a5 == null) {
            h(activity, l.ERROR_IN_PARAMS.b().intValue(), "Tiktok SDK hasn't initialized, have you configured tiktok secret key?");
        } else {
            u(shareContent, C0704b.i(activity).c()).l(new g() { // from class: com.beetalk.sdk.plugin.impl.tiktok.d
                @Override // c1.g
                public final Object a(i iVar) {
                    return f.l(f.this, shareContent, activity, a5, iVar);
                }
            }, i.f9285k);
        }
    }

    public void q(Intent intent) {
        Activity o5 = o();
        if (o5 != null) {
            l lVar = l.ERROR_IN_PARAMS;
            h(o5, lVar.b().intValue(), lVar.d());
        }
    }

    public void r(M1.b bVar) {
        Activity o5 = o();
        if (o5 != null) {
            if (bVar.d()) {
                i(o5, l.SUCCESS);
                return;
            }
            h(o5, l.ERROR.b().intValue(), bVar.f1303a + ":" + bVar.f1304b);
        }
    }

    public void s() {
        Activity o5 = o();
        if (o5 != null) {
            l lVar = l.ERROR;
            h(o5, lVar.b().intValue(), lVar.d());
        }
    }

    public void t() {
        Activity o5 = o();
        if (o5 != null) {
            i(o5, l.SUCCESS);
        }
    }

    public i u(final ShareContent shareContent, c1.d dVar) {
        return !shareContent.t() ? i.s(new IllegalArgumentException(l.ERROR_IN_PARAMS.d())) : i.g(new Callable() { // from class: com.beetalk.sdk.plugin.impl.tiktok.e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return f.k(f.this, shareContent);
            }
        }, dVar);
    }
}
