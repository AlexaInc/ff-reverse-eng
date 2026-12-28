package V1;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class m implements android.hardware.SensorEventListener {

    /* renamed from: b, reason: collision with root package name */
    public static final V1.m.a f5068b = new V1.m.a(null);

    /* renamed from: a, reason: collision with root package name */
    private V1.m.b f5069a;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public interface b {
        void a();
    }

    public final void a(V1.m.b bVar) {
        this.f5069a = bVar;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(android.hardware.Sensor sensor, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sensor, "sensor");
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(android.hardware.SensorEvent event) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(event, "event");
        V1.m.b bVar = this.f5069a;
        if (bVar != null) {
            float[] fArr = event.values;
            double d9 = fArr[0] / 9.80665f;
            double d10 = fArr[1] / 9.80665f;
            double d11 = fArr[2] / 9.80665f;
            if (java.lang.Math.sqrt((d9 * d9) + (d10 * d10) + (d11 * d11)) > 2.3d) {
                bVar.a();
            }
        }
    }
}
