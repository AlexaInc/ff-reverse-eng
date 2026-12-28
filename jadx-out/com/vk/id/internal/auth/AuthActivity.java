package com.vk.id.internal.auth;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class AuthActivity extends android.app.Activity {
    private android.content.Intent authIntent;
    private boolean authWasStarted;

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.internal.auth.AuthActivity$callback$1 callback;
    private androidx.browser.customtabs.e customTabsServiceConnection;
    private androidx.browser.customtabs.f customTabsSession;
    private boolean isWaitingForAuthResult;

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.logger.InternalVKIDLogger logger;
    private boolean shouldReportCustomTabsPerformance;

    @org.jetbrains.annotations.NotNull
    public static final com.vk.id.internal.auth.AuthActivity.Companion Companion = new com.vk.id.internal.auth.AuthActivity.Companion(null);
    public static final int $stable = 8;

    @kotlin.Metadata
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @org.jetbrains.annotations.NotNull
        public final android.content.Intent createRedirectUriHandlingIntent$vkid_release(@org.jetbrains.annotations.NotNull android.content.Context context, @org.jetbrains.annotations.NotNull android.net.Uri responseUri) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(responseUri, "responseUri");
            android.content.Intent intent = new android.content.Intent(context, (java.lang.Class<?>) com.vk.id.internal.auth.AuthActivity.class);
            intent.setData(responseUri);
            intent.addFlags(0);
            return intent;
        }

        public final void startForAuth$vkid_release(@org.jetbrains.annotations.NotNull android.content.Context context, @org.jetbrains.annotations.NotNull android.content.Intent authIntent) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(authIntent, "authIntent");
            android.content.Intent putExtra = new android.content.Intent(context, (java.lang.Class<?>) com.vk.id.internal.auth.AuthActivity.class).putExtra("KEY_AUTH_INTENT", authIntent).putExtra("KEY_START_AUTH", true);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(putExtra, "putExtra(...)");
            com.vk.id.internal.auth.web.ContextUtils.INSTANCE.addNewTaskFlag(putExtra, context);
            putExtra.addFlags(65536);
            context.startActivity(putExtra);
        }

        private Companion() {
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.vk.id.internal.auth.AuthActivity$callback$1] */
    public AuthActivity() {
        com.vk.id.logger.InternalVKIDLog internalVKIDLog = com.vk.id.logger.InternalVKIDLog.INSTANCE;
        java.lang.String simpleName = com.vk.id.internal.auth.AuthActivity.class.getSimpleName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        this.logger = internalVKIDLog.createLoggerForTag(simpleName);
        this.shouldReportCustomTabsPerformance = true;
        this.callback = new androidx.browser.customtabs.b() { // from class: com.vk.id.internal.auth.AuthActivity$callback$1
            @Override // androidx.browser.customtabs.b
            public void onNavigationEvent(int i9, android.os.Bundle bundle) {
                boolean z9;
                super.onNavigationEvent(i9, bundle);
                if (i9 == 2) {
                    z9 = com.vk.id.internal.auth.AuthActivity.this.shouldReportCustomTabsPerformance;
                    if (z9) {
                        com.vk.id.VKID.Companion.getInstance().getPerformanceTracker$vkid_release().endTracking("CustomTabsAuth");
                        com.vk.id.internal.auth.AuthActivity.this.shouldReportCustomTabsPerformance = false;
                    }
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit finish$lambda$12(java.lang.Throwable it) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(it, "it");
        return kotlin.Unit.f27331a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit finish$lambda$13(com.vk.id.internal.auth.AuthActivity authActivity) {
        authActivity.setResult(-1);
        authActivity.overridePendingTransition(0, 0);
        return kotlin.Unit.f27331a;
    }

    private final com.vk.id.internal.auth.AuthResult handlePayload(android.net.Uri uri) {
        java.lang.String queryParameter = uri.getQueryParameter("code");
        java.lang.String queryParameter2 = uri.getQueryParameter("state");
        java.lang.String queryParameter3 = uri.getQueryParameter("device_id");
        com.vk.id.internal.auth.AuthResult.OAuth oAuth = null;
        if (queryParameter3 == null) {
            return new com.vk.id.internal.auth.AuthResult.AuthActiviyResultFailed("No device id", null);
        }
        if (queryParameter != null && queryParameter2 != null) {
            oAuth = new com.vk.id.internal.auth.AuthResult.OAuth(queryParameter, queryParameter2);
        }
        return new com.vk.id.internal.auth.AuthResult.Success(oAuth, queryParameter3);
    }

    private final boolean handleStartAuth(android.content.Intent intent) {
        android.content.Intent intent2;
        java.lang.Object parcelableExtra;
        if (android.os.Build.VERSION.SDK_INT >= 33) {
            parcelableExtra = intent.getParcelableExtra("KEY_AUTH_INTENT", android.content.Intent.class);
            intent2 = (android.content.Intent) parcelableExtra;
        } else {
            intent2 = (android.content.Intent) intent.getParcelableExtra("KEY_AUTH_INTENT");
        }
        this.authIntent = intent2;
        try {
            java.lang.String d9 = androidx.browser.customtabs.c.d(this, null);
            if (d9 != null) {
                android.content.Intent intent3 = this.authIntent;
                kotlin.jvm.internal.Intrinsics.c(intent3);
                if (kotlin.jvm.internal.Intrinsics.a(intent3.getPackage(), d9)) {
                    com.vk.id.VKID.Companion.getInstance().getPerformanceTracker$vkid_release().startTracking("CustomTabsAuth");
                    com.vk.id.internal.auth.AuthActivity$handleStartAuth$1 authActivity$handleStartAuth$1 = new com.vk.id.internal.auth.AuthActivity$handleStartAuth$1(this);
                    this.customTabsServiceConnection = authActivity$handleStartAuth$1;
                    kotlin.jvm.internal.Intrinsics.c(authActivity$handleStartAuth$1);
                    androidx.browser.customtabs.c.a(this, d9, authActivity$handleStartAuth$1);
                    return true;
                }
            }
            android.content.Intent intent4 = this.authIntent;
            kotlin.jvm.internal.Intrinsics.c(intent4);
            launchAuth(intent4);
            return true;
        } catch (android.content.ActivityNotFoundException e9) {
            this.logger.error("Can't start auth", e9);
            return false;
        }
    }

    private final boolean isIntentWithAuthRequest(android.content.Intent intent) {
        return intent != null && intent.getBooleanExtra("KEY_START_AUTH", false);
    }

    private final boolean isIntentWithAuthResult(android.content.Intent intent) {
        android.net.Uri data;
        return ((intent == null || (data = intent.getData()) == null) ? null : data.getScheme()) != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void launchAuth(android.content.Intent intent) {
        startActivity(intent, androidx.core.app.c.a(this, android.R.anim.fade_in, android.R.anim.fade_out).b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit onCreate$lambda$2(java.lang.Throwable it) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(it, "it");
        return kotlin.Unit.f27331a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit onCreate$lambda$3(com.vk.id.internal.auth.AuthActivity authActivity, android.os.Bundle bundle) {
        java.lang.Object parcelable;
        authActivity.shouldReportCustomTabsPerformance = true;
        android.content.Intent intent = null;
        if (android.os.Build.VERSION.SDK_INT >= 33) {
            if (bundle != null) {
                parcelable = bundle.getParcelable("KEY_AUTH_INTENT", android.content.Intent.class);
                intent = (android.content.Intent) parcelable;
            }
        } else if (bundle != null) {
            intent = (android.content.Intent) bundle.getParcelable("KEY_AUTH_INTENT");
        }
        authActivity.authIntent = intent;
        authActivity.isWaitingForAuthResult = bundle != null ? bundle.getBoolean("KEY_WAITING_FOR_AUTH_RESULT", false) : false;
        authActivity.processIntent(authActivity.getIntent());
        return kotlin.Unit.f27331a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit onNewIntent$lambda$4(java.lang.Throwable it) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(it, "it");
        return kotlin.Unit.f27331a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit onNewIntent$lambda$5(com.vk.id.internal.auth.AuthActivity authActivity, android.content.Intent intent) {
        authActivity.processIntent(intent);
        return kotlin.Unit.f27331a;
    }

    private final void onOauthResult(android.content.Intent intent) {
        if (intent == null) {
            return;
        }
        com.vk.id.internal.auth.AuthEventBridge.INSTANCE.onAuthResult$vkid_release(parseOAuthResult(intent.getData()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit onPause$lambda$8(java.lang.Throwable it) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(it, "it");
        return kotlin.Unit.f27331a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit onPause$lambda$9(com.vk.id.internal.auth.AuthActivity authActivity) {
        authActivity.authWasStarted = false;
        return kotlin.Unit.f27331a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit onResume$lambda$6(java.lang.Throwable it) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(it, "it");
        return kotlin.Unit.f27331a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit onResume$lambda$7(com.vk.id.internal.auth.AuthActivity authActivity) {
        if (authActivity.isWaitingForAuthResult && !authActivity.authWasStarted) {
            com.vk.id.internal.auth.AuthEventBridge.INSTANCE.onAuthResult$vkid_release(new com.vk.id.internal.auth.AuthResult.Canceled("User returns to auth activity without auth"));
            authActivity.finish();
        }
        return kotlin.Unit.f27331a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit onSaveInstanceState$lambda$10(java.lang.Throwable it) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(it, "it");
        return kotlin.Unit.f27331a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit onSaveInstanceState$lambda$11(android.os.Bundle bundle, com.vk.id.internal.auth.AuthActivity authActivity) {
        bundle.putBoolean("KEY_WAITING_FOR_AUTH_RESULT", authActivity.isWaitingForAuthResult);
        bundle.putParcelable("KEY_AUTH_INTENT", authActivity.authIntent);
        return kotlin.Unit.f27331a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit onStop$lambda$0(java.lang.Throwable it) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(it, "it");
        return kotlin.Unit.f27331a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit onStop$lambda$1(com.vk.id.internal.auth.AuthActivity authActivity) {
        androidx.browser.customtabs.e eVar = authActivity.customTabsServiceConnection;
        if (eVar == null) {
            return kotlin.Unit.f27331a;
        }
        kotlin.jvm.internal.Intrinsics.c(eVar);
        authActivity.unbindService(eVar);
        authActivity.customTabsServiceConnection = null;
        return kotlin.Unit.f27331a;
    }

    private final com.vk.id.internal.auth.AuthResult parseOAuthResult(android.net.Uri uri) {
        if (uri == null) {
            return new com.vk.id.internal.auth.AuthResult.AuthActiviyResultFailed("AuthActivity opened with null uri", null);
        }
        try {
            return handlePayload(uri);
        } catch (java.lang.UnsupportedOperationException e9) {
            return new com.vk.id.internal.auth.AuthResult.AuthActiviyResultFailed("AuthActivity opened with invalid url: " + uri, e9);
        }
    }

    private final void processIntent(android.content.Intent intent) {
        if (this.isWaitingForAuthResult || !isIntentWithAuthRequest(intent)) {
            if (isIntentWithAuthResult(intent)) {
                onOauthResult(intent);
                finish();
                this.isWaitingForAuthResult = false;
                return;
            }
            return;
        }
        if (!handleStartAuth(intent)) {
            finish();
        } else {
            this.isWaitingForAuthResult = true;
            this.authWasStarted = true;
        }
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        com.vk.id.VKID.Companion.getInstance().getCrashReporter().runReportingCrashes(new kotlin.jvm.functions.Function1() { // from class: b7.m
            @Override // kotlin.jvm.functions.Function1
            public final java.lang.Object invoke(java.lang.Object obj) {
                kotlin.Unit finish$lambda$12;
                finish$lambda$12 = com.vk.id.internal.auth.AuthActivity.finish$lambda$12((java.lang.Throwable) obj);
                return finish$lambda$12;
            }
        }, new kotlin.jvm.functions.Function0() { // from class: b7.n
            @Override // kotlin.jvm.functions.Function0
            public final java.lang.Object invoke() {
                kotlin.Unit finish$lambda$13;
                finish$lambda$13 = com.vk.id.internal.auth.AuthActivity.finish$lambda$13(com.vk.id.internal.auth.AuthActivity.this);
                return finish$lambda$13;
            }
        });
    }

    @Override // android.app.Activity
    protected void onCreate(final android.os.Bundle bundle) {
        overridePendingTransition(0, 0);
        super.onCreate(bundle);
        com.vk.id.VKID.Companion.getInstance().getCrashReporter().runReportingCrashes(new kotlin.jvm.functions.Function1() { // from class: b7.a
            @Override // kotlin.jvm.functions.Function1
            public final java.lang.Object invoke(java.lang.Object obj) {
                kotlin.Unit onCreate$lambda$2;
                onCreate$lambda$2 = com.vk.id.internal.auth.AuthActivity.onCreate$lambda$2((java.lang.Throwable) obj);
                return onCreate$lambda$2;
            }
        }, new kotlin.jvm.functions.Function0() { // from class: b7.f
            @Override // kotlin.jvm.functions.Function0
            public final java.lang.Object invoke() {
                kotlin.Unit onCreate$lambda$3;
                onCreate$lambda$3 = com.vk.id.internal.auth.AuthActivity.onCreate$lambda$3(com.vk.id.internal.auth.AuthActivity.this, bundle);
                return onCreate$lambda$3;
            }
        });
    }

    @Override // android.app.Activity
    protected void onNewIntent(final android.content.Intent intent) {
        super.onNewIntent(intent);
        com.vk.id.VKID.Companion.getInstance().getCrashReporter().runReportingCrashes(new kotlin.jvm.functions.Function1() { // from class: b7.b
            @Override // kotlin.jvm.functions.Function1
            public final java.lang.Object invoke(java.lang.Object obj) {
                kotlin.Unit onNewIntent$lambda$4;
                onNewIntent$lambda$4 = com.vk.id.internal.auth.AuthActivity.onNewIntent$lambda$4((java.lang.Throwable) obj);
                return onNewIntent$lambda$4;
            }
        }, new kotlin.jvm.functions.Function0() { // from class: b7.c
            @Override // kotlin.jvm.functions.Function0
            public final java.lang.Object invoke() {
                kotlin.Unit onNewIntent$lambda$5;
                onNewIntent$lambda$5 = com.vk.id.internal.auth.AuthActivity.onNewIntent$lambda$5(com.vk.id.internal.auth.AuthActivity.this, intent);
                return onNewIntent$lambda$5;
            }
        });
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        com.vk.id.VKID.Companion.getInstance().getCrashReporter().runReportingCrashes(new kotlin.jvm.functions.Function1() { // from class: b7.k
            @Override // kotlin.jvm.functions.Function1
            public final java.lang.Object invoke(java.lang.Object obj) {
                kotlin.Unit onPause$lambda$8;
                onPause$lambda$8 = com.vk.id.internal.auth.AuthActivity.onPause$lambda$8((java.lang.Throwable) obj);
                return onPause$lambda$8;
            }
        }, new kotlin.jvm.functions.Function0() { // from class: b7.l
            @Override // kotlin.jvm.functions.Function0
            public final java.lang.Object invoke() {
                kotlin.Unit onPause$lambda$9;
                onPause$lambda$9 = com.vk.id.internal.auth.AuthActivity.onPause$lambda$9(com.vk.id.internal.auth.AuthActivity.this);
                return onPause$lambda$9;
            }
        });
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        com.vk.id.VKID.Companion.getInstance().getCrashReporter().runReportingCrashes(new kotlin.jvm.functions.Function1() { // from class: b7.d
            @Override // kotlin.jvm.functions.Function1
            public final java.lang.Object invoke(java.lang.Object obj) {
                kotlin.Unit onResume$lambda$6;
                onResume$lambda$6 = com.vk.id.internal.auth.AuthActivity.onResume$lambda$6((java.lang.Throwable) obj);
                return onResume$lambda$6;
            }
        }, new kotlin.jvm.functions.Function0() { // from class: b7.e
            @Override // kotlin.jvm.functions.Function0
            public final java.lang.Object invoke() {
                kotlin.Unit onResume$lambda$7;
                onResume$lambda$7 = com.vk.id.internal.auth.AuthActivity.onResume$lambda$7(com.vk.id.internal.auth.AuthActivity.this);
                return onResume$lambda$7;
            }
        });
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(@org.jetbrains.annotations.NotNull final android.os.Bundle outState) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        com.vk.id.VKID.Companion.getInstance().getCrashReporter().runReportingCrashes(new kotlin.jvm.functions.Function1() { // from class: b7.g
            @Override // kotlin.jvm.functions.Function1
            public final java.lang.Object invoke(java.lang.Object obj) {
                kotlin.Unit onSaveInstanceState$lambda$10;
                onSaveInstanceState$lambda$10 = com.vk.id.internal.auth.AuthActivity.onSaveInstanceState$lambda$10((java.lang.Throwable) obj);
                return onSaveInstanceState$lambda$10;
            }
        }, new kotlin.jvm.functions.Function0() { // from class: b7.h
            @Override // kotlin.jvm.functions.Function0
            public final java.lang.Object invoke() {
                kotlin.Unit onSaveInstanceState$lambda$11;
                onSaveInstanceState$lambda$11 = com.vk.id.internal.auth.AuthActivity.onSaveInstanceState$lambda$11(outState, this);
                return onSaveInstanceState$lambda$11;
            }
        });
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        com.vk.id.VKID.Companion.getInstance().getCrashReporter().runReportingCrashes(new kotlin.jvm.functions.Function1() { // from class: b7.i
            @Override // kotlin.jvm.functions.Function1
            public final java.lang.Object invoke(java.lang.Object obj) {
                kotlin.Unit onStop$lambda$0;
                onStop$lambda$0 = com.vk.id.internal.auth.AuthActivity.onStop$lambda$0((java.lang.Throwable) obj);
                return onStop$lambda$0;
            }
        }, new kotlin.jvm.functions.Function0() { // from class: b7.j
            @Override // kotlin.jvm.functions.Function0
            public final java.lang.Object invoke() {
                kotlin.Unit onStop$lambda$1;
                onStop$lambda$1 = com.vk.id.internal.auth.AuthActivity.onStop$lambda$1(com.vk.id.internal.auth.AuthActivity.this);
                return onStop$lambda$1;
            }
        });
    }
}
