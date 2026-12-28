package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFi1fSDKT8615$AFa1uSDK implements com.google.android.gms.tasks.OnCompleteListener<com.google.android.play.core.integrity.IntegrityTokenResponse> {
    private final long getMediationNetwork;
    private /* synthetic */ com.appsflyer.internal.AFi1jSDK getRevenue;

    public AFi1fSDKT8615$AFa1uSDK(com.appsflyer.internal.AFi1jSDK aFi1jSDK, long j9) {
        this.getRevenue = aFi1jSDK;
        this.getMediationNetwork = j9;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(@org.jetbrains.annotations.NotNull com.google.android.gms.tasks.Task<com.google.android.play.core.integrity.IntegrityTokenResponse> task) {
        char c9;
        long j9;
        java.lang.Object invoke;
        java.lang.String str;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(task, "");
        if (task.isSuccessful()) {
            str = task.getResult().a();
            j9 = 0;
            invoke = null;
            c9 = 3;
        } else {
            try {
                java.lang.Object[] objArr = {this.getRevenue, task.getException()};
                java.util.Map map = com.appsflyer.internal.AFi1hSDK.f13027d;
                java.lang.Object obj = map.get(-556555390);
                if (obj != null) {
                    j9 = 0;
                    c9 = 3;
                } else {
                    c9 = 3;
                    j9 = 0;
                    obj = ((java.lang.Class) com.appsflyer.internal.AFi1hSDK.getCurrencyIso4217Code((char) (android.view.ViewConfiguration.getScrollBarFadeDuration() >> 16), 37 - (android.view.ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (android.view.ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), android.graphics.Color.red(0))).getMethod("AFAdRevenueData", (java.lang.Class) com.appsflyer.internal.AFi1hSDK.getCurrencyIso4217Code((char) ((android.os.SystemClock.uptimeMillis() > 0L ? 1 : (android.os.SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1), 35 - android.text.TextUtils.indexOf((java.lang.CharSequence) "", '0', 0), android.view.KeyEvent.keyCodeFromString("")), java.lang.Exception.class);
                    map.put(-556555390, obj);
                }
                invoke = ((java.lang.reflect.Method) obj).invoke(null, objArr);
                str = null;
            } catch (java.lang.Throwable th) {
                java.lang.Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        com.appsflyer.internal.AFi1jSDK aFi1jSDK = this.getRevenue;
        long j10 = this.getMediationNetwork;
        java.lang.Object[] objArr2 = new java.lang.Object[4];
        objArr2[c9] = invoke;
        objArr2[2] = str;
        objArr2[1] = java.lang.Long.valueOf(j10);
        objArr2[0] = aFi1jSDK;
        java.util.Map map2 = com.appsflyer.internal.AFi1hSDK.f13027d;
        java.lang.Object obj2 = map2.get(1107971505);
        if (obj2 == null) {
            java.lang.Class cls = (java.lang.Class) com.appsflyer.internal.AFi1hSDK.getCurrencyIso4217Code((char) (android.media.AudioTrack.getMinVolume() > 0.0f ? 1 : (android.media.AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (android.os.Process.getElapsedCpuTime() > j9 ? 1 : (android.os.Process.getElapsedCpuTime() == j9 ? 0 : -1)) + 35, android.os.Process.myPid() >> 22);
            java.lang.Class<?>[] clsArr = new java.lang.Class[4];
            clsArr[0] = (java.lang.Class) com.appsflyer.internal.AFi1hSDK.getCurrencyIso4217Code((char) (android.view.ViewConfiguration.getPressedStateDuration() >> 16), 36 - android.view.View.MeasureSpec.getSize(0), android.view.ViewConfiguration.getScrollBarFadeDuration() >> 16);
            clsArr[1] = java.lang.Long.TYPE;
            clsArr[2] = java.lang.String.class;
            clsArr[c9] = java.lang.String.class;
            obj2 = cls.getMethod("getCurrencyIso4217Code", clsArr);
            map2.put(1107971505, obj2);
        }
        ((java.lang.reflect.Method) obj2).invoke(null, objArr2);
        java.lang.Object[] objArr3 = {this.getRevenue};
        java.lang.Object obj3 = map2.get(1522770359);
        if (obj3 == null) {
            obj3 = ((java.lang.Class) com.appsflyer.internal.AFi1hSDK.getCurrencyIso4217Code((char) (1 - (android.media.AudioTrack.getMaxVolume() > 0.0f ? 1 : (android.media.AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), (android.graphics.PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (android.graphics.PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 36, android.text.TextUtils.getCapsMode("", 0, 0))).getMethod("getCurrencyIso4217Code", (java.lang.Class) com.appsflyer.internal.AFi1hSDK.getCurrencyIso4217Code((char) (android.view.ViewConfiguration.getEdgeSlop() >> 16), (android.view.ViewConfiguration.getKeyRepeatTimeout() >> 16) + 36, 1 - (android.view.ViewConfiguration.getZoomControlsTimeout() > j9 ? 1 : (android.view.ViewConfiguration.getZoomControlsTimeout() == j9 ? 0 : -1))));
            map2.put(1522770359, obj3);
        }
        ((java.util.concurrent.CountDownLatch) ((java.lang.reflect.Method) obj3).invoke(null, objArr3)).countDown();
    }
}
