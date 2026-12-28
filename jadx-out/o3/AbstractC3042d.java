package o3;

/* renamed from: o3.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC3042d {
    public static final void a(java.lang.String str) {
        try {
            try {
                a4.i.b(263);
                java.net.HttpURLConnection httpURLConnection = (java.net.HttpURLConnection) new java.net.URL(str).openConnection();
                try {
                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode < 200 || responseCode >= 300) {
                        java.lang.StringBuilder sb = new java.lang.StringBuilder(java.lang.String.valueOf(str).length() + 65);
                        sb.append("Received non-success response code ");
                        sb.append(responseCode);
                        sb.append(" from pinging URL: ");
                        sb.append(str);
                        android.util.Log.w("HttpUrlPinger", sb.toString());
                    }
                    a4.i.a();
                } finally {
                    httpURLConnection.disconnect();
                }
            } catch (java.lang.Throwable th) {
                a4.i.a();
                throw th;
            }
        } catch (java.io.IOException e9) {
            e = e9;
            java.lang.String message = e.getMessage();
            java.lang.StringBuilder sb2 = new java.lang.StringBuilder(java.lang.String.valueOf(str).length() + 27 + java.lang.String.valueOf(message).length());
            sb2.append("Error while pinging URL: ");
            sb2.append(str);
            sb2.append(". ");
            sb2.append(message);
            android.util.Log.w("HttpUrlPinger", sb2.toString(), e);
            a4.i.a();
        } catch (java.lang.IndexOutOfBoundsException e10) {
            java.lang.String message2 = e10.getMessage();
            java.lang.StringBuilder sb3 = new java.lang.StringBuilder(java.lang.String.valueOf(str).length() + 32 + java.lang.String.valueOf(message2).length());
            sb3.append("Error while parsing ping URL: ");
            sb3.append(str);
            sb3.append(". ");
            sb3.append(message2);
            android.util.Log.w("HttpUrlPinger", sb3.toString(), e10);
            a4.i.a();
        } catch (java.lang.RuntimeException e11) {
            e = e11;
            java.lang.String message3 = e.getMessage();
            java.lang.StringBuilder sb22 = new java.lang.StringBuilder(java.lang.String.valueOf(str).length() + 27 + java.lang.String.valueOf(message3).length());
            sb22.append("Error while pinging URL: ");
            sb22.append(str);
            sb22.append(". ");
            sb22.append(message3);
            android.util.Log.w("HttpUrlPinger", sb22.toString(), e);
            a4.i.a();
        }
    }
}
