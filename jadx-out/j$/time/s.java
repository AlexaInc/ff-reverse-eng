package j$.time;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final class s implements java.io.Externalizable {
    private static final long serialVersionUID = -7683839454370182990L;

    /* renamed from: a, reason: collision with root package name */
    public byte f25190a;

    /* renamed from: b, reason: collision with root package name */
    public java.lang.Object f25191b;

    public s() {
    }

    public s(byte b9, java.lang.Object obj) {
        this.f25190a = b9;
        this.f25191b = obj;
    }

    @Override // java.io.Externalizable
    public final void writeExternal(java.io.ObjectOutput objectOutput) {
        byte b9 = this.f25190a;
        java.lang.Object obj = this.f25191b;
        objectOutput.writeByte(b9);
        switch (b9) {
            case 1:
                j$.time.e eVar = (j$.time.e) obj;
                objectOutput.writeLong(eVar.f25050a);
                objectOutput.writeInt(eVar.f25051b);
                return;
            case 2:
                j$.time.Instant instant = (j$.time.Instant) obj;
                objectOutput.writeLong(instant.f24969a);
                objectOutput.writeInt(instant.f24970b);
                return;
            case 3:
                j$.time.h hVar = (j$.time.h) obj;
                objectOutput.writeInt(hVar.f25161a);
                objectOutput.writeByte(hVar.f25162b);
                objectOutput.writeByte(hVar.f25163c);
                return;
            case 4:
                ((j$.time.k) obj).h0(objectOutput);
                return;
            case 5:
                j$.time.LocalDateTime localDateTime = (j$.time.LocalDateTime) obj;
                j$.time.h hVar2 = localDateTime.f24973a;
                objectOutput.writeInt(hVar2.f25161a);
                objectOutput.writeByte(hVar2.f25162b);
                objectOutput.writeByte(hVar2.f25163c);
                localDateTime.f24974b.h0(objectOutput);
                return;
            case 6:
                j$.time.ZonedDateTime zonedDateTime = (j$.time.ZonedDateTime) obj;
                j$.time.LocalDateTime localDateTime2 = zonedDateTime.f24984a;
                j$.time.h hVar3 = localDateTime2.f24973a;
                objectOutput.writeInt(hVar3.f25161a);
                objectOutput.writeByte(hVar3.f25162b);
                objectOutput.writeByte(hVar3.f25163c);
                localDateTime2.f24974b.h0(objectOutput);
                zonedDateTime.f24985b.c0(objectOutput);
                zonedDateTime.f24986c.W(objectOutput);
                return;
            case 7:
                objectOutput.writeUTF(((j$.time.y) obj).f25252b);
                return;
            case 8:
                ((j$.time.ZoneOffset) obj).c0(objectOutput);
                return;
            case 9:
                j$.time.q qVar = (j$.time.q) obj;
                qVar.f25184a.h0(objectOutput);
                qVar.f25185b.c0(objectOutput);
                return;
            case 10:
                j$.time.OffsetDateTime offsetDateTime = (j$.time.OffsetDateTime) obj;
                j$.time.LocalDateTime localDateTime3 = offsetDateTime.f24976a;
                j$.time.h hVar4 = localDateTime3.f24973a;
                objectOutput.writeInt(hVar4.f25161a);
                objectOutput.writeByte(hVar4.f25162b);
                objectOutput.writeByte(hVar4.f25163c);
                localDateTime3.f24974b.h0(objectOutput);
                offsetDateTime.f24977b.c0(objectOutput);
                return;
            case 11:
                objectOutput.writeInt(((j$.time.u) obj).f25244a);
                return;
            case 12:
                j$.time.w wVar = (j$.time.w) obj;
                objectOutput.writeInt(wVar.f25248a);
                objectOutput.writeByte(wVar.f25249b);
                return;
            case 13:
                j$.time.o oVar = (j$.time.o) obj;
                objectOutput.writeByte(oVar.f25180a);
                objectOutput.writeByte(oVar.f25181b);
                return;
            case 14:
                j$.time.r rVar = (j$.time.r) obj;
                objectOutput.writeInt(rVar.f25187a);
                objectOutput.writeInt(rVar.f25188b);
                objectOutput.writeInt(rVar.f25189c);
                return;
            default:
                throw new java.io.InvalidClassException("Unknown serialized type");
        }
    }

    @Override // java.io.Externalizable
    public final void readExternal(java.io.ObjectInput objectInput) {
        byte readByte = objectInput.readByte();
        this.f25190a = readByte;
        this.f25191b = a(readByte, objectInput);
    }

    public static java.io.Serializable a(byte b9, java.io.ObjectInput objectInput) {
        switch (b9) {
            case 1:
                j$.time.e eVar = j$.time.e.f25049c;
                long readLong = objectInput.readLong();
                long readInt = objectInput.readInt();
                return j$.time.e.o(j$.com.android.tools.r8.a.P(readLong, j$.com.android.tools.r8.a.U(readInt, 1000000000L)), (int) j$.com.android.tools.r8.a.T(readInt, 1000000000L));
            case 2:
                j$.time.Instant instant = j$.time.Instant.f24968c;
                return j$.time.Instant.S(objectInput.readLong(), objectInput.readInt());
            case 3:
                j$.time.h hVar = j$.time.h.f25159d;
                return j$.time.h.b0(objectInput.readInt(), objectInput.readByte(), objectInput.readByte());
            case 4:
                return j$.time.k.c0(objectInput);
            case 5:
                j$.time.LocalDateTime localDateTime = j$.time.LocalDateTime.f24971c;
                j$.time.h hVar2 = j$.time.h.f25159d;
                return j$.time.LocalDateTime.U(j$.time.h.b0(objectInput.readInt(), objectInput.readByte(), objectInput.readByte()), j$.time.k.c0(objectInput));
            case 6:
                j$.time.LocalDateTime localDateTime2 = j$.time.LocalDateTime.f24971c;
                j$.time.h hVar3 = j$.time.h.f25159d;
                j$.time.LocalDateTime U8 = j$.time.LocalDateTime.U(j$.time.h.b0(objectInput.readInt(), objectInput.readByte(), objectInput.readByte()), j$.time.k.c0(objectInput));
                j$.time.ZoneOffset b02 = j$.time.ZoneOffset.b0(objectInput);
                j$.time.x xVar = (j$.time.x) a(objectInput.readByte(), objectInput);
                j$.util.Objects.requireNonNull(U8, "localDateTime");
                j$.util.Objects.requireNonNull(b02, "offset");
                j$.util.Objects.requireNonNull(xVar, "zone");
                if (!(xVar instanceof j$.time.ZoneOffset) || b02.equals(xVar)) {
                    return new j$.time.ZonedDateTime(U8, xVar, b02);
                }
                throw new java.lang.IllegalArgumentException("ZoneId must match ZoneOffset");
            case 7:
                int i9 = j$.time.y.f25251d;
                return j$.time.x.T(objectInput.readUTF(), false);
            case 8:
                return j$.time.ZoneOffset.b0(objectInput);
            case 9:
                int i10 = j$.time.q.f25183c;
                return new j$.time.q(j$.time.k.c0(objectInput), j$.time.ZoneOffset.b0(objectInput));
            case 10:
                int i11 = j$.time.OffsetDateTime.f24975c;
                j$.time.h hVar4 = j$.time.h.f25159d;
                return new j$.time.OffsetDateTime(j$.time.LocalDateTime.U(j$.time.h.b0(objectInput.readInt(), objectInput.readByte(), objectInput.readByte()), j$.time.k.c0(objectInput)), j$.time.ZoneOffset.b0(objectInput));
            case 11:
                int i12 = j$.time.u.f25243b;
                return j$.time.u.R(objectInput.readInt());
            case 12:
                int i13 = j$.time.w.f25247c;
                int readInt2 = objectInput.readInt();
                byte readByte = objectInput.readByte();
                j$.time.temporal.a.YEAR.R(readInt2);
                j$.time.temporal.a.MONTH_OF_YEAR.R(readByte);
                return new j$.time.w(readInt2, readByte);
            case 13:
                int i14 = j$.time.o.f25179c;
                byte readByte2 = objectInput.readByte();
                byte readByte3 = objectInput.readByte();
                j$.time.m U9 = j$.time.m.U(readByte2);
                j$.util.Objects.requireNonNull(U9, "month");
                j$.time.temporal.a.DAY_OF_MONTH.R(readByte3);
                if (readByte3 <= U9.T()) {
                    return new j$.time.o(U9.getValue(), readByte3);
                }
                throw new j$.time.b("Illegal value for DayOfMonth field, value " + ((int) readByte3) + " is not valid for month " + U9.name());
            case 14:
                j$.time.r rVar = j$.time.r.f25186d;
                return j$.time.r.a(objectInput.readInt(), objectInput.readInt(), objectInput.readInt());
            default:
                throw new java.io.StreamCorruptedException("Unknown serialized type");
        }
    }

    private java.lang.Object readResolve() {
        return this.f25191b;
    }
}
