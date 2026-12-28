package com.google.firebase.messaging;

/* renamed from: com.google.firebase.messaging.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC1865e {

    /* renamed from: a, reason: collision with root package name */
    public static final long f22414a = java.util.concurrent.TimeUnit.MINUTES.toMillis(3);

    /* renamed from: com.google.firebase.messaging.e$a */
    public static final class a {
        public static y.C3465a a(android.os.Bundle bundle) {
            y.C3465a c3465a = new y.C3465a();
            for (java.lang.String str : bundle.keySet()) {
                java.lang.Object obj = bundle.get(str);
                if (obj instanceof java.lang.String) {
                    java.lang.String str2 = (java.lang.String) obj;
                    if (!str.startsWith("google.") && !str.startsWith("gcm.") && !str.equals("from") && !str.equals("message_type") && !str.equals("collapse_key")) {
                        c3465a.put(str, str2);
                    }
                }
            }
            return c3465a;
        }
    }
}
