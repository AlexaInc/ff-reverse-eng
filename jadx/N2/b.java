package N2;

import P2.o;
import Z7.B;
import Z7.C;
import Z7.D;
import Z7.x;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import com.garena.android.vodka.model.EventType;
import com.garena.android.vodka.model.VodkaAuthPayload;
import com.garena.android.vodka.model.VodkaConnectState;
import com.garena.android.vodka.model.VodkaJoinPayload;
import com.garena.android.vodka.model.VodkaNetConfigs;
import com.garena.android.vodka.model.VodkaPayload;
import com.garena.android.vodka.model.VodkaSignalingLoginPayload;
import com.garena.android.vodka.model.VodkaVoiceConnectPayload;
import com.garena.android.vodka.model.VodkaVoiceQualityPayload;
import com.google.gson.Gson;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class b {

    /* renamed from: i, reason: collision with root package name */
    private static final Gson f1609i = new Gson();

    /* renamed from: j, reason: collision with root package name */
    private static final x f1610j = x.g("application/json; charset=utf-8");

    /* renamed from: a, reason: collision with root package name */
    private final List f1611a;

    /* renamed from: b, reason: collision with root package name */
    private final String f1612b;

    /* renamed from: c, reason: collision with root package name */
    private final String f1613c;

    /* renamed from: d, reason: collision with root package name */
    private final String f1614d;

    /* renamed from: e, reason: collision with root package name */
    private final String f1615e;

    /* renamed from: f, reason: collision with root package name */
    private final String f1616f;

    /* renamed from: g, reason: collision with root package name */
    private final String f1617g;

    /* renamed from: h, reason: collision with root package name */
    private final Context f1618h;

    public b(Context context, VodkaNetConfigs vodkaNetConfigs, String str, String str2, String str3, String str4, String str5, String str6) {
        this.f1613c = b(str2);
        this.f1614d = b(str3);
        this.f1615e = b(str4);
        this.f1616f = b(str5);
        this.f1617g = b(str6);
        this.f1618h = context == null ? null : context.getApplicationContext();
        List list = Collections.EMPTY_LIST;
        if (vodkaNetConfigs == null) {
            O8.a.b("netConfigs is null, cannot create event reporter", new Object[0]);
        } else if (vodkaNetConfigs.isEventReportEnable()) {
            List<String> eventReportAddresses = vodkaNetConfigs.getEventReportAddresses();
            if (eventReportAddresses.isEmpty()) {
                O8.a.b("eventReportAddress is null, cannot create event reporter", new Object[0]);
            } else {
                if (str != null && !str.isEmpty()) {
                    list = DesugarCollections.unmodifiableList(new ArrayList(eventReportAddresses));
                    this.f1611a = list;
                    this.f1612b = str;
                }
                O8.a.a("eventReport token is empty, cannot create event reporter", new Object[0]);
            }
        } else {
            O8.a.a("eventReport is disabled, event reporter will not start", new Object[0]);
        }
        str = "";
        this.f1611a = list;
        this.f1612b = str;
    }

    private static String b(String str) {
        return str == null ? "" : str;
    }

    private String c() {
        NetworkInfo activeNetworkInfo;
        Context context = this.f1618h;
        if (context == null) {
            return "OTHER";
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null && activeNetworkInfo.isConnected()) {
                if (activeNetworkInfo.getType() == 1) {
                    return "WIFI";
                }
                if (activeNetworkInfo.getType() == 0) {
                    return j(activeNetworkInfo.getSubtype());
                }
                if (activeNetworkInfo.getType() == 9) {
                    return "ETHERNET";
                }
                if (activeNetworkInfo.getType() == 7) {
                    return "BLUETOOTH";
                }
                if (activeNetworkInfo.getType() == 17) {
                    return "VPN";
                }
                if (activeNetworkInfo.getType() == 6) {
                    return "WIMAX";
                }
            }
            return "OTHER";
        } catch (RuntimeException e5) {
            O8.a.i(e5, "Failed to get network type", new Object[0]);
            return "ERROR";
        }
    }

    private static String j(int i5) {
        if (Build.VERSION.SDK_INT >= 29 && i5 == 20) {
            return "NR";
        }
        switch (i5) {
            case 1:
                return "GPRS";
            case 2:
                return "EDGE";
            case 3:
                return "UMTS";
            case 4:
                return "CDMA";
            case 5:
                return "EVDO_0";
            case 6:
                return "EVDO_A";
            case 7:
                return "1XRTT";
            case 8:
                return "HSDPA";
            case 9:
                return "HSUPA";
            case 10:
                return "HSPA";
            case 11:
                return "IDEN";
            case 12:
                return "EVDO_B";
            case 13:
                return "LTE";
            case 14:
                return "EHRPD";
            case 15:
                return "HSPAP";
            case 16:
                return "GSM";
            case 17:
                return "TD_SCDMA";
            case 18:
                return "IWLAN";
            default:
                return "OTHER";
        }
    }

    private static String k(Exception exc) {
        String localizedMessage = exc.getLocalizedMessage();
        if (localizedMessage == null) {
            return exc.getClass().getSimpleName();
        }
        return exc.getClass().getSimpleName() + ": " + P2.f.q(localizedMessage);
    }

    private void l(final VodkaPayload vodkaPayload) {
        if (vodkaPayload == null || !d()) {
            return;
        }
        o.g(new Runnable() { // from class: N2.a
            @Override // java.lang.Runnable
            public final void run() {
                r0.m(vodkaPayload, r0.f1611a, b.this.f1612b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(VodkaPayload vodkaPayload, List list, String str) {
        D c5;
        try {
            String json = f1609i.toJson(vodkaPayload);
            O8.a.a("Sending LogEvent: eventType=%s, payloadLength=%d", new Object[]{vodkaPayload.getEventType(), Integer.valueOf(vodkaPayload.getPayload() == null ? 0 : vodkaPayload.getPayload().length())});
            byte[] c6 = P2.c.c(json);
            O8.a.a("Encrypted LogEvent bytes: %d", new Object[]{Integer.valueOf(c6.length)});
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                O8.a.a("Sending LogEvent to URL: %s", new Object[]{P2.f.q(str2)});
                try {
                    c5 = e.c(new B.a().l(str2 + "/LogEvent").e("X-GA", "v1 1").e("Authorization", "bearer " + str).h(C.f(c6, f1610j)).b());
                    try {
                    } catch (Throwable th) {
                        if (c5 != null) {
                            try {
                                c5.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } catch (IOException e5) {
                    O8.a.h("LogEvent request failed, switch to next URL: eventType=%s, error=%s", new Object[]{vodkaPayload.getEventType(), P2.f.q(e5.getMessage())});
                }
                if (c5.m()) {
                    O8.a.a("LogEvent response: %s", new Object[]{Integer.valueOf(c5.e())});
                    c5.close();
                    return;
                } else {
                    O8.a.h("LogEvent request failed, switch to next URL: eventType=%s, code=%d", new Object[]{vodkaPayload.getEventType(), Integer.valueOf(c5.e())});
                    c5.close();
                }
            }
            O8.a.b("LogEvent request failed after all URLs tried: eventType=%s", new Object[]{vodkaPayload.getEventType()});
        } catch (Exception e6) {
            O8.a.b("Failed to send log event:%s, error=%s", new Object[]{vodkaPayload.getEventType(), k(e6)});
        }
    }

    public boolean d() {
        return (this.f1611a.isEmpty() || this.f1612b.isEmpty()) ? false : true;
    }

    public void e(String str, int i5, long j5) {
        l(new VodkaPayload(EventType.VodkaJoin, f1609i.toJson(new VodkaJoinPayload(this.f1613c, str, this.f1614d, this.f1615e, i5, j5))));
    }

    public void f(String str, String str2, int i5, long j5, int i6, boolean z5, boolean z6) {
        l(new VodkaPayload(EventType.VodkaSignalingLogin, f1609i.toJson(new VodkaSignalingLoginPayload(this.f1613c, str, this.f1614d, this.f1615e, str2, i5, c(), z5 ? 1 : 0, i6, j5, z6 ? "true" : "false"))));
    }

    public void g(int i5, long j5) {
        l(new VodkaPayload(EventType.VodkaAuth, f1609i.toJson(new VodkaAuthPayload(this.f1613c, this.f1614d, this.f1615e, this.f1616f, "Android", Build.VERSION.RELEASE, Build.MODEL, this.f1617g, j5, String.valueOf(i5), P2.l.b(), P2.l.e()))));
    }

    public void h(String str, String str2, int i5, int i6, long j5, boolean z5, VodkaConnectState vodkaConnectState) {
        l(new VodkaPayload(EventType.VodkaVoiceConnect, f1609i.toJson(new VodkaVoiceConnectPayload(this.f1613c, str, this.f1614d, this.f1615e, 0, str2, i5, c(), z5 ? 1 : 0, i6, j5, vodkaConnectState.getValue()))));
    }

    public void i(String str, String str2, int i5, long j5, long j6, float f5, double d5, double d6, double d7, double d8, double d9, double d10, double d11, double d12, String str3, String str4) {
        l(new VodkaPayload(EventType.VodkaVoiceQuality, f1609i.toJson(new VodkaVoiceQualityPayload(this.f1613c, str, this.f1614d, this.f1615e, j5, j6, f5, str2, i5, d5, d6, d7, d8, d9, d10, d11, d12, str3, str4, c()))));
    }
}
