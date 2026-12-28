package com.vk.id.captcha.c;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class a<T extends com.vk.id.captcha.c.a.a> implements android.hardware.SensorEventListener, com.vk.id.captcha.c.c<T> {

    /* renamed from: a, reason: collision with root package name */
    @org.jetbrains.annotations.NotNull
    public static final com.vk.id.captcha.c.a.C0285a f23048a = new com.vk.id.captcha.c.a.C0285a(null);

    /* renamed from: c, reason: collision with root package name */
    @org.jetbrains.annotations.NotNull
    private final com.vk.id.captcha.c.d f23049c;

    /* renamed from: d, reason: collision with root package name */
    private final int f23050d;

    /* renamed from: e, reason: collision with root package name */
    @org.jetbrains.annotations.NotNull
    private final kotlin.jvm.functions.Function1<float[], T> f23051e;

    /* renamed from: f, reason: collision with root package name */
    @org.jetbrains.annotations.NotNull
    private kotlin.jvm.functions.Function1<? super T, kotlin.Unit> f23052f;

    /* renamed from: g, reason: collision with root package name */
    private final android.hardware.SensorManager f23053g;

    /* renamed from: h, reason: collision with root package name */
    private final android.hardware.Sensor f23054h;

    @kotlin.Metadata
    /* renamed from: com.vk.id.captcha.c.a$1, reason: invalid class name */
    static final class AnonymousClass1 extends G7.n implements kotlin.jvm.functions.Function1<T, kotlin.Unit> {

        /* renamed from: a, reason: collision with root package name */
        public static final com.vk.id.captcha.c.a.AnonymousClass1 f23055a = new com.vk.id.captcha.c.a.AnonymousClass1();

        AnonymousClass1() {
            super(1);
        }

        public final void a(@org.jetbrains.annotations.NotNull T t9) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(t9, "");
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            a((com.vk.id.captcha.c.a.a) obj);
            return kotlin.Unit.f27331a;
        }
    }

    @kotlin.Metadata
    /* renamed from: com.vk.id.captcha.c.a$a, reason: collision with other inner class name */
    public static final class C0285a {
        private C0285a() {
        }

        public /* synthetic */ C0285a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private a(@org.jetbrains.annotations.NotNull android.content.Context context, @org.jetbrains.annotations.NotNull com.vk.id.captcha.c.d dVar, int i9, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super float[], ? extends T> function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dVar, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "");
        this.f23049c = dVar;
        this.f23050d = i9;
        this.f23051e = function1;
        this.f23052f = com.vk.id.captcha.c.a.AnonymousClass1.f23055a;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "");
        java.lang.Object systemService = context.getSystemService("sensor");
        android.hardware.SensorManager sensorManager = systemService instanceof android.hardware.SensorManager ? (android.hardware.SensorManager) systemService : null;
        this.f23053g = sensorManager;
        this.f23054h = sensorManager != null ? sensorManager.getDefaultSensor(i9) : null;
    }

    @Override // com.vk.id.captcha.c.c
    public final void a(int i9) {
        android.hardware.SensorManager sensorManager;
        android.hardware.Sensor sensor = this.f23054h;
        if (sensor == null || (sensorManager = this.f23053g) == null) {
            return;
        }
        sensorManager.registerListener(this, sensor, i9 * com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF, new android.os.Handler(this.f23049c.a().getLooper()));
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(android.hardware.Sensor sensor, int i9) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(android.hardware.SensorEvent sensorEvent) {
        android.hardware.Sensor sensor;
        if (sensorEvent == null || (sensor = sensorEvent.sensor) == null || sensor.getType() != this.f23050d) {
            return;
        }
        kotlin.jvm.functions.Function1<float[], T> function1 = this.f23051e;
        float[] fArr = sensorEvent.values;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(fArr, "");
        this.f23052f.invoke((com.vk.id.captcha.c.a.a) function1.invoke(fArr));
    }

    @Override // com.vk.id.captcha.c.c
    public final void a() {
        android.hardware.SensorManager sensorManager = this.f23053g;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
        }
        com.vk.id.captcha.c.b.a().b();
    }

    @Override // com.vk.id.captcha.c.c
    public final void a(@org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "");
        this.f23052f = function1;
    }

    public /* synthetic */ a(android.content.Context context, com.vk.id.captcha.c.d dVar, int i9, kotlin.jvm.functions.Function1 function1, int i10, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? com.vk.id.captcha.c.b.a() : dVar, i9, function1);
    }
}
