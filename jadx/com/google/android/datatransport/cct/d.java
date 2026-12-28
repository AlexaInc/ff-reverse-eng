package com.google.android.datatransport.cct;

import a3.AbstractC0436a;
import a3.n;
import a3.o;
import a3.p;
import a3.q;
import a3.r;
import a3.s;
import a3.t;
import a3.u;
import a3.v;
import a3.w;
import a3.x;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import b3.h;
import b3.i;
import c3.f;
import c3.g;
import c3.m;
import com.FF.voiceengine.FFVoiceConst;
import com.appff.haptic.base.Utils;
import com.appsflyer.AdRevenueScheme;
import com.google.android.datatransport.cct.d;
import f3.AbstractC1483a;
import g3.InterfaceC1506a;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import l3.InterfaceC1979a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class d implements m {

    /* renamed from: a, reason: collision with root package name */
    private final G5.a f12401a;

    /* renamed from: b, reason: collision with root package name */
    private final ConnectivityManager f12402b;

    /* renamed from: c, reason: collision with root package name */
    private final Context f12403c;

    /* renamed from: d, reason: collision with root package name */
    final URL f12404d;

    /* renamed from: e, reason: collision with root package name */
    private final InterfaceC1979a f12405e;

    /* renamed from: f, reason: collision with root package name */
    private final InterfaceC1979a f12406f;

    /* renamed from: g, reason: collision with root package name */
    private final int f12407g;

    static final class a {

        /* renamed from: a, reason: collision with root package name */
        final URL f12408a;

        /* renamed from: b, reason: collision with root package name */
        final n f12409b;

        /* renamed from: c, reason: collision with root package name */
        final String f12410c;

        a(URL url, n nVar, String str) {
            this.f12408a = url;
            this.f12409b = nVar;
            this.f12410c = str;
        }

        a a(URL url) {
            return new a(url, this.f12409b, this.f12410c);
        }
    }

    static final class b {

        /* renamed from: a, reason: collision with root package name */
        final int f12411a;

        /* renamed from: b, reason: collision with root package name */
        final URL f12412b;

        /* renamed from: c, reason: collision with root package name */
        final long f12413c;

        b(int i5, URL url, long j5) {
            this.f12411a = i5;
            this.f12412b = url;
            this.f12413c = j5;
        }
    }

    d(Context context, InterfaceC1979a interfaceC1979a, InterfaceC1979a interfaceC1979a2, int i5) {
        this.f12401a = n.b();
        this.f12403c = context;
        this.f12402b = (ConnectivityManager) context.getSystemService("connectivity");
        this.f12404d = n(com.google.android.datatransport.cct.a.f12392c);
        this.f12405e = interfaceC1979a2;
        this.f12406f = interfaceC1979a;
        this.f12407g = i5;
    }

    public static /* synthetic */ a d(a aVar, b bVar) {
        URL url = bVar.f12412b;
        if (url == null) {
            return null;
        }
        AbstractC1483a.b("CctTransportBackend", "Following redirect to: %s", url);
        return aVar.a(bVar.f12412b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public b e(a aVar) {
        AbstractC1483a.f("CctTransportBackend", "Making request to: %s", aVar.f12408a);
        HttpURLConnection httpURLConnection = (HttpURLConnection) aVar.f12408a.openConnection();
        httpURLConnection.setConnectTimeout(Utils.MAX_DURATION);
        httpURLConnection.setReadTimeout(this.f12407g);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", String.format("datatransport/%s android/", "3.3.0"));
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = aVar.f12410c;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    this.f12401a.a(aVar.f12409b, new BufferedWriter(new OutputStreamWriter(gZIPOutputStream)));
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    AbstractC1483a.f("CctTransportBackend", "Status Code: %d", Integer.valueOf(responseCode));
                    AbstractC1483a.b("CctTransportBackend", "Content-Type: %s", httpURLConnection.getHeaderField("Content-Type"));
                    AbstractC1483a.b("CctTransportBackend", "Content-Encoding: %s", httpURLConnection.getHeaderField("Content-Encoding"));
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new b(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                    }
                    if (responseCode != 200) {
                        return new b(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream m5 = m(inputStream, httpURLConnection.getHeaderField("Content-Encoding"));
                        try {
                            b bVar = new b(responseCode, null, v.b(new BufferedReader(new InputStreamReader(m5))).c());
                            if (m5 != null) {
                                m5.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return bVar;
                        } finally {
                        }
                    } catch (Throwable th) {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } finally {
                }
            } catch (Throwable th3) {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                }
                throw th3;
            }
        } catch (ConnectException e5) {
            e = e5;
            AbstractC1483a.d("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new b(500, null, 0L);
        } catch (UnknownHostException e6) {
            e = e6;
            AbstractC1483a.d("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new b(500, null, 0L);
        } catch (IOException e7) {
            e = e7;
            AbstractC1483a.d("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new b(Utils.HE_DEFAULT_RELATIVE_TIME, null, 0L);
        } catch (G5.b e8) {
            e = e8;
            AbstractC1483a.d("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new b(Utils.HE_DEFAULT_RELATIVE_TIME, null, 0L);
        }
    }

    private static String f(Context context) {
        String simOperator = k(context).getSimOperator();
        return simOperator != null ? simOperator : "";
    }

    private static int g(NetworkInfo networkInfo) {
        if (networkInfo == null) {
            return w.b.UNKNOWN_MOBILE_SUBTYPE.b();
        }
        int subtype = networkInfo.getSubtype();
        if (subtype == -1) {
            return w.b.COMBINED.b();
        }
        if (w.b.a(subtype) != null) {
            return subtype;
        }
        return 0;
    }

    private static int h(NetworkInfo networkInfo) {
        return networkInfo == null ? w.c.NONE.b() : networkInfo.getType();
    }

    private static int i(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e5) {
            AbstractC1483a.d("CctTransportBackend", "Unable to find version code for package", e5);
            return -1;
        }
    }

    private n j(f fVar) {
        t.a l5;
        HashMap hashMap = new HashMap();
        for (i iVar : fVar.b()) {
            String n5 = iVar.n();
            if (hashMap.containsKey(n5)) {
                ((List) hashMap.get(n5)).add(iVar);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(iVar);
                hashMap.put(n5, arrayList);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : hashMap.entrySet()) {
            i iVar2 = (i) ((List) entry.getValue()).get(0);
            u.a b5 = u.a().f(x.DEFAULT).g(this.f12406f.a()).h(this.f12405e.a()).b(o.a().c(o.b.ANDROID_FIREBASE).b(AbstractC0436a.a().m(Integer.valueOf(iVar2.i("sdk-version"))).j(iVar2.b("model")).f(iVar2.b("hardware")).d(iVar2.b("device")).l(iVar2.b("product")).k(iVar2.b("os-uild")).h(iVar2.b("manufacturer")).e(iVar2.b("fingerprint")).c(iVar2.b(AdRevenueScheme.COUNTRY)).g(iVar2.b("locale")).i(iVar2.b("mcc_mnc")).b(iVar2.b("application_build")).a()).a());
            try {
                b5.i(Integer.parseInt((String) entry.getKey()));
            } catch (NumberFormatException unused) {
                b5.j((String) entry.getKey());
            }
            ArrayList arrayList3 = new ArrayList();
            for (i iVar3 : (List) entry.getValue()) {
                h e5 = iVar3.e();
                Z2.c b6 = e5.b();
                if (b6.equals(Z2.c.b("proto"))) {
                    l5 = t.l(e5.a());
                } else if (b6.equals(Z2.c.b("json"))) {
                    l5 = t.k(new String(e5.a(), Charset.forName("UTF-8")));
                } else {
                    AbstractC1483a.g("CctTransportBackend", "Received event of unsupported encoding %s. Skipping...", b6);
                }
                l5.d(iVar3.f()).e(iVar3.o()).j(iVar3.j("tz-offset")).g(w.a().c(w.c.a(iVar3.i("net-type"))).b(w.b.a(iVar3.i("mobile-subtype"))).a());
                if (iVar3.d() != null) {
                    l5.c(iVar3.d());
                }
                if (iVar3.l() != null) {
                    l5.b(p.a().b(s.a().b(r.a().b(iVar3.l()).a()).a()).c(p.b.EVENT_OVERRIDE).a());
                }
                if (iVar3.g() != null || iVar3.h() != null) {
                    q.a a5 = q.a();
                    if (iVar3.g() != null) {
                        a5.b(iVar3.g());
                    }
                    if (iVar3.h() != null) {
                        a5.c(iVar3.h());
                    }
                    l5.f(a5.a());
                }
                arrayList3.add(l5.a());
            }
            b5.c(arrayList3);
            arrayList2.add(b5.a());
        }
        return n.a(arrayList2);
    }

    private static TelephonyManager k(Context context) {
        return (TelephonyManager) context.getSystemService("phone");
    }

    static long l() {
        Calendar.getInstance();
        return TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF;
    }

    private static InputStream m(InputStream inputStream, String str) {
        return "gzip".equals(str) ? new GZIPInputStream(inputStream) : inputStream;
    }

    private static URL n(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e5) {
            throw new IllegalArgumentException("Invalid url: " + str, e5);
        }
    }

    @Override // c3.m
    public g a(f fVar) {
        n j5 = j(fVar);
        URL url = this.f12404d;
        if (fVar.c() != null) {
            try {
                com.google.android.datatransport.cct.a c5 = com.google.android.datatransport.cct.a.c(fVar.c());
                r3 = c5.d() != null ? c5.d() : null;
                if (c5.e() != null) {
                    url = n(c5.e());
                }
            } catch (IllegalArgumentException unused) {
                return g.a();
            }
        }
        try {
            b bVar = (b) g3.b.a(5, new a(url, j5, r3), new InterfaceC1506a() { // from class: com.google.android.datatransport.cct.b
                @Override // g3.InterfaceC1506a
                public final Object apply(Object obj) {
                    d.b e5;
                    e5 = d.this.e((d.a) obj);
                    return e5;
                }
            }, new g3.c() { // from class: com.google.android.datatransport.cct.c
                @Override // g3.c
                public final Object a(Object obj, Object obj2) {
                    return d.d((d.a) obj, (d.b) obj2);
                }
            });
            int i5 = bVar.f12411a;
            if (i5 == 200) {
                return g.e(bVar.f12413c);
            }
            if (i5 < 500 && i5 != 404) {
                return i5 == 400 ? g.d() : g.a();
            }
            return g.f();
        } catch (IOException e5) {
            AbstractC1483a.d("CctTransportBackend", "Could not make request to the backend", e5);
            return g.f();
        }
    }

    @Override // c3.m
    public i b(i iVar) {
        NetworkInfo activeNetworkInfo = this.f12402b.getActiveNetworkInfo();
        return iVar.p().a("sdk-version", Build.VERSION.SDK_INT).c("model", Build.MODEL).c("hardware", Build.HARDWARE).c("device", Build.DEVICE).c("product", Build.PRODUCT).c("os-uild", Build.ID).c("manufacturer", Build.MANUFACTURER).c("fingerprint", Build.FINGERPRINT).b("tz-offset", l()).a("net-type", h(activeNetworkInfo)).a("mobile-subtype", g(activeNetworkInfo)).c(AdRevenueScheme.COUNTRY, Locale.getDefault().getCountry()).c("locale", Locale.getDefault().getLanguage()).c("mcc_mnc", f(this.f12403c)).c("application_build", Integer.toString(i(this.f12403c))).d();
    }

    d(Context context, InterfaceC1979a interfaceC1979a, InterfaceC1979a interfaceC1979a2) {
        this(context, interfaceC1979a, interfaceC1979a2, 130000);
    }
}
