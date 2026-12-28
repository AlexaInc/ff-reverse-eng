package com.gamesafe.ano;

/* loaded from: /home/user/ff_apk/classes.dex */
public class TouchListenerProxy implements android.view.View.OnTouchListener {

    /* renamed from: f, reason: collision with root package name */
    private static volatile com.gamesafe.ano.TouchListenerProxy f14648f;

    /* renamed from: a, reason: collision with root package name */
    private android.view.View.OnTouchListener f14649a;

    /* renamed from: b, reason: collision with root package name */
    private int f14650b;

    /* renamed from: c, reason: collision with root package name */
    private int f14651c;

    /* renamed from: d, reason: collision with root package name */
    private int f14652d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f14653e = false;

    private TouchListenerProxy() {
    }

    private void a(android.view.MotionEvent motionEvent) {
        com.gamesafe.ano.AnoSdk.ioctl(java.lang.String.format(java.util.Locale.ENGLISH, com.gamesafe.ano.a.a("VyyVijOjpxcZqzio:dy=%y|zo=%y|yo=%y|hd=%.1a|hv=%.1a"), java.lang.Integer.valueOf(motionEvent.getPointerId(motionEvent.getActionIndex())), java.lang.Long.valueOf(motionEvent.getDownTime()), java.lang.Long.valueOf(motionEvent.getEventTime()), java.lang.Float.valueOf(motionEvent.getTouchMinor()), java.lang.Float.valueOf(motionEvent.getTouchMajor())));
    }

