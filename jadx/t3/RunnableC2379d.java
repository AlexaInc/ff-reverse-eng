package t3;

import com.google.android.gms.common.api.Status;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import w3.AbstractC2442e;
import x3.C2488o;
import z3.AbstractC2546k;

/* renamed from: t3.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class RunnableC2379d implements Runnable {

    /* renamed from: c, reason: collision with root package name */
    private static final C3.a f23093c = new C3.a("RevokeAccessOperation", new String[0]);

    /* renamed from: a, reason: collision with root package name */
    private final String f23094a;

    /* renamed from: b, reason: collision with root package name */
    private final C2488o f23095b = new C2488o(null);

    public RunnableC2379d(String str) {
        this.f23094a = AbstractC2546k.f(str);
    }

    public static AbstractC2442e a(String str) {
        if (str == null) {
            return w3.f.a(new Status(4), null);
        }
        RunnableC2379d runnableC2379d = new RunnableC2379d(str);
        new Thread(runnableC2379d).start();
        return runnableC2379d.f23095b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Status status = Status.f12721h;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("https://accounts.google.com/o/oauth2/revoke?token=" + this.f23094a).openConnection();
            httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                status = Status.f12719f;
            } else {
                f23093c.b("Unable to revoke access!", new Object[0]);
            }
            f23093c.a("Response Code: " + responseCode, new Object[0]);
        } catch (IOException e5) {
            f23093c.b("IOException when revoking access: ".concat(String.valueOf(e5.toString())), new Object[0]);
        } catch (Exception e6) {
            f23093c.b("Exception when revoking access: ".concat(String.valueOf(e6.toString())), new Object[0]);
        }
        this.f23095b.h(status);
    }
}
