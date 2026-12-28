package co.datadome.sdk;

import android.os.Build;
import java.lang.reflect.Field;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class y {

    /* renamed from: a, reason: collision with root package name */
    static final String f9501a = Build.VERSION.RELEASE;

    /* renamed from: b, reason: collision with root package name */
    static final String f9502b;

    /* renamed from: c, reason: collision with root package name */
    static final int f9503c;

    /* renamed from: d, reason: collision with root package name */
    static final String f9504d;

    /* renamed from: e, reason: collision with root package name */
    static final String f9505e;

    /* renamed from: f, reason: collision with root package name */
    static final String f9506f;

    /* renamed from: g, reason: collision with root package name */
    static final String f9507g;

    /* renamed from: h, reason: collision with root package name */
    static final String f9508h;

    /* renamed from: i, reason: collision with root package name */
    static final String f9509i;

    /* renamed from: j, reason: collision with root package name */
    static final String f9510j;

    static {
        Field[] fields = Build.VERSION_CODES.class.getFields();
        int i5 = Build.VERSION.SDK_INT;
        f9502b = fields[i5].getName();
        f9503c = i5;
        f9504d = Build.MODEL;
        f9505e = Build.PRODUCT;
        f9506f = Build.MANUFACTURER;
        f9507g = Build.DEVICE;
        f9508h = Build.HARDWARE;
        f9509i = Build.FINGERPRINT;
        f9510j = Build.TAGS;
    }

    y() {
    }
}
