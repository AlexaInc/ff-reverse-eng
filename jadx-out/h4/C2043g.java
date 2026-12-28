package h4;

/* renamed from: h4.g, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C2043g {

    /* renamed from: b, reason: collision with root package name */
    public final int f24443b;

    /* renamed from: c, reason: collision with root package name */
    public int f24444c = -1;

    /* renamed from: d, reason: collision with root package name */
    public int f24445d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f24446e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f24447f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f24448g = 0;

    /* renamed from: a, reason: collision with root package name */
    public android.os.IBinder f24442a = null;

    public C2043g(int i9, android.os.IBinder iBinder) {
        this.f24443b = i9;
    }

    public final android.os.Bundle a() {
        android.os.Bundle bundle = new android.os.Bundle();
        bundle.putInt("popupLocationInfo.gravity", this.f24443b);
        bundle.putInt("popupLocationInfo.displayId", this.f24444c);
        bundle.putInt("popupLocationInfo.left", this.f24445d);
        bundle.putInt("popupLocationInfo.top", this.f24446e);
        bundle.putInt("popupLocationInfo.right", this.f24447f);
        bundle.putInt("popupLocationInfo.bottom", this.f24448g);
        return bundle;
    }
}
