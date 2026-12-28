package com.google.android.datatransport.cct;

/* loaded from: /home/user/ff_apk/classes.dex */
final class d implements c3.m {

    /* renamed from: a, reason: collision with root package name */
    private final G5.a f15484a;

    /* renamed from: b, reason: collision with root package name */
    private final android.net.ConnectivityManager f15485b;

    /* renamed from: c, reason: collision with root package name */
    private final android.content.Context f15486c;

    /* renamed from: d, reason: collision with root package name */
    final java.net.URL f15487d;

    /* renamed from: e, reason: collision with root package name */
    private final l3.InterfaceC2712a f15488e;

    /* renamed from: f, reason: collision with root package name */
    private final l3.InterfaceC2712a f15489f;

    /* renamed from: g, reason: collision with root package name */
    private final int f15490g;

    static final class a {

        /* renamed from: a, reason: collision with root package name */
        final java.net.URL f15491a;

        /* renamed from: b, reason: collision with root package name */
        final a3.n f15492b;

        /* renamed from: c, reason: collision with root package name */
        final java.lang.String f15493c;

        a(java.net.URL url, a3.n nVar, java.lang.String str) {
            this.f15491a = url;
            this.f15492b = nVar;
            this.f15493c = str;
        }

        com.google.android.datatransport.cct.d.a a(java.net.URL url) {
            return new com.google.android.datatransport.cct.d.a(url, this.f15492b, this.f15493c);
        }
    }

    static final class b {

        /* renamed from: a, reason: collision with root package name */
        final int f15494a;

        /* renamed from: b, reason: collision with root package name */
        final java.net.URL f15495b;

        /* renamed from: c, reason: collision with root package name */
        final long f15496c;

        b(int i9, java.net.URL url, long j9) {
            this.f15494a = i9;
            this.f15495b = url;
            this.f15496c = j9;
        }
    }

    d(android.content.Context context, l3.InterfaceC2712a interfaceC2712a, l3.InterfaceC2712a interfaceC2712a2, int i9) {
        this.f15484a = a3.n.b();
        this.f15486c = context;
        this.f15485b = (android.net.ConnectivityManager) context.getSystemService("connectivity");
        this.f15487d = n(com.google.android.datatransport.cct.a.f15475c);
        this.f15488e = interfaceC2712a2;
        this.f15489f = interfaceC2712a;
        this.f15490g = i9;
    }

