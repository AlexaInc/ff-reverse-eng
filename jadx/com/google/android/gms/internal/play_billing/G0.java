package com.google.android.gms.internal.play_billing;

import java.util.concurrent.TimeoutException;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class G0 extends TimeoutException {
    /* synthetic */ G0(String str, H0 h02) {
        super(str);
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
