package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.Intent;
import x3.AbstractC2481h;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public interface LifecycleFragment {
    AbstractC2481h a(String str, Class cls);

    Activity c();

    void d(String str, AbstractC2481h abstractC2481h);

    void startActivityForResult(Intent intent, int i5);
}
