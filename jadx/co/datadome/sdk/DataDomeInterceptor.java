package co.datadome.sdk;

import Z7.B;
import Z7.D;
import Z7.E;
import Z7.u;
import Z7.w;
import android.app.Application;
import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import co.datadome.sdk.DataDomeSDK;
import com.beetalk.sdk.networking.model.LocaleRegion;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import o8.K;
import org.jetbrains.annotations.NotNull;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class DataDomeInterceptor implements Z7.w {

    /* renamed from: b, reason: collision with root package name */
    private static DataDomeSDK.Builder f9398b;

    /* renamed from: c, reason: collision with root package name */
    private static final Charset f9399c = Charset.forName("UTF-8");

    /* renamed from: d, reason: collision with root package name */
    private static Z7.n f9400d;

    /* renamed from: a, reason: collision with root package name */
    private final Context f9401a;

    public DataDomeInterceptor(Application application, DataDomeSDK.Builder builder) {
        c(builder);
        this.f9401a = application;
    }

    private D a(D d5, Z7.e eVar) {
        E a5 = d5.a();
        if (a5 == null) {
            return d5;
        }
        Boolean b5 = b(d5);
        B x5 = d5.x();
        String d6 = x5.d("User-Agent");
        HashMap hashMap = new HashMap();
        Z7.u k5 = d5.k();
        for (String str : k5.d()) {
            String b6 = k5.b(str);
            if (b6 != null) {
                hashMap.put(str, b6);
            }
        }
        if (f9398b.g(d5).booleanValue()) {
            Z7.n nVar = f9400d;
            if (nVar == null) {
                Log.e("DataDome", "Implement the \"CookieJar\" interface to handle SFCC cookies, otherwise DataDome might not work correctly.\n Refer to https://docs.datadome.co/docs/sdk-android#cookiejar-interface-implementation.");
            } else {
                for (Z7.m mVar : nVar.b(d5.x().k())) {
                    if (mVar.e().equalsIgnoreCase("dwsid")) {
                        hashMap.put(mVar.e(), mVar.h());
                    }
                }
            }
        }
        if (b5.booleanValue()) {
            o8.g h5 = a5.h();
            h5.s1(32767L);
            o8.e b7 = h5.F().b();
            String b8 = d5.k().b("Content-Encoding");
            if (b8 != null) {
                if (b8.equalsIgnoreCase("gzip")) {
                    o8.o oVar = new o8.o(b7.b());
                    try {
                        o8.e eVar2 = new o8.e();
                        try {
                            eVar2.j2(oVar);
                            o8.e b9 = eVar2.b();
                            eVar2.close();
                            oVar.close();
                            b7 = b9;
                        } finally {
                        }
                    } catch (Throwable th) {
                        try {
                            oVar.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } else if (b8.equalsIgnoreCase(LocaleRegion.BR)) {
                    o8.g d7 = K.d(K.k(new q8.b(h5.F2())));
                    String L12 = d7.L1();
                    d7.close();
                    return f9398b.agent(d6).O(x5.k().toString()).process(d5, hashMap, L12, eVar);
                }
            }
            Charset charset = f9399c;
            Z7.x f5 = a5.f();
            Charset c5 = f5 != null ? f5.c(charset) : charset;
            if (c5 != null) {
                charset = c5;
            }
            if (charset != null) {
                String Y02 = b7.Y0(charset);
                b7.close();
                return f9398b.agent(d6).O(x5.k().toString()).process(d5, hashMap, Y02, eVar);
            }
            b7.close();
            d5.close();
        }
        return f9398b.agent(d6).O(x5.k().toString()).process(d5, hashMap, "", eVar);
    }

    private Boolean b(D d5) {
        return Boolean.valueOf((d5.e() == 403 || d5.e() == 401) && !(DataDomeUtils.isNullOrEmpty(d5.k().b("X-DD-B")).booleanValue() && DataDomeUtils.isNullOrEmpty(d5.k().b("X-SF-CC-X-dd-b")).booleanValue()));
    }

    private static void c(DataDomeSDK.Builder builder) {
        f9398b = builder;
    }

    public Context getContext() {
        return this.f9401a;
    }

    @NotNull
    public Z7.n getDataDomeCookieJar(Z7.n nVar) {
        f9400d = nVar;
        return new k(nVar, f9398b);
    }

    public DataDomeSDK.Builder getDataDomeSDK() {
        return f9398b;
    }

    @NonNull
    public D intercept(@NonNull w.a aVar) {
        B request = aVar.request();
        String d5 = request.d(o.HTTP_HEADER_COOKIE);
        B.a i5 = request.i();
        u.a aVar2 = new u.a();
        aVar2.b(request.e());
        aVar2.i(o.HTTP_HEADER_COOKIE);
        String mergeCookie = DataDomeUtils.mergeCookie(o.DATADOME_COOKIE_PREFIX + f9398b.getCookie(), d5);
        if (!mergeCookie.equals(o.DATADOME_COOKIE_PREFIX)) {
            aVar2.e(o.HTTP_HEADER_COOKIE, mergeCookie);
        }
        if (!f9398b.isBypassingAcceptHeader().booleanValue()) {
            aVar2.a(o.HTTP_HEADER_ACCEPT, "application/json");
            r.a("Adding application/json accept header");
        }
        Z7.u f5 = aVar2.f();
        i5.f(f5);
        r.a("Request cookie: " + f5.b("cookie") + "\nFor request " + request.k());
        D b5 = aVar.b(i5.b());
        if (!b5.l(o.HTTP_HEADER_SET_COOKIE).isEmpty()) {
            List l5 = b5.l(o.HTTP_HEADER_SET_COOKIE);
            if (!l5.isEmpty()) {
                Iterator it = l5.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    String str = (String) it.next();
                    if (DataDomeUtils.isValidCookie(str).booleanValue()) {
                        f9398b.setCookie(str);
                        r.a("Response set-cookie: " + str + "\nFor request " + b5.x().k());
                        break;
                    }
                }
            }
        }
        return a(b5, aVar.call().clone());
    }

    @Deprecated
    public DataDomeInterceptor(Application application, DataDomeSDKListener dataDomeSDKListener, String str, String str2) {
        if (f9398b == null) {
            c(DataDomeSDK.with(application, str, str2).listener(dataDomeSDKListener));
        }
        this.f9401a = application;
    }

    @Deprecated
    public DataDomeInterceptor(Application application, DataDomeSDKListener dataDomeSDKListener, String str, String str2, Boolean bool) {
        if (f9398b == null) {
            c(DataDomeSDK.with(application, str, str2).bypassAcceptHeader(bool).listener(dataDomeSDKListener));
        }
        this.f9401a = application;
    }
}
