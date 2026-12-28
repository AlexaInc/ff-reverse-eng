package O5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class c {

    /* renamed from: d, reason: collision with root package name */
    private static final java.util.regex.Pattern f3042d = java.util.regex.Pattern.compile("[0-9]+s");

    /* renamed from: e, reason: collision with root package name */
    private static final java.nio.charset.Charset f3043e = java.nio.charset.Charset.forName("UTF-8");

    /* renamed from: a, reason: collision with root package name */
    private final android.content.Context f3044a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.firebase.inject.Provider f3045b;

    /* renamed from: c, reason: collision with root package name */
    private final O5.e f3046c = new O5.e();

    public c(android.content.Context context, com.google.firebase.inject.Provider provider) {
        this.f3044a = context;
        this.f3045b = provider;
    }

    private static java.lang.String a(java.lang.String str, java.lang.String str2, java.lang.String str3) {
        java.lang.String str4;
        if (android.text.TextUtils.isEmpty(str)) {
            str4 = "";
        } else {
            str4 = ", " + str;
        }
        return java.lang.String.format("Firebase options used while communicating with Firebase server APIs: %s, %s%s", str2, str3, str4);
    }

    private static org.json.JSONObject b(java.lang.String str, java.lang.String str2) {
        try {
            org.json.JSONObject jSONObject = new org.json.JSONObject();
            jSONObject.put("fid", str);
            jSONObject.put("appId", str2);
            jSONObject.put("authVersion", "FIS_v2");
            jSONObject.put("sdkVersion", "a:18.0.0");
            return jSONObject;
        } catch (org.json.JSONException e9) {
            throw new java.lang.IllegalStateException(e9);
        }
    }

    private static org.json.JSONObject c() {
        try {
            org.json.JSONObject jSONObject = new org.json.JSONObject();
            jSONObject.put("sdkVersion", "a:18.0.0");
            org.json.JSONObject jSONObject2 = new org.json.JSONObject();
            jSONObject2.put("installation", jSONObject);
            return jSONObject2;
        } catch (org.json.JSONException e9) {
            throw new java.lang.IllegalStateException(e9);
        }
    }

    private java.lang.String f() {
        try {
            android.content.Context context = this.f3044a;
            byte[] a9 = com.google.android.gms.common.util.a.a(context, context.getPackageName());
            if (a9 != null) {
                return com.google.android.gms.common.util.k.b(a9, false);
            }
            android.util.Log.e("ContentValues", "Could not get fingerprint hash for package: " + this.f3044a.getPackageName());
            return null;
        } catch (android.content.pm.PackageManager.NameNotFoundException e9) {
            android.util.Log.e("ContentValues", "No such package: " + this.f3044a.getPackageName(), e9);
            return null;
        }
    }

    private java.net.URL g(java.lang.String str) {
        try {
            return new java.net.URL(java.lang.String.format("https://%s/%s/%s", "firebaseinstallations.googleapis.com", "v1", str));
        } catch (java.net.MalformedURLException e9) {
            throw new com.google.firebase.installations.d(e9.getMessage(), com.google.firebase.installations.d.a.UNAVAILABLE);
        }
    }

    private static byte[] h(org.json.JSONObject jSONObject) {
        return jSONObject.toString().getBytes("UTF-8");
    }

    private static boolean i(int i9) {
        return i9 >= 200 && i9 < 300;
    }

    private static void j() {
        android.util.Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
    }

    private static void k(java.net.HttpURLConnection httpURLConnection, java.lang.String str, java.lang.String str2, java.lang.String str3) {
        java.lang.String o9 = o(httpURLConnection);
        if (android.text.TextUtils.isEmpty(o9)) {
            return;
        }
        android.util.Log.w("Firebase-Installations", o9);
        android.util.Log.w("Firebase-Installations", a(str, str2, str3));
    }

    private java.net.HttpURLConnection l(java.net.URL url, java.lang.String str) {
        try {
            java.net.HttpURLConnection httpURLConnection = (java.net.HttpURLConnection) url.openConnection();
            httpURLConnection.setConnectTimeout(com.FF.voiceengine.FFVoiceConst.FFVoice_RTC_SERVER_REGION.RTC_EXT_SERVER);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setReadTimeout(com.FF.voiceengine.FFVoiceConst.FFVoice_RTC_SERVER_REGION.RTC_EXT_SERVER);
            httpURLConnection.addRequestProperty("Content-Type", "application/json");
            httpURLConnection.addRequestProperty(co.datadome.sdk.o.HTTP_HEADER_ACCEPT, "application/json");
            httpURLConnection.addRequestProperty("Content-Encoding", "gzip");
            httpURLConnection.addRequestProperty("Cache-Control", "no-cache");
            httpURLConnection.addRequestProperty("X-Android-Package", this.f3044a.getPackageName());
            L5.i iVar = (L5.i) this.f3045b.get();
            if (iVar != null) {
                try {
                    httpURLConnection.addRequestProperty("x-firebase-client", (java.lang.String) com.google.android.gms.tasks.AbstractC1789c.a(iVar.a()));
                } catch (java.lang.InterruptedException e9) {
                    java.lang.Thread.currentThread().interrupt();
                    android.util.Log.w("ContentValues", "Failed to get heartbeats header", e9);
                } catch (java.util.concurrent.ExecutionException e10) {
                    android.util.Log.w("ContentValues", "Failed to get heartbeats header", e10);
                }
            }
            httpURLConnection.addRequestProperty("X-Android-Cert", f());
            httpURLConnection.addRequestProperty("x-goog-api-key", str);
            return httpURLConnection;
        } catch (java.io.IOException unused) {
            throw new com.google.firebase.installations.d("Firebase Installations Service is unavailable. Please try again later.", com.google.firebase.installations.d.a.UNAVAILABLE);
        }
    }

    static long m(java.lang.String str) {
        z3.AbstractC3519k.b(f3042d.matcher(str).matches(), "Invalid Expiration Timestamp.");
        if (str == null || str.length() == 0) {
            return 0L;
        }
        return java.lang.Long.parseLong(str.substring(0, str.length() - 1));
    }

    private O5.d n(java.net.HttpURLConnection httpURLConnection) {
        java.io.InputStream inputStream = httpURLConnection.getInputStream();
        android.util.JsonReader jsonReader = new android.util.JsonReader(new java.io.InputStreamReader(inputStream, f3043e));
        O5.f.a a9 = O5.f.a();
        O5.d.a a10 = O5.d.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            java.lang.String nextName = jsonReader.nextName();
            if (nextName.equals("name")) {
                a10.f(jsonReader.nextString());
            } else if (nextName.equals("fid")) {
                a10.c(jsonReader.nextString());
            } else if (nextName.equals("refreshToken")) {
                a10.d(jsonReader.nextString());
            } else if (nextName.equals("authToken")) {
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    java.lang.String nextName2 = jsonReader.nextName();
                    if (nextName2.equals("token")) {
                        a9.c(jsonReader.nextString());
                    } else if (nextName2.equals("expiresIn")) {
                        a9.d(m(jsonReader.nextString()));
                    } else {
                        jsonReader.skipValue();
                    }
                }
                a10.b(a9.a());
                jsonReader.endObject();
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        jsonReader.close();
        inputStream.close();
        return a10.e(O5.d.b.OK).a();
    }

    private static java.lang.String o(java.net.HttpURLConnection httpURLConnection) {
        java.io.InputStream errorStream = httpURLConnection.getErrorStream();
        if (errorStream == null) {
            return null;
        }
        java.io.BufferedReader bufferedReader = new java.io.BufferedReader(new java.io.InputStreamReader(errorStream, f3043e));
        try {
            try {
                java.lang.StringBuilder sb = new java.lang.StringBuilder();
                while (true) {
                    java.lang.String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    }
                    sb.append(readLine);
                    sb.append('\n');
                }
                java.lang.String format = java.lang.String.format("Error when communicating with the Firebase Installations server API. HTTP response: [%d %s: %s]", java.lang.Integer.valueOf(httpURLConnection.getResponseCode()), httpURLConnection.getResponseMessage(), sb);
                try {
                    bufferedReader.close();
                } catch (java.io.IOException unused) {
                }
                return format;
            } catch (java.io.IOException unused2) {
                return null;
            }
        } catch (java.io.IOException unused3) {
            bufferedReader.close();
            return null;
        } catch (java.lang.Throwable th) {
            try {
                bufferedReader.close();
            } catch (java.io.IOException unused4) {
            }
            throw th;
        }
    }

    private O5.f p(java.net.HttpURLConnection httpURLConnection) {
        java.io.InputStream inputStream = httpURLConnection.getInputStream();
        android.util.JsonReader jsonReader = new android.util.JsonReader(new java.io.InputStreamReader(inputStream, f3043e));
        O5.f.a a9 = O5.f.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            java.lang.String nextName = jsonReader.nextName();
            if (nextName.equals("token")) {
                a9.c(jsonReader.nextString());
            } else if (nextName.equals("expiresIn")) {
                a9.d(m(jsonReader.nextString()));
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        jsonReader.close();
        inputStream.close();
        return a9.b(O5.f.b.OK).a();
    }

    private void q(java.net.HttpURLConnection httpURLConnection, java.lang.String str, java.lang.String str2) {
        s(httpURLConnection, h(b(str, str2)));
    }

    private void r(java.net.HttpURLConnection httpURLConnection) {
        s(httpURLConnection, h(c()));
    }

    private static void s(java.net.URLConnection uRLConnection, byte[] bArr) {
        java.io.OutputStream outputStream = uRLConnection.getOutputStream();
        if (outputStream == null) {
            throw new java.io.IOException("Cannot send request to FIS servers. No OutputStream available.");
        }
        java.util.zip.GZIPOutputStream gZIPOutputStream = new java.util.zip.GZIPOutputStream(outputStream);
        try {
            gZIPOutputStream.write(bArr);
        } finally {
            try {
                gZIPOutputStream.close();
                outputStream.close();
            } catch (java.io.IOException unused) {
            }
        }
    }

    public O5.d d(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5) {
        int responseCode;
        O5.d n9;
        if (!this.f3046c.b()) {
            throw new com.google.firebase.installations.d("Firebase Installations Service is unavailable. Please try again later.", com.google.firebase.installations.d.a.UNAVAILABLE);
        }
        java.net.URL g9 = g(java.lang.String.format("projects/%s/installations", str3));
        for (int i9 = 0; i9 <= 1; i9++) {
            android.net.TrafficStats.setThreadStatsTag(32769);
            java.net.HttpURLConnection l9 = l(g9, str);
            try {
                try {
                    l9.setRequestMethod("POST");
                    l9.setDoOutput(true);
                    if (str5 != null) {
                        l9.addRequestProperty("x-goog-fis-android-iid-migration-auth", str5);
                    }
                    q(l9, str2, str4);
                    responseCode = l9.getResponseCode();
                    this.f3046c.f(responseCode);
                } catch (java.io.IOException | java.lang.AssertionError unused) {
                }
                if (i(responseCode)) {
                    n9 = n(l9);
                } else {
                    k(l9, str4, str, str3);
                    if (responseCode == 429) {
                        throw new com.google.firebase.installations.d("Firebase servers have received too many requests from this client in a short period of time. Please try again later.", com.google.firebase.installations.d.a.TOO_MANY_REQUESTS);
                    }
                    if (responseCode < 500 || responseCode >= 600) {
                        j();
                        n9 = O5.d.a().e(O5.d.b.BAD_CONFIG).a();
                    }
                    l9.disconnect();
                    android.net.TrafficStats.clearThreadStatsTag();
                }
                l9.disconnect();
                android.net.TrafficStats.clearThreadStatsTag();
                return n9;
            } catch (java.lang.Throwable th) {
                l9.disconnect();
                android.net.TrafficStats.clearThreadStatsTag();
                throw th;
            }
        }
        throw new com.google.firebase.installations.d("Firebase Installations Service is unavailable. Please try again later.", com.google.firebase.installations.d.a.UNAVAILABLE);
    }

    public O5.f e(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4) {
        int responseCode;
        O5.f p9;
        if (!this.f3046c.b()) {
            throw new com.google.firebase.installations.d("Firebase Installations Service is unavailable. Please try again later.", com.google.firebase.installations.d.a.UNAVAILABLE);
        }
        java.net.URL g9 = g(java.lang.String.format("projects/%s/installations/%s/authTokens:generate", str3, str2));
        for (int i9 = 0; i9 <= 1; i9++) {
            android.net.TrafficStats.setThreadStatsTag(32771);
            java.net.HttpURLConnection l9 = l(g9, str);
            try {
                try {
                    l9.setRequestMethod("POST");
                    l9.addRequestProperty("Authorization", "FIS_v2 " + str4);
                    l9.setDoOutput(true);
                    r(l9);
                    responseCode = l9.getResponseCode();
                    this.f3046c.f(responseCode);
                } finally {
                    l9.disconnect();
                    android.net.TrafficStats.clearThreadStatsTag();
                }
            } catch (java.io.IOException | java.lang.AssertionError unused) {
            }
            if (i(responseCode)) {
                p9 = p(l9);
            } else {
                k(l9, null, str, str3);
                if (responseCode == 401 || responseCode == 404) {
                    p9 = O5.f.a().b(O5.f.b.AUTH_ERROR).a();
                } else {
                    if (responseCode == 429) {
                        throw new com.google.firebase.installations.d("Firebase servers have received too many requests from this client in a short period of time. Please try again later.", com.google.firebase.installations.d.a.TOO_MANY_REQUESTS);
                    }
                    if (responseCode < 500 || responseCode >= 600) {
                        j();
                        p9 = O5.f.a().b(O5.f.b.BAD_CONFIG).a();
                    }
                }
            }
            return p9;
        }
        throw new com.google.firebase.installations.d("Firebase Installations Service is unavailable. Please try again later.", com.google.firebase.installations.d.a.UNAVAILABLE);
    }
}
