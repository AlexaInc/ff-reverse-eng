package androidx.core.content;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private static final java.lang.Object f9213a = new java.lang.Object();

    static class a {
        static android.graphics.drawable.Drawable a(android.content.Context context, int i9) {
            return context.getDrawable(i9);
        }

        static java.io.File b(android.content.Context context) {
            return context.getNoBackupFilesDir();
        }
    }

    /* renamed from: androidx.core.content.b$b, reason: collision with other inner class name */
    static class C0159b {
        static int a(android.content.Context context, int i9) {
            return context.getColor(i9);
        }

        static java.lang.Object b(android.content.Context context, java.lang.Class cls) {
            return context.getSystemService(cls);
        }

        static java.lang.String c(android.content.Context context, java.lang.Class cls) {
            return context.getSystemServiceName(cls);
        }
    }

    static class c {
        static android.content.Context a(android.content.Context context) {
            return context.createDeviceProtectedStorageContext();
        }
    }

    static class d {
        static android.content.Intent a(android.content.Context context, android.content.BroadcastReceiver broadcastReceiver, android.content.IntentFilter intentFilter, java.lang.String str, android.os.Handler handler, int i9) {
            return ((i9 & 4) == 0 || str != null) ? context.registerReceiver(broadcastReceiver, intentFilter, str, handler, i9 & 1) : context.registerReceiver(broadcastReceiver, intentFilter, androidx.core.content.b.m(context), handler);
        }

        static android.content.ComponentName b(android.content.Context context, android.content.Intent intent) {
            return context.startForegroundService(intent);
        }
    }

    static class e {
        static java.util.concurrent.Executor a(android.content.Context context) {
            return context.getMainExecutor();
        }
    }

    static class f {
        static java.lang.String a(android.content.Context context) {
            return context.getAttributionTag();
        }
    }

    static class g {
        static android.content.Intent a(android.content.Context context, android.content.BroadcastReceiver broadcastReceiver, android.content.IntentFilter intentFilter, java.lang.String str, android.os.Handler handler, int i9) {
            return context.registerReceiver(broadcastReceiver, intentFilter, str, handler, i9);
        }
    }

    private static final class h {

        /* renamed from: a, reason: collision with root package name */
        static final java.util.HashMap f9214a;

        static {
            java.util.HashMap hashMap = new java.util.HashMap();
            f9214a = hashMap;
            if (android.os.Build.VERSION.SDK_INT >= 22) {
                hashMap.put(androidx.core.content.c.a(), "telephony_subscription_service");
                hashMap.put(android.app.usage.UsageStatsManager.class, "usagestats");
            }
            hashMap.put(android.appwidget.AppWidgetManager.class, "appwidget");
            hashMap.put(android.os.BatteryManager.class, "batterymanager");
            hashMap.put(android.hardware.camera2.CameraManager.class, "camera");
            hashMap.put(android.app.job.JobScheduler.class, "jobscheduler");
            hashMap.put(android.content.pm.LauncherApps.class, "launcherapps");
            hashMap.put(android.media.projection.MediaProjectionManager.class, "media_projection");
            hashMap.put(android.media.session.MediaSessionManager.class, "media_session");
            hashMap.put(android.content.RestrictionsManager.class, "restrictions");
            hashMap.put(android.telecom.TelecomManager.class, "telecom");
            hashMap.put(android.media.tv.TvInputManager.class, "tv_input");
            hashMap.put(android.app.AppOpsManager.class, "appops");
            hashMap.put(android.view.accessibility.CaptioningManager.class, "captioning");
            hashMap.put(android.hardware.ConsumerIrManager.class, "consumer_ir");
            hashMap.put(android.print.PrintManager.class, "print");
            hashMap.put(android.bluetooth.BluetoothManager.class, "bluetooth");
            hashMap.put(android.hardware.display.DisplayManager.class, "display");
            hashMap.put(android.os.UserManager.class, "user");
            hashMap.put(android.hardware.input.InputManager.class, "input");
            hashMap.put(android.media.MediaRouter.class, "media_router");
            hashMap.put(android.net.nsd.NsdManager.class, "servicediscovery");
            hashMap.put(android.view.accessibility.AccessibilityManager.class, "accessibility");
            hashMap.put(android.accounts.AccountManager.class, "account");
            hashMap.put(android.app.ActivityManager.class, "activity");
            hashMap.put(android.app.AlarmManager.class, "alarm");
            hashMap.put(android.media.AudioManager.class, org.webrtc.MediaStreamTrack.AUDIO_TRACK_KIND);
            hashMap.put(android.content.ClipboardManager.class, "clipboard");
            hashMap.put(android.net.ConnectivityManager.class, "connectivity");
            hashMap.put(android.app.admin.DevicePolicyManager.class, "device_policy");
            hashMap.put(android.app.DownloadManager.class, "download");
            hashMap.put(android.os.DropBoxManager.class, "dropbox");
            hashMap.put(android.view.inputmethod.InputMethodManager.class, "input_method");
            hashMap.put(android.app.KeyguardManager.class, "keyguard");
            hashMap.put(android.view.LayoutInflater.class, "layout_inflater");
            hashMap.put(android.location.LocationManager.class, "location");
            hashMap.put(android.nfc.NfcManager.class, "nfc");
            hashMap.put(android.app.NotificationManager.class, "notification");
            hashMap.put(android.os.PowerManager.class, "power");
            hashMap.put(android.app.SearchManager.class, "search");
            hashMap.put(android.hardware.SensorManager.class, "sensor");
            hashMap.put(android.os.storage.StorageManager.class, "storage");
            hashMap.put(android.telephony.TelephonyManager.class, "phone");
            hashMap.put(android.view.textservice.TextServicesManager.class, "textservices");
            hashMap.put(android.app.UiModeManager.class, "uimode");
            hashMap.put(android.hardware.usb.UsbManager.class, "usb");
            hashMap.put(android.os.Vibrator.class, "vibrator");
            hashMap.put(android.app.WallpaperManager.class, "wallpaper");
            hashMap.put(android.net.wifi.p2p.WifiP2pManager.class, "wifip2p");
            hashMap.put(android.net.wifi.WifiManager.class, "wifi");
            hashMap.put(android.view.WindowManager.class, "window");
        }
    }

    public static int a(android.content.Context context, java.lang.String str) {
        V.b.d(str, "permission must be non-null");
        return (android.os.Build.VERSION.SDK_INT >= 33 || !android.text.TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) ? context.checkPermission(str, android.os.Process.myPid(), android.os.Process.myUid()) : androidx.core.app.u.f(context).a() ? 0 : -1;
    }

    public static android.content.Context b(android.content.Context context) {
        if (android.os.Build.VERSION.SDK_INT >= 24) {
            return androidx.core.content.b.c.a(context);
        }
        return null;
    }

    public static java.lang.String c(android.content.Context context) {
        if (android.os.Build.VERSION.SDK_INT >= 30) {
            return androidx.core.content.b.f.a(context);
        }
        return null;
    }

    public static int d(android.content.Context context, int i9) {
        return android.os.Build.VERSION.SDK_INT >= 23 ? androidx.core.content.b.C0159b.a(context, i9) : context.getResources().getColor(i9);
    }

    public static android.content.res.ColorStateList e(android.content.Context context, int i9) {
        return L.h.d(context.getResources(), i9, context.getTheme());
    }

    public static android.graphics.drawable.Drawable f(android.content.Context context, int i9) {
        return androidx.core.content.b.a.a(context, i9);
    }

    public static java.io.File[] g(android.content.Context context) {
        return context.getExternalCacheDirs();
    }

    public static java.io.File[] h(android.content.Context context, java.lang.String str) {
        return context.getExternalFilesDirs(str);
    }

    public static java.util.concurrent.Executor i(android.content.Context context) {
        return android.os.Build.VERSION.SDK_INT >= 28 ? androidx.core.content.b.e.a(context) : R.g.a(new android.os.Handler(context.getMainLooper()));
    }

    public static java.io.File j(android.content.Context context) {
        return androidx.core.content.b.a.b(context);
    }

    public static java.lang.Object k(android.content.Context context, java.lang.Class cls) {
        if (android.os.Build.VERSION.SDK_INT >= 23) {
            return androidx.core.content.b.C0159b.b(context, cls);
        }
        java.lang.String l9 = l(context, cls);
        if (l9 != null) {
            return context.getSystemService(l9);
        }
        return null;
    }

    public static java.lang.String l(android.content.Context context, java.lang.Class cls) {
        return android.os.Build.VERSION.SDK_INT >= 23 ? androidx.core.content.b.C0159b.c(context, cls) : (java.lang.String) androidx.core.content.b.h.f9214a.get(cls);
    }

    static java.lang.String m(android.content.Context context) {
        java.lang.String opPackageName;
        java.lang.String str = context.getApplicationContext().getPackageName() + ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION";
        if (androidx.core.content.g.b(context, str) == 0) {
            return str;
        }
        if (android.os.Build.VERSION.SDK_INT >= 29) {
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            opPackageName = context.getOpPackageName();
            sb.append(opPackageName);
            sb.append(".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION");
            str = sb.toString();
            if (androidx.core.content.g.b(context, str) == 0) {
                return str;
            }
        }
        throw new java.lang.RuntimeException("Permission " + str + " is required by your application to receive broadcasts, please add it to your manifest");
    }

    public static android.content.Intent n(android.content.Context context, android.content.BroadcastReceiver broadcastReceiver, android.content.IntentFilter intentFilter, int i9) {
        return o(context, broadcastReceiver, intentFilter, null, null, i9);
    }

    public static android.content.Intent o(android.content.Context context, android.content.BroadcastReceiver broadcastReceiver, android.content.IntentFilter intentFilter, java.lang.String str, android.os.Handler handler, int i9) {
        int i10 = i9 & 1;
        if (i10 != 0 && (i9 & 4) != 0) {
            throw new java.lang.IllegalArgumentException("Cannot specify both RECEIVER_VISIBLE_TO_INSTANT_APPS and RECEIVER_NOT_EXPORTED");
        }
        if (i10 != 0) {
            i9 |= 2;
        }
        int i11 = i9;
        int i12 = i11 & 2;
        if (i12 == 0 && (i11 & 4) == 0) {
            throw new java.lang.IllegalArgumentException("One of either RECEIVER_EXPORTED or RECEIVER_NOT_EXPORTED is required");
        }
        if (i12 != 0 && (i11 & 4) != 0) {
            throw new java.lang.IllegalArgumentException("Cannot specify both RECEIVER_EXPORTED and RECEIVER_NOT_EXPORTED");
        }
        int i13 = android.os.Build.VERSION.SDK_INT;
        return i13 >= 33 ? androidx.core.content.b.g.a(context, broadcastReceiver, intentFilter, str, handler, i11) : i13 >= 26 ? androidx.core.content.b.d.a(context, broadcastReceiver, intentFilter, str, handler, i11) : ((i11 & 4) == 0 || str != null) ? context.registerReceiver(broadcastReceiver, intentFilter, str, handler) : context.registerReceiver(broadcastReceiver, intentFilter, m(context), handler);
    }

    public static boolean p(android.content.Context context, android.content.Intent[] intentArr, android.os.Bundle bundle) {
        context.startActivities(intentArr, bundle);
        return true;
    }

    public static void q(android.content.Context context, android.content.Intent intent, android.os.Bundle bundle) {
        context.startActivity(intent, bundle);
    }

    public static void r(android.content.Context context, android.content.Intent intent) {
        if (android.os.Build.VERSION.SDK_INT >= 26) {
            androidx.core.content.b.d.b(context, intent);
        } else {
            context.startService(intent);
        }
    }
}
