package s5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class c implements com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent {

    /* renamed from: c, reason: collision with root package name */
    private static final s5.g f30650c = new s5.c.b();

    /* renamed from: a, reason: collision with root package name */
    private final com.google.firebase.inject.Deferred f30651a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.concurrent.atomic.AtomicReference f30652b = new java.util.concurrent.atomic.AtomicReference(null);

    private static final class b implements s5.g {
        private b() {
        }

        @Override // s5.g
        public java.io.File getAppFile() {
            return null;
        }

        @Override // s5.g
        public x5.F.a getApplicationExitInto() {
            return null;
        }

        @Override // s5.g
        public java.io.File getDeviceFile() {
            return null;
        }

        @Override // s5.g
        public java.io.File getMetadataFile() {
            return null;
        }

        @Override // s5.g
        public java.io.File getMinidumpFile() {
            return null;
        }

        @Override // s5.g
        public java.io.File getOsFile() {
            return null;
        }

        @Override // s5.g
        public java.io.File getSessionFile() {
            return null;
        }
    }

    public c(com.google.firebase.inject.Deferred deferred) {
        this.f30651a = deferred;
        deferred.a(new com.google.firebase.inject.Deferred.a() { // from class: s5.a
            @Override // com.google.firebase.inject.Deferred.a
            public final void a(com.google.firebase.inject.Provider provider) {
                s5.c.b(s5.c.this, provider);
            }
        });
    }

    public static /* synthetic */ void b(s5.c cVar, com.google.firebase.inject.Provider provider) {
        cVar.getClass();
        s5.f.f().b("Crashlytics native component now available.");
        cVar.f30652b.set((com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent) provider.get());
    }

    @Override // com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent
    public s5.g getSessionFileProvider(java.lang.String str) {
        com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent crashlyticsNativeComponent = (com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent) this.f30652b.get();
        return crashlyticsNativeComponent == null ? f30650c : crashlyticsNativeComponent.getSessionFileProvider(str);
    }

    @Override // com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent
    public boolean hasCrashDataForCurrentSession() {
        com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent crashlyticsNativeComponent = (com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent) this.f30652b.get();
        return crashlyticsNativeComponent != null && crashlyticsNativeComponent.hasCrashDataForCurrentSession();
    }

    @Override // com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent
    public boolean hasCrashDataForSession(java.lang.String str) {
        com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent crashlyticsNativeComponent = (com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent) this.f30652b.get();
        return crashlyticsNativeComponent != null && crashlyticsNativeComponent.hasCrashDataForSession(str);
    }

    @Override // com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent
    public void prepareNativeSession(final java.lang.String str, final java.lang.String str2, final long j9, final x5.G g9) {
        s5.f.f().i("Deferring native open session: " + str);
        this.f30651a.a(new com.google.firebase.inject.Deferred.a() { // from class: s5.b
            @Override // com.google.firebase.inject.Deferred.a
            public final void a(com.google.firebase.inject.Provider provider) {
                ((com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent) provider.get()).prepareNativeSession(str, str2, j9, g9);
            }
        });
    }
}
