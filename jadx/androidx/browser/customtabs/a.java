package androidx.browser.customtabs;

import android.os.Bundle;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final Integer f5332a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f5333b;

    /* renamed from: c, reason: collision with root package name */
    public final Integer f5334c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f5335d;

    /* renamed from: androidx.browser.customtabs.a$a, reason: collision with other inner class name */
    public static final class C0082a {

        /* renamed from: a, reason: collision with root package name */
        private Integer f5336a;

        /* renamed from: b, reason: collision with root package name */
        private Integer f5337b;

        /* renamed from: c, reason: collision with root package name */
        private Integer f5338c;

        /* renamed from: d, reason: collision with root package name */
        private Integer f5339d;

        public a a() {
            return new a(this.f5336a, this.f5337b, this.f5338c, this.f5339d);
        }

        public C0082a b(int i5) {
            this.f5336a = Integer.valueOf(i5 | (-16777216));
            return this;
        }
    }

    a(Integer num, Integer num2, Integer num3, Integer num4) {
        this.f5332a = num;
        this.f5333b = num2;
        this.f5334c = num3;
        this.f5335d = num4;
    }

    Bundle a() {
        Bundle bundle = new Bundle();
        Integer num = this.f5332a;
        if (num != null) {
            bundle.putInt("android.support.customtabs.extra.TOOLBAR_COLOR", num.intValue());
        }
        Integer num2 = this.f5333b;
        if (num2 != null) {
            bundle.putInt("android.support.customtabs.extra.SECONDARY_TOOLBAR_COLOR", num2.intValue());
        }
        Integer num3 = this.f5334c;
        if (num3 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_COLOR", num3.intValue());
        }
        Integer num4 = this.f5335d;
        if (num4 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_DIVIDER_COLOR", num4.intValue());
        }
        return bundle;
    }
}
