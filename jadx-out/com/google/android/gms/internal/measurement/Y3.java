package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class Y3 {

    /* renamed from: a, reason: collision with root package name */
    private static final y.C3465a f17639a = new y.C3465a();

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f17640b = 0;

    public static synchronized android.net.Uri a(java.lang.String str) {
        synchronized (com.google.android.gms.internal.measurement.Y3.class) {
            y.C3465a c3465a = f17639a;
            android.net.Uri uri = (android.net.Uri) c3465a.get("com.google.android.gms.measurement");
            if (uri != null) {
                return uri;
            }
            android.net.Uri parse = android.net.Uri.parse("content://com.google.android.gms.phenotype/".concat(java.lang.String.valueOf(android.net.Uri.encode("com.google.android.gms.measurement"))));
            c3465a.put("com.google.android.gms.measurement", parse);
            return parse;
        }
    }
}
