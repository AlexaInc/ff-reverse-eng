package com.gamesafe.ano;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.InputDevice;
import android.view.MotionEvent;
import android.view.View;
import com.dts.freefireth.network.FFNetworkConnectionManager;
import java.util.Locale;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class TouchListenerProxy implements View.OnTouchListener {

    /* renamed from: f, reason: collision with root package name */
    private static volatile TouchListenerProxy f11565f;

    /* renamed from: a, reason: collision with root package name */
    private View.OnTouchListener f11566a;

    /* renamed from: b, reason: collision with root package name */
    private int f11567b;

    /* renamed from: c, reason: collision with root package name */
    private int f11568c;

    /* renamed from: d, reason: collision with root package name */
    private int f11569d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f11570e = false;

    private TouchListenerProxy() {
    }

    private void a(MotionEvent motionEvent) {
        AnoSdk.ioctl(String.format(Locale.ENGLISH, a.a("VyyVijOjpxcZqzio:dy=%y|zo=%y|yo=%y|hd=%.1a|hv=%.1a"), Integer.valueOf(motionEvent.getPointerId(motionEvent.getActionIndex())), Long.valueOf(motionEvent.getDownTime()), Long.valueOf(motionEvent.getEventTime()), Float.valueOf(motionEvent.getTouchMinor()), Float.valueOf(motionEvent.getTouchMajor())));
    }

    private void b(MotionEvent motionEvent) {
        char c5;
        DisplayMetrics displayMetrics;
        int i5;
        int i6;
        String format;
        int i7 = 0;
        if (motionEvent == null) {
            return;
        }
        if (this.f11567b == 0 || this.f11568c == 0) {
            Context b5 = c.b();
            if (b5 == null) {
                return;
            }
            try {
                displayMetrics = b5.getResources().getDisplayMetrics();
                c5 = 11;
            } catch (Throwable unused) {
                c5 = 11;
            }
            try {
                this.f11567b = displayMetrics.widthPixels;
                this.f11568c = displayMetrics.heightPixels;
            } catch (Throwable unused2) {
                this.f11567b = 1;
                this.f11568c = 1;
                i5 = this.f11567b;
                if (i5 >= 2) {
                    return;
                } else {
                    return;
                }
            }
        } else {
            c5 = 11;
        }
        i5 = this.f11567b;
        if (i5 >= 2 || (i6 = this.f11568c) < 2) {
            return;
        }
        int deviceId = motionEvent.getDeviceId();
        InputDevice device = motionEvent.getDevice();
        String name = device == null ? FFNetworkConnectionManager.FFNetworkConnectionManager_21_ABOVE.NetworkCallbackEvent.Types.UNAVAILABLE : device.getName();
        int source = motionEvent.getSource();
        int flags = motionEvent.getFlags();
        long downTime = motionEvent.getDownTime();
        long eventTime = motionEvent.getEventTime();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 2) {
            int pointerCount = motionEvent.getPointerCount();
            format = "";
            int i8 = 0;
            while (i8 < pointerCount) {
                int x5 = (int) motionEvent.getX(i8);
                int y5 = (int) motionEvent.getY(i8);
                Locale locale = Locale.ENGLISH;
                Integer valueOf = Integer.valueOf(x5);
                Integer valueOf2 = Integer.valueOf(y5);
                Integer valueOf3 = Integer.valueOf(i5);
                Integer valueOf4 = Integer.valueOf(i6);
                Integer valueOf5 = Integer.valueOf(deviceId);
                Integer valueOf6 = Integer.valueOf(source);
                Integer valueOf7 = Integer.valueOf(i7);
                Integer valueOf8 = Integer.valueOf(flags);
                Integer valueOf9 = Integer.valueOf(actionMasked);
                Integer valueOf10 = Integer.valueOf(i8);
                Long valueOf11 = Long.valueOf(eventTime);
                Long valueOf12 = Long.valueOf(downTime);
                Object[] objArr = new Object[13];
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
                objArr[c5] = valueOf11;
                objArr[12] = valueOf12;
                format = String.format(locale, "AddTouchEvent:col=%d|row=%d|col_max=%d|row_max=%d|id=%d|name=%s|source=%d|external=%d|flags=%d|action=%d|index=%d|et=%d|dt=%d", objArr);
                AnoSdk.ioctl(format);
                i8++;
                i7 = 0;
            }
        } else {
            int actionIndex = motionEvent.getActionIndex();
            int x6 = (int) motionEvent.getX(actionIndex);
            int y6 = (int) motionEvent.getY(actionIndex);
            Locale locale2 = Locale.ENGLISH;
            Integer valueOf13 = Integer.valueOf(x6);
            Integer valueOf14 = Integer.valueOf(y6);
            Integer valueOf15 = Integer.valueOf(i5);
            Integer valueOf16 = Integer.valueOf(i6);
            Integer valueOf17 = Integer.valueOf(deviceId);
            Integer valueOf18 = Integer.valueOf(source);
            Integer valueOf19 = Integer.valueOf(flags);
            Integer valueOf20 = Integer.valueOf(actionMasked);
            Integer valueOf21 = Integer.valueOf(actionIndex);
            Long valueOf22 = Long.valueOf(eventTime);
            Long valueOf23 = Long.valueOf(downTime);
            Object[] objArr2 = new Object[13];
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
            objArr2[c5] = valueOf22;
            objArr2[12] = valueOf23;
            format = String.format(locale2, "AddTouchEvent:col=%d|row=%d|col_max=%d|row_max=%d|id=%d|name=%s|source=%d|external=%d|flags=%d|action=%d|index=%d|et=%d|dt=%d", objArr2);
            AnoSdk.ioctl(format);
        }
        String str = format;
        int i9 = this.f11569d;
        this.f11569d = 1 + i9;
        if (i9 < 4) {
            a(str);
        }
    }

    public static TouchListenerProxy getInstance() {
        if (f11565f == null) {
            synchronized (TouchListenerProxy.class) {
                try {
                    if (f11565f == null) {
                        f11565f = new TouchListenerProxy();
                    }
                } finally {
                }
            }
        }
        return f11565f;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent != null) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0 || actionMasked == 1 || actionMasked == 2 || actionMasked == 5 || actionMasked == 6) {
                b(motionEvent);
            }
            if (motionEvent.getActionMasked() == 6 || motionEvent.getActionMasked() == 1) {
                a(motionEvent);
            }
        }
        View.OnTouchListener onTouchListener = this.f11566a;
        return onTouchListener != null ? onTouchListener.onTouch(view, motionEvent) : this.f11570e;
    }

    public void setOntouchRetVal(boolean z5) {
        this.f11570e = z5;
    }

    public void setRawListener(View.OnTouchListener onTouchListener) {
        this.f11566a = onTouchListener;
    }

    private void a(String str) {
        try {
            byte[] bytes = ("*#06#:" + str).getBytes("utf-8");
            AnoSdk.onruntimeinfo(bytes, bytes.length);
        } catch (Exception unused) {
        }
    }
}
