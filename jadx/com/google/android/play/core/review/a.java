package com.google.android.play.core.review;

import com.google.android.gms.common.api.Status;
import java.util.Locale;
import w3.C2438a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class a extends C2438a {
    public a(int i5) {
        super(new Status(i5, String.format(Locale.getDefault(), "Review Error(%d): %s", Integer.valueOf(i5), U4.a.a(i5))));
    }
}
