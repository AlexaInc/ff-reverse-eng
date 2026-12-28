package com.facebook;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import w0.C2433a;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class CustomTabActivity extends Activity {

    /* renamed from: b, reason: collision with root package name */
    public static final a f11000b = new a(null);

    /* renamed from: c, reason: collision with root package name */
    public static final String f11001c = CustomTabActivity.class.getSimpleName() + ".action_customTabRedirect";

    /* renamed from: d, reason: collision with root package name */
    public static final String f11002d = CustomTabActivity.class.getSimpleName() + ".action_destroy";

    /* renamed from: a, reason: collision with root package name */
    private BroadcastReceiver f11003a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public static final class b extends BroadcastReceiver {
        b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            CustomTabActivity.this.finish();
        }
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i5, int i6, Intent intent) {
        super.onActivityResult(i5, i6, intent);
        if (i6 == 0) {
            Intent intent2 = new Intent(f11001c);
            intent2.putExtra(CustomTabMainActivity.f11009g, getIntent().getDataString());
            C2433a.b(this).d(intent2);
            b bVar = new b();
            C2433a.b(this).c(bVar, new IntentFilter(f11002d));
            this.f11003a = bVar;
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = new Intent(this, (Class<?>) CustomTabMainActivity.class);
        intent.setAction(f11001c);
        intent.putExtra(CustomTabMainActivity.f11009g, getIntent().getDataString());
        intent.addFlags(603979776);
        startActivityForResult(intent, 2);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        BroadcastReceiver broadcastReceiver = this.f11003a;
        if (broadcastReceiver != null) {
            C2433a.b(this).e(broadcastReceiver);
        }
        super.onDestroy();
    }
}
