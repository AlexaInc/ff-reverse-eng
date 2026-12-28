package androidx.browser.customtabs;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import androidx.annotation.NonNull;
import e.b;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class e implements ServiceConnection {
    private Context mApplicationContext;

    class a extends c {
        a(e.b bVar, ComponentName componentName, Context context) {
            super(bVar, componentName, context);
        }
    }

    public abstract void onCustomTabsServiceConnected(ComponentName componentName, c cVar);

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(@NonNull ComponentName componentName, @NonNull IBinder iBinder) {
        if (this.mApplicationContext == null) {
            throw new IllegalStateException("Custom Tabs Service connected before an applicationcontext has been provided.");
        }
        onCustomTabsServiceConnected(componentName, new a(b.a.f(iBinder), componentName, this.mApplicationContext));
    }

    void setApplicationContext(@NonNull Context context) {
        this.mApplicationContext = context;
    }
}
