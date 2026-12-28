package androidx.transition;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class x {

    /* renamed from: b, reason: collision with root package name */
    public View f8467b;

    /* renamed from: a, reason: collision with root package name */
    public final Map f8466a = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    final ArrayList f8468c = new ArrayList();

    public x(View view) {
        this.f8467b = view;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return this.f8467b == xVar.f8467b && this.f8466a.equals(xVar.f8466a);
    }

    public int hashCode() {
        return (this.f8467b.hashCode() * 31) + this.f8466a.hashCode();
    }

    public String toString() {
        String str = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f8467b + "\n") + "    values:";
        for (String str2 : this.f8466a.keySet()) {
            str = str + "    " + str2 + ": " + this.f8466a.get(str2) + "\n";
        }
        return str;
    }
}
