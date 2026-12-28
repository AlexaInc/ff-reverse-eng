package z4;

/* renamed from: z4.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC3522a {
    public static int a(android.graphics.Canvas canvas, float f9, float f10, float f11, float f12, int i9) {
        return android.os.Build.VERSION.SDK_INT > 21 ? canvas.saveLayerAlpha(f9, f10, f11, f12, i9) : canvas.saveLayerAlpha(f9, f10, f11, f12, i9, 31);
    }
}
