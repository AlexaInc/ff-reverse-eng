package c;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class P0 implements c.InterfaceC0942k0 {

    /* renamed from: n, reason: collision with root package name */
    public static volatile boolean f12121n;

    /* renamed from: o, reason: collision with root package name */
    public static volatile int f12122o;

    /* renamed from: p, reason: collision with root package name */
    public static boolean f12123p;

    /* renamed from: q, reason: collision with root package name */
    public static volatile java.lang.reflect.Method f12124q;

    /* renamed from: r, reason: collision with root package name */
    public static volatile c.P0 f12125r;

    /* renamed from: s, reason: collision with root package name */
    public static android.os.Handler f12126s;

    /* renamed from: b, reason: collision with root package name */
    public android.app.Activity f12128b;

    /* renamed from: i, reason: collision with root package name */
    public c.Q f12135i;

    /* renamed from: l, reason: collision with root package name */
    public com.garena.unity.webview.IUnityMessenger f12138l;

    /* renamed from: a, reason: collision with root package name */
    public final c.E0 f12127a = new c.E0(this);

    /* renamed from: c, reason: collision with root package name */
    public final com.google.gson.Gson f12129c = new com.google.gson.Gson();

    /* renamed from: d, reason: collision with root package name */
    public volatile java.util.HashMap f12130d = new java.util.HashMap();

    /* renamed from: e, reason: collision with root package name */
    public volatile int f12131e = 1;

    /* renamed from: f, reason: collision with root package name */
    public volatile int f12132f = 0;

    /* renamed from: g, reason: collision with root package name */
    public final java.util.LinkedList f12133g = new java.util.LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public volatile boolean f12134h = false;

    /* renamed from: j, reason: collision with root package name */
    public final android.os.Bundle f12136j = new android.os.Bundle();

    /* renamed from: k, reason: collision with root package name */
    public volatile int f12137k = 0;

    /* renamed from: m, reason: collision with root package name */
    public boolean f12139m = false;

    public static void E(c.P0 p02, int i9) {
        synchronized (p02) {
            if (p02.f12128b == null) {
                return;
            }
            synchronized (p02) {
                try {
                    if (p02.f12132f == 0) {
                        p02.f12132f = i9;
                    }
                    p02.f12131e = 3;
                    if (f12123p) {
                        android.util.Log.i("UWVActivityProxy", "ready setting status to ".concat(c.K0.a(p02.f12131e)));
                    }
                    synchronized (p02.f12133g) {
                        while (!p02.f12133g.isEmpty() && p02.f12131e == 3) {
                            try {
                                c.I0 i02 = (c.I0) p02.f12133g.pollFirst();
                                G("processing starting queue", i02);
                                p02.f(i02);
                            } finally {
                            }
                        }
                    }
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static void F(java.lang.String str, android.content.Intent intent) {
        if (f12123p) {
            android.util.Log.i("UWVActivityProxy", str + ": action " + intent.getAction());
            android.os.Bundle extras = intent.getExtras();
            if (extras != null) {
                for (java.lang.String str2 : extras.keySet()) {
                    android.util.Log.i("UWVActivityProxy", java.lang.String.format("%s: %s %s", str, str2, extras.get(str2)));
                }
            }
        }
    }

    public static void G(java.lang.String str, c.I0 i02) {
        if (f12123p) {
            android.util.Log.i("UWVActivityProxy", str + ": action " + i02.f12102b + ", launch " + i02.f12104d);
            android.os.Bundle bundle = i02.f12103c;
            if (bundle != null) {
                for (java.lang.String str2 : bundle.keySet()) {
                    android.util.Log.i("UWVActivityProxy", java.lang.String.format("%s: %s %s", str, str2, bundle.get(str2)));
                }
            }
        }
    }

    public static android.view.MotionEvent.PointerCoords[] I(android.view.MotionEvent motionEvent, int i9, float f9, float f10, float f11) {
        int pointerCount = motionEvent.getPointerCount();
        android.view.MotionEvent.PointerCoords[] pointerCoordsArr = new android.view.MotionEvent.PointerCoords[pointerCount];
        for (int i10 = 0; i10 < pointerCount; i10++) {
            android.view.MotionEvent.PointerCoords pointerCoords = new android.view.MotionEvent.PointerCoords();
            pointerCoordsArr[i10] = pointerCoords;
            if (i9 >= 0) {
                motionEvent.getHistoricalPointerCoords(i10, i9, pointerCoords);
            } else {
                motionEvent.getPointerCoords(i10, pointerCoords);
            }
            android.view.MotionEvent.PointerCoords pointerCoords2 = pointerCoordsArr[i10];
            pointerCoords2.x *= f9;
            pointerCoords2.y *= f10;
            pointerCoords2.touchMajor *= f11;
            pointerCoords2.touchMinor *= f11;
            pointerCoords2.toolMajor *= f11;
            pointerCoords2.toolMinor *= f11;
        }
        return pointerCoordsArr;
    }

    public static synchronized android.os.Handler O() {
        android.os.Handler handler;
        synchronized (c.P0.class) {
            try {
                if (f12126s == null) {
                    f12126s = new android.os.Handler(android.os.Looper.getMainLooper());
                }
                handler = f12126s;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public static android.view.MotionEvent a(android.view.MotionEvent motionEvent, float f9, float f10) {
        int pointerCount = motionEvent.getPointerCount();
        if (pointerCount <= 0) {
            return motionEvent;
        }
        android.view.MotionEvent.PointerProperties[] pointerPropertiesArr = new android.view.MotionEvent.PointerProperties[pointerCount];
        for (int i9 = 0; i9 < pointerCount; i9++) {
            android.view.MotionEvent.PointerProperties pointerProperties = new android.view.MotionEvent.PointerProperties();
            pointerPropertiesArr[i9] = pointerProperties;
            motionEvent.getPointerProperties(i9, pointerProperties);
        }
        float f11 = (f9 + f10) * 0.5f;
        float xPrecision = motionEvent.getXPrecision() * f9;
        float yPrecision = motionEvent.getYPrecision() * f10;
        int historySize = motionEvent.getHistorySize();
        if (historySize <= 0) {
            return android.view.MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), motionEvent.getAction(), pointerCount, pointerPropertiesArr, I(motionEvent, -1, f9, f10, f11), motionEvent.getMetaState(), motionEvent.getButtonState(), xPrecision, yPrecision, motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
        }
        android.view.MotionEvent obtain = android.view.MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getHistoricalEventTime(0), motionEvent.getAction(), pointerCount, pointerPropertiesArr, I(motionEvent, 0, f9, f10, f11), motionEvent.getMetaState(), motionEvent.getButtonState(), xPrecision, yPrecision, motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
        for (int i10 = 1; i10 < historySize; i10++) {
            obtain.addBatch(motionEvent.getHistoricalEventTime(i10), I(motionEvent, i10, f9, f10, f11), motionEvent.getMetaState());
        }
        obtain.addBatch(motionEvent.getEventTime(), I(motionEvent, -1, f9, f10, f11), motionEvent.getMetaState());
        return obtain;
    }

    @Override // c.InterfaceC0942k0
    public final void A(int i9) {
        a.e1 L9 = L(i9);
        if (L9 != null) {
            L9.f6502e = true;
            e(i9, L9);
        }
        J(i9, "hide");
    }

    @Override // c.InterfaceC0942k0
    public final int B(java.lang.String str, float f9, float f10, float f11, float f12, java.lang.String str2) {
        int i9;
        if (this.f12128b == null) {
            return -1;
        }
        synchronized (this) {
            this.f12137k++;
            i9 = this.f12137k;
        }
        a.e1 e1Var = new a.e1();
        e1Var.f6505h = str;
        e1Var.f6499b = true;
        c.C0950o0 c0950o0 = (str2 == null || str2.length() <= 0) ? new c.C0950o0() : (c.C0950o0) this.f12129c.fromJson(str2, c.C0950o0.class);
        e1Var.f6507j = c0950o0.ExtraLog;
        e1Var.f6498a = c0950o0.UnitySendMessageGameObjectName;
        if (c0950o0.DeferredDisplay) {
            e1Var.f6500c = true;
            e1Var.f6501d = true;
        }
        a.X0 x02 = new a.X0(i9);
        x02.f6479a = i9;
        x02.f6480b = str;
        x02.f6481c = f9;
        x02.f6482d = f10;
        x02.f6483e = f11;
        x02.f6484f = f12;
        x02.f6478Y = com.garena.unity.webview.WebViewManager.getNameInJavaScript();
        x02.f6485g = c0950o0.Scaling;
        x02.f6486h = c0950o0.UseCookie;
        x02.f6487i = c0950o0.DeferredDisplay;
        x02.f6488j = c0950o0.ExtraLog;
        x02.f6489k = c0950o0.AutoPlayMedia;
        x02.f6490l = c0950o0.HardwareAcceleration;
        x02.f6491v = c0950o0.AllowAudioCapture;
        x02.f6492w = c0950o0.AllowVideoCapture;
        x02.f6493x = c0950o0.AllowReadSystemCalendar;
        x02.f6494y = c0950o0.AllowWriteSystemCalendar;
        x02.f6477X = c0950o0.UnitySendMessageGameObjectName;
        android.os.Bundle bundle = new android.os.Bundle();
        bundle.putParcelable("web_view_parameters", x02);
        bundle.putBundle("web_view_flags", this.f12136j);
        this.f12135i = new c.Q(this.f12136j);
        c.I0 i02 = new c.I0(i9, "open", bundle, true);
        i02.f12105e = e1Var;
        f(i02);
        return i9;
    }

    @Override // c.InterfaceC0942k0
    public final void D(int i9) {
        J(i9, "reload");
    }

    public final void H(boolean z9) {
        if (this.f12128b == null) {
            return;
        }
        try {
            if (f12124q == null) {
                synchronized (c.P0.class) {
                    try {
                        if (f12124q == null) {
                            f12124q = this.f12128b.getClass().getMethod("setUseStartStopInsteadOfPauseResume", java.lang.Boolean.TYPE);
                        }
                    } finally {
                    }
                }
            }
            if (f12124q != null) {
                f12124q.invoke(this.f12128b, java.lang.Boolean.valueOf(z9));
            } else if (f12123p) {
                android.util.Log.w("UWVActivityProxy", "setUseStartStopInsteadOfPauseResume method not found");
            }
        } catch (java.lang.Exception e9) {
            if (f12123p) {
                android.util.Log.w("UWVActivityProxy", "Failed to call setUseStartStopInsteadOfPauseResume via reflection: " + e9.getMessage());
            }
        }
    }

    public final synchronized void J(int i9, java.lang.String str) {
        android.os.Bundle bundle = new android.os.Bundle();
        bundle.putInt("web_view_id", i9);
        f(new c.I0(i9, str, bundle, false));
    }

    public final void K() {
        if (f12123p) {
            synchronized (this.f12130d) {
                try {
                    for (java.lang.Integer num : this.f12130d.keySet()) {
                        num.getClass();
                        android.util.Log.i("UWVActivityProxy", "broadcasting to present: web view id " + num + ", status " + (this.f12130d.get(num) != null ? ((a.e1) this.f12130d.get(num)).f6505h : "null"));
                    }
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final synchronized a.e1 L(int i9) {
        a.e1 e1Var;
        synchronized (this.f12130d) {
            e1Var = (a.e1) this.f12130d.get(java.lang.Integer.valueOf(i9));
        }
        return e1Var;
    }

    public final synchronized void M() {
        if (this.f12128b == null) {
            return;
        }
        synchronized (this) {
            this.f12132f = 0;
            O().postDelayed(new c.G0(this), 200L);
        }
    }

    public final synchronized void N() {
        synchronized (this.f12130d) {
            this.f12130d.clear();
        }
    }

    @Override // c.InterfaceC0942k0
    public final void c() {
        if (f12123p) {
            android.util.Log.i("UWVActivityProxy", "UnityPlayerActivity.onDestroy()!!!");
        }
        if (this.f12128b != null) {
            java.util.Iterator it = this.f12127a.keySet().iterator();
            while (it.hasNext()) {
                this.f12128b.unregisterReceiver((android.content.BroadcastReceiver) this.f12127a.get((java.lang.String) it.next()));
            }
            j();
            this.f12128b = null;
            this.f12138l = null;
        }
    }

    @Override // c.InterfaceC0942k0
    public final void d(int i9, java.lang.String str) {
        android.os.Bundle bundle = new android.os.Bundle();
        bundle.putInt("web_view_id", i9);
        bundle.putString("redirect_url", str);
        f(new c.I0(i9, "redirect_to", bundle, false));
    }

    @Override // c.InterfaceC0942k0
    public final void e() {
    }

    @Override // c.InterfaceC0942k0
    public final void f() {
        c();
    }

    @Override // c.InterfaceC0942k0
    public final void h(int i9) {
        J(i9, "can_go_forward");
    }

    @Override // c.InterfaceC0942k0
    public final boolean i() {
        return false;
    }

    @Override // c.InterfaceC0942k0
    public final void j() {
        f(new c.I0(-1, "close_all", null, false));
    }

    @Override // c.InterfaceC0942k0
    public final void k(int i9) {
        J(i9, "get_ua");
    }

    @Override // c.InterfaceC0942k0
    public final void l(int i9) {
        J(i9, "go_forward");
    }

    @Override // c.InterfaceC0942k0
    public final boolean m(int i9) {
        if (L(i9) != null) {
            return !r1.f6502e;
        }
        return false;
    }

    @Override // c.InterfaceC0942k0
    public final void n(android.app.Activity activity) {
        this.f12128b = activity;
        if (activity != null) {
            for (java.lang.String str : this.f12127a.keySet()) {
                if (android.os.Build.VERSION.SDK_INT >= 26) {
                    this.f12128b.registerReceiver((android.content.BroadcastReceiver) this.f12127a.get(str), new android.content.IntentFilter(str), 4);
                } else {
                    this.f12128b.registerReceiver((android.content.BroadcastReceiver) this.f12127a.get(str), new android.content.IntentFilter(str));
                }
            }
        }
    }

    @Override // c.InterfaceC0942k0
    public final void o(int i9) {
        a.e1 L9 = L(i9);
        if (L9 != null) {
            L9.f6502e = false;
            e(i9, L9);
        }
        J(i9, "show");
    }

    @Override // c.InterfaceC0942k0
    public final java.lang.String p(int i9) {
        a.e1 L9 = L(i9);
        return L9 != null ? L9.f6505h : "";
    }

    @Override // c.InterfaceC0942k0
    public final void q(int i9) {
        J(i9, "can_go_backward");
    }

    @Override // c.InterfaceC0942k0
    public final boolean r(java.lang.String str, boolean z9) {
        if (f12123p) {
            android.util.Log.v("UWVActivityProxy", "setBooleanFlag: " + str + ": " + z9);
        }
        if (str == null || str.length() <= 0) {
            return false;
        }
        this.f12136j.putBoolean(str, z9);
        return true;
    }

    @Override // c.InterfaceC0942k0
    public final double s(int i9) {
        a.e1 L9 = L(i9);
        if (L9 != null) {
            return L9.f6504g;
        }
        return -1.0d;
    }

    @Override // c.InterfaceC0942k0
    public final void u(com.garena.unity.webview.IUnityMessenger iUnityMessenger) {
        this.f12138l = iUnityMessenger;
    }

    @Override // c.InterfaceC0942k0
    public final void v(int i9) {
        J(i9, "close");
    }

    @Override // c.InterfaceC0942k0
    public final void w(int i9, java.lang.String str, java.lang.String str2, java.lang.String str3) {
        a.C0745c c0745c = new a.C0745c();
        c0745c.webViewId = i9;
        c0745c.code = str;
        c0745c.callback = str2;
        c0745c.id = str3;
        android.os.Bundle bundle = new android.os.Bundle();
        bundle.putParcelable("javascript_invoke", c0745c);
        f(new c.I0(i9, "run_javascript", bundle, false));
    }

    @Override // c.InterfaceC0942k0
    public final void x(int i9) {
        J(i9, "fetch_webview_url");
    }

    @Override // c.InterfaceC0942k0
    public final boolean y() {
        int a9 = c.M0.a(this.f12131e);
        return a9 == 1 || a9 == 2;
    }

    @Override // c.InterfaceC0942k0
    public final boolean z(int i9, java.lang.String str) {
        if (str == null || str.length() <= 0) {
            return false;
        }
        android.os.Bundle bundle = new android.os.Bundle();
        bundle.putInt("web_view_id", i9);
        bundle.putString("file_name", str);
        bundle.putInt("capture_screenshot_impl", f12122o);
        f(new c.I0(i9, "capture_screenshot", bundle, false));
        return true;
    }

    public final synchronized void e(int i9, a.e1 e1Var) {
        synchronized (this.f12130d) {
            try {
                if (e1Var != null) {
                    this.f12130d.put(java.lang.Integer.valueOf(i9), e1Var);
                } else if (this.f12130d.containsKey(java.lang.Integer.valueOf(i9))) {
                    this.f12130d.remove(java.lang.Integer.valueOf(i9));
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

    @Override // c.InterfaceC0942k0
    public final void i(int i9, java.lang.String str) {
        android.os.Bundle bundle = new android.os.Bundle();
        bundle.putInt("web_view_id", i9);
        bundle.putString("ua", str);
        f(new c.I0(i9, "set_ua", bundle, false));
    }

    @Override // c.InterfaceC0942k0
    public final boolean l() {
        return false;
    }

    @Override // c.InterfaceC0942k0
    public final void m() {
    }

    @Override // c.InterfaceC0942k0
    public final void d() {
        this.f12139m = true;
        f(new c.I0(-1, "clear_all", null, true));
    }

    @Override // c.InterfaceC0942k0
    public final boolean c(int i9) {
        a.e1 L9 = L(i9);
        if (L9 != null) {
            return L9.f6503f;
        }
        return false;
    }

    @Override // c.InterfaceC0942k0
    public final void b() {
    }

    @Override // c.InterfaceC0942k0
    public final void g() {
    }

    @Override // c.InterfaceC0942k0
    public final void t() {
    }

    @Override // c.InterfaceC0942k0
    public final void a() {
        this.f12134h = true;
        f(new c.I0(-1, "test", null, true));
    }

    @Override // c.InterfaceC0942k0
    public final void a(int i9) {
        J(i9, "go_backward");
    }

    @Override // c.InterfaceC0942k0
    public final void C(int i9, java.lang.String[] strArr, int[] iArr) {
    }
}
