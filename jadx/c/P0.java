package c;

import a.C0430c;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.MotionEvent;
import com.garena.unity.webview.IUnityMessenger;
import com.garena.unity.webview.WebViewManager;
import com.google.gson.Gson;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class P0 implements InterfaceC0596k0 {

    /* renamed from: n, reason: collision with root package name */
    public static volatile boolean f9129n;

    /* renamed from: o, reason: collision with root package name */
    public static volatile int f9130o;

    /* renamed from: p, reason: collision with root package name */
    public static boolean f9131p;

    /* renamed from: q, reason: collision with root package name */
    public static volatile Method f9132q;

    /* renamed from: r, reason: collision with root package name */
    public static volatile P0 f9133r;

    /* renamed from: s, reason: collision with root package name */
    public static Handler f9134s;

    /* renamed from: b, reason: collision with root package name */
    public Activity f9136b;

    /* renamed from: i, reason: collision with root package name */
    public Q f9143i;

    /* renamed from: l, reason: collision with root package name */
    public IUnityMessenger f9146l;

    /* renamed from: a, reason: collision with root package name */
    public final E0 f9135a = new E0(this);

    /* renamed from: c, reason: collision with root package name */
    public final Gson f9137c = new Gson();

    /* renamed from: d, reason: collision with root package name */
    public volatile HashMap f9138d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public volatile int f9139e = 1;

    /* renamed from: f, reason: collision with root package name */
    public volatile int f9140f = 0;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f9141g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public volatile boolean f9142h = false;

    /* renamed from: j, reason: collision with root package name */
    public final Bundle f9144j = new Bundle();

    /* renamed from: k, reason: collision with root package name */
    public volatile int f9145k = 0;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9147m = false;

    public static void E(P0 p02, int i5) {
        synchronized (p02) {
            if (p02.f9136b == null) {
                return;
            }
            synchronized (p02) {
                try {
                    if (p02.f9140f == 0) {
                        p02.f9140f = i5;
                    }
                    p02.f9139e = 3;
                    if (f9131p) {
                        Log.i("UWVActivityProxy", "ready setting status to ".concat(K0.a(p02.f9139e)));
                    }
                    synchronized (p02.f9141g) {
                        while (!p02.f9141g.isEmpty() && p02.f9139e == 3) {
                            try {
                                I0 i02 = (I0) p02.f9141g.pollFirst();
                                G("processing starting queue", i02);
                                p02.f(i02);
                            } finally {
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static void F(String str, Intent intent) {
        if (f9131p) {
            Log.i("UWVActivityProxy", str + ": action " + intent.getAction());
            Bundle extras = intent.getExtras();
            if (extras != null) {
                for (String str2 : extras.keySet()) {
                    Log.i("UWVActivityProxy", String.format("%s: %s %s", str, str2, extras.get(str2)));
                }
            }
        }
    }

    public static void G(String str, I0 i02) {
        if (f9131p) {
            Log.i("UWVActivityProxy", str + ": action " + i02.f9110b + ", launch " + i02.f9112d);
            Bundle bundle = i02.f9111c;
            if (bundle != null) {
                for (String str2 : bundle.keySet()) {
                    Log.i("UWVActivityProxy", String.format("%s: %s %s", str, str2, bundle.get(str2)));
                }
            }
        }
    }

    public static MotionEvent.PointerCoords[] I(MotionEvent motionEvent, int i5, float f5, float f6, float f7) {
        int pointerCount = motionEvent.getPointerCount();
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
        for (int i6 = 0; i6 < pointerCount; i6++) {
            MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
            pointerCoordsArr[i6] = pointerCoords;
            if (i5 >= 0) {
                motionEvent.getHistoricalPointerCoords(i6, i5, pointerCoords);
            } else {
                motionEvent.getPointerCoords(i6, pointerCoords);
            }
            MotionEvent.PointerCoords pointerCoords2 = pointerCoordsArr[i6];
            pointerCoords2.x *= f5;
            pointerCoords2.y *= f6;
            pointerCoords2.touchMajor *= f7;
            pointerCoords2.touchMinor *= f7;
            pointerCoords2.toolMajor *= f7;
            pointerCoords2.toolMinor *= f7;
        }
        return pointerCoordsArr;
    }

    public static synchronized Handler O() {
        Handler handler;
        synchronized (P0.class) {
            try {
                if (f9134s == null) {
                    f9134s = new Handler(Looper.getMainLooper());
                }
                handler = f9134s;
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public static MotionEvent a(MotionEvent motionEvent, float f5, float f6) {
        int pointerCount = motionEvent.getPointerCount();
        if (pointerCount <= 0) {
            return motionEvent;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
        for (int i5 = 0; i5 < pointerCount; i5++) {
            MotionEvent.PointerProperties pointerProperties = new MotionEvent.PointerProperties();
            pointerPropertiesArr[i5] = pointerProperties;
            motionEvent.getPointerProperties(i5, pointerProperties);
        }
        float f7 = (f5 + f6) * 0.5f;
        float xPrecision = motionEvent.getXPrecision() * f5;
        float yPrecision = motionEvent.getYPrecision() * f6;
        int historySize = motionEvent.getHistorySize();
        if (historySize <= 0) {
            return MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), motionEvent.getAction(), pointerCount, pointerPropertiesArr, I(motionEvent, -1, f5, f6, f7), motionEvent.getMetaState(), motionEvent.getButtonState(), xPrecision, yPrecision, motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getHistoricalEventTime(0), motionEvent.getAction(), pointerCount, pointerPropertiesArr, I(motionEvent, 0, f5, f6, f7), motionEvent.getMetaState(), motionEvent.getButtonState(), xPrecision, yPrecision, motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
        for (int i6 = 1; i6 < historySize; i6++) {
            obtain.addBatch(motionEvent.getHistoricalEventTime(i6), I(motionEvent, i6, f5, f6, f7), motionEvent.getMetaState());
        }
        obtain.addBatch(motionEvent.getEventTime(), I(motionEvent, -1, f5, f6, f7), motionEvent.getMetaState());
        return obtain;
    }

    @Override // c.InterfaceC0596k0
    public final void A(int i5) {
        a.e1 L5 = L(i5);
        if (L5 != null) {
            L5.f3703e = true;
            e(i5, L5);
        }
        J(i5, "hide");
    }

    @Override // c.InterfaceC0596k0
    public final int B(String str, float f5, float f6, float f7, float f8, String str2) {
        int i5;
        if (this.f9136b == null) {
            return -1;
        }
        synchronized (this) {
            this.f9145k++;
            i5 = this.f9145k;
        }
        a.e1 e1Var = new a.e1();
        e1Var.f3706h = str;
        e1Var.f3700b = true;
        C0604o0 c0604o0 = (str2 == null || str2.length() <= 0) ? new C0604o0() : (C0604o0) this.f9137c.fromJson(str2, C0604o0.class);
        e1Var.f3708j = c0604o0.ExtraLog;
        e1Var.f3699a = c0604o0.UnitySendMessageGameObjectName;
        if (c0604o0.DeferredDisplay) {
            e1Var.f3701c = true;
            e1Var.f3702d = true;
        }
        a.X0 x02 = new a.X0(i5);
        x02.f3680a = i5;
        x02.f3681b = str;
        x02.f3682c = f5;
        x02.f3683d = f6;
        x02.f3684e = f7;
        x02.f3685f = f8;
        x02.f3679Y = WebViewManager.getNameInJavaScript();
        x02.f3686g = c0604o0.Scaling;
        x02.f3687h = c0604o0.UseCookie;
        x02.f3688i = c0604o0.DeferredDisplay;
        x02.f3689j = c0604o0.ExtraLog;
        x02.f3690k = c0604o0.AutoPlayMedia;
        x02.f3691l = c0604o0.HardwareAcceleration;
        x02.f3692v = c0604o0.AllowAudioCapture;
        x02.f3693w = c0604o0.AllowVideoCapture;
        x02.f3694x = c0604o0.AllowReadSystemCalendar;
        x02.f3695y = c0604o0.AllowWriteSystemCalendar;
        x02.f3678X = c0604o0.UnitySendMessageGameObjectName;
        Bundle bundle = new Bundle();
        bundle.putParcelable("web_view_parameters", x02);
        bundle.putBundle("web_view_flags", this.f9144j);
        this.f9143i = new Q(this.f9144j);
        I0 i02 = new I0(i5, "open", bundle, true);
        i02.f9113e = e1Var;
        f(i02);
        return i5;
    }

    @Override // c.InterfaceC0596k0
    public final void D(int i5) {
        J(i5, "reload");
    }

    public final void H(boolean z5) {
        if (this.f9136b == null) {
            return;
        }
        try {
            if (f9132q == null) {
                synchronized (P0.class) {
                    try {
                        if (f9132q == null) {
                            f9132q = this.f9136b.getClass().getMethod("setUseStartStopInsteadOfPauseResume", Boolean.TYPE);
                        }
                    } finally {
                    }
                }
            }
            if (f9132q != null) {
                f9132q.invoke(this.f9136b, Boolean.valueOf(z5));
            } else if (f9131p) {
                Log.w("UWVActivityProxy", "setUseStartStopInsteadOfPauseResume method not found");
            }
        } catch (Exception e5) {
            if (f9131p) {
                Log.w("UWVActivityProxy", "Failed to call setUseStartStopInsteadOfPauseResume via reflection: " + e5.getMessage());
            }
        }
    }

    public final synchronized void J(int i5, String str) {
        Bundle bundle = new Bundle();
        bundle.putInt("web_view_id", i5);
        f(new I0(i5, str, bundle, false));
    }

    public final void K() {
        if (f9131p) {
            synchronized (this.f9138d) {
                try {
                    for (Integer num : this.f9138d.keySet()) {
                        num.getClass();
                        Log.i("UWVActivityProxy", "broadcasting to present: web view id " + num + ", status " + (this.f9138d.get(num) != null ? ((a.e1) this.f9138d.get(num)).f3706h : "null"));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final synchronized a.e1 L(int i5) {
        a.e1 e1Var;
        synchronized (this.f9138d) {
            e1Var = (a.e1) this.f9138d.get(Integer.valueOf(i5));
        }
        return e1Var;
    }

    public final synchronized void M() {
        if (this.f9136b == null) {
            return;
        }
        synchronized (this) {
            this.f9140f = 0;
            O().postDelayed(new G0(this), 200L);
        }
    }

    public final synchronized void N() {
        synchronized (this.f9138d) {
            this.f9138d.clear();
        }
    }

    @Override // c.InterfaceC0596k0
    public final void c() {
        if (f9131p) {
            Log.i("UWVActivityProxy", "UnityPlayerActivity.onDestroy()!!!");
        }
        if (this.f9136b != null) {
            Iterator it = this.f9135a.keySet().iterator();
            while (it.hasNext()) {
                this.f9136b.unregisterReceiver((BroadcastReceiver) this.f9135a.get((String) it.next()));
            }
            j();
            this.f9136b = null;
            this.f9146l = null;
        }
    }

    @Override // c.InterfaceC0596k0
    public final void d(int i5, String str) {
        Bundle bundle = new Bundle();
        bundle.putInt("web_view_id", i5);
        bundle.putString("redirect_url", str);
        f(new I0(i5, "redirect_to", bundle, false));
    }

    @Override // c.InterfaceC0596k0
    public final void e() {
    }

    @Override // c.InterfaceC0596k0
    public final void f() {
        c();
    }

    @Override // c.InterfaceC0596k0
    public final void h(int i5) {
        J(i5, "can_go_forward");
    }

    @Override // c.InterfaceC0596k0
    public final boolean i() {
        return false;
    }

    @Override // c.InterfaceC0596k0
    public final void j() {
        f(new I0(-1, "close_all", null, false));
    }

    @Override // c.InterfaceC0596k0
    public final void k(int i5) {
        J(i5, "get_ua");
    }

    @Override // c.InterfaceC0596k0
    public final void l(int i5) {
        J(i5, "go_forward");
    }

    @Override // c.InterfaceC0596k0
    public final boolean m(int i5) {
        if (L(i5) != null) {
            return !r1.f3703e;
        }
        return false;
    }

    @Override // c.InterfaceC0596k0
    public final void n(Activity activity) {
        this.f9136b = activity;
        if (activity != null) {
            for (String str : this.f9135a.keySet()) {
                if (Build.VERSION.SDK_INT >= 26) {
                    this.f9136b.registerReceiver((BroadcastReceiver) this.f9135a.get(str), new IntentFilter(str), 4);
                } else {
                    this.f9136b.registerReceiver((BroadcastReceiver) this.f9135a.get(str), new IntentFilter(str));
                }
            }
        }
    }

    @Override // c.InterfaceC0596k0
    public final void o(int i5) {
        a.e1 L5 = L(i5);
        if (L5 != null) {
            L5.f3703e = false;
            e(i5, L5);
        }
        J(i5, "show");
    }

    @Override // c.InterfaceC0596k0
    public final String p(int i5) {
        a.e1 L5 = L(i5);
        return L5 != null ? L5.f3706h : "";
    }

    @Override // c.InterfaceC0596k0
    public final void q(int i5) {
        J(i5, "can_go_backward");
    }

    @Override // c.InterfaceC0596k0
    public final boolean r(String str, boolean z5) {
        if (f9131p) {
            Log.v("UWVActivityProxy", "setBooleanFlag: " + str + ": " + z5);
        }
        if (str == null || str.length() <= 0) {
            return false;
        }
        this.f9144j.putBoolean(str, z5);
        return true;
    }

    @Override // c.InterfaceC0596k0
    public final double s(int i5) {
        a.e1 L5 = L(i5);
        if (L5 != null) {
            return L5.f3705g;
        }
        return -1.0d;
    }

    @Override // c.InterfaceC0596k0
    public final void u(IUnityMessenger iUnityMessenger) {
        this.f9146l = iUnityMessenger;
    }

    @Override // c.InterfaceC0596k0
    public final void v(int i5) {
        J(i5, "close");
    }

    @Override // c.InterfaceC0596k0
    public final void w(int i5, String str, String str2, String str3) {
        C0430c c0430c = new C0430c();
        c0430c.webViewId = i5;
        c0430c.code = str;
        c0430c.callback = str2;
        c0430c.id = str3;
        Bundle bundle = new Bundle();
        bundle.putParcelable("javascript_invoke", c0430c);
        f(new I0(i5, "run_javascript", bundle, false));
    }

    @Override // c.InterfaceC0596k0
    public final void x(int i5) {
        J(i5, "fetch_webview_url");
    }

    @Override // c.InterfaceC0596k0
    public final boolean y() {
        int a5 = M0.a(this.f9139e);
        return a5 == 1 || a5 == 2;
    }

    @Override // c.InterfaceC0596k0
    public final boolean z(int i5, String str) {
        if (str == null || str.length() <= 0) {
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("web_view_id", i5);
        bundle.putString("file_name", str);
        bundle.putInt("capture_screenshot_impl", f9130o);
        f(new I0(i5, "capture_screenshot", bundle, false));
        return true;
    }

    public final synchronized void e(int i5, a.e1 e1Var) {
        synchronized (this.f9138d) {
            try {
                if (e1Var != null) {
                    this.f9138d.put(Integer.valueOf(i5), e1Var);
                } else if (this.f9138d.containsKey(Integer.valueOf(i5))) {
                    this.f9138d.remove(Integer.valueOf(i5));
                }
            } finally {
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a7 A[Catch: all -> 0x0025, TryCatch #1 {all -> 0x0025, blocks: (B:8:0x0011, B:10:0x0015, B:11:0x0028, B:18:0x01e8, B:22:0x003f, B:23:0x0041, B:31:0x0051, B:32:0x0052, B:43:0x009e, B:45:0x00a7, B:47:0x00ab, B:49:0x00af, B:51:0x00b3, B:53:0x00b7, B:54:0x00ca, B:55:0x00db, B:56:0x00e1, B:65:0x0125, B:67:0x0152, B:68:0x0155, B:69:0x0122, B:70:0x00e5, B:73:0x00ef, B:76:0x00f9, B:79:0x0102, B:82:0x010c, B:85:0x008c, B:86:0x0094, B:87:0x009b, B:88:0x0066, B:91:0x0070, B:94:0x007a, B:97:0x0161, B:98:0x0163, B:106:0x0173, B:107:0x0174, B:109:0x0178, B:112:0x0190, B:114:0x01b9, B:115:0x01bc, B:117:0x01c5, B:118:0x01d4, B:119:0x0181, B:121:0x0189, B:100:0x0164, B:101:0x016e, B:25:0x0042, B:26:0x004c), top: B:7:0x0011, outer: #2, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0119 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0152 A[Catch: all -> 0x0025, TryCatch #1 {all -> 0x0025, blocks: (B:8:0x0011, B:10:0x0015, B:11:0x0028, B:18:0x01e8, B:22:0x003f, B:23:0x0041, B:31:0x0051, B:32:0x0052, B:43:0x009e, B:45:0x00a7, B:47:0x00ab, B:49:0x00af, B:51:0x00b3, B:53:0x00b7, B:54:0x00ca, B:55:0x00db, B:56:0x00e1, B:65:0x0125, B:67:0x0152, B:68:0x0155, B:69:0x0122, B:70:0x00e5, B:73:0x00ef, B:76:0x00f9, B:79:0x0102, B:82:0x010c, B:85:0x008c, B:86:0x0094, B:87:0x009b, B:88:0x0066, B:91:0x0070, B:94:0x007a, B:97:0x0161, B:98:0x0163, B:106:0x0173, B:107:0x0174, B:109:0x0178, B:112:0x0190, B:114:0x01b9, B:115:0x01bc, B:117:0x01c5, B:118:0x01d4, B:119:0x0181, B:121:0x0189, B:100:0x0164, B:101:0x016e, B:25:0x0042, B:26:0x004c), top: B:7:0x0011, outer: #2, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e5 A[Catch: all -> 0x0025, TryCatch #1 {all -> 0x0025, blocks: (B:8:0x0011, B:10:0x0015, B:11:0x0028, B:18:0x01e8, B:22:0x003f, B:23:0x0041, B:31:0x0051, B:32:0x0052, B:43:0x009e, B:45:0x00a7, B:47:0x00ab, B:49:0x00af, B:51:0x00b3, B:53:0x00b7, B:54:0x00ca, B:55:0x00db, B:56:0x00e1, B:65:0x0125, B:67:0x0152, B:68:0x0155, B:69:0x0122, B:70:0x00e5, B:73:0x00ef, B:76:0x00f9, B:79:0x0102, B:82:0x010c, B:85:0x008c, B:86:0x0094, B:87:0x009b, B:88:0x0066, B:91:0x0070, B:94:0x007a, B:97:0x0161, B:98:0x0163, B:106:0x0173, B:107:0x0174, B:109:0x0178, B:112:0x0190, B:114:0x01b9, B:115:0x01bc, B:117:0x01c5, B:118:0x01d4, B:119:0x0181, B:121:0x0189, B:100:0x0164, B:101:0x016e, B:25:0x0042, B:26:0x004c), top: B:7:0x0011, outer: #2, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ef A[Catch: all -> 0x0025, TryCatch #1 {all -> 0x0025, blocks: (B:8:0x0011, B:10:0x0015, B:11:0x0028, B:18:0x01e8, B:22:0x003f, B:23:0x0041, B:31:0x0051, B:32:0x0052, B:43:0x009e, B:45:0x00a7, B:47:0x00ab, B:49:0x00af, B:51:0x00b3, B:53:0x00b7, B:54:0x00ca, B:55:0x00db, B:56:0x00e1, B:65:0x0125, B:67:0x0152, B:68:0x0155, B:69:0x0122, B:70:0x00e5, B:73:0x00ef, B:76:0x00f9, B:79:0x0102, B:82:0x010c, B:85:0x008c, B:86:0x0094, B:87:0x009b, B:88:0x0066, B:91:0x0070, B:94:0x007a, B:97:0x0161, B:98:0x0163, B:106:0x0173, B:107:0x0174, B:109:0x0178, B:112:0x0190, B:114:0x01b9, B:115:0x01bc, B:117:0x01c5, B:118:0x01d4, B:119:0x0181, B:121:0x0189, B:100:0x0164, B:101:0x016e, B:25:0x0042, B:26:0x004c), top: B:7:0x0011, outer: #2, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f9 A[Catch: all -> 0x0025, TryCatch #1 {all -> 0x0025, blocks: (B:8:0x0011, B:10:0x0015, B:11:0x0028, B:18:0x01e8, B:22:0x003f, B:23:0x0041, B:31:0x0051, B:32:0x0052, B:43:0x009e, B:45:0x00a7, B:47:0x00ab, B:49:0x00af, B:51:0x00b3, B:53:0x00b7, B:54:0x00ca, B:55:0x00db, B:56:0x00e1, B:65:0x0125, B:67:0x0152, B:68:0x0155, B:69:0x0122, B:70:0x00e5, B:73:0x00ef, B:76:0x00f9, B:79:0x0102, B:82:0x010c, B:85:0x008c, B:86:0x0094, B:87:0x009b, B:88:0x0066, B:91:0x0070, B:94:0x007a, B:97:0x0161, B:98:0x0163, B:106:0x0173, B:107:0x0174, B:109:0x0178, B:112:0x0190, B:114:0x01b9, B:115:0x01bc, B:117:0x01c5, B:118:0x01d4, B:119:0x0181, B:121:0x0189, B:100:0x0164, B:101:0x016e, B:25:0x0042, B:26:0x004c), top: B:7:0x0011, outer: #2, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0102 A[Catch: all -> 0x0025, TryCatch #1 {all -> 0x0025, blocks: (B:8:0x0011, B:10:0x0015, B:11:0x0028, B:18:0x01e8, B:22:0x003f, B:23:0x0041, B:31:0x0051, B:32:0x0052, B:43:0x009e, B:45:0x00a7, B:47:0x00ab, B:49:0x00af, B:51:0x00b3, B:53:0x00b7, B:54:0x00ca, B:55:0x00db, B:56:0x00e1, B:65:0x0125, B:67:0x0152, B:68:0x0155, B:69:0x0122, B:70:0x00e5, B:73:0x00ef, B:76:0x00f9, B:79:0x0102, B:82:0x010c, B:85:0x008c, B:86:0x0094, B:87:0x009b, B:88:0x0066, B:91:0x0070, B:94:0x007a, B:97:0x0161, B:98:0x0163, B:106:0x0173, B:107:0x0174, B:109:0x0178, B:112:0x0190, B:114:0x01b9, B:115:0x01bc, B:117:0x01c5, B:118:0x01d4, B:119:0x0181, B:121:0x0189, B:100:0x0164, B:101:0x016e, B:25:0x0042, B:26:0x004c), top: B:7:0x0011, outer: #2, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x010c A[Catch: all -> 0x0025, TryCatch #1 {all -> 0x0025, blocks: (B:8:0x0011, B:10:0x0015, B:11:0x0028, B:18:0x01e8, B:22:0x003f, B:23:0x0041, B:31:0x0051, B:32:0x0052, B:43:0x009e, B:45:0x00a7, B:47:0x00ab, B:49:0x00af, B:51:0x00b3, B:53:0x00b7, B:54:0x00ca, B:55:0x00db, B:56:0x00e1, B:65:0x0125, B:67:0x0152, B:68:0x0155, B:69:0x0122, B:70:0x00e5, B:73:0x00ef, B:76:0x00f9, B:79:0x0102, B:82:0x010c, B:85:0x008c, B:86:0x0094, B:87:0x009b, B:88:0x0066, B:91:0x0070, B:94:0x007a, B:97:0x0161, B:98:0x0163, B:106:0x0173, B:107:0x0174, B:109:0x0178, B:112:0x0190, B:114:0x01b9, B:115:0x01bc, B:117:0x01c5, B:118:0x01d4, B:119:0x0181, B:121:0x0189, B:100:0x0164, B:101:0x016e, B:25:0x0042, B:26:0x004c), top: B:7:0x0011, outer: #2, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x009b A[Catch: all -> 0x0025, TryCatch #1 {all -> 0x0025, blocks: (B:8:0x0011, B:10:0x0015, B:11:0x0028, B:18:0x01e8, B:22:0x003f, B:23:0x0041, B:31:0x0051, B:32:0x0052, B:43:0x009e, B:45:0x00a7, B:47:0x00ab, B:49:0x00af, B:51:0x00b3, B:53:0x00b7, B:54:0x00ca, B:55:0x00db, B:56:0x00e1, B:65:0x0125, B:67:0x0152, B:68:0x0155, B:69:0x0122, B:70:0x00e5, B:73:0x00ef, B:76:0x00f9, B:79:0x0102, B:82:0x010c, B:85:0x008c, B:86:0x0094, B:87:0x009b, B:88:0x0066, B:91:0x0070, B:94:0x007a, B:97:0x0161, B:98:0x0163, B:106:0x0173, B:107:0x0174, B:109:0x0178, B:112:0x0190, B:114:0x01b9, B:115:0x01bc, B:117:0x01c5, B:118:0x01d4, B:119:0x0181, B:121:0x0189, B:100:0x0164, B:101:0x016e, B:25:0x0042, B:26:0x004c), top: B:7:0x0011, outer: #2, inners: #0, #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void f(c.I0 r11) {
        /*
            Method dump skipped, instructions count: 518
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c.P0.f(c.I0):void");
    }

    @Override // c.InterfaceC0596k0
    public final void i(int i5, String str) {
        Bundle bundle = new Bundle();
        bundle.putInt("web_view_id", i5);
        bundle.putString("ua", str);
        f(new I0(i5, "set_ua", bundle, false));
    }

    @Override // c.InterfaceC0596k0
    public final boolean l() {
        return false;
    }

    @Override // c.InterfaceC0596k0
    public final void m() {
    }

    @Override // c.InterfaceC0596k0
    public final void d() {
        this.f9147m = true;
        f(new I0(-1, "clear_all", null, true));
    }

    @Override // c.InterfaceC0596k0
    public final boolean c(int i5) {
        a.e1 L5 = L(i5);
        if (L5 != null) {
            return L5.f3704f;
        }
        return false;
    }

    @Override // c.InterfaceC0596k0
    public final void b() {
    }

    @Override // c.InterfaceC0596k0
    public final void g() {
    }

    @Override // c.InterfaceC0596k0
    public final void t() {
    }

    @Override // c.InterfaceC0596k0
    public final void a() {
        this.f9142h = true;
        f(new I0(-1, "test", null, true));
    }

    @Override // c.InterfaceC0596k0
    public final void a(int i5) {
        J(i5, "go_backward");
    }

    @Override // c.InterfaceC0596k0
    public final void C(int i5, String[] strArr, int[] iArr) {
    }
}
