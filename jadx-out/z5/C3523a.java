package z5;

/* renamed from: z5.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C3523a {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f33093a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.Map f33094b;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.Map f33095c = new java.util.HashMap();

    public C3523a(java.lang.String str, java.util.Map map) {
        this.f33093a = str;
        this.f33094b = map;
    }

    private java.lang.String a(java.util.Map map) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        java.util.Iterator it = map.entrySet().iterator();
        java.util.Map.Entry entry = (java.util.Map.Entry) it.next();
        sb.append((java.lang.String) entry.getKey());
        sb.append("=");
        sb.append(entry.getValue() != null ? java.net.URLEncoder.encode((java.lang.String) entry.getValue(), "UTF-8") : "");
        while (it.hasNext()) {
            java.util.Map.Entry entry2 = (java.util.Map.Entry) it.next();
            sb.append("&");
            sb.append((java.lang.String) entry2.getKey());
            sb.append("=");
            sb.append(entry2.getValue() != null ? java.net.URLEncoder.encode((java.lang.String) entry2.getValue(), "UTF-8") : "");
        }
        return sb.toString();
    }

    private java.lang.String b(java.lang.String str, java.util.Map map) {
        java.lang.String a9 = a(map);
        if (a9.isEmpty()) {
            return str;
        }
        if (!str.contains("?")) {
            return str + "?" + a9;
        }
        if (!str.endsWith("&")) {
            a9 = "&" + a9;
        }
        return str + a9;
    }

    private java.lang.String e(java.io.InputStream inputStream) {
        java.io.BufferedReader bufferedReader = new java.io.BufferedReader(new java.io.InputStreamReader(inputStream, "UTF-8"));
        char[] cArr = new char[8192];
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        while (true) {
            int read = bufferedReader.read(cArr);
            if (read == -1) {
                return sb.toString();
            }
            sb.append(cArr, 0, read);
        }
    }

    public z5.c c() {
        javax.net.ssl.HttpsURLConnection httpsURLConnection;
        com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers.d();
        java.io.InputStream inputStream = null;
        java.lang.String e9 = null;
        inputStream = null;
        try {
            java.lang.String b9 = b(this.f33093a, this.f33094b);
            s5.f.f().i("GET Request URL: " + b9);
            httpsURLConnection = (javax.net.ssl.HttpsURLConnection) new java.net.URL(b9).openConnection();
            try {
                httpsURLConnection.setReadTimeout(com.FF.voiceengine.FFVoiceConst.FFVoice_RTC_SERVER_REGION.RTC_EXT_SERVER);
                httpsURLConnection.setConnectTimeout(com.FF.voiceengine.FFVoiceConst.FFVoice_RTC_SERVER_REGION.RTC_EXT_SERVER);
                httpsURLConnection.setRequestMethod("GET");
                for (java.util.Map.Entry entry : this.f33095c.entrySet()) {
                    httpsURLConnection.addRequestProperty((java.lang.String) entry.getKey(), (java.lang.String) entry.getValue());
                }
                httpsURLConnection.connect();
                int responseCode = httpsURLConnection.getResponseCode();
                java.io.InputStream inputStream2 = httpsURLConnection.getInputStream();
                if (inputStream2 != null) {
                    try {
                        e9 = e(inputStream2);
                    } catch (java.lang.Throwable th) {
                        th = th;
                        inputStream = inputStream2;
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (httpsURLConnection != null) {
                            httpsURLConnection.disconnect();
                        }
                        throw th;
                    }
                }
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                httpsURLConnection.disconnect();
                return new z5.c(responseCode, e9);
            } catch (java.lang.Throwable th2) {
                th = th2;
            }
        } catch (java.lang.Throwable th3) {
            th = th3;
            httpsURLConnection = null;
        }
    }

    public z5.C3523a d(java.lang.String str, java.lang.String str2) {
        this.f33095c.put(str, str2);
        return this;
    }
}
