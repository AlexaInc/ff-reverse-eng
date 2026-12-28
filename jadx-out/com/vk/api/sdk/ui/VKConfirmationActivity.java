package com.vk.api.sdk.ui;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class VKConfirmationActivity extends android.app.Activity {

    /* renamed from: a, reason: collision with root package name */
    public static final com.vk.api.sdk.ui.VKConfirmationActivity.a f23013a = new com.vk.api.sdk.ui.VKConfirmationActivity.a(null);

    /* renamed from: b, reason: collision with root package name */
    private static boolean f23014b;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e(android.content.Context context, java.lang.String message) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "$context");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, "$message");
            android.content.Intent putExtra = new android.content.Intent(context, (java.lang.Class<?>) com.vk.api.sdk.ui.VKConfirmationActivity.class).addFlags(268435456).putExtra("key_message", message);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(putExtra, "Intent(context, VKConfir…tra(KEY_MESSAGE, message)");
            context.startActivity(putExtra);
        }

        public final boolean b() {
            return com.vk.api.sdk.ui.VKConfirmationActivity.f23014b;
        }

        public final void c(boolean z9) {
            com.vk.api.sdk.ui.VKConfirmationActivity.f23014b = z9;
        }

        public final void d(final android.content.Context context, final java.lang.String message) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, "message");
            H6.A.e(new java.lang.Runnable() { // from class: R6.j
                @Override // java.lang.Runnable
                public final void run() {
                    com.vk.api.sdk.ui.VKConfirmationActivity.a.e(context, message);
                }
            }, 0L, 2, null);
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(com.vk.api.sdk.ui.VKConfirmationActivity this$0, android.content.DialogInterface dialogInterface, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        f23014b = true;
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(com.vk.api.sdk.ui.VKConfirmationActivity this$0, android.content.DialogInterface dialogInterface, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        f23014b = false;
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(com.vk.api.sdk.ui.VKConfirmationActivity this$0, android.content.DialogInterface dialogInterface) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        f23014b = false;
        this$0.finish();
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        S6.o.f4201a.b();
        overridePendingTransition(0, 0);
    }

    @Override // android.app.Activity
    protected void onCreate(android.os.Bundle bundle) {
        super.onCreate(bundle);
        overridePendingTransition(0, 0);
        setContentView(new android.widget.FrameLayout(this));
        new android.app.AlertDialog.Builder(this, 5).setTitle(H6.d.f1404b).setMessage(getIntent().getStringExtra("key_message")).setPositiveButton(android.R.string.ok, new android.content.DialogInterface.OnClickListener() { // from class: R6.g
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(android.content.DialogInterface dialogInterface, int i9) {
                com.vk.api.sdk.ui.VKConfirmationActivity.f(com.vk.api.sdk.ui.VKConfirmationActivity.this, dialogInterface, i9);
            }
        }).setNegativeButton(android.R.string.cancel, new android.content.DialogInterface.OnClickListener() { // from class: R6.h
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(android.content.DialogInterface dialogInterface, int i9) {
                com.vk.api.sdk.ui.VKConfirmationActivity.g(com.vk.api.sdk.ui.VKConfirmationActivity.this, dialogInterface, i9);
            }
        }).setOnCancelListener(new android.content.DialogInterface.OnCancelListener() { // from class: R6.i
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(android.content.DialogInterface dialogInterface) {
                com.vk.api.sdk.ui.VKConfirmationActivity.h(com.vk.api.sdk.ui.VKConfirmationActivity.this, dialogInterface);
            }
        }).show();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        S6.o.f4201a.b();
    }
}
