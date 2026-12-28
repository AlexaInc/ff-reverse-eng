package com.google.android.gms.internal.measurement;

import android.net.Uri;
import y.C2504a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class Y3 {

    /* renamed from: a, reason: collision with root package name */
    private static final C2504a f14556a = new C2504a();

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f14557b = 0;

    public static synchronized Uri a(String str) {
        synchronized (Y3.class) {
            C2504a c2504a = f14556a;
            Uri uri = (Uri) c2504a.get("com.google.android.gms.measurement");
            if (uri != null) {
                return uri;
            }
            Uri parse = Uri.parse("content://com.google.android.gms.phenotype/".concat(String.valueOf(Uri.encode("com.google.android.gms.measurement"))));
            c2504a.put("com.google.android.gms.measurement", parse);
            return parse;
        }
    }
}
