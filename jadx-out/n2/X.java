package n2;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class X {

    /* renamed from: a, reason: collision with root package name */
    public static final n2.X f29467a = new n2.X();

    /* renamed from: b, reason: collision with root package name */
    private static final java.lang.String f29468b = n2.X.class.getName();

    private X() {
    }

    public static final void a(java.util.Collection container, java.lang.String name) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(container, "container");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        java.util.Iterator it = container.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                throw new java.lang.NullPointerException("Container '" + name + "' cannot contain null values");
            }
        }
    }

    public static final java.lang.String b() {
        java.lang.String m9 = com.facebook.e.m();
        if (m9 != null) {
            return m9;
        }
        throw new java.lang.IllegalStateException("No App ID found, please set the App ID.");
    }

    public static final java.lang.String c() {
        java.lang.String r9 = com.facebook.e.r();
        if (r9 != null) {
            return r9;
        }
        throw new java.lang.IllegalStateException("No Client Token found, please set the Client Token. Please follow https://developers.facebook.com/docs/android/getting-started/#client-access-token to get the token and fill it in AndroidManifest.xml");
    }

    public static final void d(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        java.lang.String b9 = b();
        android.content.pm.PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            java.lang.String str = "com.facebook.app.FacebookContentProvider" + b9;
            if (packageManager.resolveContentProvider(str, 0) != null) {
                return;
            }
            G7.G g9 = G7.G.f1234a;
            java.lang.String format = java.lang.String.format("A ContentProvider for this app was not set up in the AndroidManifest.xml, please add %s as a provider to your AndroidManifest.xml file. See https://developers.facebook.com/docs/sharing/android for more info.", java.util.Arrays.copyOf(new java.lang.Object[]{str}, 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
            throw new java.lang.IllegalStateException(format.toString());
        }
    }

    public static final boolean e(android.content.Context context, java.lang.String redirectURI) {
        java.util.List<android.content.pm.ResolveInfo> list;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(redirectURI, "redirectURI");
        android.content.pm.PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            android.content.Intent intent = new android.content.Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.addCategory("android.intent.category.DEFAULT");
            intent.addCategory("android.intent.category.BROWSABLE");
            intent.setData(android.net.Uri.parse(redirectURI));
            list = packageManager.queryIntentActivities(intent, 64);
        } else {
            list = null;
        }
        if (list == null) {
            return false;
        }
        java.util.Iterator<android.content.pm.ResolveInfo> it = list.iterator();
        boolean z9 = false;
        while (it.hasNext()) {
            android.content.pm.ActivityInfo activityInfo = it.next().activityInfo;
            if (!kotlin.jvm.internal.Intrinsics.a(activityInfo.name, "com.facebook.CustomTabActivity") || !kotlin.jvm.internal.Intrinsics.a(activityInfo.packageName, context.getPackageName())) {
                return false;
            }
            z9 = true;
        }
        return z9;
    }

    public static final void f(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        g(context, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002b A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void g(android.content.Context r3, boolean r4) {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            android.content.pm.PackageManager r0 = r3.getPackageManager()
            if (r0 == 0) goto L18
            android.content.ComponentName r1 = new android.content.ComponentName
            java.lang.String r2 = "com.facebook.FacebookActivity"
            r1.<init>(r3, r2)
            r3 = 1
            android.content.pm.ActivityInfo r3 = r0.getActivityInfo(r1, r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L18
            goto L19
        L18:
            r3 = 0
        L19:
            if (r3 != 0) goto L2b
            java.lang.String r3 = "FacebookActivity is not declared in the AndroidManifest.xml. If you are using the facebook-common module or dependent modules please add com.facebook.FacebookActivity to your AndroidManifest.xml file. See https://developers.facebook.com/docs/android/getting-started for more info."
            if (r4 != 0) goto L25
            java.lang.String r4 = n2.X.f29468b
            android.util.Log.w(r4, r3)
            goto L2b
        L25:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            r4.<init>(r3)
            throw r4
        L2b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: n2.X.g(android.content.Context, boolean):void");
    }

    public static final void h(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        i(context, true);
    }

    public static final void i(android.content.Context context, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        if (context.checkCallingOrSelfPermission("android.permission.INTERNET") == -1) {
            if (z9) {
                throw new java.lang.IllegalStateException("No internet permissions granted for the app, please add <uses-permission android:name=\"android.permission.INTERNET\" /> to your AndroidManifest.xml.");
            }
            android.util.Log.w(f29468b, "No internet permissions granted for the app, please add <uses-permission android:name=\"android.permission.INTERNET\" /> to your AndroidManifest.xml.");
        }
    }

    public static final void j(java.lang.String arg, java.lang.String name) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(arg, "arg");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        if (arg.length() > 0) {
            return;
        }
        throw new java.lang.IllegalArgumentException(("Argument '" + name + "' cannot be empty").toString());
    }

    public static final void k(java.util.Collection container, java.lang.String name) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(container, "container");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        if (container.isEmpty()) {
            throw new java.lang.IllegalArgumentException(("Container '" + name + "' cannot be empty").toString());
        }
    }

    public static final void l(java.util.Collection container, java.lang.String name) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(container, "container");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        a(container, name);
        k(container, name);
    }

    public static final void m(java.lang.Object obj, java.lang.String name) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        if (obj != null) {
            return;
        }
        throw new java.lang.NullPointerException("Argument '" + name + "' cannot be null");
    }

    public static final java.lang.String n(java.lang.String str, java.lang.String name) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        if (str != null && str.length() > 0) {
            return str;
        }
        throw new java.lang.IllegalArgumentException(("Argument '" + name + "' cannot be null or empty").toString());
    }

    public static final void o() {
        if (!com.facebook.e.F()) {
            throw new R1.v("The SDK has not been initialized, make sure to call FacebookSdk.sdkInitialize() first.");
        }
    }
}
