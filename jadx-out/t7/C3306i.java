package t7;

/* renamed from: t7.i, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
final class C3306i implements java.io.Externalizable {

    /* renamed from: b, reason: collision with root package name */
    @org.jetbrains.annotations.NotNull
    public static final t7.C3306i.a f30908b = new t7.C3306i.a(null);
    private static final long serialVersionUID = 0;

    /* renamed from: a, reason: collision with root package name */
    private java.util.Map f30909a;

    /* renamed from: t7.i$a */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C3306i(java.util.Map map) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(map, "map");
        this.f30909a = map;
    }

    private final java.lang.Object readResolve() {
        return this.f30909a;
    }

    @Override // java.io.Externalizable
    public void readExternal(java.io.ObjectInput input) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(input, "input");
        byte readByte = input.readByte();
        if (readByte != 0) {
            throw new java.io.InvalidObjectException("Unsupported flags value: " + ((int) readByte));
        }
        int readInt = input.readInt();
        if (readInt < 0) {
            throw new java.io.InvalidObjectException("Illegal size value: " + readInt + io.jsonwebtoken.JwtParser.SEPARATOR_CHAR);
        }
        java.util.Map d9 = kotlin.collections.F.d(readInt);
        for (int i9 = 0; i9 < readInt; i9++) {
            d9.put(input.readObject(), input.readObject());
        }
        this.f30909a = kotlin.collections.F.b(d9);
    }

    @Override // java.io.Externalizable
    public void writeExternal(java.io.ObjectOutput output) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(output, "output");
        output.writeByte(0);
        output.writeInt(this.f30909a.size());
        for (java.util.Map.Entry entry : this.f30909a.entrySet()) {
            output.writeObject(entry.getKey());
            output.writeObject(entry.getValue());
        }
    }

    public C3306i() {
        this(kotlin.collections.F.i());
    }
}
