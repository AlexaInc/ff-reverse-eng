package com.google.android.gms.internal.drive;

import java.util.Collections;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class H0 {

    /* renamed from: b, reason: collision with root package name */
    private static final Class f13755b = a();

    /* renamed from: c, reason: collision with root package name */
    static final H0 f13756c = new H0(true);

    /* renamed from: a, reason: collision with root package name */
    private final Map f13757a = Collections.EMPTY_MAP;

    private H0(boolean z5) {
    }

    private static Class a() {
        try {
            return Class.forName("com.google.protobuf.Extension");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static H0 b() {
        return G0.b();
    }
}
