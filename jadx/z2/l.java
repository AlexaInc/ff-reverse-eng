package z2;

import R1.A;
import R1.InterfaceC0330e;
import S1.F;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import com.facebook.AccessToken;
import com.facebook.GraphRequest;
import com.facebook.share.model.CameraEffectTextures;
import com.facebook.share.model.ShareCameraEffectContent;
import com.facebook.share.model.ShareMedia;
import com.facebook.share.model.ShareMediaContent;
import com.facebook.share.model.SharePhoto;
import com.facebook.share.model.SharePhotoContent;
import com.facebook.share.model.ShareStoryContent;
import com.facebook.share.model.ShareVideo;
import com.facebook.share.model.ShareVideoContent;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import n2.C2208I;
import n2.C2210K;
import n2.C2214a;
import n2.C2218e;
import n2.W;
import y2.C2511a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public static final l f24119a = new l();

    public static final class a extends AbstractC2530g {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ R1.g f24120b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(R1.g gVar) {
            super(gVar);
            this.f24120b = gVar;
        }

        @Override // z2.AbstractC2530g
        public void a(C2214a c2214a) {
            Intrinsics.checkNotNullParameter(c2214a, "appCall");
            l.q(this.f24120b);
        }

        @Override // z2.AbstractC2530g
        public void b(C2214a c2214a, R1.j jVar) {
            Intrinsics.checkNotNullParameter(c2214a, "appCall");
            Intrinsics.checkNotNullParameter(jVar, "error");
            l.r(this.f24120b, jVar);
        }

        @Override // z2.AbstractC2530g
        public void c(C2214a c2214a, Bundle bundle) {
            Intrinsics.checkNotNullParameter(c2214a, "appCall");
            if (bundle != null) {
                String h5 = l.h(bundle);
                if (h5 == null || StringsKt.y("post", h5, true)) {
                    l.s(this.f24120b, l.j(bundle));
                } else if (StringsKt.y("cancel", h5, true)) {
                    l.q(this.f24120b);
                } else {
                    l.r(this.f24120b, new R1.j("UnknownError"));
                }
            }
        }
    }

    private l() {
    }

    private final C2214a c(int i5, int i6, Intent intent) {
        UUID r5 = C2210K.r(intent);
        if (r5 == null) {
            return null;
        }
        return C2214a.f22462d.b(r5, i5);
    }

    private final C2208I.a d(UUID uuid, Uri uri, Bitmap bitmap) {
        if (bitmap != null) {
            return C2208I.d(uuid, bitmap);
        }
        if (uri != null) {
            return C2208I.e(uuid, uri);
        }
        return null;
    }

    private final C2208I.a e(UUID uuid, ShareMedia shareMedia) {
        Uri uri;
        Bitmap bitmap;
        if (shareMedia instanceof SharePhoto) {
            SharePhoto sharePhoto = (SharePhoto) shareMedia;
            bitmap = sharePhoto.m();
            uri = sharePhoto.o();
        } else if (shareMedia instanceof ShareVideo) {
            uri = ((ShareVideo) shareMedia).m();
            bitmap = null;
        } else {
            uri = null;
            bitmap = null;
        }
        return d(uuid, uri, bitmap);
    }

    public static final Bundle f(ShareStoryContent shareStoryContent, UUID uuid) {
        Intrinsics.checkNotNullParameter(uuid, "appCallId");
        Bundle bundle = null;
        if (shareStoryContent != null && shareStoryContent.v() != null) {
            ShareMedia v5 = shareStoryContent.v();
            C2208I.a e5 = f24119a.e(uuid, v5);
            if (e5 == null) {
                return null;
            }
            bundle = new Bundle();
            bundle.putString("type", v5.l().name());
            bundle.putString("uri", e5.b());
            String n5 = n(e5.e());
            if (n5 != null) {
                W.s0(bundle, "extension", n5);
            }
            C2208I.a(CollectionsKt.e(e5));
        }
        return bundle;
    }

    public static final List g(ShareMediaContent shareMediaContent, UUID uuid) {
        List<ShareMedia> r5;
        Bundle bundle;
        Intrinsics.checkNotNullParameter(uuid, "appCallId");
        if (shareMediaContent == null || (r5 = shareMediaContent.r()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (ShareMedia shareMedia : r5) {
            C2208I.a e5 = f24119a.e(uuid, shareMedia);
            if (e5 == null) {
                bundle = null;
            } else {
                arrayList.add(e5);
                bundle = new Bundle();
                bundle.putString("type", shareMedia.l().name());
                bundle.putString("uri", e5.b());
            }
            if (bundle != null) {
                arrayList2.add(bundle);
            }
        }
        C2208I.a(arrayList);
        return arrayList2;
    }

    public static final String h(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "result");
        return bundle.containsKey("completionGesture") ? bundle.getString("completionGesture") : bundle.getString("com.facebook.platform.extra.COMPLETION_GESTURE");
    }

    public static final List i(SharePhotoContent sharePhotoContent, UUID uuid) {
        List r5;
        Intrinsics.checkNotNullParameter(uuid, "appCallId");
        if (sharePhotoContent == null || (r5 = sharePhotoContent.r()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = r5.iterator();
        while (it.hasNext()) {
            C2208I.a e5 = f24119a.e(uuid, (SharePhoto) it.next());
            if (e5 != null) {
                arrayList.add(e5);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.v(arrayList, 10));
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            arrayList2.add(((C2208I.a) obj).b());
        }
        C2208I.a(arrayList);
        return arrayList2;
    }

    public static final String j(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "result");
        return bundle.containsKey("postId") ? bundle.getString("postId") : bundle.containsKey("com.facebook.platform.extra.POST_ID") ? bundle.getString("com.facebook.platform.extra.POST_ID") : bundle.getString("post_id");
    }

    public static final AbstractC2530g k(R1.g gVar) {
        return new a(gVar);
    }

    public static final Bundle l(ShareStoryContent shareStoryContent, UUID uuid) {
        Intrinsics.checkNotNullParameter(uuid, "appCallId");
        if (shareStoryContent == null || shareStoryContent.y() == null) {
            return null;
        }
        new ArrayList().add(shareStoryContent.y());
        C2208I.a e5 = f24119a.e(uuid, shareStoryContent.y());
        if (e5 == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("uri", e5.b());
        String n5 = n(e5.e());
        if (n5 != null) {
            W.s0(bundle, "extension", n5);
        }
        C2208I.a(CollectionsKt.e(e5));
        return bundle;
    }

    public static final Bundle m(ShareCameraEffectContent shareCameraEffectContent, UUID uuid) {
        CameraEffectTextures w5;
        Intrinsics.checkNotNullParameter(uuid, "appCallId");
        if (shareCameraEffectContent == null || (w5 = shareCameraEffectContent.w()) == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        ArrayList arrayList = new ArrayList();
        for (String str : w5.n()) {
            C2208I.a d5 = f24119a.d(uuid, w5.m(str), w5.l(str));
            if (d5 != null) {
                arrayList.add(d5);
                bundle.putString(str, d5.b());
            }
        }
        C2208I.a(arrayList);
        return bundle;
    }

    public static final String n(Uri uri) {
        if (uri == null) {
            return null;
        }
        String uri2 = uri.toString();
        Intrinsics.checkNotNullExpressionValue(uri2, "toString(...)");
        int e02 = StringsKt.e0(uri2, '.', 0, false, 6, (Object) null);
        if (e02 == -1) {
            return null;
        }
        String substring = uri2.substring(e02);
        Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String).substring(startIndex)");
        return substring;
    }

    public static final String o(ShareVideoContent shareVideoContent, UUID uuid) {
        ShareVideo y5;
        Uri m5;
        Intrinsics.checkNotNullParameter(uuid, "appCallId");
        if (shareVideoContent == null || (y5 = shareVideoContent.y()) == null || (m5 = y5.m()) == null) {
            return null;
        }
        C2208I.a e5 = C2208I.e(uuid, m5);
        C2208I.a(CollectionsKt.e(e5));
        return e5.b();
    }

    public static final boolean p(int i5, int i6, Intent intent, AbstractC2530g abstractC2530g) {
        C2214a c5 = f24119a.c(i5, i6, intent);
        if (c5 == null) {
            return false;
        }
        C2208I.c(c5.c());
        if (abstractC2530g == null) {
            return true;
        }
        R1.j t5 = intent != null ? C2210K.t(C2210K.s(intent)) : null;
        if (t5 == null) {
            abstractC2530g.c(c5, intent != null ? C2210K.A(intent) : null);
        } else if (t5 instanceof R1.l) {
            abstractC2530g.a(c5);
        } else {
            abstractC2530g.b(c5, t5);
        }
        return true;
    }

    public static final void q(R1.g gVar) {
        f24119a.t("cancelled", null);
        if (gVar != null) {
            gVar.a();
        }
    }

    public static final void r(R1.g gVar, R1.j jVar) {
        Intrinsics.checkNotNullParameter(jVar, "ex");
        f24119a.t("error", jVar.getMessage());
        if (gVar != null) {
            gVar.b(jVar);
        }
    }

    public static final void s(R1.g gVar, String str) {
        f24119a.t("succeeded", null);
        if (gVar != null) {
            gVar.onSuccess(new C2511a(str));
        }
    }

    private final void t(String str, String str2) {
        F f5 = new F(com.facebook.e.l());
        Bundle bundle = new Bundle();
        bundle.putString("fb_share_dialog_outcome", str);
        if (str2 != null) {
            bundle.putString("error_message", str2);
        }
        f5.g("fb_share_dialog_result", bundle);
    }

    public static final GraphRequest u(AccessToken accessToken, Uri uri, GraphRequest.b bVar) {
        Intrinsics.checkNotNullParameter(uri, "imageUri");
        String path = uri.getPath();
        if (W.b0(uri) && path != null) {
            return v(accessToken, new File(path), bVar);
        }
        if (!W.Y(uri)) {
            throw new R1.j("The image Uri must be either a file:// or content:// Uri");
        }
        GraphRequest.ParcelableResourceWithMimeType parcelableResourceWithMimeType = new GraphRequest.ParcelableResourceWithMimeType(uri, "image/png");
        Bundle bundle = new Bundle(1);
        bundle.putParcelable("file", parcelableResourceWithMimeType);
        return new GraphRequest(accessToken, "me/staging_resources", bundle, A.f2202b, bVar, null, 32, null);
    }

    public static final GraphRequest v(AccessToken accessToken, File file, GraphRequest.b bVar) {
        GraphRequest.ParcelableResourceWithMimeType parcelableResourceWithMimeType = new GraphRequest.ParcelableResourceWithMimeType(ParcelFileDescriptor.open(file, 268435456), "image/png");
        Bundle bundle = new Bundle(1);
        bundle.putParcelable("file", parcelableResourceWithMimeType);
        return new GraphRequest(accessToken, "me/staging_resources", bundle, A.f2202b, bVar, null, 32, null);
    }

    public static final void w(final int i5, InterfaceC0330e interfaceC0330e, final R1.g gVar) {
        if (!(interfaceC0330e instanceof C2218e)) {
            throw new R1.j("Unexpected CallbackManager, please use the provided Factory.");
        }
        ((C2218e) interfaceC0330e).c(i5, new C2218e.a() { // from class: z2.j
            @Override // n2.C2218e.a
            public final boolean a(int i6, Intent intent) {
                boolean x5;
                x5 = l.x(i5, gVar, i6, intent);
                return x5;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean x(int i5, R1.g gVar, int i6, Intent intent) {
        return p(i5, i6, intent, k(gVar));
    }

    public static final void y(final int i5) {
        C2218e.f22518b.c(i5, new C2218e.a() { // from class: z2.k
            @Override // n2.C2218e.a
            public final boolean a(int i6, Intent intent) {
                boolean z5;
                z5 = l.z(i5, i6, intent);
                return z5;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean z(int i5, int i6, Intent intent) {
        return p(i5, i6, intent, k(null));
    }
}
