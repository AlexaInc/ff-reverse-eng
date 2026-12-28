package androidx.browser.customtabs;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final android.content.Intent f8323a;

    /* renamed from: b, reason: collision with root package name */
    public final android.os.Bundle f8324b;

    private static class a {
        static android.app.ActivityOptions a() {
            return android.app.ActivityOptions.makeBasic();
        }
    }

    private static class b {
        static java.lang.String a() {
            android.os.LocaleList adjustedDefault = android.os.LocaleList.getAdjustedDefault();
            if (adjustedDefault.size() > 0) {
                return adjustedDefault.get(0).toLanguageTag();
            }
            return null;
        }
    }

    private static class c {
        static void a(android.app.ActivityOptions activityOptions, boolean z9) {
            activityOptions.setShareIdentityEnabled(z9);
        }
    }

    d(android.content.Intent intent, android.os.Bundle bundle) {
        this.f8323a = intent;
        this.f8324b = bundle;
    }

    public void a(android.content.Context context, android.net.Uri uri) {
        this.f8323a.setData(uri);
        androidx.core.content.b.q(context, this.f8323a, this.f8324b);
    }

    /* renamed from: androidx.browser.customtabs.d$d, reason: collision with other inner class name */
    public static final class C0149d {

        /* renamed from: c, reason: collision with root package name */
        private java.util.ArrayList f8327c;

        /* renamed from: d, reason: collision with root package name */
        private android.app.ActivityOptions f8328d;

        /* renamed from: e, reason: collision with root package name */
        private java.util.ArrayList f8329e;

        /* renamed from: f, reason: collision with root package name */
        private android.util.SparseArray f8330f;

        /* renamed from: g, reason: collision with root package name */
        private android.os.Bundle f8331g;

        /* renamed from: j, reason: collision with root package name */
        private boolean f8334j;

        /* renamed from: a, reason: collision with root package name */
        private final android.content.Intent f8325a = new android.content.Intent("android.intent.action.VIEW");

        /* renamed from: b, reason: collision with root package name */
        private final androidx.browser.customtabs.a.C0146a f8326b = new androidx.browser.customtabs.a.C0146a();

        /* renamed from: h, reason: collision with root package name */
        private int f8332h = 0;

        /* renamed from: i, reason: collision with root package name */
        private boolean f8333i = true;

        public C0149d() {
        }

        private void f() {
            java.lang.String a9 = androidx.browser.customtabs.d.b.a();
            if (android.text.TextUtils.isEmpty(a9)) {
                return;
            }
            android.os.Bundle bundleExtra = this.f8325a.hasExtra("com.android.browser.headers") ? this.f8325a.getBundleExtra("com.android.browser.headers") : new android.os.Bundle();
            if (bundleExtra.containsKey("Accept-Language")) {
                return;
            }
            bundleExtra.putString("Accept-Language", a9);
            this.f8325a.putExtra("com.android.browser.headers", bundleExtra);
        }

        private void i(android.os.IBinder iBinder, android.app.PendingIntent pendingIntent) {
            android.os.Bundle bundle = new android.os.Bundle();
            bundle.putBinder("android.support.customtabs.extra.SESSION", iBinder);
            if (pendingIntent != null) {
                bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
            }
            this.f8325a.putExtras(bundle);
        }

        private void j() {
            if (this.f8328d == null) {
                this.f8328d = androidx.browser.customtabs.d.a.a();
            }
            androidx.browser.customtabs.d.c.a(this.f8328d, this.f8334j);
        }

        public androidx.browser.customtabs.d.C0149d a() {
            k(1);
            return this;
        }

        public androidx.browser.customtabs.d b() {
            if (!this.f8325a.hasExtra("android.support.customtabs.extra.SESSION")) {
                i(null, null);
            }
            java.util.ArrayList<? extends android.os.Parcelable> arrayList = this.f8327c;
            if (arrayList != null) {
                this.f8325a.putParcelableArrayListExtra("android.support.customtabs.extra.MENU_ITEMS", arrayList);
            }
            java.util.ArrayList<? extends android.os.Parcelable> arrayList2 = this.f8329e;
            if (arrayList2 != null) {
                this.f8325a.putParcelableArrayListExtra("android.support.customtabs.extra.TOOLBAR_ITEMS", arrayList2);
            }
            this.f8325a.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", this.f8333i);
            this.f8325a.putExtras(this.f8326b.a().a());
            android.os.Bundle bundle = this.f8331g;
            if (bundle != null) {
                this.f8325a.putExtras(bundle);
            }
            if (this.f8330f != null) {
                android.os.Bundle bundle2 = new android.os.Bundle();
                bundle2.putSparseParcelableArray("androidx.browser.customtabs.extra.COLOR_SCHEME_PARAMS", this.f8330f);
                this.f8325a.putExtras(bundle2);
            }
            this.f8325a.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", this.f8332h);
            int i9 = android.os.Build.VERSION.SDK_INT;
            if (i9 >= 24) {
                f();
            }
            if (i9 >= 34) {
                j();
            }
            android.app.ActivityOptions activityOptions = this.f8328d;
            return new androidx.browser.customtabs.d(this.f8325a, activityOptions != null ? activityOptions.toBundle() : null);
        }

        public androidx.browser.customtabs.d.C0149d c() {
            this.f8325a.putExtra("android.support.customtabs.extra.ENABLE_URLBAR_HIDING", true);
            return this;
        }

        public androidx.browser.customtabs.d.C0149d d(boolean z9) {
            this.f8325a.putExtra("androidx.browser.customtabs.extra.DISABLE_BACKGROUND_INTERACTION", !z9);
            return this;
        }

        public androidx.browser.customtabs.d.C0149d e(boolean z9) {
            this.f8325a.putExtra("org.chromium.chrome.browser.customtabs.EXTRA_DISABLE_STAR_BUTTON", !z9);
            return this;
        }

        public androidx.browser.customtabs.d.C0149d g(boolean z9) {
            this.f8325a.putExtra("org.chromium.chrome.browser.customtabs.EXTRA_DISABLE_DOWNLOAD_BUTTON", !z9);
            return this;
        }

        public androidx.browser.customtabs.d.C0149d h(androidx.browser.customtabs.f fVar) {
            this.f8325a.setPackage(fVar.d().getPackageName());
            i(fVar.c(), fVar.e());
            return this;
        }

        public androidx.browser.customtabs.d.C0149d k(int i9) {
            if (i9 < 0 || i9 > 2) {
                throw new java.lang.IllegalArgumentException("Invalid value for the shareState argument");
            }
            this.f8332h = i9;
            if (i9 == 1) {
                this.f8325a.putExtra("android.support.customtabs.extra.SHARE_MENU_ITEM", true);
                return this;
            }
            if (i9 == 2) {
                this.f8325a.putExtra("android.support.customtabs.extra.SHARE_MENU_ITEM", false);
                return this;
            }
            this.f8325a.removeExtra("android.support.customtabs.extra.SHARE_MENU_ITEM");
            return this;
        }

        public androidx.browser.customtabs.d.C0149d l(boolean z9) {
            this.f8325a.putExtra("android.support.customtabs.extra.TITLE_VISIBILITY", z9 ? 1 : 0);
            return this;
        }

        public androidx.browser.customtabs.d.C0149d m(int i9) {
            this.f8326b.b(i9);
            return this;
        }

        public C0149d(androidx.browser.customtabs.f fVar) {
            if (fVar != null) {
                h(fVar);
            }
        }
    }
}
