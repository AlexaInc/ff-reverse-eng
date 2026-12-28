package com.beetalk.sdk.cache;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import com.beetalk.sdk.X;
import com.beetalk.sdk.helper.C0713k;
import com.beetalk.sdk.helper.t;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class g extends l {

    /* renamed from: b, reason: collision with root package name */
    private static volatile g f10176b;

    /* renamed from: a, reason: collision with root package name */
    private final k f10177a;

    private g(Context context) {
        this.f10177a = new k(context.getApplicationContext(), "com.garena.msdk.persist.fallback");
    }

    private Map A(String str) {
        HashMap hashMap = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(str).getJSONObject("guest_account_info");
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                hashMap.put(next, jSONObject.getString(next));
            }
        } catch (JSONException e5) {
            C0713k.b(e5);
        }
        return hashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x001d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void B(java.util.Map r12, java.util.Map r13) {
        /*
            r11 = this;
            java.lang.String r0 = r11.g()
            java.lang.Object r1 = r13.get(r0)
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r12.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            r2 = 0
            if (r1 == 0) goto L1a
            long r4 = java.lang.Long.parseLong(r1)     // Catch: java.lang.Throwable -> L19
            goto L1b
        L19:
        L1a:
            r4 = r2
        L1b:
            if (r0 == 0) goto L21
            long r2 = java.lang.Long.parseLong(r0)     // Catch: java.lang.Throwable -> L21
        L21:
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            java.util.Set r7 = r13.entrySet()
            java.util.Iterator r7 = r7.iterator()
        L38:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L6d
            java.lang.Object r8 = r7.next()
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8
            if (r8 == 0) goto L38
            java.lang.Object r9 = r8.getKey()
            if (r9 == 0) goto L38
            java.lang.Object r9 = r8.getValue()
            if (r9 != 0) goto L53
            goto L38
        L53:
            java.lang.Object r9 = r8.getKey()
            boolean r9 = r12.containsKey(r9)
            if (r9 != 0) goto L38
            java.lang.Object r9 = r8.getKey()
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r8 = r8.getValue()
            java.lang.String r8 = (java.lang.String) r8
            r6.put(r9, r8)
            goto L38
        L6d:
            java.util.Set r7 = r12.entrySet()
            java.util.Iterator r7 = r7.iterator()
        L75:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto Ld2
            java.lang.Object r8 = r7.next()
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8
            if (r8 == 0) goto L75
            java.lang.Object r9 = r8.getKey()
            if (r9 == 0) goto L75
            java.lang.Object r9 = r8.getValue()
            if (r9 != 0) goto L90
            goto L75
        L90:
            java.lang.Object r9 = r8.getKey()
            boolean r9 = r13.containsKey(r9)
            if (r9 != 0) goto Laa
            java.lang.Object r9 = r8.getKey()
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r8 = r8.getValue()
            java.lang.String r8 = (java.lang.String) r8
            r1.put(r9, r8)
            goto L75
        Laa:
            java.lang.Object r9 = r8.getValue()
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r10 = r8.getKey()
            java.lang.Object r10 = r13.get(r10)
            boolean r9 = r9.equals(r10)
            if (r9 != 0) goto L75
            java.lang.Object r9 = r8.getKey()
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r8 = r8.getKey()
            java.lang.Object r8 = r13.get(r8)
            java.lang.String r8 = (java.lang.String) r8
            r0.put(r9, r8)
            goto L75
        Ld2:
            r12.putAll(r6)
            int r13 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r13 <= 0) goto Lf7
            boolean r13 = r0.isEmpty()
            if (r13 == 0) goto Le5
            boolean r13 = r6.isEmpty()
            if (r13 != 0) goto Led
        Le5:
            r12.putAll(r0)
            com.beetalk.sdk.cache.k r13 = r11.f10177a
            r13.o(r12)
        Led:
            boolean r13 = r1.isEmpty()
            if (r13 != 0) goto L111
            r11.y(r12)
            goto L111
        Lf7:
            boolean r13 = r0.isEmpty()
            if (r13 == 0) goto L103
            boolean r13 = r1.isEmpty()
            if (r13 != 0) goto L106
        L103:
            r11.y(r12)
        L106:
            boolean r13 = r6.isEmpty()
            if (r13 != 0) goto L111
            com.beetalk.sdk.cache.k r13 = r11.f10177a
            r13.o(r12)
        L111:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.beetalk.sdk.cache.g.B(java.util.Map, java.util.Map):void");
    }

    private String q() {
        return Environment.getExternalStorageDirectory().getAbsolutePath() + "/com.garena.msdk";
    }

    private String r() {
        int f5 = t.f(X.M());
        if (f5 == -1 || f5 == 100006) {
            return "guest.dat";
        }
        return "guest" + t.f(X.M()) + ".dat";
    }

    public static g s(Context context) {
        if (f10176b == null) {
            synchronized (g.class) {
                try {
                    if (f10176b == null) {
                        f10176b = new g(context);
                    }
                } finally {
                }
            }
        }
        return f10176b;
    }

    private boolean t() {
        return Build.VERSION.SDK_INT >= 23;
    }

    private boolean u() {
        return Build.VERSION.SDK_INT >= 30;
    }

    private boolean v() {
        int checkSelfPermission;
        if (u()) {
            return false;
        }
        if (!t()) {
            return true;
        }
        Context M5 = X.M();
        if (M5 != null) {
            checkSelfPermission = M5.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE");
            if (checkSelfPermission == 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0043: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]) (LINE:68), block:B:37:0x0043 */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ae A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.util.Map w() {
        /*
            r8 = this;
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.io.File r1 = new java.io.File
            java.lang.String r2 = r8.q()
            r1.<init>(r2)
            boolean r2 = r1.exists()
            if (r2 != 0) goto L16
            goto Lab
        L16:
            java.io.File r2 = new java.io.File
            java.lang.String r3 = r8.r()
            r2.<init>(r1, r3)
            boolean r1 = r2.exists()
            if (r1 != 0) goto L27
            goto Lab
        L27:
            r1 = 0
            r3 = 0
            java.io.BufferedReader r4 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L83 java.io.FileNotFoundException -> L85
            java.io.FileReader r5 = new java.io.FileReader     // Catch: java.lang.Throwable -> L83 java.io.FileNotFoundException -> L85
            r5.<init>(r2)     // Catch: java.lang.Throwable -> L83 java.io.FileNotFoundException -> L85
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L83 java.io.FileNotFoundException -> L85
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45
            r5.<init>()     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45
        L38:
            java.lang.String r6 = r4.readLine()     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45
            if (r6 == 0) goto L47
            r5.append(r6)     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45
            goto L38
        L42:
            r0 = move-exception
            r3 = r4
            goto Lac
        L45:
            r5 = move-exception
            goto L5b
        L47:
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45
            java.util.Map r5 = r8.A(r5)     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45
            r0.putAll(r5)     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45
            r4.close()     // Catch: java.io.IOException -> L56
            return r0
        L56:
            r1 = move-exception
            r1.printStackTrace()
            goto Lab
        L5b:
            r5.printStackTrace()     // Catch: java.lang.Throwable -> L42 java.io.FileNotFoundException -> L81
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L42 java.io.FileNotFoundException -> L81
            r5.<init>()     // Catch: java.lang.Throwable -> L42 java.io.FileNotFoundException -> L81
            java.lang.String r6 = "read failed from file: "
            r5.append(r6)     // Catch: java.lang.Throwable -> L42 java.io.FileNotFoundException -> L81
            java.lang.String r6 = r2.getAbsolutePath()     // Catch: java.lang.Throwable -> L42 java.io.FileNotFoundException -> L81
            r5.append(r6)     // Catch: java.lang.Throwable -> L42 java.io.FileNotFoundException -> L81
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L42 java.io.FileNotFoundException -> L81
            java.lang.Object[] r6 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L42 java.io.FileNotFoundException -> L81
            com.beetalk.sdk.helper.C0713k.c(r5, r6)     // Catch: java.lang.Throwable -> L42 java.io.FileNotFoundException -> L81
            r4.close()     // Catch: java.io.IOException -> L7c
            goto L80
        L7c:
            r0 = move-exception
            r0.printStackTrace()
        L80:
            return r3
        L81:
            r3 = move-exception
            goto L89
        L83:
            r0 = move-exception
            goto Lac
        L85:
            r4 = move-exception
            r7 = r4
            r4 = r3
            r3 = r7
        L89:
            r3.printStackTrace()     // Catch: java.lang.Throwable -> L42
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L42
            r3.<init>()     // Catch: java.lang.Throwable -> L42
            java.lang.String r5 = "fail to read from file: "
            r3.append(r5)     // Catch: java.lang.Throwable -> L42
            java.lang.String r2 = r2.getAbsolutePath()     // Catch: java.lang.Throwable -> L42
            r3.append(r2)     // Catch: java.lang.Throwable -> L42
            java.lang.String r2 = r3.toString()     // Catch: java.lang.Throwable -> L42
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L42
            com.beetalk.sdk.helper.C0713k.c(r2, r1)     // Catch: java.lang.Throwable -> L42
            if (r4 == 0) goto Lab
            r4.close()     // Catch: java.io.IOException -> L56
        Lab:
            return r0
        Lac:
            if (r3 == 0) goto Lb6
            r3.close()     // Catch: java.io.IOException -> Lb2
            goto Lb6
        Lb2:
            r1 = move-exception
            r1.printStackTrace()
        Lb6:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.beetalk.sdk.cache.g.w():java.util.Map");
    }

    private String x(Map map) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("guest_account_info", new JSONObject(map));
        } catch (JSONException e5) {
            C0713k.b(e5);
        }
        return jSONObject.toString();
    }

    private void y(Map map) {
        z(x(map));
    }

    private void z(String str) {
        File file = new File(q());
        if (!file.exists() && !file.mkdir()) {
            C0713k.c("can't create dir: " + file.getAbsolutePath(), new Object[0]);
            return;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(file, r()));
            PrintWriter printWriter = new PrintWriter(fileOutputStream);
            printWriter.write(str);
            printWriter.flush();
            printWriter.close();
            fileOutputStream.close();
        } catch (FileNotFoundException e5) {
            e5.printStackTrace();
            C0713k.c("******* File not found. Did you add a WRITE_EXTERNAL_STORAGE permission to the   manifest?", new Object[0]);
        } catch (IOException e6) {
            e6.printStackTrace();
        }
    }

    @Override // com.beetalk.sdk.cache.l
    public Map i() {
        Map i5 = this.f10177a.i();
        if (v()) {
            B(i5, w());
        }
        return i5;
    }

    @Override // com.beetalk.sdk.cache.l
    public void m(String str) {
        this.f10177a.m(str);
        if (v()) {
            Map w5 = w();
            if (w5.remove(str) != null) {
                y(w5);
            }
        }
    }

    @Override // com.beetalk.sdk.cache.l
    public void o(Map map) {
        this.f10177a.o(map);
        if (!v()) {
            C0713k.a("external storage not accessible, save in internal storage only", new Object[0]);
            return;
        }
        HashMap hashMap = (HashMap) i();
        for (String str : map.keySet()) {
            hashMap.put(str, (String) map.get(str));
        }
        y(hashMap);
    }

    public String p() {
        if (!v()) {
            return super.b();
        }
        Map i5 = this.f10177a.i();
        Map w5 = w();
        if (w5 == null) {
            return super.b();
        }
        String g5 = g();
        String d5 = d();
        String str = (String) w5.get(g5);
        String str2 = (String) i5.get(g5);
        String str3 = (String) w5.get(d5);
        String str4 = (String) i5.get(d5);
        if ((TextUtils.isEmpty(str2) || V.b.a(str2, str)) && (TextUtils.isEmpty(str4) || V.b.a(str4, str3))) {
            return super.b();
        }
        this.f10177a.m(g5);
        this.f10177a.m(d5);
        return str2;
    }
}
