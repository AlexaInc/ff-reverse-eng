package androidx.transition;

/* loaded from: /home/user/ff_apk/classes.dex */
public class x {

    /* renamed from: b, reason: collision with root package name */
    public android.view.View f11433b;

    /* renamed from: a, reason: collision with root package name */
    public final java.util.Map f11432a = new java.util.HashMap();

    /* renamed from: c, reason: collision with root package name */
    final java.util.ArrayList f11434c = new java.util.ArrayList();

    public x(android.view.View view) {
        this.f11433b = view;
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof androidx.transition.x)) {
            return false;
        }
        androidx.transition.x xVar = (androidx.transition.x) obj;
        return this.f11433b == xVar.f11433b && this.f11432a.equals(xVar.f11432a);
    }

    public int hashCode() {
        return (this.f11433b.hashCode() * 31) + this.f11432a.hashCode();
    }

    public java.lang.String toString() {
        java.lang.String str = (("TransitionValues@" + java.lang.Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f11433b + "\n") + "    values:";
        for (java.lang.String str2 : this.f11432a.keySet()) {
            str = str + "    " + str2 + ": " + this.f11432a.get(str2) + "\n";
        }
        return str;
    }
}
