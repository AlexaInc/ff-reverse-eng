package z2;

import android.os.Bundle;
import com.facebook.share.internal.ShareFeedContent;
import com.facebook.share.model.GameRequestContent;
import com.facebook.share.model.ShareContent;
import com.facebook.share.model.ShareHashtag;
import com.facebook.share.model.ShareLinkContent;
import com.facebook.share.model.SharePhoto;
import com.facebook.share.model.SharePhotoContent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import n2.W;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public static final n f24125a = new n();

    private n() {
    }

    public static final Bundle a(GameRequestContent gameRequestContent) {
        String str;
        String obj;
        String obj2;
        Intrinsics.checkNotNullParameter(gameRequestContent, "gameRequestContent");
        Bundle bundle = new Bundle();
        W.s0(bundle, "message", gameRequestContent.o());
        W.q0(bundle, "to", gameRequestContent.q());
        W.s0(bundle, "title", gameRequestContent.getTitle());
        W.s0(bundle, "data", gameRequestContent.m());
        GameRequestContent.a i5 = gameRequestContent.i();
        String str2 = null;
        if (i5 == null || (obj2 = i5.toString()) == null) {
            str = null;
        } else {
            Locale locale = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(locale, "ENGLISH");
            str = obj2.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(str, "this as java.lang.String).toLowerCase(locale)");
        }
        W.s0(bundle, "action_type", str);
        W.s0(bundle, "object_id", gameRequestContent.p());
        GameRequestContent.e n5 = gameRequestContent.n();
        if (n5 != null && (obj = n5.toString()) != null) {
            Locale locale2 = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(locale2, "ENGLISH");
            str2 = obj.toLowerCase(locale2);
            Intrinsics.checkNotNullExpressionValue(str2, "this as java.lang.String).toLowerCase(locale)");
        }
        W.s0(bundle, "filters", str2);
        W.q0(bundle, "suggestions", gameRequestContent.r());
        return bundle;
    }

    public static final Bundle b(ShareLinkContent shareLinkContent) {
        Intrinsics.checkNotNullParameter(shareLinkContent, "shareLinkContent");
        Bundle d5 = d(shareLinkContent);
        W.t0(d5, "href", shareLinkContent.i());
        W.s0(d5, "quote", shareLinkContent.r());
        return d5;
    }

    public static final Bundle c(SharePhotoContent sharePhotoContent) {
        Intrinsics.checkNotNullParameter(sharePhotoContent, "sharePhotoContent");
        Bundle d5 = d(sharePhotoContent);
        List r5 = sharePhotoContent.r();
        if (r5 == null) {
            r5 = CollectionsKt.k();
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.v(r5, 10));
        Iterator it = r5.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((SharePhoto) it.next()).o()));
        }
        d5.putStringArray("media", (String[]) arrayList.toArray(new String[0]));
        return d5;
    }

    public static final Bundle d(ShareContent shareContent) {
        Intrinsics.checkNotNullParameter(shareContent, "shareContent");
        Bundle bundle = new Bundle();
        ShareHashtag p5 = shareContent.p();
        W.s0(bundle, "hashtag", p5 != null ? p5.i() : null);
        return bundle;
    }

    public static final Bundle e(ShareFeedContent shareFeedContent) {
        Intrinsics.checkNotNullParameter(shareFeedContent, "shareFeedContent");
        Bundle bundle = new Bundle();
        W.s0(bundle, "to", shareFeedContent.C());
        W.s0(bundle, "link", shareFeedContent.r());
        W.s0(bundle, "picture", shareFeedContent.B());
        W.s0(bundle, "source", shareFeedContent.z());
        W.s0(bundle, "name", shareFeedContent.y());
        W.s0(bundle, "caption", shareFeedContent.v());
        W.s0(bundle, "description", shareFeedContent.w());
        return bundle;
    }

    public static final Bundle f(ShareLinkContent shareLinkContent) {
        Intrinsics.checkNotNullParameter(shareLinkContent, "shareLinkContent");
        Bundle bundle = new Bundle();
        W.s0(bundle, "link", W.P(shareLinkContent.i()));
        W.s0(bundle, "quote", shareLinkContent.r());
        ShareHashtag p5 = shareLinkContent.p();
        W.s0(bundle, "hashtag", p5 != null ? p5.i() : null);
        return bundle;
    }
}
