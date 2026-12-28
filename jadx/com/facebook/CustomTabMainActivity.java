package com.facebook;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.login.z;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n2.C2202C;
import n2.C2210K;
import n2.C2219f;
import n2.W;
import w0.C2433a;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class CustomTabMainActivity extends Activity {

    /* renamed from: c, reason: collision with root package name */
    public static final a f11005c = new a(null);

    /* renamed from: d, reason: collision with root package name */
    public static final String f11006d = CustomTabMainActivity.class.getSimpleName() + ".extra_action";

    /* renamed from: e, reason: collision with root package name */
    public static final String f11007e = CustomTabMainActivity.class.getSimpleName() + ".extra_params";

    /* renamed from: f, reason: collision with root package name */
    public static final String f11008f = CustomTabMainActivity.class.getSimpleName() + ".extra_chromePackage";

    /* renamed from: g, reason: collision with root package name */
    public static final String f11009g = CustomTabMainActivity.class.getSimpleName() + ".extra_url";

    /* renamed from: h, reason: collision with root package name */
    public static final String f11010h = CustomTabMainActivity.class.getSimpleName() + ".extra_targetApp";

    /* renamed from: i, reason: collision with root package name */
    public static final String f11011i = CustomTabMainActivity.class.getSimpleName() + ".action_refresh";

    /* renamed from: j, reason: collision with root package name */
    public static final String f11012j = CustomTabMainActivity.class.getSimpleName() + ".no_activity_exception";

    /* renamed from: a, reason: collision with root package name */
    private boolean f11013a = true;

    /* renamed from: b, reason: collision with root package name */
    private BroadcastReceiver f11014b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Bundle b(String str) {
            Uri parse = Uri.parse(str);
            Bundle p02 = W.p0(parse.getQuery());
            p02.putAll(W.p0(parse.getFragment()));
            return p02;
        }

        private a() {
        }
    }

    public /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f11015a;

        static {
            int[] iArr = new int[z.values().length];
            try {
                iArr[z.f11415d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f11015a = iArr;
        }
    }

    public static final class c extends BroadcastReceiver {
        c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            Intent intent2 = new Intent(CustomTabMainActivity.this, (Class<?>) CustomTabMainActivity.class);
            intent2.setAction(CustomTabMainActivity.f11011i);
            String str = CustomTabMainActivity.f11009g;
            intent2.putExtra(str, intent.getStringExtra(str));
            intent2.addFlags(603979776);
            CustomTabMainActivity.this.startActivity(intent2);
        }
    }

    private final void a(int i5, Intent intent) {
        BroadcastReceiver broadcastReceiver = this.f11014b;
        if (broadcastReceiver != null) {
            C2433a.b(this).e(broadcastReceiver);
        }
        if (intent != null) {
            String stringExtra = intent.getStringExtra(f11009g);
            Bundle b5 = stringExtra != null ? f11005c.b(stringExtra) : new Bundle();
            Intent intent2 = getIntent();
            Intrinsics.checkNotNullExpressionValue(intent2, "getIntent(...)");
            Intent n5 = C2210K.n(intent2, b5, null);
            if (n5 != null) {
                intent = n5;
            }
            setResult(i5, intent);
        } else {
            Intent intent3 = getIntent();
            Intrinsics.checkNotNullExpressionValue(intent3, "getIntent(...)");
            setResult(i5, C2210K.n(intent3, null, null));
        }
        finish();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        String stringExtra;
        super.onCreate(bundle);
        String str = CustomTabActivity.f11001c;
        if (Intrinsics.a(str, getIntent().getAction())) {
            setResult(0);
            finish();
            return;
        }
        if (bundle != null || (stringExtra = getIntent().getStringExtra(f11006d)) == null) {
            return;
        }
        Bundle bundleExtra = getIntent().getBundleExtra(f11007e);
        boolean a5 = (b.f11015a[z.f11413b.a(getIntent().getStringExtra(f11010h)).ordinal()] == 1 ? new C2202C(stringExtra, bundleExtra) : new C2219f(stringExtra, bundleExtra)).a(this, getIntent().getStringExtra(f11008f));
        this.f11013a = false;
        if (!a5) {
            setResult(0, getIntent().putExtra(f11012j, true));
            finish();
        } else {
            c cVar = new c();
            this.f11014b = cVar;
            C2433a.b(this).c(cVar, new IntentFilter(str));
        }
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        if (Intrinsics.a(f11011i, intent.getAction())) {
            C2433a.b(this).d(new Intent(CustomTabActivity.f11002d));
            a(-1, intent);
        } else if (Intrinsics.a(CustomTabActivity.f11001c, intent.getAction())) {
            a(-1, intent);
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.f11013a) {
            a(0, null);
        }
        this.f11013a = true;
    }
}
