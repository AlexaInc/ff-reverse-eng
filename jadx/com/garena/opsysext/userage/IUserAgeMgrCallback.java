package com.garena.opsysext.userage;

import com.garena.opsysext.IOpSysExtCallback;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public interface IUserAgeMgrCallback extends IOpSysExtCallback {
    void onAgeSignalsAccessResult(long j5, int i5, String str, String str2);

    void onAgeSignalsResult(long j5, String str, int i5, int i6, int i7, int i8, long j6, String str2, String str3);
}
