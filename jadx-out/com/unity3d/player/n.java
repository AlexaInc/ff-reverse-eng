package com.unity3d.player;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final java.lang.Class f22956a;

    /* renamed from: b, reason: collision with root package name */
    public final java.lang.String f22957b;

    /* renamed from: c, reason: collision with root package name */
    public final java.lang.String f22958c;

    /* renamed from: d, reason: collision with root package name */
    public final int f22959d;

    /* renamed from: e, reason: collision with root package name */
    public volatile java.lang.reflect.Member f22960e;

    public n(java.lang.Class cls, java.lang.String str, java.lang.String str2) {
        this.f22956a = cls;
        this.f22957b = str;
        this.f22958c = str2;
        this.f22959d = str2.hashCode() + ((str.hashCode() + ((cls.hashCode() + 527) * 31)) * 31);
    }

    public final boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof com.unity3d.player.n) {
            com.unity3d.player.n nVar = (com.unity3d.player.n) obj;
            if (this.f22959d == nVar.f22959d && this.f22958c.equals(nVar.f22958c) && this.f22957b.equals(nVar.f22957b) && this.f22956a.equals(nVar.f22956a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f22959d;
    }
}
