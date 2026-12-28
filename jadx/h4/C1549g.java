package h4;

import android.os.Bundle;
import android.os.IBinder;

/* renamed from: h4.g, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1549g {

    /* renamed from: b, reason: collision with root package name */
    public final int f19186b;

    /* renamed from: c, reason: collision with root package name */
    public int f19187c = -1;

    /* renamed from: d, reason: collision with root package name */
    public int f19188d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f19189e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f19190f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f19191g = 0;

    /* renamed from: a, reason: collision with root package name */
    public IBinder f19185a = null;

    public C1549g(int i5, IBinder iBinder) {
        this.f19186b = i5;
    }

    public final Bundle a() {
        Bundle bundle = new Bundle();
        bundle.putInt("popupLocationInfo.gravity", this.f19186b);
        bundle.putInt("popupLocationInfo.displayId", this.f19187c);
        bundle.putInt("popupLocationInfo.left", this.f19188d);
        bundle.putInt("popupLocationInfo.top", this.f19189e);
        bundle.putInt("popupLocationInfo.right", this.f19190f);
        bundle.putInt("popupLocationInfo.bottom", this.f19191g);
        return bundle;
    }
}
