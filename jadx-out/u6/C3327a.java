package u6;

/* renamed from: u6.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C3327a {

    /* renamed from: e, reason: collision with root package name */
    private static final byte[] f30983e = new byte[0];

    /* renamed from: a, reason: collision with root package name */
    private final u6.e f30984a;

    /* renamed from: b, reason: collision with root package name */
    private final u6.d f30985b;

    /* renamed from: c, reason: collision with root package name */
    private int f30986c;

    /* renamed from: d, reason: collision with root package name */
    private int f30987d;

    /* renamed from: u6.a$a, reason: collision with other inner class name */
    private enum EnumC0391a {
        POST,
        GET,
        DELETE,
        PUT
    }

    public C3327a(android.content.Context context, java.lang.String str) {
        this(new u6.e(context, str));
    }

    private static byte[] a(java.util.Map map) {
        if (map.isEmpty()) {
            return f30983e;
        }
        try {
            return y6.AbstractC3487f.c("", map).getEncodedQuery().getBytes("UTF-8");
        } catch (java.io.UnsupportedEncodingException e9) {
            throw new java.lang.RuntimeException(e9);
        }
    }

    private static o6.c c(java.net.HttpURLConnection httpURLConnection, u6.c cVar, u6.c cVar2) {
        java.io.InputStream d9 = d(httpURLConnection);
        int responseCode = httpURLConnection.getResponseCode();
        try {
            return (responseCode == 200 || responseCode == 204) ? cVar == null ? o6.c.b(null) : o6.c.b(cVar.a(d9)) : o6.c.a(o6.d.SERVER_ERROR, com.linecorp.linesdk.LineApiError.i(responseCode, (java.lang.String) cVar2.a(d9)));
        } catch (java.io.IOException e9) {
            return o6.c.a(o6.d.INTERNAL_ERROR, new com.linecorp.linesdk.LineApiError(e9, com.linecorp.linesdk.LineApiError.b.HTTP_RESPONSE_PARSE_ERROR));
        }
    }

    private static java.io.InputStream d(java.net.HttpURLConnection httpURLConnection) {
        java.io.InputStream inputStream = httpURLConnection.getResponseCode() < 400 ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream();
        return e(httpURLConnection) ? new java.util.zip.GZIPInputStream(inputStream) : inputStream;
    }

    private static boolean e(java.net.HttpURLConnection httpURLConnection) {
        java.util.List<java.lang.String> list = httpURLConnection.getHeaderFields().get("Content-Encoding");
        if (list != null && !list.isEmpty()) {
            for (int i9 = 0; i9 < list.size(); i9++) {
                if (list.get(i9).equalsIgnoreCase("gzip")) {
                    return true;
                }
            }
        }
        return false;
    }

    private java.net.HttpURLConnection g(android.net.Uri uri, int i9, u6.C3327a.EnumC0391a enumC0391a) {
        java.net.HttpURLConnection i10 = i(uri);
        i10.setInstanceFollowRedirects(true);
        i10.setRequestProperty("User-Agent", this.f30984a.b());
        i10.setRequestProperty("Accept-Encoding", "gzip");
        i10.setRequestProperty("Content-Type", "application/json");
        i10.setRequestProperty("Content-Length", java.lang.String.valueOf(i9));
        i10.setConnectTimeout(this.f30986c);
        i10.setReadTimeout(this.f30987d);
        i10.setRequestMethod(enumC0391a.name());
        i10.setDoOutput(true);
        return i10;
    }

    private java.net.HttpURLConnection h(android.net.Uri uri) {
        java.net.HttpURLConnection i9 = i(uri);
        i9.setInstanceFollowRedirects(true);
        i9.setRequestProperty("User-Agent", this.f30984a.b());
        i9.setRequestProperty("Accept-Encoding", "gzip");
        i9.setConnectTimeout(this.f30986c);
        i9.setReadTimeout(this.f30987d);
        i9.setRequestMethod(u6.C3327a.EnumC0391a.GET.name());
        return i9;
    }

    private java.net.HttpURLConnection j(android.net.Uri uri, int i9) {
        java.net.HttpURLConnection i10 = i(uri);
        i10.setInstanceFollowRedirects(true);
        i10.setRequestProperty("User-Agent", this.f30984a.b());
        i10.setRequestProperty("Accept-Encoding", "gzip");
        i10.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
        i10.setRequestProperty("Content-Length", java.lang.String.valueOf(i9));
        i10.setConnectTimeout(this.f30986c);
        i10.setReadTimeout(this.f30987d);
        i10.setRequestMethod(u6.C3327a.EnumC0391a.POST.name());
        i10.setDoOutput(true);
        return i10;
    }

    private o6.c m(u6.C3327a.EnumC0391a enumC0391a, android.net.Uri uri, java.util.Map map, java.lang.String str, u6.c cVar) {
        byte[] bytes = str.getBytes();
        java.net.HttpURLConnection httpURLConnection = null;
        try {
            try {
                httpURLConnection = g(uri, bytes.length, enumC0391a);
                n(httpURLConnection, map);
                httpURLConnection.connect();
                java.io.OutputStream outputStream = httpURLConnection.getOutputStream();
                outputStream.write(bytes);
                outputStream.flush();
                o6.c c9 = c(httpURLConnection, cVar, this.f30985b);
                httpURLConnection.disconnect();
                return c9;
            } catch (java.io.IOException e9) {
                o6.c a9 = o6.c.a(o6.d.NETWORK_ERROR, new com.linecorp.linesdk.LineApiError(e9));
                f(a9, e9);
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                return a9;
            }
        } catch (java.lang.Throwable th) {
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            throw th;
        }
    }

    private static void n(java.net.HttpURLConnection httpURLConnection, java.util.Map map) {
        for (java.util.Map.Entry entry : map.entrySet()) {
            httpURLConnection.setRequestProperty((java.lang.String) entry.getKey(), (java.lang.String) entry.getValue());
        }
    }

    public o6.c b(android.net.Uri uri, java.util.Map map, java.util.Map map2, u6.c cVar) {
        android.net.Uri b9 = y6.AbstractC3487f.b(uri, map2);
        java.net.HttpURLConnection httpURLConnection = null;
        try {
            try {
                httpURLConnection = h(b9);
                n(httpURLConnection, map);
                httpURLConnection.connect();
                o6.c c9 = c(httpURLConnection, cVar, this.f30985b);
                httpURLConnection.disconnect();
                return c9;
            } catch (java.io.IOException e9) {
                o6.c a9 = o6.c.a(o6.d.NETWORK_ERROR, new com.linecorp.linesdk.LineApiError(e9));
                f(a9, e9);
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                return a9;
            }
        } catch (java.lang.Throwable th) {
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            throw th;
        }
    }

    protected java.net.HttpURLConnection i(android.net.Uri uri) {
        java.net.URLConnection openConnection = new java.net.URL(uri.toString()).openConnection();
        if (!(openConnection instanceof javax.net.ssl.HttpsURLConnection)) {
            throw new java.lang.IllegalArgumentException("The scheme of the server url must be https." + uri);
        }
        if (android.os.Build.VERSION.SDK_INT >= 24) {
            return (java.net.HttpURLConnection) openConnection;
        }
        javax.net.ssl.HttpsURLConnection httpsURLConnection = (javax.net.ssl.HttpsURLConnection) openConnection;
        httpsURLConnection.setSSLSocketFactory(new m6.C2954a(httpsURLConnection.getSSLSocketFactory()));
        return httpsURLConnection;
    }

    public o6.c k(android.net.Uri uri, java.util.Map map, java.util.Map map2, u6.c cVar) {
        byte[] a9 = a(map2);
        java.net.HttpURLConnection httpURLConnection = null;
        try {
            try {
                httpURLConnection = j(uri, a9.length);
                n(httpURLConnection, map);
                httpURLConnection.connect();
                java.io.OutputStream outputStream = httpURLConnection.getOutputStream();
                outputStream.write(a9);
                outputStream.flush();
                o6.c c9 = c(httpURLConnection, cVar, this.f30985b);
                httpURLConnection.disconnect();
                return c9;
            } catch (java.io.IOException e9) {
                o6.c a10 = o6.c.a(o6.d.NETWORK_ERROR, new com.linecorp.linesdk.LineApiError(e9));
                f(a10, e9);
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                return a10;
            }
        } catch (java.lang.Throwable th) {
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            throw th;
        }
    }

    public o6.c l(android.net.Uri uri, java.util.Map map, java.lang.String str, u6.c cVar) {
        return m(u6.C3327a.EnumC0391a.POST, uri, map, str, cVar);
    }

    protected C3327a(u6.e eVar) {
        this.f30984a = eVar;
        this.f30985b = new u6.d("UTF-8");
        this.f30986c = 90000;
        this.f30987d = 90000;
    }

    private static void f(o6.c cVar, java.lang.Exception exc) {
    }
}
