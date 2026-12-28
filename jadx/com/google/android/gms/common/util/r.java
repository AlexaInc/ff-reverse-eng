package com.google.android.gms.common.util;

import java.util.regex.Pattern;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class r {

    /* renamed from: a, reason: collision with root package name */
    private static final Pattern f13052a = Pattern.compile("\\$\\{(.*?)\\}");

    public static boolean a(String str) {
        return str == null || str.trim().isEmpty();
    }
}
