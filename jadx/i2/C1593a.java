package i2;

import android.graphics.Bitmap;
import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import android.os.Build;
import com.facebook.e;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import n2.C2200A;
import n2.C2235w;
import n2.O;
import n2.W;
import org.json.JSONObject;

/* renamed from: i2.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1593a {

    /* renamed from: a, reason: collision with root package name */
    public static final C1593a f19285a = new C1593a();

    /* renamed from: b, reason: collision with root package name */
    private static final String f19286b = C1593a.class.getCanonicalName();

    /* renamed from: c, reason: collision with root package name */
    private static final HashMap f19287c = new HashMap();

    /* renamed from: i2.a$a, reason: collision with other inner class name */
    public static final class C0224a implements NsdManager.RegistrationListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f19288a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f19289b;

        C0224a(String str, String str2) {
            this.f19288a = str;
            this.f19289b = str2;
        }

        @Override // android.net.nsd.NsdManager.RegistrationListener
        public void onRegistrationFailed(NsdServiceInfo nsdServiceInfo, int i5) {
            Intrinsics.checkNotNullParameter(nsdServiceInfo, "serviceInfo");
            C1593a.a(this.f19289b);
        }

        @Override // android.net.nsd.NsdManager.RegistrationListener
        public void onServiceRegistered(NsdServiceInfo nsdServiceInfo) {
            Intrinsics.checkNotNullParameter(nsdServiceInfo, "NsdServiceInfo");
            if (Intrinsics.a(this.f19288a, nsdServiceInfo.getServiceName())) {
                return;
            }
            C1593a.a(this.f19289b);
        }

        @Override // android.net.nsd.NsdManager.RegistrationListener
        public void onServiceUnregistered(NsdServiceInfo nsdServiceInfo) {
            Intrinsics.checkNotNullParameter(nsdServiceInfo, "serviceInfo");
        }

        @Override // android.net.nsd.NsdManager.RegistrationListener
        public void onUnregistrationFailed(NsdServiceInfo nsdServiceInfo, int i5) {
            Intrinsics.checkNotNullParameter(nsdServiceInfo, "serviceInfo");
        }
    }

    private C1593a() {
    }

    public static final void a(String str) {
        f19285a.b(str);
    }

    private final void b(String str) {
        NsdManager.RegistrationListener registrationListener = (NsdManager.RegistrationListener) f19287c.get(str);
        if (registrationListener != null) {
            Object systemService = e.l().getSystemService("servicediscovery");
            Intrinsics.d(systemService, "null cannot be cast to non-null type android.net.nsd.NsdManager");
            try {
                ((NsdManager) systemService).unregisterService(registrationListener);
            } catch (IllegalArgumentException e5) {
                W.j0(f19286b, e5);
            }
            f19287c.remove(str);
        }
    }

    public static final Bitmap c(String str) {
        EnumMap enumMap = new EnumMap(EncodeHintType.class);
        enumMap.put((EnumMap) EncodeHintType.MARGIN, (EncodeHintType) 2);
        try {
            BitMatrix encode = new MultiFormatWriter().encode(str, BarcodeFormat.QR_CODE, 200, 200, enumMap);
            int height = encode.getHeight();
            int width = encode.getWidth();
            int[] iArr = new int[height * width];
            for (int i5 = 0; i5 < height; i5++) {
                int i6 = i5 * width;
                for (int i7 = 0; i7 < width; i7++) {
                    iArr[i6 + i7] = encode.get(i7, i5) ? -16777216 : -1;
                }
            }
            Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            try {
                createBitmap.setPixels(iArr, 0, width, 0, 0, width, height);
                return createBitmap;
            } catch (WriterException unused) {
                return createBitmap;
            }
        } catch (WriterException unused2) {
            return null;
        }
    }

    public static final String d(Map map) {
        if (map == null) {
            map = new HashMap();
        }
        String str = Build.DEVICE;
        Intrinsics.checkNotNullExpressionValue(str, "DEVICE");
        map.put("device", str);
        String str2 = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(str2, "MODEL");
        map.put("model", str2);
        String jSONObject = new JSONObject(map).toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject, "toString(...)");
        return jSONObject;
    }

    public static final boolean e() {
        C2235w f5 = C2200A.f(e.m());
        return f5 != null && f5.m().contains(O.f22442e);
    }

    public static final boolean f(String str) {
        if (e()) {
            return f19285a.g(str);
        }
        return false;
    }

    private final boolean g(String str) {
        HashMap hashMap = f19287c;
        if (hashMap.containsKey(str)) {
            return true;
        }
        String str2 = "fbsdk_" + ("android-" + StringsKt.E(e.B(), '.', '|', false, 4, (Object) null)) + "_" + str;
        NsdServiceInfo nsdServiceInfo = new NsdServiceInfo();
        nsdServiceInfo.setServiceType("_fb._tcp.");
        nsdServiceInfo.setServiceName(str2);
        nsdServiceInfo.setPort(80);
        Object systemService = e.l().getSystemService("servicediscovery");
        Intrinsics.d(systemService, "null cannot be cast to non-null type android.net.nsd.NsdManager");
        C0224a c0224a = new C0224a(str2, str);
        hashMap.put(str, c0224a);
        ((NsdManager) systemService).registerService(nsdServiceInfo, 1, c0224a);
        return true;
    }
}
