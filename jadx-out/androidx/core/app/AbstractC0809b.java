package androidx.core.app;

/* renamed from: androidx.core.app.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC0809b extends androidx.core.content.b {

    /* renamed from: androidx.core.app.b$a */
    class a implements java.lang.Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ java.lang.String[] f9080a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ android.app.Activity f9081b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f9082c;

        a(java.lang.String[] strArr, android.app.Activity activity, int i9) {
            this.f9080a = strArr;
            this.f9081b = activity;
            this.f9082c = i9;
        }

        @Override // java.lang.Runnable
        public void run() {
            int[] iArr = new int[this.f9080a.length];
            android.content.pm.PackageManager packageManager = this.f9081b.getPackageManager();
            java.lang.String packageName = this.f9081b.getPackageName();
            int length = this.f9080a.length;
            for (int i9 = 0; i9 < length; i9++) {
                iArr[i9] = packageManager.checkPermission(this.f9080a[i9], packageName);
            }
            ((androidx.core.app.AbstractC0809b.e) this.f9081b).onRequestPermissionsResult(this.f9082c, this.f9080a, iArr);
        }
    }

    /* renamed from: androidx.core.app.b$b, reason: collision with other inner class name */
    static class C0156b {
        static void a(android.app.Activity activity, java.lang.String[] strArr, int i9) {
            activity.requestPermissions(strArr, i9);
        }

        static boolean b(android.app.Activity activity, java.lang.String str) {
            return activity.shouldShowRequestPermissionRationale(str);
        }
    }

    /* renamed from: androidx.core.app.b$c */
    static class c {
        static boolean a(android.app.Activity activity, java.lang.String str) {
            try {
                return ((java.lang.Boolean) android.content.pm.PackageManager.class.getMethod("shouldShowRequestPermissionRationale", java.lang.String.class).invoke(activity.getApplication().getPackageManager(), str)).booleanValue();
            } catch (java.lang.IllegalAccessException | java.lang.NoSuchMethodException | java.lang.reflect.InvocationTargetException unused) {
                return activity.shouldShowRequestPermissionRationale(str);
            }
        }
    }

    /* renamed from: androidx.core.app.b$d */
    static class d {
        static boolean a(android.app.Activity activity, java.lang.String str) {
            return activity.shouldShowRequestPermissionRationale(str);
        }
    }

    /* renamed from: androidx.core.app.b$e */
    public interface e {
        void onRequestPermissionsResult(int i9, java.lang.String[] strArr, int[] iArr);
    }

    /* renamed from: androidx.core.app.b$f */
    public interface f {
        void a(int i9);
    }

    public static /* synthetic */ void s(android.app.Activity activity) {
        if (activity.isFinishing() || androidx.core.app.d.i(activity)) {
            return;
        }
        activity.recreate();
    }

    public static void t(android.app.Activity activity) {
        activity.finishAffinity();
    }

    public static void u(final android.app.Activity activity) {
        if (android.os.Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
        } else {
            new android.os.Handler(activity.getMainLooper()).post(new java.lang.Runnable() { // from class: androidx.core.app.a
                @Override // java.lang.Runnable
                public final void run() {
                    androidx.core.app.AbstractC0809b.s(activity);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void v(android.app.Activity activity, java.lang.String[] strArr, int i9) {
        java.util.HashSet hashSet = new java.util.HashSet();
        for (int i10 = 0; i10 < strArr.length; i10++) {
            if (android.text.TextUtils.isEmpty(strArr[i10])) {
                throw new java.lang.IllegalArgumentException("Permission request for permissions " + java.util.Arrays.toString(strArr) + " must not contain null or empty values");
            }
            if (android.os.Build.VERSION.SDK_INT < 33 && android.text.TextUtils.equals(strArr[i10], "android.permission.POST_NOTIFICATIONS")) {
                hashSet.add(java.lang.Integer.valueOf(i10));
            }
        }
        int size = hashSet.size();
        java.lang.String[] strArr2 = size > 0 ? new java.lang.String[strArr.length - size] : strArr;
        if (size > 0) {
            if (size == strArr.length) {
                return;
            }
            int i11 = 0;
            for (int i12 = 0; i12 < strArr.length; i12++) {
                if (!hashSet.contains(java.lang.Integer.valueOf(i12))) {
                    strArr2[i11] = strArr[i12];
                    i11++;
                }
            }
        }
        if (android.os.Build.VERSION.SDK_INT >= 23) {
            if (activity instanceof androidx.core.app.AbstractC0809b.f) {
                ((androidx.core.app.AbstractC0809b.f) activity).a(i9);
            }
            androidx.core.app.AbstractC0809b.C0156b.a(activity, strArr, i9);
        } else if (activity instanceof androidx.core.app.AbstractC0809b.e) {
            new android.os.Handler(android.os.Looper.getMainLooper()).post(new androidx.core.app.AbstractC0809b.a(strArr2, activity, i9));
        }
    }

    public static boolean w(android.app.Activity activity, java.lang.String str) {
        int i9 = android.os.Build.VERSION.SDK_INT;
        if (i9 < 33 && android.text.TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
            return false;
        }
        if (i9 >= 32) {
            return androidx.core.app.AbstractC0809b.d.a(activity, str);
        }
        if (i9 == 31) {
            return androidx.core.app.AbstractC0809b.c.a(activity, str);
        }
        if (i9 >= 23) {
            return androidx.core.app.AbstractC0809b.C0156b.b(activity, str);
        }
        return false;
    }

    public static void x(android.app.Activity activity, android.content.Intent intent, int i9, android.os.Bundle bundle) {
        activity.startActivityForResult(intent, i9, bundle);
    }

    public static void y(android.app.Activity activity, android.content.IntentSender intentSender, int i9, android.content.Intent intent, int i10, int i11, int i12, android.os.Bundle bundle) {
        activity.startIntentSenderForResult(intentSender, i9, intent, i10, i11, i12, bundle);
    }
}
