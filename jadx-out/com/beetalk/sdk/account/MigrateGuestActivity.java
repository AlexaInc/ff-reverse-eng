package com.beetalk.sdk.account;

/* loaded from: /home/user/ff_apk/classes.dex */
public class MigrateGuestActivity extends android.app.Activity {

    /* renamed from: a, reason: collision with root package name */
    private int f13217a = 0;

    class a implements c1.g {
        a() {
        }

        @Override // c1.g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public java.lang.Void a(c1.i iVar) {
            com.beetalk.sdk.account.MigrateGuestActivity.this.finish();
            return null;
        }
    }

    class b implements java.util.concurrent.Callable<java.lang.Void> {
        b() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public java.lang.Void call() {
            com.beetalk.sdk.account.MigrateGuestActivity.this.p();
            return null;
        }
    }

    class c implements c1.g {
        c() {
        }

        @Override // c1.g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public java.lang.Void a(c1.i iVar) {
            com.beetalk.sdk.account.MigrateGuestActivity.this.finish();
            return null;
        }
    }

    class d implements java.util.concurrent.Callable<java.lang.Void> {
        d() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public java.lang.Void call() {
            com.beetalk.sdk.account.MigrateGuestActivity.this.p();
            return null;
        }
    }

    private boolean b(java.lang.String str) {
        if (str == null) {
            str = android.net.Uri.parse("content://com.android.externalstorage.documents/document/primary:com.garena.msdk").toString();
        }
        com.beetalk.sdk.helper.C1073k.a("checkSAFPermission: guest: " + str, new java.lang.Object[0]);
        for (android.content.UriPermission uriPermission : getContentResolver().getPersistedUriPermissions()) {
            com.beetalk.sdk.helper.C1073k.a("checkSAFPermission: " + uriPermission.getUri().toString(), new java.lang.Object[0]);
            if (uriPermission.getUri().toString().equals(str) && uriPermission.isReadPermission() && uriPermission.isWritePermission()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0059 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c4 A[Catch: all -> 0x00c8, Exception -> 0x00cc, IOException -> 0x00ce, LOOP:1: B:36:0x00be->B:38:0x00c4, LOOP_END, TryCatch #19 {Exception -> 0x00cc, blocks: (B:35:0x00b9, B:36:0x00be, B:38:0x00c4, B:40:0x00d0, B:162:0x00d5), top: B:34:0x00b9 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d0 A[EDGE_INSN: B:39:0x00d0->B:40:0x00d0 BREAK  A[LOOP:1: B:36:0x00be->B:38:0x00c4], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0159 A[Catch: all -> 0x024c, TryCatch #24 {all -> 0x024c, blocks: (B:48:0x013f, B:50:0x0159, B:54:0x0161, B:134:0x024e), top: B:47:0x013f }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v0, types: [k0.a] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v20, types: [android.os.ParcelFileDescriptor] */
    /* JADX WARN: Type inference failed for: r0v3, types: [android.os.ParcelFileDescriptor] */
    /* JADX WARN: Type inference failed for: r10v0, types: [android.content.Context, com.beetalk.sdk.account.MigrateGuestActivity] */
    /* JADX WARN: Type inference failed for: r3v0, types: [k0.a[]] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [android.os.ParcelFileDescriptor] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16, types: [android.os.ParcelFileDescriptor] */
    /* JADX WARN: Type inference failed for: r3v17, types: [android.content.ContentResolver] */
    /* JADX WARN: Type inference failed for: r3v18, types: [android.os.ParcelFileDescriptor] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v23, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v26, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.CharSequence, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v10, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [k0.a] */
    /* JADX WARN: Type inference failed for: r8v4, types: [k0.a] */
    /* JADX WARN: Type inference failed for: r8v5, types: [k0.a] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:123:0x01fa -> B:78:0x0231). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void c(android.net.Uri r11) {
        /*
            Method dump skipped, instructions count: 650
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.beetalk.sdk.account.MigrateGuestActivity.c(android.net.Uri):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0131 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0134 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void d(android.net.Uri r13) {
        /*
            Method dump skipped, instructions count: 329
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.beetalk.sdk.account.MigrateGuestActivity.d(android.net.Uri):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0263 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:179:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0259 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v12, types: [android.content.ContentResolver] */
    /* JADX WARN: Type inference failed for: r4v10, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12, types: [java.io.BufferedWriter, java.io.Writer] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void e(android.net.Uri r11) {
        /*
            Method dump skipped, instructions count: 620
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.beetalk.sdk.account.MigrateGuestActivity.e(android.net.Uri):void");
    }

    private java.lang.String f() {
        int f9 = com.beetalk.sdk.helper.t.f(com.beetalk.sdk.X.M());
        if (f9 == -1 || f9 == 100006) {
            return "guest.dat";
        }
        return "guest" + com.beetalk.sdk.helper.t.f(com.beetalk.sdk.X.M()) + ".dat";
    }

    private java.lang.String g() {
        return getPreferences(0).getString("last_guest_uri", null);
    }

    public static android.content.Intent h() {
        android.content.Intent intent = new android.content.Intent("android.intent.action.OPEN_DOCUMENT_TREE");
        intent.putExtra("android.provider.extra.INITIAL_URI", android.net.Uri.parse("content://com.android.externalstorage.documents/document/primary:com.garena.msdk"));
        return intent;
    }

    private java.lang.String i(java.util.Map map) {
        org.json.JSONObject jSONObject = new org.json.JSONObject();
        try {
            jSONObject.put("guest_account_info", new org.json.JSONObject(map));
        } catch (org.json.JSONException e9) {
            com.beetalk.sdk.helper.C1073k.b(e9);
        }
        return jSONObject.toString();
    }

    private void j() {
        try {
            startActivityForResult(h(), com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF);
        } catch (android.content.ActivityNotFoundException e9) {
            m("request: " + e9.getMessage());
            finish();
        }
    }

    private void k(int i9) {
        l(i9, null);
    }

    private void l(int i9, java.lang.String str) {
        android.content.Intent intent = new android.content.Intent();
        intent.putExtra("KEY_SAF_PERMISSION_RET", i9);
        if (!android.text.TextUtils.isEmpty(str)) {
            intent.putExtra("KEY_SAF_REQ_URI", str);
        }
        com.beetalk.sdk.helper.C1073k.a("@MigrateGuestActivity.setActivityResult: " + i9, new java.lang.Object[0]);
        setResult(-1, intent);
    }

    private void m(java.lang.String str) {
        android.content.Intent intent = new android.content.Intent();
        intent.putExtra("KEY_SAF_PERMISSION_RET", 3);
        if (!android.text.TextUtils.isEmpty(str)) {
            intent.putExtra("KEY_SAF_EXCEPTION", str);
        }
        com.beetalk.sdk.helper.C1073k.a("@MigrateGuestActivity.setExceptionResult: " + str, new java.lang.Object[0]);
        setResult(-1, intent);
    }

    private void n(java.lang.String str) {
        getPreferences(0).edit().putString("last_guest_uri", str).commit();
    }

    private java.util.Map o(java.lang.String str) {
        java.util.HashMap hashMap = new java.util.HashMap();
        if (str != null && str.length() > 0) {
            try {
                org.json.JSONObject jSONObject = new org.json.JSONObject(str).getJSONObject("guest_account_info");
                java.util.Iterator<java.lang.String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    java.lang.String next = keys.next();
                    hashMap.put(next, jSONObject.getString(next));
                }
            } catch (org.json.JSONException e9) {
                com.beetalk.sdk.helper.C1073k.b(e9);
            }
        }
        return hashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p() {
        android.net.Uri parse = android.net.Uri.parse(g());
        com.beetalk.sdk.helper.C1073k.a("workWithPermission: " + parse.toString(), new java.lang.Object[0]);
        int i9 = this.f13217a;
        if (i9 == 1001) {
            d(parse);
            return;
        }
        if (i9 == 2001 || i9 == 3001) {
            c(parse);
        } else {
            if (i9 != 4001) {
                return;
            }
            e(parse);
        }
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i9, int i10, android.content.Intent intent) {
        super.onActivityResult(i9, i10, intent);
        if (1000 != i9 || i10 != -1 || intent == null) {
            com.beetalk.sdk.helper.C1073k.c("onActivityResult do not grant SAF permission from user", new java.lang.Object[0]);
            k(2);
            finish();
            return;
        }
        android.net.Uri data = intent.getData();
        if (data == null) {
            com.beetalk.sdk.helper.C1073k.c("treeUri is null", new java.lang.Object[0]);
            k(2);
            finish();
            return;
        }
        getContentResolver().takePersistableUriPermission(data, (intent.getFlags() & 1) | 2);
        if (b(data.toString())) {
            n(data.toString());
            c1.i.f(new com.beetalk.sdk.account.MigrateGuestActivity.d()).l(new com.beetalk.sdk.account.MigrateGuestActivity.c(), c1.i.f12277k);
            return;
        }
        com.beetalk.sdk.helper.C1073k.c("onActivityResult take persistable permission failed: " + data, new java.lang.Object[0]);
        k(2);
        finish();
    }

    @Override // android.app.Activity
    protected void onCreate(android.os.Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null && bundle.containsKey("RequestCode")) {
            this.f13217a = bundle.getInt("RequestCode");
            return;
        }
        android.content.Intent intent = getIntent();
        if (intent != null) {
            this.f13217a = intent.getIntExtra("RequestCode", 0);
        }
        if (this.f13217a == 0) {
            m("onCreate no intent");
            finish();
        } else {
            if (b(g())) {
                c1.i.f(new com.beetalk.sdk.account.MigrateGuestActivity.b()).l(new com.beetalk.sdk.account.MigrateGuestActivity.a(), c1.i.f12277k);
                return;
            }
            int i9 = this.f13217a;
            if (i9 != 3001 && i9 != 4001) {
                j();
            } else {
                k(2);
                finish();
            }
        }
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(android.os.Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (bundle != null) {
            bundle.putInt("RequestCode", this.f13217a);
        }
    }
}
