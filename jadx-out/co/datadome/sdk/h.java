package co.datadome.sdk;

/* loaded from: /home/user/ff_apk/classes.dex */
class h extends android.graphics.Point {

    /* renamed from: a, reason: collision with root package name */
    private final int f12515a;

    h(int i9) {
        this.f12515a = i9;
    }

    @Override // android.graphics.Point
    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != co.datadome.sdk.h.class) {
            return false;
        }
        co.datadome.sdk.h hVar = (co.datadome.sdk.h) obj;
        return super.equals(((android.graphics.Point) hVar).x, ((android.graphics.Point) hVar).y);
    }

    @Override // android.graphics.Point
    public int hashCode() {
        return (super.hashCode() * 3) + this.f12515a;
    }

    int i() {
        return this.f12515a;
    }
}
