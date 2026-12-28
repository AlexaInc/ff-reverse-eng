package androidx.datastore.preferences.protobuf;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class d0 {

    class a implements androidx.datastore.preferences.protobuf.d0.b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.datastore.preferences.protobuf.AbstractC0815f f9464a;

        a(androidx.datastore.preferences.protobuf.AbstractC0815f abstractC0815f) {
            this.f9464a = abstractC0815f;
        }

        @Override // androidx.datastore.preferences.protobuf.d0.b
        public byte byteAt(int i9) {
            return this.f9464a.c(i9);
        }

        @Override // androidx.datastore.preferences.protobuf.d0.b
        public int size() {
            return this.f9464a.size();
        }
    }

    private interface b {
        byte byteAt(int i9);

        int size();
    }

    static java.lang.String a(androidx.datastore.preferences.protobuf.AbstractC0815f abstractC0815f) {
        return b(new androidx.datastore.preferences.protobuf.d0.a(abstractC0815f));
    }

    static java.lang.String b(androidx.datastore.preferences.protobuf.d0.b bVar) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder(bVar.size());
        for (int i9 = 0; i9 < bVar.size(); i9++) {
            byte byteAt = bVar.byteAt(i9);
            if (byteAt == 34) {
                sb.append("\\\"");
            } else if (byteAt == 39) {
                sb.append("\\'");
            } else if (byteAt != 92) {
                switch (byteAt) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (byteAt < 32 || byteAt > 126) {
                            sb.append('\\');
                            sb.append((char) (((byteAt >>> 6) & 3) + 48));
                            sb.append((char) (((byteAt >>> 3) & 7) + 48));
                            sb.append((char) ((byteAt & 7) + 48));
                            break;
                        } else {
                            sb.append((char) byteAt);
                            break;
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    static java.lang.String c(java.lang.String str) {
        return a(androidx.datastore.preferences.protobuf.AbstractC0815f.h(str));
    }
}
