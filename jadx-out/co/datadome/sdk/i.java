package co.datadome.sdk;

/* loaded from: /home/user/ff_apk/classes.dex */
class i {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f12516a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.Map f12517b;

    i(boolean z9, java.util.Map map) {
        this.f12516a = z9;
        this.f12517b = map;
    }

    java.lang.String a() {
        return java.lang.String.format(java.util.Locale.getDefault(), "{\"auth\":\"%s\", \"info\":\"%s\"}", java.lang.Boolean.valueOf(this.f12516a), this.f12517b);
    }
}
