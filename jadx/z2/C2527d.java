package z2;

import android.os.Bundle;
import com.facebook.share.model.ShareContent;
import com.facebook.share.model.ShareLinkContent;
import com.facebook.share.model.SharePhotoContent;
import com.facebook.share.model.ShareVideoContent;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import n2.W;

/* renamed from: z2.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2527d {

    /* renamed from: a, reason: collision with root package name */
    public static final C2527d f24091a = new C2527d();

    private C2527d() {
    }

    private final Bundle a(ShareLinkContent shareLinkContent, boolean z5) {
        return d(shareLinkContent, z5);
    }

    private final Bundle b(SharePhotoContent sharePhotoContent, List list, boolean z5) {
        Bundle d5 = d(sharePhotoContent, z5);
        d5.putStringArrayList("com.facebook.platform.extra.PHOTOS", new ArrayList<>(list));
        return d5;
    }

    public static final Bundle c(UUID uuid, ShareContent shareContent, boolean z5) {
        Intrinsics.checkNotNullParameter(uuid, "callId");
        Intrinsics.checkNotNullParameter(shareContent, "shareContent");
        if (shareContent instanceof ShareLinkContent) {
            return f24091a.a((ShareLinkContent) shareContent, z5);
        }
        if (!(shareContent instanceof SharePhotoContent)) {
            boolean z6 = shareContent instanceof ShareVideoContent;
            return null;
        }
        SharePhotoContent sharePhotoContent = (SharePhotoContent) shareContent;
        List i5 = l.i(sharePhotoContent, uuid);
        if (i5 == null) {
            i5 = CollectionsKt.k();
        }
        return f24091a.b(sharePhotoContent, i5, z5);
    }

    private final Bundle d(ShareContent shareContent, boolean z5) {
        Bundle bundle = new Bundle();
        W.t0(bundle, "com.facebook.platform.extra.LINK", shareContent.i());
        W.s0(bundle, "com.facebook.platform.extra.PLACE", shareContent.n());
        W.s0(bundle, "com.facebook.platform.extra.REF", shareContent.o());
        bundle.putBoolean("com.facebook.platform.extra.DATA_FAILURES_FATAL", z5);
        List m5 = shareContent.m();
        if (m5 != null && !m5.isEmpty()) {
            bundle.putStringArrayList("com.facebook.platform.extra.FRIENDS", new ArrayList<>(m5));
        }
        return bundle;
    }
}
