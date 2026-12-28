package com.google.android.play.core.review;

import android.os.Bundle;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    private static final Set f18229a = new HashSet(Arrays.asList("native", "unity"));

    /* renamed from: b, reason: collision with root package name */
    private static final Map f18230b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    private static final T4.i f18231c = new T4.i("PlayCoreVersion");

    public static Bundle a() {
        Bundle bundle = new Bundle();
        Map b5 = b();
        bundle.putInt("playcore_version_code", ((Integer) b5.get("java")).intValue());
        if (b5.containsKey("native")) {
            bundle.putInt("playcore_native_version", ((Integer) b5.get("native")).intValue());
        }
        if (b5.containsKey("unity")) {
            bundle.putInt("playcore_unity_version", ((Integer) b5.get("unity")).intValue());
        }
        return bundle;
    }

    public static synchronized Map b() {
        Map map;
        synchronized (k.class) {
            map = f18230b;
            map.put("java", 11004);
        }
        return map;
    }
}
