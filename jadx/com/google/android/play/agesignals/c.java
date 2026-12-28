package com.google.android.play.agesignals;

import com.google.android.gms.common.api.Status;
import java.util.Locale;
import w3.C2438a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class c extends C2438a {
    public c(int i5) {
        super(new Status(i5, String.format(Locale.getDefault(), "Age Signals Error: %d", Integer.valueOf(i5))));
        if (i5 == 0) {
            throw new IllegalArgumentException("errorCode should not be 0.");
        }
    }

    public int c() {
        return super.b();
    }
}
