package A2;

import S1.F;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.AccessToken;
import com.facebook.share.internal.ShareFeedContent;
import com.facebook.share.model.ShareCameraEffectContent;
import com.facebook.share.model.ShareContent;
import com.facebook.share.model.ShareLinkContent;
import com.facebook.share.model.ShareMediaContent;
import com.facebook.share.model.SharePhoto;
import com.facebook.share.model.SharePhotoContent;
import com.facebook.share.model.ShareStoryContent;
import com.facebook.share.model.ShareVideoContent;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n2.AbstractC2224k;
import n2.C2208I;
import n2.C2214a;
import n2.C2218e;
import n2.C2223j;
import n2.InterfaceC2221h;
import z2.C2527d;
import z2.C2529f;
import z2.C2531h;
import z2.EnumC2524a;
import z2.EnumC2532i;
import z2.l;
import z2.m;
import z2.n;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class b extends AbstractC2224k {

    /* renamed from: j, reason: collision with root package name */
    public static final C0006b f41j = new C0006b(null);

    /* renamed from: k, reason: collision with root package name */
    private static final String f42k = b.class.getSimpleName();

    /* renamed from: l, reason: collision with root package name */
    private static final int f43l = C2218e.c.f22526c.b();

    /* renamed from: g, reason: collision with root package name */
    private boolean f44g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f45h;

    /* renamed from: i, reason: collision with root package name */
    private final List f46i;

    private final class a extends AbstractC2224k.b {

        /* renamed from: c, reason: collision with root package name */
        private Object f47c;

        /* renamed from: A2.b$a$a, reason: collision with other inner class name */
        public static final class C0005a implements C2223j.a {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ C2214a f49a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ ShareContent f50b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ boolean f51c;

            C0005a(C2214a c2214a, ShareContent shareContent, boolean z5) {
                this.f49a = c2214a;
                this.f50b = shareContent;
                this.f51c = z5;
            }

            @Override // n2.C2223j.a
            public Bundle a() {
                return C2529f.g(this.f49a.c(), this.f50b, this.f51c);
            }

            @Override // n2.C2223j.a
            public Bundle b() {
                return C2527d.c(this.f49a.c(), this.f50b, this.f51c);
            }
        }

        public a() {
            super();
            this.f47c = d.f55b;
        }

        @Override // n2.AbstractC2224k.b
        public Object c() {
            return this.f47c;
        }

        @Override // n2.AbstractC2224k.b
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(ShareContent shareContent, boolean z5) {
            Intrinsics.checkNotNullParameter(shareContent, "content");
            return (shareContent instanceof ShareCameraEffectContent) && b.f41j.e(shareContent.getClass());
        }

        @Override // n2.AbstractC2224k.b
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public C2214a b(ShareContent shareContent) {
            Intrinsics.checkNotNullParameter(shareContent, "content");
            C2531h.n(shareContent);
            C2214a e5 = b.this.e();
            boolean q5 = b.this.q();
            InterfaceC2221h h5 = b.f41j.h(shareContent.getClass());
            if (h5 == null) {
                return null;
            }
            C2223j.j(e5, new C0005a(e5, shareContent, q5), h5);
            return e5;
        }
    }

    /* renamed from: A2.b$b, reason: collision with other inner class name */
    public static final class C0006b {
        public /* synthetic */ C0006b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean e(Class cls) {
            InterfaceC2221h h5 = h(cls);
            return h5 != null && C2223j.b(h5);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean f(ShareContent shareContent) {
            return g(shareContent.getClass());
        }

        private final boolean g(Class cls) {
            if (ShareLinkContent.class.isAssignableFrom(cls)) {
                return true;
            }
            return SharePhotoContent.class.isAssignableFrom(cls) && AccessToken.f10947l.g();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final InterfaceC2221h h(Class cls) {
            if (ShareLinkContent.class.isAssignableFrom(cls)) {
                return EnumC2532i.f24107b;
            }
            if (SharePhotoContent.class.isAssignableFrom(cls)) {
                return EnumC2532i.f24108c;
            }
            if (ShareVideoContent.class.isAssignableFrom(cls)) {
                return EnumC2532i.f24109d;
            }
            if (ShareMediaContent.class.isAssignableFrom(cls)) {
                return EnumC2532i.f24110e;
            }
            if (ShareCameraEffectContent.class.isAssignableFrom(cls)) {
                return EnumC2524a.f24085b;
            }
            if (ShareStoryContent.class.isAssignableFrom(cls)) {
                return m.f24121b;
            }
            return null;
        }

        public boolean d(Class cls) {
            Intrinsics.checkNotNullParameter(cls, "contentType");
            return g(cls) || e(cls);
        }

        private C0006b() {
        }
    }

    private final class c extends AbstractC2224k.b {

        /* renamed from: c, reason: collision with root package name */
        private Object f52c;

        public c() {
            super();
            this.f52c = d.f57d;
        }

        @Override // n2.AbstractC2224k.b
        public Object c() {
            return this.f52c;
        }

        @Override // n2.AbstractC2224k.b
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(ShareContent shareContent, boolean z5) {
            Intrinsics.checkNotNullParameter(shareContent, "content");
            return (shareContent instanceof ShareLinkContent) || (shareContent instanceof ShareFeedContent);
        }

        @Override // n2.AbstractC2224k.b
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public C2214a b(ShareContent shareContent) {
            Bundle e5;
            Intrinsics.checkNotNullParameter(shareContent, "content");
            b bVar = b.this;
            bVar.r(bVar.f(), shareContent, d.f57d);
            C2214a e6 = b.this.e();
            if (shareContent instanceof ShareLinkContent) {
                C2531h.p(shareContent);
                e5 = n.f((ShareLinkContent) shareContent);
            } else {
                if (!(shareContent instanceof ShareFeedContent)) {
                    return null;
                }
                e5 = n.e((ShareFeedContent) shareContent);
            }
            C2223j.l(e6, "feed", e5);
            return e6;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class d {

        /* renamed from: a, reason: collision with root package name */
        public static final d f54a = new d("AUTOMATIC", 0);

        /* renamed from: b, reason: collision with root package name */
        public static final d f55b = new d("NATIVE", 1);

        /* renamed from: c, reason: collision with root package name */
        public static final d f56c = new d("WEB", 2);

        /* renamed from: d, reason: collision with root package name */
        public static final d f57d = new d("FEED", 3);

        /* renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ d[] f58e;

        /* renamed from: f, reason: collision with root package name */
        private static final /* synthetic */ y7.a f59f;

        static {
            d[] a5 = a();
            f58e = a5;
            f59f = y7.b.a(a5);
        }

        private d(String str, int i5) {
        }

        private static final /* synthetic */ d[] a() {
            return new d[]{f54a, f55b, f56c, f57d};
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) f58e.clone();
        }
    }

    private final class e extends AbstractC2224k.b {

        /* renamed from: c, reason: collision with root package name */
        private Object f60c;

        public static final class a implements C2223j.a {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ C2214a f62a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ ShareContent f63b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ boolean f64c;

            a(C2214a c2214a, ShareContent shareContent, boolean z5) {
                this.f62a = c2214a;
                this.f63b = shareContent;
                this.f64c = z5;
            }

            @Override // n2.C2223j.a
            public Bundle a() {
                return C2529f.g(this.f62a.c(), this.f63b, this.f64c);
            }

            @Override // n2.C2223j.a
            public Bundle b() {
                return C2527d.c(this.f62a.c(), this.f63b, this.f64c);
            }
        }

        public e() {
            super();
            this.f60c = d.f55b;
        }

        @Override // n2.AbstractC2224k.b
        public Object c() {
            return this.f60c;
        }

        @Override // n2.AbstractC2224k.b
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(ShareContent shareContent, boolean z5) {
            boolean z6;
            String r5;
            Intrinsics.checkNotNullParameter(shareContent, "content");
            if (!(shareContent instanceof ShareCameraEffectContent) && !(shareContent instanceof ShareStoryContent)) {
                if (!z5) {
                    z6 = shareContent.p() != null ? C2223j.b(EnumC2532i.f24111f) : true;
                    if ((shareContent instanceof ShareLinkContent) && (r5 = ((ShareLinkContent) shareContent).r()) != null && r5.length() != 0) {
                        if (!z6 || !C2223j.b(EnumC2532i.f24112g)) {
                            z6 = false;
                        }
                    }
                    if (!z6 && b.f41j.e(shareContent.getClass())) {
                        return true;
                    }
                }
                z6 = true;
                if (!z6) {
                }
            }
            return false;
        }

        @Override // n2.AbstractC2224k.b
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public C2214a b(ShareContent shareContent) {
            Intrinsics.checkNotNullParameter(shareContent, "content");
            b bVar = b.this;
            bVar.r(bVar.f(), shareContent, d.f55b);
            C2531h.n(shareContent);
            C2214a e5 = b.this.e();
            boolean q5 = b.this.q();
            InterfaceC2221h h5 = b.f41j.h(shareContent.getClass());
            if (h5 == null) {
                return null;
            }
            C2223j.j(e5, new a(e5, shareContent, q5), h5);
            return e5;
        }
    }

    private final class f extends AbstractC2224k.b {

        /* renamed from: c, reason: collision with root package name */
        private Object f65c;

        public static final class a implements C2223j.a {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ C2214a f67a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ ShareContent f68b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ boolean f69c;

            a(C2214a c2214a, ShareContent shareContent, boolean z5) {
                this.f67a = c2214a;
                this.f68b = shareContent;
                this.f69c = z5;
            }

            @Override // n2.C2223j.a
            public Bundle a() {
                return C2529f.g(this.f67a.c(), this.f68b, this.f69c);
            }

            @Override // n2.C2223j.a
            public Bundle b() {
                return C2527d.c(this.f67a.c(), this.f68b, this.f69c);
            }
        }

        public f() {
            super();
            this.f65c = d.f55b;
        }

        @Override // n2.AbstractC2224k.b
        public Object c() {
            return this.f65c;
        }

        @Override // n2.AbstractC2224k.b
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(ShareContent shareContent, boolean z5) {
            Intrinsics.checkNotNullParameter(shareContent, "content");
            return (shareContent instanceof ShareStoryContent) && b.f41j.e(shareContent.getClass());
        }

        @Override // n2.AbstractC2224k.b
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public C2214a b(ShareContent shareContent) {
            Intrinsics.checkNotNullParameter(shareContent, "content");
            C2531h.o(shareContent);
            C2214a e5 = b.this.e();
            boolean q5 = b.this.q();
            InterfaceC2221h h5 = b.f41j.h(shareContent.getClass());
            if (h5 == null) {
                return null;
            }
            C2223j.j(e5, new a(e5, shareContent, q5), h5);
            return e5;
        }
    }

    private final class g extends AbstractC2224k.b {

        /* renamed from: c, reason: collision with root package name */
        private Object f70c;

        public g() {
            super();
            this.f70c = d.f56c;
        }

        private final SharePhotoContent e(SharePhotoContent sharePhotoContent, UUID uuid) {
            SharePhotoContent.a r5 = new SharePhotoContent.a().r(sharePhotoContent);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int size = sharePhotoContent.r().size();
            for (int i5 = 0; i5 < size; i5++) {
                SharePhoto sharePhoto = (SharePhoto) sharePhotoContent.r().get(i5);
                Bitmap m5 = sharePhoto.m();
                if (m5 != null) {
                    C2208I.a d5 = C2208I.d(uuid, m5);
                    sharePhoto = new SharePhoto.a().i(sharePhoto).m(Uri.parse(d5.b())).k(null).d();
                    arrayList2.add(d5);
                }
                arrayList.add(sharePhoto);
            }
            r5.s(arrayList);
            C2208I.a(arrayList2);
            return r5.p();
        }

        private final String g(ShareContent shareContent) {
            if ((shareContent instanceof ShareLinkContent) || (shareContent instanceof SharePhotoContent)) {
                return "share";
            }
            return null;
        }

        @Override // n2.AbstractC2224k.b
        public Object c() {
            return this.f70c;
        }

        @Override // n2.AbstractC2224k.b
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(ShareContent shareContent, boolean z5) {
            Intrinsics.checkNotNullParameter(shareContent, "content");
            return b.f41j.f(shareContent);
        }

        @Override // n2.AbstractC2224k.b
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public C2214a b(ShareContent shareContent) {
            Bundle c5;
            Intrinsics.checkNotNullParameter(shareContent, "content");
            b bVar = b.this;
            bVar.r(bVar.f(), shareContent, d.f56c);
            C2214a e5 = b.this.e();
            C2531h.p(shareContent);
            if (shareContent instanceof ShareLinkContent) {
                c5 = n.b((ShareLinkContent) shareContent);
            } else {
                if (!(shareContent instanceof SharePhotoContent)) {
                    return null;
                }
                c5 = n.c(e((SharePhotoContent) shareContent, e5.c()));
            }
            C2223j.l(e5, g(shareContent), c5);
            return e5;
        }
    }

    public /* synthetic */ class h {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f72a;

        static {
            int[] iArr = new int[d.values().length];
            try {
                iArr[d.f54a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d.f56c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d.f55b.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f72a = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(Activity activity) {
        this(activity, f43l);
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    public static boolean p(Class cls) {
        return f41j.d(cls);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r(Context context, ShareContent shareContent, d dVar) {
        if (this.f45h) {
            dVar = d.f54a;
        }
        int i5 = h.f72a[dVar.ordinal()];
        String str = "unknown";
        String str2 = i5 != 1 ? i5 != 2 ? i5 != 3 ? "unknown" : "native" : "web" : "automatic";
        InterfaceC2221h h5 = f41j.h(shareContent.getClass());
        if (h5 == EnumC2532i.f24107b) {
            str = "status";
        } else if (h5 == EnumC2532i.f24108c) {
            str = "photo";
        } else if (h5 == EnumC2532i.f24109d) {
            str = "video";
        }
        F a5 = F.f2371b.a(context, com.facebook.e.m());
        Bundle bundle = new Bundle();
        bundle.putString("fb_share_dialog_show", str2);
        bundle.putString("fb_share_dialog_content_type", str);
        a5.g("fb_share_dialog_show", bundle);
    }

    @Override // n2.AbstractC2224k
    protected C2214a e() {
        return new C2214a(h(), null, 2, null);
    }

    @Override // n2.AbstractC2224k
    protected List g() {
        return this.f46i;
    }

    @Override // n2.AbstractC2224k
    protected void k(C2218e c2218e, R1.g gVar) {
        Intrinsics.checkNotNullParameter(c2218e, "callbackManager");
        Intrinsics.checkNotNullParameter(gVar, "callback");
        l.w(h(), c2218e, gVar);
    }

    public boolean q() {
        return this.f44g;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Activity activity, int i5) {
        super(activity, i5);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f45h = true;
        this.f46i = CollectionsKt.g(new AbstractC2224k.b[]{new e(), new c(), new g(), new a(), new f()});
        l.y(i5);
    }
}
