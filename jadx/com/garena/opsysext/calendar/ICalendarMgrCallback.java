package com.garena.opsysext.calendar;

import com.garena.opsysext.IOpSysExtCallback;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public interface ICalendarMgrCallback extends IOpSysExtCallback {
    void onGetCalendarEventResult(int i5, String str, long j5, String str2);

    void onStringResult(int i5, String str, long j5, String str2);

    void onVoidResult(int i5, String str, long j5);
}
