package A2;

import R1.g;
import S1.F;
import android.content.Context;
import android.os.Bundle;
import com.facebook.share.model.ShareContent;
import com.facebook.share.model.ShareLinkContent;
import java.util.ArrayList;
import java.util.List;
import n2.AbstractC2224k;
import n2.C2214a;
import n2.C2218e;
import n2.C2223j;
import n2.InterfaceC2221h;
import z2.C2527d;
import z2.C2529f;
import z2.C2531h;
import z2.EnumC2528e;
import z2.l;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class a extends A2.b {

    /* renamed from: n, reason: collision with root package name */
    private static final int f34n = C2218e.c.f22527d.b();

    /* renamed from: m, reason: collision with root package name */
    private boolean f35m;

    private class b extends AbstractC2224k.b {

        /* renamed from: A2.a$b$a, reason: collision with other inner class name */
        class C0004a implements C2223j.a {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ C2214a f37a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ ShareContent f38b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ boolean f39c;

            C0004a(C2214a c2214a, ShareContent shareContent, boolean z5) {
                this.f37a = c2214a;
                this.f38b = shareContent;
                this.f39c = z5;
            }

            @Override // n2.C2223j.a
            public Bundle a() {
                return C2529f.g(this.f37a.c(), this.f38b, this.f39c);
            }

            @Override // n2.C2223j.a
            public Bundle b() {
                return C2527d.c(this.f37a.c(), this.f38b, this.f39c);
            }
        }

        private b() {
            super();
        }

        @Override // n2.AbstractC2224k.b
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(ShareContent shareContent, boolean z5) {
            return shareContent != null && a.p(shareContent.getClass());
        }

        @Override // n2.AbstractC2224k.b
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public C2214a b(ShareContent shareContent) {
            C2531h.m(shareContent);
            C2214a e5 = a.this.e();
            boolean q5 = a.this.q();
            a.w(a.this.f(), shareContent, e5);
            C2223j.j(e5, new C0004a(e5, shareContent, q5), a.v(shareContent.getClass()));
            return e5;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public a(android.app.Activity r2) {
        /*
            r1 = this;
            int r0 = A2.a.f34n
            r1.<init>(r2, r0)
            r2 = 0
            r1.f35m = r2
            z2.l.y(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: A2.a.<init>(android.app.Activity):void");
    }

    public static boolean p(Class cls) {
        InterfaceC2221h v5 = v(cls);
        return v5 != null && C2223j.b(v5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static InterfaceC2221h v(Class cls) {
        if (ShareLinkContent.class.isAssignableFrom(cls)) {
            return EnumC2528e.MESSAGE_DIALOG;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void w(Context context, ShareContent shareContent, C2214a c2214a) {
        InterfaceC2221h v5 = v(shareContent.getClass());
        String str = v5 == EnumC2528e.MESSAGE_DIALOG ? "status" : v5 == EnumC2528e.MESSENGER_GENERIC_TEMPLATE ? "GenericTemplate" : v5 == EnumC2528e.MESSENGER_MEDIA_TEMPLATE ? "MediaTemplate" : "unknown";
        F f5 = new F(context);
        Bundle bundle = new Bundle();
        bundle.putString("fb_share_dialog_content_type", str);
        bundle.putString("fb_share_dialog_content_uuid", c2214a.c().toString());
        bundle.putString("fb_share_dialog_content_page_id", shareContent.l());
        f5.g("fb_messenger_share_dialog_show", bundle);
    }

    @Override // A2.b, n2.AbstractC2224k
    protected C2214a e() {
        return new C2214a(h());
    }

    @Override // A2.b, n2.AbstractC2224k
    protected List g() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b());
        return arrayList;
    }

    @Override // A2.b, n2.AbstractC2224k
    protected void k(C2218e c2218e, g gVar) {
        l.w(h(), c2218e, gVar);
    }

    @Override // A2.b
    public boolean q() {
        return this.f35m;
    }
}
