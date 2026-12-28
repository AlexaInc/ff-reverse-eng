package androidx.core.app;

import android.app.AppOpsManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.Log;
import com.FF.voiceengine.FFVoiceConst;
import f.InterfaceC1471a;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class u {

    /* renamed from: d, reason: collision with root package name */
    private static String f6223d;

    /* renamed from: g, reason: collision with root package name */
    private static f f6226g;

    /* renamed from: a, reason: collision with root package name */
    private final Context f6227a;

    /* renamed from: b, reason: collision with root package name */
    private final NotificationManager f6228b;

    /* renamed from: c, reason: collision with root package name */
    private static final Object f6222c = new Object();

    /* renamed from: e, reason: collision with root package name */
    private static Set f6224e = new HashSet();

    /* renamed from: f, reason: collision with root package name */
    private static final Object f6225f = new Object();

    static class a {
        static boolean a(NotificationManager notificationManager) {
            return notificationManager.areNotificationsEnabled();
        }
    }

    static class b {
        static void a(NotificationManager notificationManager, NotificationChannel notificationChannel) {
            notificationManager.createNotificationChannel(notificationChannel);
        }

        static String b(NotificationChannelGroup notificationChannelGroup) {
            return notificationChannelGroup.getId();
        }

        static NotificationChannel c(NotificationManager notificationManager, String str) {
            return notificationManager.getNotificationChannel(str);
        }

        static List d(NotificationManager notificationManager) {
            return notificationManager.getNotificationChannelGroups();
        }
    }

    static class c {
        static NotificationChannelGroup a(NotificationManager notificationManager, String str) {
            return notificationManager.getNotificationChannelGroup(str);
        }
    }

    private static class d implements g {

        /* renamed from: a, reason: collision with root package name */
        final String f6229a;

        /* renamed from: b, reason: collision with root package name */
        final int f6230b;

        /* renamed from: c, reason: collision with root package name */
        final String f6231c;

        /* renamed from: d, reason: collision with root package name */
        final Notification f6232d;

        d(String str, int i5, String str2, Notification notification) {
            this.f6229a = str;
            this.f6230b = i5;
            this.f6231c = str2;
            this.f6232d = notification;
        }

        @Override // androidx.core.app.u.g
        public void a(InterfaceC1471a interfaceC1471a) {
            interfaceC1471a.u1(this.f6229a, this.f6230b, this.f6231c, this.f6232d);
        }

        public String toString() {
            return "NotifyTask[packageName:" + this.f6229a + ", id:" + this.f6230b + ", tag:" + this.f6231c + "]";
        }
    }

    private static class e {

        /* renamed from: a, reason: collision with root package name */
        final ComponentName f6233a;

        /* renamed from: b, reason: collision with root package name */
        final IBinder f6234b;

        e(ComponentName componentName, IBinder iBinder) {
            this.f6233a = componentName;
            this.f6234b = iBinder;
        }
    }

    private static class f implements ServiceConnection, Handler.Callback {

        /* renamed from: a, reason: collision with root package name */
        private final Context f6235a;

        /* renamed from: b, reason: collision with root package name */
        private final HandlerThread f6236b;

        /* renamed from: c, reason: collision with root package name */
        private final Handler f6237c;

        /* renamed from: d, reason: collision with root package name */
        private final Map f6238d = new HashMap();

        /* renamed from: e, reason: collision with root package name */
        private Set f6239e = new HashSet();

        private static class a {

            /* renamed from: a, reason: collision with root package name */
            final ComponentName f6240a;

            /* renamed from: c, reason: collision with root package name */
            InterfaceC1471a f6242c;

            /* renamed from: b, reason: collision with root package name */
            boolean f6241b = false;

            /* renamed from: d, reason: collision with root package name */
            ArrayDeque f6243d = new ArrayDeque();

            /* renamed from: e, reason: collision with root package name */
            int f6244e = 0;

            a(ComponentName componentName) {
                this.f6240a = componentName;
            }
        }

        f(Context context) {
            this.f6235a = context;
            HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
            this.f6236b = handlerThread;
            handlerThread.start();
            this.f6237c = new Handler(handlerThread.getLooper(), this);
        }

        private boolean a(a aVar) {
            if (aVar.f6241b) {
                return true;
            }
            boolean bindService = this.f6235a.bindService(new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(aVar.f6240a), this, 33);
            aVar.f6241b = bindService;
            if (bindService) {
                aVar.f6244e = 0;
            } else {
                Log.w("NotifManCompat", "Unable to bind to listener " + aVar.f6240a);
                this.f6235a.unbindService(this);
            }
            return aVar.f6241b;
        }

        private void b(a aVar) {
            if (aVar.f6241b) {
                this.f6235a.unbindService(this);
                aVar.f6241b = false;
            }
            aVar.f6242c = null;
        }

        private void c(g gVar) {
            j();
            for (a aVar : this.f6238d.values()) {
                aVar.f6243d.add(gVar);
                g(aVar);
            }
        }

        private void d(ComponentName componentName) {
            a aVar = (a) this.f6238d.get(componentName);
            if (aVar != null) {
                g(aVar);
            }
        }

        private void e(ComponentName componentName, IBinder iBinder) {
            a aVar = (a) this.f6238d.get(componentName);
            if (aVar != null) {
                aVar.f6242c = InterfaceC1471a.AbstractBinderC0203a.f(iBinder);
                aVar.f6244e = 0;
                g(aVar);
            }
        }

        private void f(ComponentName componentName) {
            a aVar = (a) this.f6238d.get(componentName);
            if (aVar != null) {
                b(aVar);
            }
        }

        private void g(a aVar) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Processing component " + aVar.f6240a + ", " + aVar.f6243d.size() + " queued tasks");
            }
            if (aVar.f6243d.isEmpty()) {
                return;
            }
            if (!a(aVar) || aVar.f6242c == null) {
                i(aVar);
                return;
            }
            while (true) {
                g gVar = (g) aVar.f6243d.peek();
                if (gVar == null) {
                    break;
                }
                try {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Sending task " + gVar);
                    }
                    gVar.a(aVar.f6242c);
                    aVar.f6243d.remove();
                } catch (DeadObjectException unused) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Remote service has died: " + aVar.f6240a);
                    }
                } catch (RemoteException e5) {
                    Log.w("NotifManCompat", "RemoteException communicating with " + aVar.f6240a, e5);
                }
            }
            if (aVar.f6243d.isEmpty()) {
                return;
            }
            i(aVar);
        }

        private void i(a aVar) {
            if (this.f6237c.hasMessages(3, aVar.f6240a)) {
                return;
            }
            int i5 = aVar.f6244e;
            int i6 = i5 + 1;
            aVar.f6244e = i6;
            if (i6 <= 6) {
                int i7 = (1 << i5) * FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF;
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Log.d("NotifManCompat", "Scheduling retry for " + i7 + " ms");
                }
                this.f6237c.sendMessageDelayed(this.f6237c.obtainMessage(3, aVar.f6240a), i7);
                return;
            }
            Log.w("NotifManCompat", "Giving up on delivering " + aVar.f6243d.size() + " tasks to " + aVar.f6240a + " after " + aVar.f6244e + " retries");
            aVar.f6243d.clear();
        }

        private void j() {
            Set g5 = u.g(this.f6235a);
            if (g5.equals(this.f6239e)) {
                return;
            }
            this.f6239e = g5;
            List<ResolveInfo> queryIntentServices = this.f6235a.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
            HashSet<ComponentName> hashSet = new HashSet();
            for (ResolveInfo resolveInfo : queryIntentServices) {
                if (g5.contains(resolveInfo.serviceInfo.packageName)) {
                    ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                    ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                    if (resolveInfo.serviceInfo.permission != null) {
                        Log.w("NotifManCompat", "Permission present on component " + componentName + ", not adding listener record.");
                    } else {
                        hashSet.add(componentName);
                    }
                }
            }
            for (ComponentName componentName2 : hashSet) {
                if (!this.f6238d.containsKey(componentName2)) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Adding listener record for " + componentName2);
                    }
                    this.f6238d.put(componentName2, new a(componentName2));
                }
            }
            Iterator it = this.f6238d.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (!hashSet.contains(entry.getKey())) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Removing listener record for " + entry.getKey());
                    }
                    b((a) entry.getValue());
                    it.remove();
                }
            }
        }

        public void h(g gVar) {
            this.f6237c.obtainMessage(0, gVar).sendToTarget();
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i5 = message.what;
            if (i5 == 0) {
                c((g) message.obj);
                return true;
            }
            if (i5 == 1) {
                e eVar = (e) message.obj;
                e(eVar.f6233a, eVar.f6234b);
                return true;
            }
            if (i5 == 2) {
                f((ComponentName) message.obj);
                return true;
            }
            if (i5 != 3) {
                return false;
            }
            d((ComponentName) message.obj);
            return true;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Connected to service " + componentName);
            }
            this.f6237c.obtainMessage(1, new e(componentName, iBinder)).sendToTarget();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Disconnected from service " + componentName);
            }
            this.f6237c.obtainMessage(2, componentName).sendToTarget();
        }
    }

    private interface g {
        void a(InterfaceC1471a interfaceC1471a);
    }

    private u(Context context) {
        this.f6227a = context;
        this.f6228b = (NotificationManager) context.getSystemService("notification");
    }

    public static u f(Context context) {
        return new u(context);
    }

    public static Set g(Context context) {
        Set set;
        String string = Settings.Secure.getString(context.getContentResolver(), "enabled_notification_listeners");
        synchronized (f6222c) {
            if (string != null) {
                try {
                    if (!string.equals(f6223d)) {
                        String[] split = string.split(":", -1);
                        HashSet hashSet = new HashSet(split.length);
                        for (String str : split) {
                            ComponentName unflattenFromString = ComponentName.unflattenFromString(str);
                            if (unflattenFromString != null) {
                                hashSet.add(unflattenFromString.getPackageName());
                            }
                        }
                        f6224e = hashSet;
                        f6223d = string;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            set = f6224e;
        }
        return set;
    }

    private void m(g gVar) {
        synchronized (f6225f) {
            try {
                if (f6226g == null) {
                    f6226g = new f(this.f6227a.getApplicationContext());
                }
                f6226g.h(gVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static boolean n(Notification notification) {
        Bundle a5 = q.a(notification);
        return a5 != null && a5.getBoolean("android.support.useSideChannel");
    }

    public boolean a() {
        if (Build.VERSION.SDK_INT >= 24) {
            return a.a(this.f6228b);
        }
        AppOpsManager appOpsManager = (AppOpsManager) this.f6227a.getSystemService("appops");
        ApplicationInfo applicationInfo = this.f6227a.getApplicationInfo();
        String packageName = this.f6227a.getApplicationContext().getPackageName();
        int i5 = applicationInfo.uid;
        try {
            Class<?> cls = Class.forName(AppOpsManager.class.getName());
            Class<?> cls2 = Integer.TYPE;
            Method method = cls.getMethod("checkOpNoThrow", cls2, cls2, String.class);
            Integer num = (Integer) cls.getDeclaredField("OP_POST_NOTIFICATION").get(Integer.class);
            num.intValue();
            return ((Integer) method.invoke(appOpsManager, num, Integer.valueOf(i5), packageName)).intValue() == 0;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException | NoSuchMethodException | RuntimeException | InvocationTargetException unused) {
            return true;
        }
    }

    public void b(int i5) {
        c(null, i5);
    }

    public void c(String str, int i5) {
        this.f6228b.cancel(str, i5);
    }

    public void d() {
        this.f6228b.cancelAll();
    }

    public void e(NotificationChannel notificationChannel) {
        if (Build.VERSION.SDK_INT >= 26) {
            b.a(this.f6228b, notificationChannel);
        }
    }

    public NotificationChannel h(String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            return b.c(this.f6228b, str);
        }
        return null;
    }

    public NotificationChannelGroup i(String str) {
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 28) {
            return c.a(this.f6228b, str);
        }
        if (i5 >= 26) {
            Iterator it = j().iterator();
            while (it.hasNext()) {
                NotificationChannelGroup a5 = t.a(it.next());
                if (b.b(a5).equals(str)) {
                    return a5;
                }
            }
        }
        return null;
    }

    public List j() {
        return Build.VERSION.SDK_INT >= 26 ? b.d(this.f6228b) : Collections.EMPTY_LIST;
    }

    public void k(int i5, Notification notification) {
        l(null, i5, notification);
    }

    public void l(String str, int i5, Notification notification) {
        if (!n(notification)) {
            this.f6228b.notify(str, i5, notification);
        } else {
            m(new d(this.f6227a.getPackageName(), i5, str, notification));
            this.f6228b.cancel(str, i5);
        }
    }
}
