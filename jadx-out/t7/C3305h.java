package t7;

/* renamed from: t7.h, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C3305h implements java.io.Externalizable {

    /* renamed from: c, reason: collision with root package name */
    @org.jetbrains.annotations.NotNull
    public static final t7.C3305h.a f30905c = new t7.C3305h.a(null);
    private static final long serialVersionUID = 0;

    /* renamed from: a, reason: collision with root package name */
    private java.util.Collection f30906a;

    /* renamed from: b, reason: collision with root package name */
    private final int f30907b;

    /* renamed from: t7.h$a */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C3305h(java.util.Collection collection, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(collection, "collection");
        this.f30906a = collection;
        this.f30907b = i9;
    }

    private final java.lang.Object readResolve() {
        return this.f30906a;
    }

    @Override // java.io.Externalizable
    public void readExternal(java.io.ObjectInput input) {
        java.util.Collection a9;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(input, "input");
        byte readByte = input.readByte();
        int i9 = readByte & 1;
        if ((readByte & (-2)) != 0) {
            throw new java.io.InvalidObjectException("Unsupported flags value: " + ((int) readByte) + io.jsonwebtoken.JwtParser.SEPARATOR_CHAR);
        }
        int readInt = input.readInt();
        if (readInt < 0) {
            throw new java.io.InvalidObjectException("Illegal size value: " + readInt + io.jsonwebtoken.JwtParser.SEPARATOR_CHAR);
        }
        int i10 = 0;
        if (i9 == 0) {
            java.util.List d9 = kotlin.collections.CollectionsKt.d(readInt);
            while (i10 < readInt) {
                d9.add(input.readObject());
                i10++;
            }
            a9 = kotlin.collections.CollectionsKt.a(d9);
        } else {
            if (i9 != 1) {
                throw new java.io.InvalidObjectException("Unsupported collection type tag: " + i9 + io.jsonwebtoken.JwtParser.SEPARATOR_CHAR);
            }
            java.util.Set c9 = kotlin.collections.L.c(readInt);
            while (i10 < readInt) {
                c9.add(input.readObject());
                i10++;
            }
            a9 = kotlin.collections.L.a(c9);
        }
        this.f30906a = a9;
    }

    @Override // java.io.Externalizable
    public void writeExternal(java.io.ObjectOutput output) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(output, "output");
        output.writeByte(this.f30907b);
        output.writeInt(this.f30906a.size());
        java.util.Iterator it = this.f30906a.iterator();
        while (it.hasNext()) {
            output.writeObject(it.next());
        }
    }

    public C3305h() {
        this(kotlin.collections.CollectionsKt.k(), 0);
    }
}
