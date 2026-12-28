package androidx.browser.customtabs;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final java.lang.Integer f8275a;

    /* renamed from: b, reason: collision with root package name */
    public final java.lang.Integer f8276b;

    /* renamed from: c, reason: collision with root package name */
    public final java.lang.Integer f8277c;

    /* renamed from: d, reason: collision with root package name */
    public final java.lang.Integer f8278d;

    /* renamed from: androidx.browser.customtabs.a$a, reason: collision with other inner class name */
    public static final class C0146a {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.Integer f8279a;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.Integer f8280b;

        /* renamed from: c, reason: collision with root package name */
        private java.lang.Integer f8281c;

        /* renamed from: d, reason: collision with root package name */
        private java.lang.Integer f8282d;

        public androidx.browser.customtabs.a a() {
            return new androidx.browser.customtabs.a(this.f8279a, this.f8280b, this.f8281c, this.f8282d);
        }

        public androidx.browser.customtabs.a.C0146a b(int i9) {
            this.f8279a = java.lang.Integer.valueOf(i9 | (-16777216));
            return this;
        }
    }

    a(java.lang.Integer num, java.lang.Integer num2, java.lang.Integer num3, java.lang.Integer num4) {
        this.f8275a = num;
        this.f8276b = num2;
        this.f8277c = num3;
        this.f8278d = num4;
    }

    android.os.Bundle a() {
        android.os.Bundle bundle = new android.os.Bundle();
        java.lang.Integer num = this.f8275a;
        if (num != null) {
            bundle.putInt("android.support.customtabs.extra.TOOLBAR_COLOR", num.intValue());
        }
        java.lang.Integer num2 = this.f8276b;
        if (num2 != null) {
            bundle.putInt("android.support.customtabs.extra.SECONDARY_TOOLBAR_COLOR", num2.intValue());
        }
        java.lang.Integer num3 = this.f8277c;
        if (num3 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_COLOR", num3.intValue());
        }
        java.lang.Integer num4 = this.f8278d;
        if (num4 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_DIVIDER_COLOR", num4.intValue());
        }
        return bundle;
    }
}
