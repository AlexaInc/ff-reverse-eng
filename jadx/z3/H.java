package z3;

import android.content.ComponentName;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class H {

    /* renamed from: a, reason: collision with root package name */
    private final String f24131a;

    /* renamed from: b, reason: collision with root package name */
    private final String f24132b;

    /* renamed from: c, reason: collision with root package name */
    private final ComponentName f24133c;

    /* renamed from: d, reason: collision with root package name */
    private final int f24134d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f24135e;

    public H(String str, String str2, int i5, boolean z5) {
        AbstractC2546k.f(str);
        this.f24131a = str;
        AbstractC2546k.f(str2);
        this.f24132b = str2;
        this.f24133c = null;
        this.f24134d = 4225;
        this.f24135e = z5;
    }

    public final String a() {
        return this.f24131a;
    }

    public final String b() {
        return this.f24132b;
    }

    public final ComponentName c() {
        return this.f24133c;
    }

    public final boolean d() {
        return this.f24135e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H)) {
            return false;
        }
        H h5 = (H) obj;
        return AbstractC2544i.a(this.f24131a, h5.f24131a) && AbstractC2544i.a(this.f24132b, h5.f24132b) && AbstractC2544i.a(this.f24133c, h5.f24133c) && this.f24135e == h5.f24135e;
    }

    public final int hashCode() {
        return AbstractC2544i.b(this.f24131a, this.f24132b, this.f24133c, 4225, Boolean.valueOf(this.f24135e));
    }

    public final String toString() {
        String str = this.f24131a;
        if (str != null) {
            return str;
        }
        ComponentName componentName = this.f24133c;
        AbstractC2546k.l(componentName);
        return componentName.flattenToString();
    }
}
