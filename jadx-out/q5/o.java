package q5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class o extends q5.p {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.List f30282a;

    public o(java.util.List list) {
        super("Dependency cycle detected: " + java.util.Arrays.toString(list.toArray()));
        this.f30282a = list;
    }
}
