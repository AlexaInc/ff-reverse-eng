package com.beetalk.sdk.networking;

import android.text.TextUtils;
import com.beetalk.sdk.helper.C0713k;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.ToNumberPolicy;
import java.util.Map;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class h {

    /* renamed from: f, reason: collision with root package name */
    public static final Gson f10358f;

    /* renamed from: a, reason: collision with root package name */
    private final d f10359a;

    /* renamed from: b, reason: collision with root package name */
    private final Map f10360b;

    /* renamed from: c, reason: collision with root package name */
    private String f10361c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f10362d = false;

    /* renamed from: e, reason: collision with root package name */
    private boolean f10363e = false;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10364a;

        static {
            int[] iArr = new int[d.values().length];
            f10364a = iArr;
            try {
                iArr[d.GET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10364a[d.POST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public interface b {
    }

    public interface c extends b {
        void onCompleted(JSONObject jSONObject);
    }

    public enum d {
        GET,
        POST
    }

    public interface e extends b {
        void a(String str);
    }

    static {
        GsonBuilder gsonBuilder = new GsonBuilder();
        ToNumberPolicy toNumberPolicy = ToNumberPolicy.LONG_OR_DOUBLE;
        f10358f = gsonBuilder.setObjectToNumberStrategy(toNumberPolicy).setNumberToNumberStrategy(toNumberPolicy).create();
    }

    public h(d dVar, Map<String, String> map) {
        this.f10359a = dVar;
        this.f10360b = map;
    }

    public static /* synthetic */ String a(h hVar, String str) {
        hVar.getClass();
        int i5 = a.f10364a[hVar.f10359a.ordinal()];
        if (i5 == 1) {
            return !TextUtils.isEmpty(hVar.f10361c) ? t.b().f(str, hVar.f10360b, hVar.f10361c, hVar.f10363e, hVar.f10362d) : t.b().h(str, hVar.f10360b, hVar.f10363e, null, hVar.f10362d);
        }
        if (i5 != 2) {
            return null;
        }
        if (TextUtils.isEmpty(hVar.f10361c)) {
            return t.b().m(str, null, hVar.f10360b, hVar.f10363e, null, null, hVar.f10362d);
        }
        return t.b().l(str, null, hVar.f10360b, false, null, m.f10377a.q(hVar.f10361c, hVar.f10362d));
    }

    public static /* synthetic */ Object b(h hVar, b bVar, c1.i iVar) {
        hVar.getClass();
        if (iVar.z() || iVar.v() == null) {
            hVar.e(null, bVar);
            return null;
        }
        hVar.e((String) iVar.v(), bVar);
        return null;
    }

    public static /* synthetic */ Object c(h hVar, b bVar, c1.i iVar) {
        hVar.getClass();
        if (iVar.z()) {
            C0713k.b(iVar.u());
            hVar.e(null, bVar);
        }
        return null;
    }

    private void e(String str, b bVar) {
        if (!(bVar instanceof e)) {
            if (bVar instanceof c) {
                ((c) bVar).onCompleted(!TextUtils.isEmpty(str) ? new JSONObject(str) : null);
            }
        } else {
            e eVar = (e) bVar;
            if (str == null) {
                str = "";
            }
            eVar.a(str);
        }
    }

    public static String h(d dVar, String str, Map map, boolean z5, boolean z6) {
        h hVar = new h(dVar, map);
        hVar.i(z5);
        hVar.j(z6);
        return hVar.g(str);
    }

    public void f(final String str, final b bVar) {
        c1.i.f(new Callable() { // from class: com.beetalk.sdk.networking.d
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String g5;
                g5 = h.this.g(str);
                return g5;
            }
        }).l(new c1.g() { // from class: com.beetalk.sdk.networking.e
            @Override // c1.g
            public final Object a(c1.i iVar) {
                return h.b(h.this, bVar, iVar);
            }
        }, c1.i.f9285k).k(new c1.g() { // from class: com.beetalk.sdk.networking.f
            @Override // c1.g
            public final Object a(c1.i iVar) {
                return h.c(h.this, bVar, iVar);
            }
        });
    }

    public String g(final String str) {
        c1.i f5 = c1.i.f(new Callable() { // from class: com.beetalk.sdk.networking.g
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return h.a(h.this, str);
            }
        });
        try {
            f5.K();
            if (!f5.z() && !f5.x()) {
                return (String) f5.v();
            }
            C0713k.b(f5.u());
            return null;
        } catch (InterruptedException e5) {
            C0713k.b(e5);
            return null;
        }
    }

    public h i(boolean z5) {
        this.f10362d = z5;
        return this;
    }

    public void j(boolean z5) {
        this.f10363e = z5;
    }

    public h k(String str) {
        this.f10361c = str;
        return this;
    }
}
