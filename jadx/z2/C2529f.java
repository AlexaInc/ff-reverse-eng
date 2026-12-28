package z2;

import android.os.Bundle;
import com.facebook.share.model.ShareCameraEffectContent;
import com.facebook.share.model.ShareContent;
import com.facebook.share.model.ShareHashtag;
import com.facebook.share.model.ShareLinkContent;
import com.facebook.share.model.ShareMediaContent;
import com.facebook.share.model.SharePhotoContent;
import com.facebook.share.model.ShareStoryContent;
import com.facebook.share.model.ShareVideoContent;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import n2.W;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: z2.f, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2529f {

    /* renamed from: a, reason: collision with root package name */
    public static final C2529f f24100a = new C2529f();

    private C2529f() {
    }

    private final Bundle a(ShareCameraEffectContent shareCameraEffectContent, Bundle bundle, boolean z5) {
        Bundle h5 = h(shareCameraEffectContent, z5);
        W.s0(h5, "effect_id", shareCameraEffectContent.v());
        if (bundle != null) {
            h5.putBundle("effect_textures", bundle);
        }
        try {
            JSONObject a5 = C2525b.a(shareCameraEffectContent.r());
            if (a5 == null) {
                return h5;
            }
            W.s0(h5, "effect_arguments", a5.toString());
            return h5;
        } catch (JSONException e5) {
            throw new R1.j("Unable to create a JSON Object from the provided CameraEffectArguments: " + e5.getMessage());
        }
    }

    private final Bundle b(ShareLinkContent shareLinkContent, boolean z5) {
        Bundle h5 = h(shareLinkContent, z5);
        W.s0(h5, "QUOTE", shareLinkContent.r());
        W.t0(h5, "MESSENGER_LINK", shareLinkContent.i());
        W.t0(h5, "TARGET_DISPLAY", shareLinkContent.i());
        return h5;
    }

    private final Bundle c(ShareMediaContent shareMediaContent, List list, boolean z5) {
        Bundle h5 = h(shareMediaContent, z5);
        h5.putParcelableArrayList("MEDIA", new ArrayList<>(list));
        return h5;
    }

    private final Bundle d(SharePhotoContent sharePhotoContent, List list, boolean z5) {
        Bundle h5 = h(sharePhotoContent, z5);
        h5.putStringArrayList("PHOTOS", new ArrayList<>(list));
        return h5;
    }

    private final Bundle e(ShareStoryContent shareStoryContent, Bundle bundle, Bundle bundle2, boolean z5) {
        Bundle h5 = h(shareStoryContent, z5);
        if (bundle != null) {
            h5.putParcelable("bg_asset", bundle);
        }
        if (bundle2 != null) {
            h5.putParcelable("interactive_asset_uri", bundle2);
        }
        List w5 = shareStoryContent.w();
        if (w5 != null && !w5.isEmpty()) {
            h5.putStringArrayList("top_background_color_list", new ArrayList<>(w5));
        }
        W.s0(h5, "content_url", shareStoryContent.r());
        return h5;
    }

    private final Bundle f(ShareVideoContent shareVideoContent, String str, boolean z5) {
        Bundle h5 = h(shareVideoContent, z5);
        W.s0(h5, "TITLE", shareVideoContent.v());
        W.s0(h5, "DESCRIPTION", shareVideoContent.r());
        W.s0(h5, "VIDEO", str);
        return h5;
    }

    public static final Bundle g(UUID uuid, ShareContent shareContent, boolean z5) {
        Intrinsics.checkNotNullParameter(uuid, "callId");
        Intrinsics.checkNotNullParameter(shareContent, "shareContent");
        if (shareContent instanceof ShareLinkContent) {
            return f24100a.b((ShareLinkContent) shareContent, z5);
        }
        if (shareContent instanceof SharePhotoContent) {
            SharePhotoContent sharePhotoContent = (SharePhotoContent) shareContent;
            List i5 = l.i(sharePhotoContent, uuid);
            if (i5 == null) {
                i5 = CollectionsKt.k();
            }
            return f24100a.d(sharePhotoContent, i5, z5);
        }
        if (shareContent instanceof ShareVideoContent) {
            ShareVideoContent shareVideoContent = (ShareVideoContent) shareContent;
            return f24100a.f(shareVideoContent, l.o(shareVideoContent, uuid), z5);
        }
        if (shareContent instanceof ShareMediaContent) {
            ShareMediaContent shareMediaContent = (ShareMediaContent) shareContent;
            List g5 = l.g(shareMediaContent, uuid);
            if (g5 == null) {
                g5 = CollectionsKt.k();
            }
            return f24100a.c(shareMediaContent, g5, z5);
        }
        if (shareContent instanceof ShareCameraEffectContent) {
            ShareCameraEffectContent shareCameraEffectContent = (ShareCameraEffectContent) shareContent;
            return f24100a.a(shareCameraEffectContent, l.m(shareCameraEffectContent, uuid), z5);
        }
        if (!(shareContent instanceof ShareStoryContent)) {
            return null;
        }
        ShareStoryContent shareStoryContent = (ShareStoryContent) shareContent;
        return f24100a.e(shareStoryContent, l.f(shareStoryContent, uuid), l.l(shareStoryContent, uuid), z5);
    }

    private final Bundle h(ShareContent shareContent, boolean z5) {
        Bundle bundle = new Bundle();
        W.t0(bundle, "LINK", shareContent.i());
        W.s0(bundle, "PLACE", shareContent.n());
        W.s0(bundle, "PAGE", shareContent.l());
        W.s0(bundle, "REF", shareContent.o());
        W.s0(bundle, "REF", shareContent.o());
        bundle.putBoolean("DATA_FAILURES_FATAL", z5);
        List m5 = shareContent.m();
        if (m5 != null && !m5.isEmpty()) {
            bundle.putStringArrayList("FRIENDS", new ArrayList<>(m5));
        }
        ShareHashtag p5 = shareContent.p();
        W.s0(bundle, "HASHTAG", p5 != null ? p5.i() : null);
        return bundle;
    }
}
