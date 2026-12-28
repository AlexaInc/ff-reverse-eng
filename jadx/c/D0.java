package c;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.util.Log;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.ConsoleMessage;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.VideoView;
import com.garena.unity.webview.WebViewManager;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedList;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class D0 extends WebChromeClient {

    /* renamed from: i, reason: collision with root package name */
    public static final Gson f9077i = new Gson();

    /* renamed from: j, reason: collision with root package name */
    public static final LinkedList f9078j = new LinkedList();

    /* renamed from: a, reason: collision with root package name */
    public final int f9079a;

    /* renamed from: e, reason: collision with root package name */
    public C0623y0 f9083e;

    /* renamed from: f, reason: collision with root package name */
    public int f9084f;

    /* renamed from: g, reason: collision with root package name */
    public int f9085g;

    /* renamed from: b, reason: collision with root package name */
    public boolean f9080b = false;

    /* renamed from: c, reason: collision with root package name */
    public WebChromeClient.CustomViewCallback f9081c = null;

    /* renamed from: d, reason: collision with root package name */
    public FrameLayout f9082d = null;

    /* renamed from: h, reason: collision with root package name */
    public final HashSet f9086h = new HashSet();

    public D0(int i5) {
        this.f9079a = i5;
    }

    public static void a(int i5, Intent intent) {
        LinkedList linkedList = f9078j;
        synchronized (linkedList) {
            try {
                if (linkedList.isEmpty()) {
                    return;
                }
                C0619w0 c0619w0 = (C0619w0) linkedList.pollFirst();
                if (c0619w0 != null) {
                    try {
                        c0619w0.f9254c.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(i5, intent));
                    } catch (Throwable unused) {
                    }
                }
                e();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean e() {
        try {
            LinkedList linkedList = f9078j;
            synchronized (linkedList) {
                try {
                    if (linkedList.isEmpty()) {
                        return false;
                    }
                    C0619w0 c0619w0 = (C0619w0) linkedList.peekFirst();
                    c0619w0.f9252a.i().startActivityForResult(c0619w0.f9253b.createIntent(), 8226);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable unused) {
            return false;
        }
    }

    public abstract void b(a.e1 e1Var);

    public final void c(String str) {
        a.e1 f5 = f();
        if (f5 == null || !f5.f3708j) {
            return;
        }
        Log.i("UWVChromeClient", str);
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

    public abstract void g(String str);

    public abstract WebView h();

    public abstract Activity i();

    public abstract FrameLayout j();

    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        if (!WebViewManager.getSendConsoleMessagesToUnity()) {
            return false;
        }
        A0 a02 = new A0();
        a02.message = consoleMessage.message();
        a02.messageLevel = consoleMessage.messageLevel().toString();
        a02.lineNumber = consoleMessage.lineNumber();
        a02.sourceId = consoleMessage.sourceId();
        g(f9077i.toJson(a02));
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final void onHideCustomView() {
        try {
            if (this.f9080b) {
                if (this.f9082d != null) {
                    j().removeView(this.f9082d);
                }
                this.f9080b = false;
                WebChromeClient.CustomViewCallback customViewCallback = this.f9081c;
                if (customViewCallback != null && !customViewCallback.getClass().getName().contains(".chromium.")) {
                    this.f9081c.onCustomViewHidden();
                }
                this.f9082d = null;
                this.f9081c = null;
                this.f9083e = null;
                WindowManager.LayoutParams attributes = i().getWindow().getAttributes();
                attributes.flags = this.f9084f;
                i().getWindow().setAttributes(attributes);
                i().getWindow().getDecorView().setSystemUiVisibility(this.f9085g);
            }
        } catch (Exception unused) {
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequest(PermissionRequest permissionRequest) {
        if (i() == null) {
            permissionRequest.deny();
            return;
        }
        c(String.format("[%d] onPermissionRequest: resources=%s", Integer.valueOf(this.f9079a), Arrays.toString(permissionRequest.getResources())));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (String str : permissionRequest.getResources()) {
            String str2 = "android.webkit.resource.AUDIO_CAPTURE".equals(str) ? "android.permission.RECORD_AUDIO" : "android.webkit.resource.VIDEO_CAPTURE".equals(str) ? "android.permission.CAMERA" : null;
            if (str2 != null) {
                a.e1 f5 = f();
                if (f5 == null ? false : "android.permission.RECORD_AUDIO".equals(str2) ? f5.f3709k : "android.permission.CAMERA".equals(str2) ? f5.f3710l : true) {
                    Activity i5 = i();
                    if (i5 != null && androidx.core.content.b.a(i5, str2) == 0) {
                        arrayList2.add(str);
                    } else {
                        arrayList.add(str2);
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            if (arrayList2.isEmpty()) {
                c(String.format("[%d] onPermissionRequest: deny (no grantable resources) resources=%s", Integer.valueOf(this.f9079a), Arrays.toString(permissionRequest.getResources())));
                permissionRequest.deny();
                return;
            } else {
                c(String.format("[%d] onPermissionRequest: grant already-granted resources=%s", Integer.valueOf(this.f9079a), arrayList2.toString()));
                permissionRequest.grant((String[]) arrayList2.toArray(new String[0]));
                return;
            }
        }
        c(String.format("[%d] onPermissionRequest: requesting permissions=%s", Integer.valueOf(this.f9079a), arrayList.toString()));
        synchronized (this.f9086h) {
            this.f9086h.add(permissionRequest);
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        Activity i6 = i();
        if (i6 == null) {
            c(String.format("[%d] onRequestPermission: activity null, auto-deny permissions=%s", Integer.valueOf(this.f9079a), Arrays.toString(strArr)));
            int[] iArr = new int[strArr.length];
            Arrays.fill(iArr, -1);
            d(strArr, iArr);
            return;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            c(String.format("[%d] onRequestPermission: calling activity.requestPermissions permissions=%s", Integer.valueOf(this.f9079a), Arrays.toString(strArr)));
            i6.requestPermissions(strArr, 8227);
        } else {
            c(String.format("[%d] onRequestPermission: API<M, auto-grant permissions=%s", Integer.valueOf(this.f9079a), Arrays.toString(strArr)));
            int[] iArr2 = new int[strArr.length];
            Arrays.fill(iArr2, 0);
            d(strArr, iArr2);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequestCanceled(PermissionRequest permissionRequest) {
        c(String.format("[%d] onPermissionRequestCanceled: resources=%s", Integer.valueOf(this.f9079a), Arrays.toString(permissionRequest.getResources())));
        synchronized (this.f9086h) {
            this.f9086h.remove(permissionRequest);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i5) {
        super.onProgressChanged(webView, i5);
        a.e1 f5 = f();
        if (f5 != null) {
            f5.f3705g = i5 / 100.0d;
            b(f5);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, int i5, WebChromeClient.CustomViewCallback customViewCallback) {
        onShowCustomView(view, customViewCallback);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onShowFileChooser(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        boolean isEmpty;
        if (fileChooserParams == null || valueCallback == null) {
            return false;
        }
        LinkedList linkedList = f9078j;
        synchronized (linkedList) {
            isEmpty = linkedList.isEmpty();
            C0619w0 c0619w0 = new C0619w0();
            c0619w0.f9252a = this;
            c0619w0.f9253b = fileChooserParams;
            c0619w0.f9254c = valueCallback;
            linkedList.addLast(c0619w0);
        }
        if (isEmpty) {
            return e();
        }
        return false;
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        a.e1 f5;
        String nameInJavaScript;
        try {
            WebView h5 = h();
            if (h5 != null && (f5 = f()) != null && !f5.f3703e) {
                WindowManager.LayoutParams attributes = i().getWindow().getAttributes();
                this.f9084f = attributes.flags;
                this.f9085g = i().getWindow().getDecorView().getSystemUiVisibility();
                if (view instanceof FrameLayout) {
                    this.f9080b = true;
                    this.f9082d = (FrameLayout) view;
                    this.f9081c = customViewCallback;
                    j().addView(this.f9082d, new ViewGroup.LayoutParams(-1, -1));
                    this.f9082d.setVisibility(0);
                    View focusedChild = ((FrameLayout) view).getFocusedChild();
                    if (focusedChild instanceof VideoView) {
                        VideoView videoView = (VideoView) focusedChild;
                        C0623y0 c0623y0 = new C0623y0(this);
                        this.f9083e = c0623y0;
                        videoView.setOnPreparedListener(c0623y0);
                        videoView.setOnCompletionListener(this.f9083e);
                        videoView.setOnErrorListener(this.f9083e);
                    } else if (h5.getSettings().getJavaScriptEnabled() && (focusedChild instanceof SurfaceView) && (nameInJavaScript = WebViewManager.getNameInJavaScript()) != null && nameInJavaScript.length() > 0) {
                        h5.loadUrl(((("javascript:var _uwv_h5_video_last;var _uwv_h5_video = document.getElementsByTagName('video')[0];if (_uwv_h5_video != undefined && _uwv_h5_video != _uwv_h5_video_last) {_uwv_h5_video_last = _uwv_h5_video;function _uwv_h5_video_ended() {" + nameInJavaScript + ".on_HTML5_Video_Ended();") + "}") + "_uwv_h5_video.addEventListener('ended', _uwv_h5_video_ended);") + "}");
                    }
                }
                attributes.flags |= 1152;
                i().getWindow().setAttributes(attributes);
                i().getWindow().getDecorView().setSystemUiVisibility(4);
                WebViewManager.RunOnUiThread(new RunnableC0615u0(this));
            }
        } catch (Exception unused) {
            onHideCustomView();
        }
    }
}
