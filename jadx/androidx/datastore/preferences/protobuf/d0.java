package androidx.datastore.preferences.protobuf;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class d0 {

    class a implements b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractC0477f f6498a;

        a(AbstractC0477f abstractC0477f) {
            this.f6498a = abstractC0477f;
        }

        @Override // androidx.datastore.preferences.protobuf.d0.b
        public byte byteAt(int i5) {
            return this.f6498a.c(i5);
        }

        @Override // androidx.datastore.preferences.protobuf.d0.b
        public int size() {
            return this.f6498a.size();
        }
    }

    private interface b {
        byte byteAt(int i5);

        int size();
    }

    static String a(AbstractC0477f abstractC0477f) {
        return b(new a(abstractC0477f));
    }

    static String b(b bVar) {
        StringBuilder sb = new StringBuilder(bVar.size());
        for (int i5 = 0; i5 < bVar.size(); i5++) {
            byte byteAt = bVar.byteAt(i5);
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

    static String c(String str) {
        return a(AbstractC0477f.h(str));
    }
}
