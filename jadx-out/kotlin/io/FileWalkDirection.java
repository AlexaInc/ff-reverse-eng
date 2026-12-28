package kotlin.io;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class FileWalkDirection {

    /* renamed from: a, reason: collision with root package name */
    public static final kotlin.io.FileWalkDirection f27368a = new kotlin.io.FileWalkDirection("TOP_DOWN", 0);

    /* renamed from: b, reason: collision with root package name */
    public static final kotlin.io.FileWalkDirection f27369b = new kotlin.io.FileWalkDirection("BOTTOM_UP", 1);

    /* renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ kotlin.io.FileWalkDirection[] f27370c;

    /* renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ y7.InterfaceC3488a f27371d;

    static {
        kotlin.io.FileWalkDirection[] a9 = a();
        f27370c = a9;
        f27371d = y7.AbstractC3489b.a(a9);
    }

    private FileWalkDirection(java.lang.String str, int i9) {
    }

    private static final /* synthetic */ kotlin.io.FileWalkDirection[] a() {
        return new kotlin.io.FileWalkDirection[]{f27368a, f27369b};
    }

    public static kotlin.io.FileWalkDirection valueOf(java.lang.String str) {
        return (kotlin.io.FileWalkDirection) java.lang.Enum.valueOf(kotlin.io.FileWalkDirection.class, str);
    }

    public static kotlin.io.FileWalkDirection[] values() {
        return (kotlin.io.FileWalkDirection[]) f27370c.clone();
    }
}
