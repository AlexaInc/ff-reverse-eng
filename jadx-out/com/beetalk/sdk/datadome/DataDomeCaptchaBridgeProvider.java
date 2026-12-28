package com.beetalk.sdk.datadome;

/* loaded from: /home/user/ff_apk/classes.dex */
public class DataDomeCaptchaBridgeProvider extends android.content.ContentProvider {

    /* renamed from: a, reason: collision with root package name */
    private final android.content.BroadcastReceiver f13298a = new com.beetalk.sdk.datadome.DataDomeCaptchaBridgeProvider.a();

    class a extends android.content.BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(android.content.Context context, android.content.Intent intent) {
            android.content.Context applicationContext = context.getApplicationContext();
            android.content.Intent intent2 = new android.content.Intent("com.beetalk.sdk.datadome.CAPTCHA_RESULT_PROXY");
            intent2.setClass(applicationContext, com.beetalk.sdk.datadome.DataDomeCaptchaResultReceiver.class);
            intent2.setPackage(applicationContext.getPackageName());
            if (intent.getExtras() != null) {
                intent2.putExtras(intent.getExtras());
            }
            applicationContext.sendBroadcast(intent2);
        }
    }

    @Override // android.content.ContentProvider
    public int delete(android.net.Uri uri, java.lang.String str, java.lang.String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public java.lang.String getType(android.net.Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public android.net.Uri insert(android.net.Uri uri, android.content.ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        android.content.Context context = getContext();
        if (context == null) {
            return false;
        }
        if (android.os.Build.VERSION.SDK_INT >= 28) {
            android.webkit.WebView.setDataDirectorySuffix("datadome_captcha");
        }
        w0.C3355a.b(context).c(this.f13298a, new android.content.IntentFilter("co.datadome.sdk.CAPTCHA_RESULT"));
        return true;
    }

    @Override // android.content.ContentProvider
    public android.database.Cursor query(android.net.Uri uri, java.lang.String[] strArr, java.lang.String str, java.lang.String[] strArr2, java.lang.String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(android.net.Uri uri, android.content.ContentValues contentValues, java.lang.String str, java.lang.String[] strArr) {
        return 0;
    }
}
