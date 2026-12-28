package c;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class D0 extends android.webkit.WebChromeClient {

    /* renamed from: i, reason: collision with root package name */
    public static final com.google.gson.Gson f12069i = new com.google.gson.Gson();

    /* renamed from: j, reason: collision with root package name */
    public static final java.util.LinkedList f12070j = new java.util.LinkedList();

    /* renamed from: a, reason: collision with root package name */
    public final int f12071a;

    /* renamed from: e, reason: collision with root package name */
    public c.C0969y0 f12075e;

    /* renamed from: f, reason: collision with root package name */
    public int f12076f;

    /* renamed from: g, reason: collision with root package name */
    public int f12077g;

    /* renamed from: b, reason: collision with root package name */
    public boolean f12072b = false;

    /* renamed from: c, reason: collision with root package name */
    public android.webkit.WebChromeClient.CustomViewCallback f12073c = null;

    /* renamed from: d, reason: collision with root package name */
    public android.widget.FrameLayout f12074d = null;

    /* renamed from: h, reason: collision with root package name */
    public final java.util.HashSet f12078h = new java.util.HashSet();

    public D0(int i9) {
        this.f12071a = i9;
    }

    public static void a(int i9, android.content.Intent intent) {
        java.util.LinkedList linkedList = f12070j;
        synchronized (linkedList) {
            try {
                if (linkedList.isEmpty()) {
                    return;
                }
                c.C0965w0 c0965w0 = (c.C0965w0) linkedList.pollFirst();
                if (c0965w0 != null) {
                    try {
                        c0965w0.f12246c.onReceiveValue(android.webkit.WebChromeClient.FileChooserParams.parseResult(i9, intent));
                    } catch (java.lang.Throwable unused) {
                    }
                }
                e();
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public static boolean e() {
        try {
            java.util.LinkedList linkedList = f12070j;
            synchronized (linkedList) {
                try {
                    if (linkedList.isEmpty()) {
                        return false;
                    }
                    c.C0965w0 c0965w0 = (c.C0965w0) linkedList.peekFirst();
                    c0965w0.f12244a.i().startActivityForResult(c0965w0.f12245b.createIntent(), 8226);
                    return true;
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        } catch (java.lang.Throwable unused) {
            return false;
        }
    }

    public abstract void b(a.e1 e1Var);

    public final void c(java.lang.String str) {
        a.e1 f9 = f();
        if (f9 == null || !f9.f6507j) {
            return;
        }
        android.util.Log.i("UWVChromeClient", str);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00c1 A[Catch: all -> 0x0069, TryCatch #0 {all -> 0x0069, blocks: (B:17:0x003d, B:18:0x0043, B:20:0x0049, B:22:0x005c, B:28:0x00c4, B:29:0x007b, B:31:0x0083, B:33:0x0089, B:36:0x008d, B:42:0x00af, B:47:0x00c1, B:51:0x00b6, B:54:0x0095, B:56:0x009d, B:57:0x00a0, B:59:0x00a8, B:61:0x006c, B:66:0x00c6, B:72:0x00cf, B:69:0x00f5, B:75:0x0117), top: B:16:0x003d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(java.lang.String[] r14, int[] r15) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c.D0.d(java.lang.String[], int[]):void");
    }

    public abstract a.e1 f();

    public abstract void g(java.lang.String str);

    public abstract android.webkit.WebView h();

    public abstract android.app.Activity i();

    public abstract android.widget.FrameLayout j();

    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(android.webkit.ConsoleMessage consoleMessage) {
        if (!com.garena.unity.webview.WebViewManager.getSendConsoleMessagesToUnity()) {
            return false;
        }
        c.A0 a02 = new c.A0();
        a02.message = consoleMessage.message();
        a02.messageLevel = consoleMessage.messageLevel().toString();
        a02.lineNumber = consoleMessage.lineNumber();
        a02.sourceId = consoleMessage.sourceId();
        g(f12069i.toJson(a02));
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final void onHideCustomView() {
        try {
            if (this.f12072b) {
                if (this.f12074d != null) {
                    j().removeView(this.f12074d);
                }
                this.f12072b = false;
                android.webkit.WebChromeClient.CustomViewCallback customViewCallback = this.f12073c;
                if (customViewCallback != null && !customViewCallback.getClass().getName().contains(".chromium.")) {
                    this.f12073c.onCustomViewHidden();
                }
                this.f12074d = null;
                this.f12073c = null;
                this.f12075e = null;
                android.view.WindowManager.LayoutParams attributes = i().getWindow().getAttributes();
                attributes.flags = this.f12076f;
                i().getWindow().setAttributes(attributes);
                i().getWindow().getDecorView().setSystemUiVisibility(this.f12077g);
            }
        } catch (java.lang.Exception unused) {
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequest(android.webkit.PermissionRequest permissionRequest) {
        if (i() == null) {
            permissionRequest.deny();
            return;
        }
        c(java.lang.String.format("[%d] onPermissionRequest: resources=%s", java.lang.Integer.valueOf(this.f12071a), java.util.Arrays.toString(permissionRequest.getResources())));
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        for (java.lang.String str : permissionRequest.getResources()) {
            java.lang.String str2 = "android.webkit.resource.AUDIO_CAPTURE".equals(str) ? "android.permission.RECORD_AUDIO" : "android.webkit.resource.VIDEO_CAPTURE".equals(str) ? "android.permission.CAMERA" : null;
            if (str2 != null) {
                a.e1 f9 = f();
                if (f9 == null ? false : "android.permission.RECORD_AUDIO".equals(str2) ? f9.f6508k : "android.permission.CAMERA".equals(str2) ? f9.f6509l : true) {
                    android.app.Activity i9 = i();
                    if (i9 != null && androidx.core.content.b.a(i9, str2) == 0) {
                        arrayList2.add(str);
                    } else {
                        arrayList.add(str2);
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            if (arrayList2.isEmpty()) {
                c(java.lang.String.format("[%d] onPermissionRequest: deny (no grantable resources) resources=%s", java.lang.Integer.valueOf(this.f12071a), java.util.Arrays.toString(permissionRequest.getResources())));
                permissionRequest.deny();
                return;
            } else {
                c(java.lang.String.format("[%d] onPermissionRequest: grant already-granted resources=%s", java.lang.Integer.valueOf(this.f12071a), arrayList2.toString()));
                permissionRequest.grant((java.lang.String[]) arrayList2.toArray(new java.lang.String[0]));
                return;
            }
        }
        c(java.lang.String.format("[%d] onPermissionRequest: requesting permissions=%s", java.lang.Integer.valueOf(this.f12071a), arrayList.toString()));
        synchronized (this.f12078h) {
            this.f12078h.add(permissionRequest);
        }
        java.lang.String[] strArr = (java.lang.String[]) arrayList.toArray(new java.lang.String[0]);
        android.app.Activity i10 = i();
        if (i10 == null) {
            c(java.lang.String.format("[%d] onRequestPermission: activity null, auto-deny permissions=%s", java.lang.Integer.valueOf(this.f12071a), java.util.Arrays.toString(strArr)));
            int[] iArr = new int[strArr.length];
            java.util.Arrays.fill(iArr, -1);
            d(strArr, iArr);
            return;
        }
        if (android.os.Build.VERSION.SDK_INT >= 23) {
            c(java.lang.String.format("[%d] onRequestPermission: calling activity.requestPermissions permissions=%s", java.lang.Integer.valueOf(this.f12071a), java.util.Arrays.toString(strArr)));
            i10.requestPermissions(strArr, 8227);
        } else {
            c(java.lang.String.format("[%d] onRequestPermission: API<M, auto-grant permissions=%s", java.lang.Integer.valueOf(this.f12071a), java.util.Arrays.toString(strArr)));
            int[] iArr2 = new int[strArr.length];
            java.util.Arrays.fill(iArr2, 0);
            d(strArr, iArr2);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequestCanceled(android.webkit.PermissionRequest permissionRequest) {
        c(java.lang.String.format("[%d] onPermissionRequestCanceled: resources=%s", java.lang.Integer.valueOf(this.f12071a), java.util.Arrays.toString(permissionRequest.getResources())));
        synchronized (this.f12078h) {
            this.f12078h.remove(permissionRequest);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(android.webkit.WebView webView, int i9) {
        super.onProgressChanged(webView, i9);
        a.e1 f9 = f();
        if (f9 != null) {
            f9.f6504g = i9 / 100.0d;
            b(f9);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(android.view.View view, int i9, android.webkit.WebChromeClient.CustomViewCallback customViewCallback) {
        onShowCustomView(view, customViewCallback);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onShowFileChooser(android.webkit.WebView webView, android.webkit.ValueCallback valueCallback, android.webkit.WebChromeClient.FileChooserParams fileChooserParams) {
        boolean isEmpty;
        if (fileChooserParams == null || valueCallback == null) {
            return false;
        }
        java.util.LinkedList linkedList = f12070j;
        synchronized (linkedList) {
            isEmpty = linkedList.isEmpty();
            c.C0965w0 c0965w0 = new c.C0965w0();
            c0965w0.f12244a = this;
            c0965w0.f12245b = fileChooserParams;
            c0965w0.f12246c = valueCallback;
            linkedList.addLast(c0965w0);
        }
        if (isEmpty) {
            return e();
        }
        return false;
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(android.view.View view, android.webkit.WebChromeClient.CustomViewCallback customViewCallback) {
        a.e1 f9;
        java.lang.String nameInJavaScript;
        try {
            android.webkit.WebView h9 = h();
            if (h9 != null && (f9 = f()) != null && !f9.f6502e) {
                android.view.WindowManager.LayoutParams attributes = i().getWindow().getAttributes();
                this.f12076f = attributes.flags;
                this.f12077g = i().getWindow().getDecorView().getSystemUiVisibility();
                if (view instanceof android.widget.FrameLayout) {
                    this.f12072b = true;
                    this.f12074d = (android.widget.FrameLayout) view;
                    this.f12073c = customViewCallback;
                    j().addView(this.f12074d, new android.view.ViewGroup.LayoutParams(-1, -1));
                    this.f12074d.setVisibility(0);
                    android.view.View focusedChild = ((android.widget.FrameLayout) view).getFocusedChild();
                    if (focusedChild instanceof android.widget.VideoView) {
                        android.widget.VideoView videoView = (android.widget.VideoView) focusedChild;
                        c.C0969y0 c0969y0 = new c.C0969y0(this);
                        this.f12075e = c0969y0;
                        videoView.setOnPreparedListener(c0969y0);
                        videoView.setOnCompletionListener(this.f12075e);
                        videoView.setOnErrorListener(this.f12075e);
                    } else if (h9.getSettings().getJavaScriptEnabled() && (focusedChild instanceof android.view.SurfaceView) && (nameInJavaScript = com.garena.unity.webview.WebViewManager.getNameInJavaScript()) != null && nameInJavaScript.length() > 0) {
                        h9.loadUrl(((("javascript:var _uwv_h5_video_last;var _uwv_h5_video = document.getElementsByTagName('video')[0];if (_uwv_h5_video != undefined && _uwv_h5_video != _uwv_h5_video_last) {_uwv_h5_video_last = _uwv_h5_video;function _uwv_h5_video_ended() {" + nameInJavaScript + ".on_HTML5_Video_Ended();") + "}") + "_uwv_h5_video.addEventListener('ended', _uwv_h5_video_ended);") + "}");
                    }
                }
                attributes.flags |= 1152;
                i().getWindow().setAttributes(attributes);
                i().getWindow().getDecorView().setSystemUiVisibility(4);
                com.garena.unity.webview.WebViewManager.RunOnUiThread(new c.RunnableC0961u0(this));
            }
        } catch (java.lang.Exception unused) {
            onHideCustomView();
        }
    }
}
