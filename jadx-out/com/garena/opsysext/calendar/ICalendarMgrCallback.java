package com.garena.opsysext.calendar;

/* loaded from: /home/user/ff_apk/classes.dex */
public interface ICalendarMgrCallback extends com.garena.opsysext.IOpSysExtCallback {
    void onGetCalendarEventResult(int i9, java.lang.String str, long j9, java.lang.String str2);

    void onStringResult(int i9, java.lang.String str, long j9, java.lang.String str2);

    void onVoidResult(int i9, java.lang.String str, long j9);
}
