package androidx.browser.customtabs;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.LocaleList;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.browser.customtabs.a;
import java.util.ArrayList;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final Intent f5380a;

    /* renamed from: b, reason: collision with root package name */
    public final Bundle f5381b;

    private static class a {
        static ActivityOptions a() {
            return ActivityOptions.makeBasic();
        }
    }

    private static class b {
        static String a() {
            LocaleList adjustedDefault = LocaleList.getAdjustedDefault();
            if (adjustedDefault.size() > 0) {
                return adjustedDefault.get(0).toLanguageTag();
            }
            return null;
        }
    }

    private static class c {
        static void a(ActivityOptions activityOptions, boolean z5) {
            activityOptions.setShareIdentityEnabled(z5);
        }
    }

    d(Intent intent, Bundle bundle) {
        this.f5380a = intent;
        this.f5381b = bundle;
    }

    public void a(Context context, Uri uri) {
        this.f5380a.setData(uri);
        androidx.core.content.b.q(context, this.f5380a, this.f5381b);
    }

    /* renamed from: androidx.browser.customtabs.d$d, reason: collision with other inner class name */
    public static final class C0085d {

        /* renamed from: c, reason: collision with root package name */
        private ArrayList f5384c;

        /* renamed from: d, reason: collision with root package name */
        private ActivityOptions f5385d;

        /* renamed from: e, reason: collision with root package name */
        private ArrayList f5386e;

        /* renamed from: f, reason: collision with root package name */
        private SparseArray f5387f;

        /* renamed from: g, reason: collision with root package name */
        private Bundle f5388g;

        /* renamed from: j, reason: collision with root package name */
        private boolean f5391j;

        /* renamed from: a, reason: collision with root package name */
        private final Intent f5382a = new Intent("android.intent.action.VIEW");

        /* renamed from: b, reason: collision with root package name */
        private final a.C0082a f5383b = new a.C0082a();

        /* renamed from: h, reason: collision with root package name */
        private int f5389h = 0;

        /* renamed from: i, reason: collision with root package name */
        private boolean f5390i = true;

        public C0085d() {
        }

        private void f() {
            String a5 = b.a();
            if (TextUtils.isEmpty(a5)) {
                return;
            }
            Bundle bundleExtra = this.f5382a.hasExtra("com.android.browser.headers") ? this.f5382a.getBundleExtra("com.android.browser.headers") : new Bundle();
            if (bundleExtra.containsKey("Accept-Language")) {
                return;
            }
            bundleExtra.putString("Accept-Language", a5);
            this.f5382a.putExtra("com.android.browser.headers", bundleExtra);
        }

        private void i(IBinder iBinder, PendingIntent pendingIntent) {
            Bundle bundle = new Bundle();
            bundle.putBinder("android.support.customtabs.extra.SESSION", iBinder);
            if (pendingIntent != null) {
                bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
            }
            this.f5382a.putExtras(bundle);
        }

        private void j() {
            if (this.f5385d == null) {
                this.f5385d = a.a();
            }
            c.a(this.f5385d, this.f5391j);
        }

        public C0085d a() {
            k(1);
            return this;
        }

        public d b() {
            if (!this.f5382a.hasExtra("android.support.customtabs.extra.SESSION")) {
                i(null, null);
            }
            ArrayList<? extends Parcelable> arrayList = this.f5384c;
            if (arrayList != null) {
                this.f5382a.putParcelableArrayListExtra("android.support.customtabs.extra.MENU_ITEMS", arrayList);
            }
            ArrayList<? extends Parcelable> arrayList2 = this.f5386e;
            if (arrayList2 != null) {
                this.f5382a.putParcelableArrayListExtra("android.support.customtabs.extra.TOOLBAR_ITEMS", arrayList2);
            }
            this.f5382a.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", this.f5390i);
            this.f5382a.putExtras(this.f5383b.a().a());
            Bundle bundle = this.f5388g;
            if (bundle != null) {
                this.f5382a.putExtras(bundle);
            }
            if (this.f5387f != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putSparseParcelableArray("androidx.browser.customtabs.extra.COLOR_SCHEME_PARAMS", this.f5387f);
                this.f5382a.putExtras(bundle2);
            }
            this.f5382a.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", this.f5389h);
            int i5 = Build.VERSION.SDK_INT;
            if (i5 >= 24) {
                f();
            }
            if (i5 >= 34) {
                j();
            }
            ActivityOptions activityOptions = this.f5385d;
            return new d(this.f5382a, activityOptions != null ? activityOptions.toBundle() : null);
        }

        public C0085d c() {
            this.f5382a.putExtra("android.support.customtabs.extra.ENABLE_URLBAR_HIDING", true);
            return this;
        }

        public C0085d d(boolean z5) {
            this.f5382a.putExtra("androidx.browser.customtabs.extra.DISABLE_BACKGROUND_INTERACTION", !z5);
            return this;
        }

        public C0085d e(boolean z5) {
            this.f5382a.putExtra("org.chromium.chrome.browser.customtabs.EXTRA_DISABLE_STAR_BUTTON", !z5);
            return this;
        }

        public C0085d g(boolean z5) {
            this.f5382a.putExtra("org.chromium.chrome.browser.customtabs.EXTRA_DISABLE_DOWNLOAD_BUTTON", !z5);
            return this;
        }

        public C0085d h(f fVar) {
            this.f5382a.setPackage(fVar.d().getPackageName());
            i(fVar.c(), fVar.e());
            return this;
        }

        public C0085d k(int i5) {
            if (i5 < 0 || i5 > 2) {
                throw new IllegalArgumentException("Invalid value for the shareState argument");
            }
            this.f5389h = i5;
            if (i5 == 1) {
                this.f5382a.putExtra("android.support.customtabs.extra.SHARE_MENU_ITEM", true);
                return this;
            }
            if (i5 == 2) {
                this.f5382a.putExtra("android.support.customtabs.extra.SHARE_MENU_ITEM", false);
                return this;
            }
            this.f5382a.removeExtra("android.support.customtabs.extra.SHARE_MENU_ITEM");
            return this;
        }

        public C0085d l(boolean z5) {
            this.f5382a.putExtra("android.support.customtabs.extra.TITLE_VISIBILITY", z5 ? 1 : 0);
            return this;
        }

        public C0085d m(int i5) {
            this.f5383b.b(i5);
            return this;
        }

        public C0085d(f fVar) {
            if (fVar != null) {
                h(fVar);
            }
        }
    }
}
