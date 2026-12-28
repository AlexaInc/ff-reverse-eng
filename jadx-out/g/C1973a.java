package g;

/* renamed from: g.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1973a {

    /* renamed from: a, reason: collision with root package name */
    public static final g.C1973a f23939a = new g.C1973a();

    private C1973a() {
    }

    @org.jetbrains.annotations.NotNull
    public final android.window.BackEvent a(float f9, float f10, float f11, int i9) {
        return new android.window.BackEvent(f9, f10, f11, i9);
    }

    public final float b(@org.jetbrains.annotations.NotNull android.window.BackEvent backEvent) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(backEvent, "backEvent");
        return backEvent.getProgress();
    }

    public final int c(@org.jetbrains.annotations.NotNull android.window.BackEvent backEvent) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(backEvent, "backEvent");
        return backEvent.getSwipeEdge();
    }

    public final float d(@org.jetbrains.annotations.NotNull android.window.BackEvent backEvent) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(backEvent, "backEvent");
        return backEvent.getTouchX();
    }

    public final float e(@org.jetbrains.annotations.NotNull android.window.BackEvent backEvent) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(backEvent, "backEvent");
        return backEvent.getTouchY();
    }
}
