package co.datadome.sdk;

import java.util.Locale;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class i {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f9433a;

    /* renamed from: b, reason: collision with root package name */
    private final Map f9434b;

    i(boolean z5, Map map) {
        this.f9433a = z5;
        this.f9434b = map;
    }

    String a() {
        return String.format(Locale.getDefault(), "{\"auth\":\"%s\", \"info\":\"%s\"}", Boolean.valueOf(this.f9433a), this.f9434b);
    }
}
