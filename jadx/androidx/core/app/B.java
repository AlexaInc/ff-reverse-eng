package androidx.core.app;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class B implements Iterable {

    /* renamed from: a, reason: collision with root package name */
    private final ArrayList f6086a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private final Context f6087b;

    public interface a {
        Intent j();
    }

    private B(Context context) {
        this.f6087b = context;
    }

    public static B e(Context context) {
        return new B(context);
    }

    public B b(Intent intent) {
        this.f6086a.add(intent);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public B c(Activity activity) {
        Intent j5 = activity instanceof a ? ((a) activity).j() : null;
        if (j5 == null) {
            j5 = o.a(activity);
        }
        if (j5 != null) {
            ComponentName component = j5.getComponent();
            if (component == null) {
                component = j5.resolveActivity(this.f6087b.getPackageManager());
            }
            d(component);
            b(j5);
        }
        return this;
    }

    public B d(ComponentName componentName) {
        int size = this.f6086a.size();
        try {
            Intent b5 = o.b(this.f6087b, componentName);
            while (b5 != null) {
                this.f6086a.add(size, b5);
                b5 = o.b(this.f6087b, b5.getComponent());
            }
            return this;
        } catch (PackageManager.NameNotFoundException e5) {
            Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
            throw new IllegalArgumentException(e5);
        }
    }

    public void f() {
        g(null);
    }

    public void g(Bundle bundle) {
        if (this.f6086a.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
        }
        Intent[] intentArr = (Intent[]) this.f6086a.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        if (androidx.core.content.b.p(this.f6087b, intentArr, bundle)) {
            return;
        }
        Intent intent = new Intent(intentArr[intentArr.length - 1]);
        intent.addFlags(268435456);
        this.f6087b.startActivity(intent);
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.f6086a.iterator();
    }
}
