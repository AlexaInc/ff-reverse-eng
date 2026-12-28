package co.datadome.sdk;

import Z7.C;
import Z7.s;
import android.app.Application;
import android.content.Context;
import android.graphics.Point;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import y.C2504a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class w extends y {

    /* renamed from: k, reason: collision with root package name */
    private final h f9486k = e();

    /* renamed from: l, reason: collision with root package name */
    private final i f9487l = c();

    /* renamed from: m, reason: collision with root package name */
    private DataDomeSDKListener f9488m;

    /* renamed from: n, reason: collision with root package name */
    private WeakReference f9489n;

    /* renamed from: o, reason: collision with root package name */
    private final x f9490o;

    /* renamed from: p, reason: collision with root package name */
    private a f9491p;

    protected enum a {
        OKHTTP,
        MANUAL
    }

    w(DataDomeSDKListener dataDomeSDKListener, WeakReference weakReference, x xVar, a aVar) {
        this.f9489n = weakReference;
        this.f9488m = dataDomeSDKListener;
        this.f9490o = xVar;
        this.f9491p = aVar;
    }

    private Boolean b(CameraCharacteristics cameraCharacteristics) {
        Boolean bool = (Boolean) cameraCharacteristics.get(CameraCharacteristics.FLASH_INFO_AVAILABLE);
        return bool == null ? Boolean.FALSE : bool;
    }

    private i c() {
        C2504a c2504a = new C2504a();
        WeakReference weakReference = this.f9489n;
        boolean z5 = false;
        if (weakReference != null && weakReference.get() == null) {
            DataDomeSDKListener dataDomeSDKListener = this.f9488m;
            if (dataDomeSDKListener != null) {
                dataDomeSDKListener.onError(504, "Empty application context.");
            }
            return new i(false, c2504a);
        }
        WeakReference weakReference2 = this.f9489n;
        if (weakReference2 != null && weakReference2.get() == null && androidx.core.content.b.a((Context) this.f9489n.get(), "android.permission.CAMERA") == 0) {
            z5 = true;
        }
        if (z5) {
            c2504a = f();
        }
        return new i(z5, c2504a);
    }

    private C2504a d(CameraCharacteristics cameraCharacteristics) {
        CameraCharacteristics.Key key;
        C2504a c2504a = new C2504a();
        if (Build.VERSION.SDK_INT >= 28) {
            key = CameraCharacteristics.INFO_VERSION;
            c2504a.put("name", (String) cameraCharacteristics.get(key));
        }
        c2504a.put("flash", b(cameraCharacteristics).booleanValue() ? "true" : "false");
        return c2504a;
    }

    private h e() {
        Display defaultDisplay;
        if (this.f9489n.get() == null) {
            DataDomeSDKListener dataDomeSDKListener = this.f9488m;
            if (dataDomeSDKListener != null) {
                dataDomeSDKListener.onError(504, "Empty application context.");
            }
            return new h(0);
        }
        WindowManager windowManager = (WindowManager) ((Application) this.f9489n.get()).getSystemService("window");
        if (windowManager == null || (defaultDisplay = windowManager.getDefaultDisplay()) == null) {
            return new h(0);
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        h hVar = new h(displayMetrics.densityDpi);
        defaultDisplay.getSize(hVar);
        if (((Point) hVar).x < 0) {
            ((Point) hVar).x = 0;
        }
        if (((Point) hVar).y < 0) {
            ((Point) hVar).y = 0;
        }
        return hVar;
    }

    private C2504a f() {
        C2504a c2504a = new C2504a();
        try {
            CameraManager cameraManager = (CameraManager) ((Application) this.f9489n.get()).getSystemService("camera");
            if (cameraManager == null) {
                return c2504a;
            }
            String[] cameraIdList = cameraManager.getCameraIdList();
            return cameraIdList.length > 0 ? d(cameraManager.getCameraCharacteristics(cameraIdList[0])) : c2504a;
        } catch (Exception unused) {
            return c2504a;
        }
    }

    C a() {
        String obj;
        String stringOrEmpty = DataDomeUtils.stringOrEmpty(this.f9490o.f9498d);
        String stringOrEmpty2 = DataDomeUtils.stringOrEmpty(this.f9490o.f9500f);
        if (this.f9490o.f9499e == null) {
            obj = "[]";
        } else {
            ArrayList arrayList = new ArrayList();
            Iterator it = this.f9490o.f9499e.iterator();
            while (it.hasNext()) {
                arrayList.add(((DataDomeEvent) it.next()).customJsonString());
            }
            obj = arrayList.toString();
        }
        String a5 = this.f9487l.a();
        String str = y.f9504d;
        if (str == null) {
            str = "";
        }
        String str2 = y.f9505e;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = y.f9506f;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = y.f9507g;
        if (str4 == null) {
            str4 = "";
        }
        String str5 = y.f9508h;
        if (str5 == null) {
            str5 = "";
        }
        String str6 = y.f9509i;
        if (str6 == null) {
            str6 = "";
        }
        String str7 = y.f9510j;
        if (str7 == null) {
            str7 = "";
        }
        return new s.a().a("cid", this.f9490o.f9495a).a("ddv", "1.13.9").a("ddvc", this.f9490o.f9497c).a("ddk", this.f9490o.f9496b).a("request", stringOrEmpty).a("os", "Android").a("osr", y.f9501a).a("osn", y.f9502b).a("osv", "" + y.f9503c).a("ua", stringOrEmpty2).a("screen_x", "" + ((Point) this.f9486k).x).a("screen_y", "" + ((Point) this.f9486k).y).a("screen_d", "" + this.f9486k.i()).a("events", obj).a("camera", a5).a("mdl", str).a("prd", str2).a("mnf", str3).a("dev", str4).a("hrd", str5).a("fgp", str6).a("tgs", str7).a("inte", this.f9491p == a.MANUAL ? "android-java-manual" : "android-java-okhttp").c();
    }
}
