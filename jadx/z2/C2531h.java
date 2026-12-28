package z2;

import G7.G;
import android.graphics.Bitmap;
import android.net.Uri;
import com.facebook.share.model.ShareCameraEffectContent;
import com.facebook.share.model.ShareContent;
import com.facebook.share.model.ShareLinkContent;
import com.facebook.share.model.ShareMedia;
import com.facebook.share.model.ShareMediaContent;
import com.facebook.share.model.SharePhoto;
import com.facebook.share.model.SharePhotoContent;
import com.facebook.share.model.ShareStoryContent;
import com.facebook.share.model.ShareVideo;
import com.facebook.share.model.ShareVideoContent;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import n2.W;
import n2.X;

/* renamed from: z2.h, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2531h {

    /* renamed from: a, reason: collision with root package name */
    public static final C2531h f24102a = new C2531h();

    /* renamed from: b, reason: collision with root package name */
    private static final c f24103b = new d();

    /* renamed from: c, reason: collision with root package name */
    private static final c f24104c = new c();

    /* renamed from: d, reason: collision with root package name */
    private static final c f24105d = new a();

    /* renamed from: e, reason: collision with root package name */
    private static final c f24106e = new b();

    /* renamed from: z2.h$a */
    private static final class a extends c {
        @Override // z2.C2531h.c
        public void b(ShareLinkContent shareLinkContent) {
            Intrinsics.checkNotNullParameter(shareLinkContent, "linkContent");
            if (!W.d0(shareLinkContent.r())) {
                throw new R1.j("Cannot share link content with quote using the share api");
            }
        }

        @Override // z2.C2531h.c
        public void d(ShareMediaContent shareMediaContent) {
            Intrinsics.checkNotNullParameter(shareMediaContent, "mediaContent");
            throw new R1.j("Cannot share ShareMediaContent using the share api");
        }

        @Override // z2.C2531h.c
        public void e(SharePhoto sharePhoto) {
            Intrinsics.checkNotNullParameter(sharePhoto, "photo");
            C2531h.f24102a.v(sharePhoto, this);
        }

        @Override // z2.C2531h.c
        public void i(ShareVideoContent shareVideoContent) {
            Intrinsics.checkNotNullParameter(shareVideoContent, "videoContent");
            if (!W.d0(shareVideoContent.n())) {
                throw new R1.j("Cannot share video content with place IDs using the share api");
            }
            if (!W.e0(shareVideoContent.m())) {
                throw new R1.j("Cannot share video content with people IDs using the share api");
            }
            if (!W.d0(shareVideoContent.o())) {
                throw new R1.j("Cannot share video content with referrer URL using the share api");
            }
        }
    }

    /* renamed from: z2.h$b */
    private static final class b extends c {
        @Override // z2.C2531h.c
        public void g(ShareStoryContent shareStoryContent) {
            C2531h.f24102a.y(shareStoryContent, this);
        }
    }

    /* renamed from: z2.h$c */
    public static class c {
        public void a(ShareCameraEffectContent shareCameraEffectContent) {
            Intrinsics.checkNotNullParameter(shareCameraEffectContent, "cameraEffectContent");
            C2531h.f24102a.l(shareCameraEffectContent);
        }

        public void b(ShareLinkContent shareLinkContent) {
            Intrinsics.checkNotNullParameter(shareLinkContent, "linkContent");
            C2531h.f24102a.q(shareLinkContent, this);
        }

        public void c(ShareMedia shareMedia) {
            Intrinsics.checkNotNullParameter(shareMedia, "medium");
            C2531h.s(shareMedia, this);
        }

        public void d(ShareMediaContent shareMediaContent) {
            Intrinsics.checkNotNullParameter(shareMediaContent, "mediaContent");
            C2531h.f24102a.r(shareMediaContent, this);
        }

        public void e(SharePhoto sharePhoto) {
            Intrinsics.checkNotNullParameter(sharePhoto, "photo");
            C2531h.f24102a.w(sharePhoto, this);
        }

        public void f(SharePhotoContent sharePhotoContent) {
            Intrinsics.checkNotNullParameter(sharePhotoContent, "photoContent");
            C2531h.f24102a.u(sharePhotoContent, this);
        }

        public void g(ShareStoryContent shareStoryContent) {
            C2531h.f24102a.y(shareStoryContent, this);
        }

        public void h(ShareVideo shareVideo) {
            C2531h.f24102a.z(shareVideo, this);
        }

        public void i(ShareVideoContent shareVideoContent) {
            Intrinsics.checkNotNullParameter(shareVideoContent, "videoContent");
            C2531h.f24102a.A(shareVideoContent, this);
        }
    }

    /* renamed from: z2.h$d */
    private static final class d extends c {
        @Override // z2.C2531h.c
        public void d(ShareMediaContent shareMediaContent) {
            Intrinsics.checkNotNullParameter(shareMediaContent, "mediaContent");
            throw new R1.j("Cannot share ShareMediaContent via web sharing dialogs");
        }

        @Override // z2.C2531h.c
        public void e(SharePhoto sharePhoto) {
            Intrinsics.checkNotNullParameter(sharePhoto, "photo");
            C2531h.f24102a.x(sharePhoto, this);
        }

        @Override // z2.C2531h.c
        public void i(ShareVideoContent shareVideoContent) {
            Intrinsics.checkNotNullParameter(shareVideoContent, "videoContent");
            throw new R1.j("Cannot share ShareVideoContent via web sharing dialogs");
        }
    }

    private C2531h() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A(ShareVideoContent shareVideoContent, c cVar) {
        cVar.h(shareVideoContent.y());
        SharePhoto w5 = shareVideoContent.w();
        if (w5 != null) {
            cVar.e(w5);
        }
    }

    private final void k(ShareContent shareContent, c cVar) {
        if (shareContent == null) {
            throw new R1.j("Must provide non-null content to share");
        }
        if (shareContent instanceof ShareLinkContent) {
            cVar.b((ShareLinkContent) shareContent);
            return;
        }
        if (shareContent instanceof SharePhotoContent) {
            cVar.f((SharePhotoContent) shareContent);
            return;
        }
        if (shareContent instanceof ShareVideoContent) {
            cVar.i((ShareVideoContent) shareContent);
            return;
        }
        if (shareContent instanceof ShareMediaContent) {
            cVar.d((ShareMediaContent) shareContent);
        } else if (shareContent instanceof ShareCameraEffectContent) {
            cVar.a((ShareCameraEffectContent) shareContent);
        } else if (shareContent instanceof ShareStoryContent) {
            cVar.g((ShareStoryContent) shareContent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(ShareCameraEffectContent shareCameraEffectContent) {
        if (W.d0(shareCameraEffectContent.v())) {
            throw new R1.j("Must specify a non-empty effectId");
        }
    }

    public static final void m(ShareContent shareContent) {
        f24102a.k(shareContent, f24104c);
    }

    public static final void n(ShareContent shareContent) {
        f24102a.k(shareContent, f24104c);
    }

    public static final void o(ShareContent shareContent) {
        f24102a.k(shareContent, f24106e);
    }

    public static final void p(ShareContent shareContent) {
        f24102a.k(shareContent, f24103b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q(ShareLinkContent shareLinkContent, c cVar) {
        Uri i5 = shareLinkContent.i();
        if (i5 != null && !W.f0(i5)) {
            throw new R1.j("Content Url must be an http:// or https:// url");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r(ShareMediaContent shareMediaContent, c cVar) {
        List r5 = shareMediaContent.r();
        if (r5 == null || r5.isEmpty()) {
            throw new R1.j("Must specify at least one medium in ShareMediaContent.");
        }
        if (r5.size() <= 6) {
            Iterator it = r5.iterator();
            while (it.hasNext()) {
                cVar.c((ShareMedia) it.next());
            }
        } else {
            G g5 = G.a;
            String format = String.format(Locale.ROOT, "Cannot add more than %d media.", Arrays.copyOf(new Object[]{6}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(locale, format, *args)");
            throw new R1.j(format);
        }
    }

    public static final void s(ShareMedia shareMedia, c cVar) {
        Intrinsics.checkNotNullParameter(shareMedia, "medium");
        Intrinsics.checkNotNullParameter(cVar, "validator");
        if (shareMedia instanceof SharePhoto) {
            cVar.e((SharePhoto) shareMedia);
        } else {
            if (shareMedia instanceof ShareVideo) {
                cVar.h((ShareVideo) shareMedia);
                return;
            }
            G g5 = G.a;
            String format = String.format(Locale.ROOT, "Invalid media type: %s", Arrays.copyOf(new Object[]{shareMedia.getClass().getSimpleName()}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(locale, format, *args)");
            throw new R1.j(format);
        }
    }

    private final void t(SharePhoto sharePhoto) {
        if (sharePhoto == null) {
            throw new R1.j("Cannot share a null SharePhoto");
        }
        Bitmap m5 = sharePhoto.m();
        Uri o5 = sharePhoto.o();
        if (m5 == null && o5 == null) {
            throw new R1.j("SharePhoto does not have a Bitmap or ImageUrl specified");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u(SharePhotoContent sharePhotoContent, c cVar) {
        List r5 = sharePhotoContent.r();
        if (r5 == null || r5.isEmpty()) {
            throw new R1.j("Must specify at least one Photo in SharePhotoContent.");
        }
        if (r5.size() <= 6) {
            Iterator it = r5.iterator();
            while (it.hasNext()) {
                cVar.e((SharePhoto) it.next());
            }
        } else {
            G g5 = G.a;
            String format = String.format(Locale.ROOT, "Cannot add more than %d photos.", Arrays.copyOf(new Object[]{6}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(locale, format, *args)");
            throw new R1.j(format);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v(SharePhoto sharePhoto, c cVar) {
        t(sharePhoto);
        Bitmap m5 = sharePhoto.m();
        Uri o5 = sharePhoto.o();
        if (m5 == null && W.f0(o5)) {
            throw new R1.j("Cannot set the ImageUrl of a SharePhoto to the Uri of an image on the web when sharing SharePhotoContent");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w(SharePhoto sharePhoto, c cVar) {
        v(sharePhoto, cVar);
        if (sharePhoto.m() == null && W.f0(sharePhoto.o())) {
            return;
        }
        X.d(com.facebook.e.l());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x(SharePhoto sharePhoto, c cVar) {
        t(sharePhoto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y(ShareStoryContent shareStoryContent, c cVar) {
        if (shareStoryContent == null || (shareStoryContent.v() == null && shareStoryContent.y() == null)) {
            throw new R1.j("Must pass the Facebook app a background asset, a sticker asset, or both");
        }
        if (shareStoryContent.v() != null) {
            cVar.c(shareStoryContent.v());
        }
        if (shareStoryContent.y() != null) {
            cVar.e(shareStoryContent.y());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z(ShareVideo shareVideo, c cVar) {
        if (shareVideo == null) {
            throw new R1.j("Cannot share a null ShareVideo");
        }
        Uri m5 = shareVideo.m();
        if (m5 == null) {
            throw new R1.j("ShareVideo does not have a LocalUrl specified");
        }
        if (!W.Y(m5) && !W.b0(m5)) {
            throw new R1.j("ShareVideo must reference a video that is on the device");
        }
    }
}
