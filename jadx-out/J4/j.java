package J4;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class j {
    public static android.graphics.Typeface a(android.content.Context context, android.graphics.Typeface typeface) {
        return b(context.getResources().getConfiguration(), typeface);
    }

    public static android.graphics.Typeface b(android.content.res.Configuration configuration, android.graphics.Typeface typeface) {
        int i9;
        int i10;
        int weight;
        int i11;
        android.graphics.Typeface create;
        if (android.os.Build.VERSION.SDK_INT < 31) {
            return null;
        }
        i9 = configuration.fontWeightAdjustment;
        if (i9 == Integer.MAX_VALUE) {
            return null;
        }
        i10 = configuration.fontWeightAdjustment;
        if (i10 == 0 || typeface == null) {
            return null;
        }
        weight = typeface.getWeight();
        i11 = configuration.fontWeightAdjustment;
        create = android.graphics.Typeface.create(typeface, P.a.b(weight + i11, 1, com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF), typeface.isItalic());
        return create;
    }
}
