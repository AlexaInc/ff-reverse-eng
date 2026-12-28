package com.google.android.gms.internal.play_billing;

import java.io.IOException;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class N1 extends IOException {
    public N1(IOException iOException) {
        super(iOException.getMessage(), iOException);
    }

    public N1(String str) {
        super(str);
    }
}
