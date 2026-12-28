package j2;

import R1.j;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.facebook.AccessToken;
import com.facebook.h;
import com.facebook.share.model.GameRequestContent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k2.AbstractC1679a;
import k2.g;
import n2.AbstractC2224k;
import n2.C2210K;
import n2.C2214a;
import n2.C2218e;
import n2.C2220g;
import n2.C2223j;
import n2.X;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import z2.AbstractC2526c;
import z2.AbstractC2530g;
import z2.l;
import z2.n;

/* renamed from: j2.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C1609a extends AbstractC2224k {

    /* renamed from: h, reason: collision with root package name */
    private static final int f19396h = C2218e.c.f22529f.b();

    /* renamed from: g, reason: collision with root package name */
    private R1.g f19397g;

    /* renamed from: j2.a$a, reason: collision with other inner class name */
    class C0226a extends AbstractC2530g {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ R1.g f19398b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0226a(R1.g gVar, R1.g gVar2) {
            super(gVar);
            this.f19398b = gVar2;
        }

        @Override // z2.AbstractC2530g
        public void c(C2214a c2214a, Bundle bundle) {
            if (bundle != null) {
                this.f19398b.onSuccess(new f(bundle, (C0226a) null));
            } else {
                a(c2214a);
            }
        }
    }

    /* renamed from: j2.a$b */
    class b implements C2218e.a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractC2530g f19400a;

        b(AbstractC2530g abstractC2530g) {
            this.f19400a = abstractC2530g;
        }

        @Override // n2.C2218e.a
        public boolean a(int i5, Intent intent) {
            return l.p(C1609a.this.h(), i5, intent, this.f19400a);
        }
    }

    /* renamed from: j2.a$c */
    class c implements g.c {
        c() {
        }

        @Override // k2.g.c
        public void a(h hVar) {
            if (C1609a.this.f19397g != null) {
                if (hVar.b() != null) {
                    C1609a.this.f19397g.b(new j(hVar.b().m()));
                } else {
                    C1609a.this.f19397g.onSuccess(new f(hVar, (C0226a) null));
                }
            }
        }
    }

    /* renamed from: j2.a$d */
    private class d extends AbstractC2224k.b {
        private d() {
            super();
        }

        @Override // n2.AbstractC2224k.b
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(GameRequestContent gameRequestContent, boolean z5) {
            return C2220g.a() != null && X.e(C1609a.this.f(), C2220g.b());
        }

        @Override // n2.AbstractC2224k.b
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public C2214a b(GameRequestContent gameRequestContent) {
            AbstractC2526c.a(gameRequestContent);
            C2214a e5 = C1609a.this.e();
            Bundle a5 = n.a(gameRequestContent);
            AccessToken m5 = AccessToken.m();
            if (m5 != null) {
                a5.putString("app_id", m5.O());
            } else {
                a5.putString("app_id", com.facebook.e.m());
            }
            a5.putString("redirect_uri", C2220g.b());
            C2223j.h(e5, "apprequests", a5);
            return e5;
        }

        /* synthetic */ d(C1609a c1609a, C0226a c0226a) {
            this();
        }
    }

    /* renamed from: j2.a$e */
    private class e extends AbstractC2224k.b {
        private e() {
            super();
        }

        @Override // n2.AbstractC2224k.b
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(GameRequestContent gameRequestContent, boolean z5) {
            PackageManager packageManager = C1609a.this.f().getPackageManager();
            Intent intent = new Intent("com.facebook.games.gaming_services.DEEPLINK");
            intent.setType("text/plain");
            boolean z6 = intent.resolveActivity(packageManager) != null;
            AccessToken m5 = AccessToken.m();
            return z6 && (m5 != null && m5.r() != null && "gaming".equals(m5.r()));
        }

        @Override // n2.AbstractC2224k.b
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public C2214a b(GameRequestContent gameRequestContent) {
            C2214a e5 = C1609a.this.e();
            Intent intent = new Intent("com.facebook.games.gaming_services.DEEPLINK");
            intent.setType("text/plain");
            AccessToken m5 = AccessToken.m();
            Bundle bundle = new Bundle();
            bundle.putString("deeplink", "GAME_REQUESTS");
            if (m5 != null) {
                bundle.putString("app_id", m5.O());
            } else {
                bundle.putString("app_id", com.facebook.e.m());
            }
            bundle.putString("actionType", gameRequestContent.i() != null ? gameRequestContent.i().name() : null);
            bundle.putString("message", gameRequestContent.o());
            bundle.putString("title", gameRequestContent.getTitle());
            bundle.putString("data", gameRequestContent.m());
            bundle.putString("cta", gameRequestContent.l());
            gameRequestContent.q();
            JSONArray jSONArray = new JSONArray();
            if (gameRequestContent.q() != null) {
                Iterator it = gameRequestContent.q().iterator();
                while (it.hasNext()) {
                    jSONArray.put((String) it.next());
                }
            }
            bundle.putString("to", jSONArray.toString());
            C2210K.D(intent, e5.c().toString(), "", C2210K.x(), bundle);
            e5.g(intent);
            return e5;
        }

        /* synthetic */ e(C1609a c1609a, C0226a c0226a) {
            this();
        }
    }

    /* renamed from: j2.a$f */
    public static final class f {

        /* renamed from: a, reason: collision with root package name */
        String f19405a;

        /* renamed from: b, reason: collision with root package name */
        List f19406b;

        /* synthetic */ f(Bundle bundle, C0226a c0226a) {
            this(bundle);
        }

        /* synthetic */ f(h hVar, C0226a c0226a) {
            this(hVar);
        }

        private f(Bundle bundle) {
            this.f19405a = bundle.getString("request");
            this.f19406b = new ArrayList();
            while (bundle.containsKey(String.format("to[%d]", Integer.valueOf(this.f19406b.size())))) {
                List list = this.f19406b;
                list.add(bundle.getString(String.format("to[%d]", Integer.valueOf(list.size()))));
            }
        }

        private f(h hVar) {
            try {
                JSONObject c5 = hVar.c();
                JSONObject optJSONObject = c5.optJSONObject("data");
                c5 = optJSONObject != null ? optJSONObject : c5;
                this.f19405a = c5.getString("request_id");
                this.f19406b = new ArrayList();
                JSONArray jSONArray = c5.getJSONArray("to");
                for (int i5 = 0; i5 < jSONArray.length(); i5++) {
                    this.f19406b.add(jSONArray.getString(i5));
                }
            } catch (JSONException unused) {
                this.f19405a = null;
                this.f19406b = new ArrayList();
            }
        }
    }

    /* renamed from: j2.a$g */
    private class g extends AbstractC2224k.b {
        private g() {
            super();
        }

        @Override // n2.AbstractC2224k.b
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(GameRequestContent gameRequestContent, boolean z5) {
            return true;
        }

        @Override // n2.AbstractC2224k.b
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public C2214a b(GameRequestContent gameRequestContent) {
            AbstractC2526c.a(gameRequestContent);
            C2214a e5 = C1609a.this.e();
            C2223j.l(e5, "apprequests", n.a(gameRequestContent));
            return e5;
        }

        /* synthetic */ g(C1609a c1609a, C0226a c0226a) {
            this();
        }
    }

    public C1609a(Activity activity) {
        super(activity, f19396h);
    }

    private void q(GameRequestContent gameRequestContent, Object obj) {
        Activity f5 = f();
        AccessToken m5 = AccessToken.m();
        if (m5 == null || m5.C()) {
            throw new j("Attempted to open GameRequestDialog with an invalid access token");
        }
        c cVar = new c();
        String O5 = m5.O();
        String name = gameRequestContent.i() != null ? gameRequestContent.i().name() : null;
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            jSONObject.put("appID", O5);
            jSONObject.put("actionType", name);
            jSONObject.put("message", gameRequestContent.o());
            jSONObject.put("cta", gameRequestContent.l());
            jSONObject.put("title", gameRequestContent.getTitle());
            jSONObject.put("data", gameRequestContent.m());
            jSONObject.put("options", gameRequestContent.n());
            if (gameRequestContent.q() != null) {
                Iterator it = gameRequestContent.q().iterator();
                while (it.hasNext()) {
                    jSONArray.put((String) it.next());
                }
            }
            jSONObject.put("to", jSONArray);
            k2.g.h(f5, jSONObject, cVar, l2.b.OPEN_GAME_REQUESTS_DIALOG);
        } catch (JSONException unused) {
            R1.g gVar = this.f19397g;
            if (gVar != null) {
                gVar.b(new j("Couldn't prepare Game Request Dialog"));
            }
        }
    }

    @Override // n2.AbstractC2224k
    protected C2214a e() {
        return new C2214a(h());
    }

    @Override // n2.AbstractC2224k
    protected List g() {
        ArrayList arrayList = new ArrayList();
        C0226a c0226a = null;
        arrayList.add(new e(this, c0226a));
        arrayList.add(new d(this, c0226a));
        arrayList.add(new g(this, c0226a));
        return arrayList;
    }

    @Override // n2.AbstractC2224k
    protected void k(C2218e c2218e, R1.g gVar) {
        this.f19397g = gVar;
        c2218e.c(h(), new b(gVar == null ? null : new C0226a(gVar, gVar)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // n2.AbstractC2224k
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public void m(GameRequestContent gameRequestContent, Object obj) {
        if (AbstractC1679a.a()) {
            q(gameRequestContent, obj);
        } else {
            super.m(gameRequestContent, obj);
        }
    }
}
