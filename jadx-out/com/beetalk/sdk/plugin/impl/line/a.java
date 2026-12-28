package com.beetalk.sdk.plugin.impl.line;

/* loaded from: /home/user/ff_apk/classes.dex */
public class a extends com.beetalk.sdk.plugin.a<o1.C3036a, com.beetalk.sdk.plugin.f> {

    /* renamed from: com.beetalk.sdk.plugin.impl.line.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C0227a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f13623a;

        static {
            int[] iArr = new int[o1.C3036a.b.values().length];
            f13623a = iArr;
            try {
                iArr[o1.C3036a.b.TEXT_LINK.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                f13623a[o1.C3036a.b.IMAGE.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                f13623a[o1.C3036a.b.VIDEO.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
        }
    }

    @Override // com.beetalk.sdk.plugin.a
    public boolean a() {
        return false;
    }

    @Override // com.beetalk.sdk.plugin.a
    public java.lang.String d() {
        return "line.share";
    }

    @Override // com.beetalk.sdk.plugin.a
    public java.lang.Integer e() {
        return null;
    }

    @Override // com.beetalk.sdk.plugin.a
    public boolean f(android.app.Activity activity, int i9, android.content.Intent intent) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.beetalk.sdk.plugin.a
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public void b(android.app.Activity activity, o1.C3036a c3036a) {
        if (c3036a == null) {
            g(activity, com.garena.pay.android.l.ERROR_IN_PARAMS.b().intValue());
            return;
        }
        android.content.Intent intent = new android.content.Intent();
        intent.setAction("android.intent.action.SEND");
        intent.setPackage("jp.naver.line.android");
        int i9 = com.beetalk.sdk.plugin.impl.line.a.C0227a.f13623a[c3036a.f29719a.ordinal()];
        if (i9 == 1) {
            intent.setType("text/plain");
            java.lang.String str = "";
            if (!android.text.TextUtils.isEmpty(c3036a.f29720b)) {
                str = "" + c3036a.f29720b;
            }
            if (!android.text.TextUtils.isEmpty(c3036a.f29721c)) {
                str = str + "\n" + c3036a.f29721c;
            }
            intent.putExtra("android.intent.extra.TEXT", str);
        } else if (i9 == 2) {
            intent.setType("image/*");
            android.net.Uri b9 = com.beetalk.sdk.helper.s.b(activity, new java.io.File(c3036a.f29722d));
            if (b9 == null) {
                g(activity, com.garena.pay.android.l.ERROR_IN_PARAMS.b().intValue());
                return;
            }
            intent.putExtra("android.intent.extra.STREAM", b9);
        } else if (i9 == 3) {
            intent.setType("video/*");
            android.net.Uri b10 = com.beetalk.sdk.helper.s.b(activity, new java.io.File(c3036a.f29723e));
            if (b10 == null) {
                g(activity, com.garena.pay.android.l.ERROR_IN_PARAMS.b().intValue());
                return;
            }
            intent.putExtra("android.intent.extra.STREAM", b10);
        }
        try {
            activity.startActivity(intent);
            g(activity, com.garena.pay.android.l.SUCCESS.b().intValue());
        } catch (android.content.ActivityNotFoundException e9) {
            com.beetalk.sdk.helper.C1073k.b(e9);
            com.beetalk.sdk.helper.C1073k.a("line not installed", new java.lang.Object[0]);
            g(activity, com.garena.pay.android.l.APP_NOT_INSTALLED.b().intValue());
        }
    }
}