    public static /* synthetic */ com.google.android.datatransport.cct.d.a d(com.google.android.datatransport.cct.d.a aVar, com.google.android.datatransport.cct.d.b bVar) {
        java.net.URL url = bVar.f15495b;
        if (url == null) {
            return null;
        }
        f3.AbstractC1953a.b("CctTransportBackend", "Following redirect to: %s", url);
        return aVar.a(bVar.f15495b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.google.android.datatransport.cct.d.b e(com.google.android.datatransport.cct.d.a aVar) {
        f3.AbstractC1953a.f("CctTransportBackend", "Making request to: %s", aVar.f15491a);
        java.net.HttpURLConnection httpURLConnection = (java.net.HttpURLConnection) aVar.f15491a.openConnection();
        httpURLConnection.setConnectTimeout(com.appff.haptic.base.Utils.MAX_DURATION);
        httpURLConnection.setReadTimeout(this.f15490g);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", java.lang.String.format("datatransport/%s android/", "3.3.0"));
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        java.lang.String str = aVar.f15493c;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            java.io.OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                java.util.zip.GZIPOutputStream gZIPOutputStream = new java.util.zip.GZIPOutputStream(outputStream);
                try {
                    this.f15484a.a(aVar.f15492b, new java.io.BufferedWriter(new java.io.OutputStreamWriter(gZIPOutputStream)));
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    f3.AbstractC1953a.f("CctTransportBackend", "Status Code: %d", java.lang.Integer.valueOf(responseCode));
                    f3.AbstractC1953a.b("CctTransportBackend", "Content-Type: %s", httpURLConnection.getHeaderField("Content-Type"));
                    f3.AbstractC1953a.b("CctTransportBackend", "Content-Encoding: %s", httpURLConnection.getHeaderField("Content-Encoding"));
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new com.google.android.datatransport.cct.d.b(responseCode, new java.net.URL(httpURLConnection.getHeaderField("Location")), 0L);
                    }
                    if (responseCode != 200) {
                        return new com.google.android.datatransport.cct.d.b(responseCode, null, 0L);
                    }
                    java.io.InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        java.io.InputStream m9 = m(inputStream, httpURLConnection.getHeaderField("Content-Encoding"));
                        try {
                            com.google.android.datatransport.cct.d.b bVar = new com.google.android.datatransport.cct.d.b(responseCode, null, a3.v.b(new java.io.BufferedReader(new java.io.InputStreamReader(m9))).c());
                            if (m9 != null) {
                                m9.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return bVar;
                        } finally {
                        }
                    } catch (java.lang.Throwable th) {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (java.lang.Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } finally {
                }
            } catch (java.lang.Throwable th3) {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (java.lang.Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                }
                throw th3;
            }
        } catch (G5.b e9) {
            e = e9;
            f3.AbstractC1953a.d("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new com.google.android.datatransport.cct.d.b(com.appff.haptic.base.Utils.HE_DEFAULT_RELATIVE_TIME, null, 0L);
        } catch (java.net.ConnectException e10) {
            e = e10;
            f3.AbstractC1953a.d("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new com.google.android.datatransport.cct.d.b(500, null, 0L);
        } catch (java.net.UnknownHostException e11) {
            e = e11;
            f3.AbstractC1953a.d("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new com.google.android.datatransport.cct.d.b(500, null, 0L);
        } catch (java.io.IOException e12) {
            e = e12;
            f3.AbstractC1953a.d("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new com.google.android.datatransport.cct.d.b(com.appff.haptic.base.Utils.HE_DEFAULT_RELATIVE_TIME, null, 0L);
        }
    }

    private static java.lang.String f(android.content.Context context) {
        java.lang.String simOperator = k(context).getSimOperator();
        return simOperator != null ? simOperator : "";
    }

    private static int g(android.net.NetworkInfo networkInfo) {
        if (networkInfo == null) {
            return a3.w.b.UNKNOWN_MOBILE_SUBTYPE.b();
        }
        int subtype = networkInfo.getSubtype();
        if (subtype == -1) {
            return a3.w.b.COMBINED.b();
        }
        if (a3.w.b.a(subtype) != null) {
            return subtype;
        }
        return 0;
    }

    private static int h(android.net.NetworkInfo networkInfo) {
        return networkInfo == null ? a3.w.c.NONE.b() : networkInfo.getType();
    }

    private static int i(android.content.Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (android.content.pm.PackageManager.NameNotFoundException e9) {
            f3.AbstractC1953a.d("CctTransportBackend", "Unable to find version code for package", e9);
            return -1;
        }
    }

    private a3.n j(c3.f fVar) {
        a3.t.a l9;
        java.util.HashMap hashMap = new java.util.HashMap();
        for (b3.i iVar : fVar.b()) {
            java.lang.String n9 = iVar.n();
            if (hashMap.containsKey(n9)) {
                ((java.util.List) hashMap.get(n9)).add(iVar);
            } else {
                java.util.ArrayList arrayList = new java.util.ArrayList();
                arrayList.add(iVar);
                hashMap.put(n9, arrayList);
            }
        }
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        for (java.util.Map.Entry entry : hashMap.entrySet()) {
            b3.i iVar2 = (b3.i) ((java.util.List) entry.getValue()).get(0);
            a3.u.a b9 = a3.u.a().f(a3.x.DEFAULT).g(this.f15489f.a()).h(this.f15488e.a()).b(a3.o.a().c(a3.o.b.ANDROID_FIREBASE).b(a3.AbstractC0751a.a().m(java.lang.Integer.valueOf(iVar2.i("sdk-version"))).j(iVar2.b("model")).f(iVar2.b("hardware")).d(iVar2.b("device")).l(iVar2.b("product")).k(iVar2.b("os-uild")).h(iVar2.b("manufacturer")).e(iVar2.b("fingerprint")).c(iVar2.b(com.appsflyer.AdRevenueScheme.COUNTRY)).g(iVar2.b("locale")).i(iVar2.b("mcc_mnc")).b(iVar2.b("application_build")).a()).a());
            try {
                b9.i(java.lang.Integer.parseInt((java.lang.String) entry.getKey()));
            } catch (java.lang.NumberFormatException unused) {
                b9.j((java.lang.String) entry.getKey());
            }
            java.util.ArrayList arrayList3 = new java.util.ArrayList();
            for (b3.i iVar3 : (java.util.List) entry.getValue()) {
                b3.h e9 = iVar3.e();
                Z2.c b10 = e9.b();
                if (b10.equals(Z2.c.b("proto"))) {
                    l9 = a3.t.l(e9.a());
                } else if (b10.equals(Z2.c.b("json"))) {
                    l9 = a3.t.k(new java.lang.String(e9.a(), java.nio.charset.Charset.forName("UTF-8")));
                } else {
                    f3.AbstractC1953a.g("CctTransportBackend", "Received event of unsupported encoding %s. Skipping...", b10);
                }
                l9.d(iVar3.f()).e(iVar3.o()).j(iVar3.j("tz-offset")).g(a3.w.a().c(a3.w.c.a(iVar3.i("net-type"))).b(a3.w.b.a(iVar3.i("mobile-subtype"))).a());
                if (iVar3.d() != null) {
                    l9.c(iVar3.d());
                }
                if (iVar3.l() != null) {
                    l9.b(a3.p.a().b(a3.s.a().b(a3.r.a().b(iVar3.l()).a()).a()).c(a3.p.b.EVENT_OVERRIDE).a());
                }
                if (iVar3.g() != null || iVar3.h() != null) {
                    a3.q.a a9 = a3.q.a();
                    if (iVar3.g() != null) {
                        a9.b(iVar3.g());
                    }
                    if (iVar3.h() != null) {
                        a9.c(iVar3.h());
                    }
                    l9.f(a9.a());
                }
                arrayList3.add(l9.a());
            }
            b9.c(arrayList3);
            arrayList2.add(b9.a());
        }
        return a3.n.a(arrayList2);
    }

    private static android.telephony.TelephonyManager k(android.content.Context context) {
        return (android.telephony.TelephonyManager) context.getSystemService("phone");
    }

    static long l() {
        java.util.Calendar.getInstance();
        return java.util.TimeZone.getDefault().getOffset(java.util.Calendar.getInstance().getTimeInMillis()) / com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF;
    }

    private static java.io.InputStream m(java.io.InputStream inputStream, java.lang.String str) {
        return "gzip".equals(str) ? new java.util.zip.GZIPInputStream(inputStream) : inputStream;
    }

    private static java.net.URL n(java.lang.String str) {
        try {
            return new java.net.URL(str);
        } catch (java.net.MalformedURLException e9) {
            throw new java.lang.IllegalArgumentException("Invalid url: " + str, e9);
        }
    }

    @Override // c3.m
    public c3.g a(c3.f fVar) {
        a3.n j9 = j(fVar);
        java.net.URL url = this.f15487d;
        if (fVar.c() != null) {
            try {
                com.google.android.datatransport.cct.a c9 = com.google.android.datatransport.cct.a.c(fVar.c());
                r3 = c9.d() != null ? c9.d() : null;
                if (c9.e() != null) {
                    url = n(c9.e());
                }
            } catch (java.lang.IllegalArgumentException unused) {
                return c3.g.a();
            }
        }
        try {
            com.google.android.datatransport.cct.d.b bVar = (com.google.android.datatransport.cct.d.b) g3.b.a(5, new com.google.android.datatransport.cct.d.a(url, j9, r3), new g3.InterfaceC1990a() { // from class: com.google.android.datatransport.cct.b
                @Override // g3.InterfaceC1990a
                public final java.lang.Object apply(java.lang.Object obj) {
                    com.google.android.datatransport.cct.d.b e9;
                    e9 = com.google.android.datatransport.cct.d.this.e((com.google.android.datatransport.cct.d.a) obj);
                    return e9;
                }
            }, new g3.c() { // from class: com.google.android.datatransport.cct.c
                @Override // g3.c
                public final java.lang.Object a(java.lang.Object obj, java.lang.Object obj2) {
                    return com.google.android.datatransport.cct.d.d((com.google.android.datatransport.cct.d.a) obj, (com.google.android.datatransport.cct.d.b) obj2);
                }
            });
            int i9 = bVar.f15494a;
            if (i9 == 200) {
                return c3.g.e(bVar.f15496c);
            }
            if (i9 < 500 && i9 != 404) {
                return i9 == 400 ? c3.g.d() : c3.g.a();
            }
            return c3.g.f();
        } catch (java.io.IOException e9) {
            f3.AbstractC1953a.d("CctTransportBackend", "Could not make request to the backend", e9);
            return c3.g.f();
        }
    }

    @Override // c3.m
    public b3.i b(b3.i iVar) {
        android.net.NetworkInfo activeNetworkInfo = this.f15485b.getActiveNetworkInfo();
        return iVar.p().a("sdk-version", android.os.Build.VERSION.SDK_INT).c("model", android.os.Build.MODEL).c("hardware", android.os.Build.HARDWARE).c("device", android.os.Build.DEVICE).c("product", android.os.Build.PRODUCT).c("os-uild", android.os.Build.ID).c("manufacturer", android.os.Build.MANUFACTURER).c("fingerprint", android.os.Build.FINGERPRINT).b("tz-offset", l()).a("net-type", h(activeNetworkInfo)).a("mobile-subtype", g(activeNetworkInfo)).c(com.appsflyer.AdRevenueScheme.COUNTRY, java.util.Locale.getDefault().getCountry()).c("locale", java.util.Locale.getDefault().getLanguage()).c("mcc_mnc", f(this.f15486c)).c("application_build", java.lang.Integer.toString(i(this.f15486c))).d();
    }

    d(android.content.Context context, l3.InterfaceC2712a interfaceC2712a, l3.InterfaceC2712a interfaceC2712a2) {
        this(context, interfaceC2712a, interfaceC2712a2, 130000);
    }
}
