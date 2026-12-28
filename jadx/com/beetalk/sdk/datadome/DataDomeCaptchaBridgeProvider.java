package com.beetalk.sdk.datadome;

import android.content.BroadcastReceiver;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.webkit.WebView;
import w0.C2433a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class DataDomeCaptchaBridgeProvider extends ContentProvider {

    /* renamed from: a, reason: collision with root package name */
    private final BroadcastReceiver f10215a = new a();

    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Context applicationContext = context.getApplicationContext();
            Intent intent2 = new Intent("com.beetalk.sdk.datadome.CAPTCHA_RESULT_PROXY");
            intent2.setClass(applicationContext, DataDomeCaptchaResultReceiver.class);
            intent2.setPackage(applicationContext.getPackageName());
            if (intent.getExtras() != null) {
                intent2.putExtras(intent.getExtras());
            }
            applicationContext.sendBroadcast(intent2);
        }
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        Context context = getContext();
        if (context == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            WebView.setDataDirectorySuffix("datadome_captcha");
        }
        C2433a.b(context).c(this.f10215a, new IntentFilter("co.datadome.sdk.CAPTCHA_RESULT"));
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