    private void b(android.view.MotionEvent motionEvent) {
        char c9;
        android.util.DisplayMetrics displayMetrics;
        int i9;
        int i10;
        java.lang.String format;
        int i11 = 0;
        if (motionEvent == null) {
            return;
        }
        if (this.f14650b == 0 || this.f14651c == 0) {
            android.content.Context b9 = com.gamesafe.ano.c.b();
            if (b9 == null) {
                return;
            }
            try {
                displayMetrics = b9.getResources().getDisplayMetrics();
                c9 = 11;
            } catch (java.lang.Throwable unused) {
                c9 = 11;
            }
            try {
                this.f14650b = displayMetrics.widthPixels;
                this.f14651c = displayMetrics.heightPixels;
            } catch (java.lang.Throwable unused2) {
                this.f14650b = 1;
                this.f14651c = 1;
                i9 = this.f14650b;
                if (i9 >= 2) {
                    return;
                } else {
                    return;
                }
            }
        } else {
            c9 = 11;
        }
        i9 = this.f14650b;
        if (i9 >= 2 || (i10 = this.f14651c) < 2) {
            return;
        }
        int deviceId = motionEvent.getDeviceId();
        android.view.InputDevice device = motionEvent.getDevice();
        java.lang.String name = device == null ? com.dts.freefireth.network.FFNetworkConnectionManager.FFNetworkConnectionManager_21_ABOVE.NetworkCallbackEvent.Types.UNAVAILABLE : device.getName();
        int source = motionEvent.getSource();
        int flags = motionEvent.getFlags();
        long downTime = motionEvent.getDownTime();
        long eventTime = motionEvent.getEventTime();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 2) {
            int pointerCount = motionEvent.getPointerCount();
            format = "";
            int i12 = 0;
            while (i12 < pointerCount) {
                int x9 = (int) motionEvent.getX(i12);
                int y9 = (int) motionEvent.getY(i12);
                java.util.Locale locale = java.util.Locale.ENGLISH;
                java.lang.Integer valueOf = java.lang.Integer.valueOf(x9);
                java.lang.Integer valueOf2 = java.lang.Integer.valueOf(y9);
                java.lang.Integer valueOf3 = java.lang.Integer.valueOf(i9);
                java.lang.Integer valueOf4 = java.lang.Integer.valueOf(i10);
                java.lang.Integer valueOf5 = java.lang.Integer.valueOf(deviceId);
                java.lang.Integer valueOf6 = java.lang.Integer.valueOf(source);
                java.lang.Integer valueOf7 = java.lang.Integer.valueOf(i11);
                java.lang.Integer valueOf8 = java.lang.Integer.valueOf(flags);
                java.lang.Integer valueOf9 = java.lang.Integer.valueOf(actionMasked);
                java.lang.Integer valueOf10 = java.lang.Integer.valueOf(i12);
                java.lang.Long valueOf11 = java.lang.Long.valueOf(eventTime);
                java.lang.Long valueOf12 = java.lang.Long.valueOf(downTime);
                java.lang.Object[] objArr = new java.lang.Object[13];
                objArr[0] = valueOf;
                objArr[1] = valueOf2;
                objArr[2] = valueOf3;
                objArr[3] = valueOf4;
                objArr[4] = valueOf5;
                objArr[5] = name;
                objArr[6] = valueOf6;
                objArr[7] = valueOf7;
                objArr[8] = valueOf8;
                objArr[9] = valueOf9;
                objArr[10] = valueOf10;
                objArr[c9] = valueOf11;
                objArr[12] = valueOf12;
                format = java.lang.String.format(locale, "AddTouchEvent:col=%d|row=%d|col_max=%d|row_max=%d|id=%d|name=%s|source=%d|external=%d|flags=%d|action=%d|index=%d|et=%d|dt=%d", objArr);
                com.gamesafe.ano.AnoSdk.ioctl(format);
                i12++;
                i11 = 0;
            }
        } else {
            int actionIndex = motionEvent.getActionIndex();
            int x10 = (int) motionEvent.getX(actionIndex);
            int y10 = (int) motionEvent.getY(actionIndex);
            java.util.Locale locale2 = java.util.Locale.ENGLISH;
            java.lang.Integer valueOf13 = java.lang.Integer.valueOf(x10);
            java.lang.Integer valueOf14 = java.lang.Integer.valueOf(y10);
            java.lang.Integer valueOf15 = java.lang.Integer.valueOf(i9);
            java.lang.Integer valueOf16 = java.lang.Integer.valueOf(i10);
            java.lang.Integer valueOf17 = java.lang.Integer.valueOf(deviceId);
            java.lang.Integer valueOf18 = java.lang.Integer.valueOf(source);
            java.lang.Integer valueOf19 = java.lang.Integer.valueOf(flags);
            java.lang.Integer valueOf20 = java.lang.Integer.valueOf(actionMasked);
            java.lang.Integer valueOf21 = java.lang.Integer.valueOf(actionIndex);
            java.lang.Long valueOf22 = java.lang.Long.valueOf(eventTime);
            java.lang.Long valueOf23 = java.lang.Long.valueOf(downTime);
            java.lang.Object[] objArr2 = new java.lang.Object[13];
            objArr2[0] = valueOf13;
            objArr2[1] = valueOf14;
            objArr2[2] = valueOf15;
            objArr2[3] = valueOf16;
            objArr2[4] = valueOf17;
            objArr2[5] = name;
            objArr2[6] = valueOf18;
            objArr2[7] = 0;
            objArr2[8] = valueOf19;
            objArr2[9] = valueOf20;
            objArr2[10] = valueOf21;
            objArr2[c9] = valueOf22;
            objArr2[12] = valueOf23;
            format = java.lang.String.format(locale2, "AddTouchEvent:col=%d|row=%d|col_max=%d|row_max=%d|id=%d|name=%s|source=%d|external=%d|flags=%d|action=%d|index=%d|et=%d|dt=%d", objArr2);
            com.gamesafe.ano.AnoSdk.ioctl(format);
        }
        java.lang.String str = format;
        int i13 = this.f14652d;
        this.f14652d = 1 + i13;
        if (i13 < 4) {
            a(str);
        }
    }

    public static com.gamesafe.ano.TouchListenerProxy getInstance() {
        if (f14648f == null) {
            synchronized (com.gamesafe.ano.TouchListenerProxy.class) {
                try {
                    if (f14648f == null) {
                        f14648f = new com.gamesafe.ano.TouchListenerProxy();
                    }
                } finally {
                }
            }
        }
        return f14648f;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(android.view.View view, android.view.MotionEvent motionEvent) {
        if (motionEvent != null) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0 || actionMasked == 1 || actionMasked == 2 || actionMasked == 5 || actionMasked == 6) {
                b(motionEvent);
            }
            if (motionEvent.getActionMasked() == 6 || motionEvent.getActionMasked() == 1) {
                a(motionEvent);
            }
        }
        android.view.View.OnTouchListener onTouchListener = this.f14649a;
        return onTouchListener != null ? onTouchListener.onTouch(view, motionEvent) : this.f14653e;
    }

    public void setOntouchRetVal(boolean z9) {
        this.f14653e = z9;
    }

    public void setRawListener(android.view.View.OnTouchListener onTouchListener) {
        this.f14649a = onTouchListener;
    }

    private void a(java.lang.String str) {
        try {
            byte[] bytes = ("*#06#:" + str).getBytes("utf-8");
            com.gamesafe.ano.AnoSdk.onruntimeinfo(bytes, bytes.length);
        } catch (java.lang.Exception unused) {
        }
    }
}
