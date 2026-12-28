package com.vk.api.sdk.ui;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class VKCaptchaActivity extends android.app.Activity {

    /* renamed from: d, reason: collision with root package name */
    public static final com.vk.api.sdk.ui.VKCaptchaActivity.a f23008d = new com.vk.api.sdk.ui.VKCaptchaActivity.a(null);

    /* renamed from: e, reason: collision with root package name */
    private static java.lang.String f23009e;

    /* renamed from: a, reason: collision with root package name */
    private android.widget.EditText f23010a;

    /* renamed from: b, reason: collision with root package name */
    private android.widget.ImageView f23011b;

    /* renamed from: c, reason: collision with root package name */
    private android.widget.ProgressBar f23012c;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void d(android.content.Context context, java.lang.String img, java.lang.Integer num, java.lang.Integer num2) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "$context");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(img, "$img");
            android.content.Intent putExtra = new android.content.Intent(context, (java.lang.Class<?>) com.vk.api.sdk.ui.VKCaptchaActivity.class).addFlags(268435456).putExtra("key_url", img).putExtra("key_height", num).putExtra("key_width", num2);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(putExtra, "Intent(context, VKCaptch…utExtra(KEY_WIDTH, width)");
            context.startActivity(putExtra);
        }

        public final java.lang.String b() {
            return com.vk.api.sdk.ui.VKCaptchaActivity.f23009e;
        }

        public final void c(final android.content.Context context, final java.lang.String img, final java.lang.Integer num, final java.lang.Integer num2) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(img, "img");
            H6.A.e(new java.lang.Runnable() { // from class: R6.f
                @Override // java.lang.Runnable
                public final void run() {
                    com.vk.api.sdk.ui.VKCaptchaActivity.a.d(context, img, num, num2);
                }
            }, 0L, 2, null);
        }

        private a() {
        }
    }

    private final void g() {
        f23009e = null;
        S6.o.f4201a.b();
        setResult(0);
        finish();
    }

    private final void h() {
        android.widget.EditText editText = this.f23010a;
        if (editText == null) {
            kotlin.jvm.internal.Intrinsics.q("input");
            editText = null;
        }
        f23009e = editText.getText().toString();
        S6.o.f4201a.b();
        finish();
    }

    private final void i(final android.graphics.Bitmap bitmap) {
        H6.A.e(new java.lang.Runnable() { // from class: R6.e
            @Override // java.lang.Runnable
            public final void run() {
                com.vk.api.sdk.ui.VKCaptchaActivity.j(com.vk.api.sdk.ui.VKCaptchaActivity.this, bitmap);
            }
        }, 0L, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(com.vk.api.sdk.ui.VKCaptchaActivity this$0, android.graphics.Bitmap bitmap) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bitmap, "$bitmap");
        android.widget.ImageView imageView = this$0.f23011b;
        android.widget.ProgressBar progressBar = null;
        if (imageView == null) {
            kotlin.jvm.internal.Intrinsics.q("image");
            imageView = null;
        }
        imageView.setImageBitmap(bitmap);
        android.widget.ProgressBar progressBar2 = this$0.f23012c;
        if (progressBar2 == null) {
            kotlin.jvm.internal.Intrinsics.q("progress");
        } else {
            progressBar = progressBar2;
        }
        progressBar.setVisibility(8);
    }

    private final float k() {
        return l("key_height", 50.0f);
    }

    private final float l(java.lang.String str, float f9) {
        int intExtra = getIntent().getIntExtra(str, -1);
        return intExtra <= 0 ? f9 : intExtra;
    }

    private final float m() {
        return l("key_width", 130.0f);
    }

    private final void n() {
        final java.lang.String stringExtra = getIntent().getStringExtra("key_url");
        if (stringExtra == null) {
            return;
        }
        H6.A.f1393a.c().submit(new java.lang.Runnable() { // from class: R6.d
            @Override // java.lang.Runnable
            public final void run() {
                com.vk.api.sdk.ui.VKCaptchaActivity.o(stringExtra, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(java.lang.String url, com.vk.api.sdk.ui.VKCaptchaActivity this$0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(url, "$url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        byte[] a9 = S6.l.f4193a.a(url);
        if (a9 != null) {
            android.graphics.Bitmap decodeByteArray = android.graphics.BitmapFactory.decodeByteArray(a9, 0, a9.length);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(decodeByteArray, "decodeByteArray(data, 0, data.size)");
            this$0.i(decodeByteArray);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(com.vk.api.sdk.ui.VKCaptchaActivity this$0, android.content.DialogInterface dialogInterface, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(com.vk.api.sdk.ui.VKCaptchaActivity this$0, android.content.DialogInterface dialogInterface, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(com.vk.api.sdk.ui.VKCaptchaActivity this$0, android.content.DialogInterface dialogInterface) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.g();
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // android.app.Activity
    protected void onCreate(android.os.Bundle bundle) {
        super.onCreate(bundle);
        overridePendingTransition(0, 0);
        setContentView(new android.widget.FrameLayout(this));
        android.widget.LinearLayout linearLayout = new android.widget.LinearLayout(this);
        S6.n nVar = S6.n.f4195a;
        int c9 = nVar.c(12);
        int m9 = (int) (m() * java.lang.Math.max(1.0f, nVar.b()));
        int k9 = (int) (k() * java.lang.Math.max(1.0f, nVar.b()));
        linearLayout.setPadding(c9, c9, c9, c9);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        android.widget.FrameLayout frameLayout = new android.widget.FrameLayout(this);
        android.widget.LinearLayout.LayoutParams layoutParams = new android.widget.LinearLayout.LayoutParams(m9, k9);
        layoutParams.bottomMargin = c9;
        frameLayout.setLayoutParams(layoutParams);
        this.f23012c = new android.widget.ProgressBar(this);
        android.widget.FrameLayout.LayoutParams layoutParams2 = new android.widget.FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        android.widget.ProgressBar progressBar = this.f23012c;
        android.widget.EditText editText = null;
        if (progressBar == null) {
            kotlin.jvm.internal.Intrinsics.q("progress");
            progressBar = null;
        }
        progressBar.setLayoutParams(layoutParams2);
        android.widget.ProgressBar progressBar2 = this.f23012c;
        if (progressBar2 == null) {
            kotlin.jvm.internal.Intrinsics.q("progress");
            progressBar2 = null;
        }
        frameLayout.addView(progressBar2);
        this.f23011b = new android.widget.ImageView(this);
        android.widget.FrameLayout.LayoutParams layoutParams3 = new android.widget.FrameLayout.LayoutParams(-1, -1);
        layoutParams3.gravity = 17;
        android.widget.ImageView imageView = this.f23011b;
        if (imageView == null) {
            kotlin.jvm.internal.Intrinsics.q("image");
            imageView = null;
        }
        imageView.setLayoutParams(layoutParams3);
        android.widget.ImageView imageView2 = this.f23011b;
        if (imageView2 == null) {
            kotlin.jvm.internal.Intrinsics.q("image");
            imageView2 = null;
        }
        frameLayout.addView(imageView2);
        linearLayout.addView(frameLayout);
        android.widget.EditText editText2 = new android.widget.EditText(this);
        this.f23010a = editText2;
        editText2.setInputType(176);
        android.widget.EditText editText3 = this.f23010a;
        if (editText3 == null) {
            kotlin.jvm.internal.Intrinsics.q("input");
            editText3 = null;
        }
        editText3.setSingleLine(true);
        android.widget.LinearLayout.LayoutParams layoutParams4 = new android.widget.LinearLayout.LayoutParams(m9, -2);
        android.widget.EditText editText4 = this.f23010a;
        if (editText4 == null) {
            kotlin.jvm.internal.Intrinsics.q("input");
            editText4 = null;
        }
        editText4.setLayoutParams(layoutParams4);
        android.view.View view = this.f23010a;
        if (view == null) {
            kotlin.jvm.internal.Intrinsics.q("input");
            view = null;
        }
        linearLayout.addView(view);
        new android.app.AlertDialog.Builder(this, 5).setView(linearLayout).setTitle(H6.d.f1403a).setPositiveButton(android.R.string.ok, new android.content.DialogInterface.OnClickListener() { // from class: R6.a
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(android.content.DialogInterface dialogInterface, int i9) {
                com.vk.api.sdk.ui.VKCaptchaActivity.p(com.vk.api.sdk.ui.VKCaptchaActivity.this, dialogInterface, i9);
            }
        }).setNegativeButton(android.R.string.cancel, new android.content.DialogInterface.OnClickListener() { // from class: R6.b
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(android.content.DialogInterface dialogInterface, int i9) {
                com.vk.api.sdk.ui.VKCaptchaActivity.q(com.vk.api.sdk.ui.VKCaptchaActivity.this, dialogInterface, i9);
            }
        }).setOnCancelListener(new android.content.DialogInterface.OnCancelListener() { // from class: R6.c
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(android.content.DialogInterface dialogInterface) {
                com.vk.api.sdk.ui.VKCaptchaActivity.r(com.vk.api.sdk.ui.VKCaptchaActivity.this, dialogInterface);
            }
        }).show();
        android.widget.EditText editText5 = this.f23010a;
        if (editText5 == null) {
            kotlin.jvm.internal.Intrinsics.q("input");
        } else {
            editText = editText5;
        }
        editText.requestFocus();
        n();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        S6.o.f4201a.b();
        super.onDestroy();
    }
}
