package c3;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.util.Log;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class k implements e {

    /* renamed from: a, reason: collision with root package name */
    private final a f9383a;

    /* renamed from: b, reason: collision with root package name */
    private final i f9384b;

    /* renamed from: c, reason: collision with root package name */
    private final Map f9385c;

    static class a {

        /* renamed from: a, reason: collision with root package name */
        private final Context f9386a;

        /* renamed from: b, reason: collision with root package name */
        private Map f9387b = null;

        a(Context context) {
            this.f9386a = context;
        }

        private Map a(Context context) {
            Bundle d5 = d(context);
            if (d5 == null) {
                Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                return Collections.EMPTY_MAP;
            }
            HashMap hashMap = new HashMap();
            for (String str : d5.keySet()) {
                Object obj = d5.get(str);
                if ((obj instanceof String) && str.startsWith("backend:")) {
                    for (String str2 : ((String) obj).split(",", -1)) {
                        String trim = str2.trim();
                        if (!trim.isEmpty()) {
                            hashMap.put(trim, str.substring(8));
                        }
                    }
                }
            }
            return hashMap;
        }

        private Map c() {
            if (this.f9387b == null) {
                this.f9387b = a(this.f9386a);
            }
            return this.f9387b;
        }

        private static Bundle d(Context context) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    Log.w("BackendRegistry", "Context has no PackageManager.");
                    return null;
                }
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), 128);
                if (serviceInfo != null) {
                    return serviceInfo.metaData;
                }
                Log.w("BackendRegistry", "TransportBackendDiscovery has no service info.");
                return null;
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("BackendRegistry", "Application info not found.");
                return null;
            }
        }

        d b(String str) {
            String str2 = (String) c().get(str);
            if (str2 == null) {
                return null;
            }
            try {
                return (d) Class.forName(str2).asSubclass(d.class).getDeclaredConstructor(null).newInstance(null);
            } catch (ClassNotFoundException e5) {
                Log.w("BackendRegistry", String.format("Class %s is not found.", str2), e5);
                return null;
            } catch (IllegalAccessException e6) {
                Log.w("BackendRegistry", String.format("Could not instantiate %s.", str2), e6);
                return null;
            } catch (InstantiationException e7) {
                Log.w("BackendRegistry", String.format("Could not instantiate %s.", str2), e7);
                return null;
            } catch (NoSuchMethodException e8) {
                Log.w("BackendRegistry", String.format("Could not instantiate %s", str2), e8);
                return null;
            } catch (InvocationTargetException e9) {
                Log.w("BackendRegistry", String.format("Could not instantiate %s", str2), e9);
                return null;
            }
        }
    }

    k(Context context, i iVar) {
        this(new a(context), iVar);
    }

    @Override // c3.e
    public synchronized m a(String str) {
        if (this.f9385c.containsKey(str)) {
            return (m) this.f9385c.get(str);
        }
        d b5 = this.f9383a.b(str);
        if (b5 == null) {
            return null;
        }
        m create = b5.create(this.f9384b.a(str));
        this.f9385c.put(str, create);
        return create;
    }

    k(a aVar, i iVar) {
        this.f9385c = new HashMap();
        this.f9383a = aVar;
        this.f9384b = iVar;
    }
}
