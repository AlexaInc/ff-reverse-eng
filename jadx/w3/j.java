package w3;

import com.google.android.gms.common.Feature;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class j extends UnsupportedOperationException {

    /* renamed from: a, reason: collision with root package name */
    private final Feature f23276a;

    public j(Feature feature) {
        this.f23276a = feature;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return "Missing ".concat(String.valueOf(this.f23276a));
    }
}
