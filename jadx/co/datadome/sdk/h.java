package co.datadome.sdk;

import android.graphics.Point;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class h extends Point {

    /* renamed from: a, reason: collision with root package name */
    private final int f9432a;

    h(int i5) {
        this.f9432a = i5;
    }

    @Override // android.graphics.Point
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != h.class) {
            return false;
        }
        h hVar = (h) obj;
        return super.equals(((Point) hVar).x, ((Point) hVar).y);
    }

    @Override // android.graphics.Point
    public int hashCode() {
        return (super.hashCode() * 3) + this.f9432a;
    }

    int i() {
        return this.f9432a;
    }
}
