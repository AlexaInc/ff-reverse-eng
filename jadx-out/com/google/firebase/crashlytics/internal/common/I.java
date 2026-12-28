package com.google.firebase.crashlytics.internal.common;

/* loaded from: /home/user/ff_apk/classes3.dex */
class I {

    /* renamed from: a, reason: collision with root package name */
    private java.lang.String f22026a;

    I() {
    }

    private static java.lang.String b(android.content.Context context) {
        java.lang.String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        return installerPackageName == null ? "" : installerPackageName;
    }

    synchronized java.lang.String a(android.content.Context context) {
        try {
            if (this.f22026a == null) {
                this.f22026a = b(context);
            }
        } finally {
        }
        return "".equals(this.f22026a) ? null : this.f22026a;
    }
}
