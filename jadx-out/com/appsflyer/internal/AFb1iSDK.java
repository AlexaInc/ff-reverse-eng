package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFb1iSDK extends com.appsflyer.internal.AFb1vSDK<java.lang.String> {
    public AFb1iSDK(android.content.Context context, java.util.concurrent.Executor executor) {
        super(context, executor, "com.facebook.katana.provider.AttributionIdProvider", "E3F9E1E0CF99D0E56A055BA65E241B3399F7CEA524326B0CDD6EC1327ED0FDC1");
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.appsflyer.internal.AFb1vSDK
    /* renamed from: AFAdRevenueData, reason: merged with bridge method [inline-methods] */
    public java.lang.String getCurrencyIso4217Code() {
        android.database.Cursor cursor = null;
        try {
            android.content.ContentResolver contentResolver = this.getCurrencyIso4217Code.getContentResolver();
            java.lang.StringBuilder sb = new java.lang.StringBuilder("content://");
            sb.append(this.getRevenue);
            android.database.Cursor query = contentResolver.query(android.net.Uri.parse(sb.toString()), new java.lang.String[]{"aid"}, null, null, null);
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        java.lang.String string = query.getString(query.getColumnIndexOrThrow("aid"));
                        query.close();
                        return string;
                    }
                } catch (java.lang.Throwable th) {
                    th = th;
                    cursor = query;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            if (query != null) {
                query.close();
            }
            return null;
        } catch (java.lang.Throwable th2) {
            th = th2;
        }
    }

    public final java.lang.String getMonetizationNetwork() {
        this.getMediationNetwork.execute(this.getMonetizationNetwork);
        return (java.lang.String) super.getRevenue();
    }

    @Override // com.appsflyer.internal.AFb1vSDK
    public final /* synthetic */ java.lang.String getRevenue() {
        this.getMediationNetwork.execute(this.getMonetizationNetwork);
        return (java.lang.String) super.getRevenue();
    }
}
