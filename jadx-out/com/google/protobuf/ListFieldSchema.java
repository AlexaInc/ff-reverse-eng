package com.google.protobuf;

@com.google.protobuf.CheckReturnValue
/* loaded from: /home/user/ff_apk/classes3.dex */
abstract class ListFieldSchema {
    private static final com.google.protobuf.ListFieldSchema FULL_INSTANCE;
    private static final com.google.protobuf.ListFieldSchema LITE_INSTANCE;

    private static final class ListFieldSchemaFull extends com.google.protobuf.ListFieldSchema {
        private static final java.lang.Class<?> UNMODIFIABLE_LIST_CLASS = j$.util.DesugarCollections.unmodifiableList(java.util.Collections.EMPTY_LIST).getClass();

        private ListFieldSchemaFull() {
            super();
        }

        static <E> java.util.List<E> getList(java.lang.Object obj, long j9) {
            return (java.util.List) com.google.protobuf.UnsafeUtil.getObject(obj, j9);
        }

        @Override // com.google.protobuf.ListFieldSchema
        void makeImmutableListAt(java.lang.Object obj, long j9) {
            java.lang.Object unmodifiableList;
            java.util.List list = (java.util.List) com.google.protobuf.UnsafeUtil.getObject(obj, j9);
            if (list instanceof com.google.protobuf.LazyStringList) {
                unmodifiableList = ((com.google.protobuf.LazyStringList) list).getUnmodifiableView();
            } else {
                if (UNMODIFIABLE_LIST_CLASS.isAssignableFrom(list.getClass())) {
                    return;
                }
                if ((list instanceof com.google.protobuf.PrimitiveNonBoxingCollection) && (list instanceof com.google.protobuf.Internal.ProtobufList)) {
                    com.google.protobuf.Internal.ProtobufList protobufList = (com.google.protobuf.Internal.ProtobufList) list;
                    if (protobufList.isModifiable()) {
                        protobufList.makeImmutable();
                        return;
                    }
                    return;
                }
                unmodifiableList = j$.util.DesugarCollections.unmodifiableList(list);
            }
            com.google.protobuf.UnsafeUtil.putObject(obj, j9, unmodifiableList);
        }

        @Override // com.google.protobuf.ListFieldSchema
        <E> void mergeListsAt(java.lang.Object obj, java.lang.Object obj2, long j9) {
            java.util.List list = getList(obj2, j9);
            java.util.List mutableListAt = mutableListAt(obj, j9, list.size());
            int size = mutableListAt.size();
            int size2 = list.size();
            if (size > 0 && size2 > 0) {
                mutableListAt.addAll(list);
            }
            if (size > 0) {
                list = mutableListAt;
            }
            com.google.protobuf.UnsafeUtil.putObject(obj, j9, list);
        }

        @Override // com.google.protobuf.ListFieldSchema
        <L> java.util.List<L> mutableListAt(java.lang.Object obj, long j9) {
            return mutableListAt(obj, j9, 10);
        }

        private static <L> java.util.List<L> mutableListAt(java.lang.Object obj, long j9, int i9) {
            java.util.List<L> list = getList(obj, j9);
            if (list.isEmpty()) {
                java.util.List<L> lazyStringArrayList = list instanceof com.google.protobuf.LazyStringList ? new com.google.protobuf.LazyStringArrayList(i9) : ((list instanceof com.google.protobuf.PrimitiveNonBoxingCollection) && (list instanceof com.google.protobuf.Internal.ProtobufList)) ? ((com.google.protobuf.Internal.ProtobufList) list).mutableCopyWithCapacity2(i9) : new java.util.ArrayList<>(i9);
                com.google.protobuf.UnsafeUtil.putObject(obj, j9, lazyStringArrayList);
                return lazyStringArrayList;
            }
            if (UNMODIFIABLE_LIST_CLASS.isAssignableFrom(list.getClass())) {
                java.util.ArrayList arrayList = new java.util.ArrayList(list.size() + i9);
                arrayList.addAll(list);
                com.google.protobuf.UnsafeUtil.putObject(obj, j9, arrayList);
                return arrayList;
            }
            if (list instanceof com.google.protobuf.UnmodifiableLazyStringList) {
                com.google.protobuf.LazyStringArrayList lazyStringArrayList2 = new com.google.protobuf.LazyStringArrayList(list.size() + i9);
                lazyStringArrayList2.addAll((com.google.protobuf.UnmodifiableLazyStringList) list);
                com.google.protobuf.UnsafeUtil.putObject(obj, j9, lazyStringArrayList2);
                return lazyStringArrayList2;
            }
            if ((list instanceof com.google.protobuf.PrimitiveNonBoxingCollection) && (list instanceof com.google.protobuf.Internal.ProtobufList)) {
                com.google.protobuf.Internal.ProtobufList protobufList = (com.google.protobuf.Internal.ProtobufList) list;
                if (!protobufList.isModifiable()) {
                    com.google.protobuf.Internal.ProtobufList mutableCopyWithCapacity2 = protobufList.mutableCopyWithCapacity2(list.size() + i9);
                    com.google.protobuf.UnsafeUtil.putObject(obj, j9, mutableCopyWithCapacity2);
                    return mutableCopyWithCapacity2;
                }
            }
            return list;
        }
    }

    private static final class ListFieldSchemaLite extends com.google.protobuf.ListFieldSchema {
        private ListFieldSchemaLite() {
            super();
        }

        static <E> com.google.protobuf.Internal.ProtobufList<E> getProtobufList(java.lang.Object obj, long j9) {
            return (com.google.protobuf.Internal.ProtobufList) com.google.protobuf.UnsafeUtil.getObject(obj, j9);
        }

        @Override // com.google.protobuf.ListFieldSchema
        void makeImmutableListAt(java.lang.Object obj, long j9) {
            getProtobufList(obj, j9).makeImmutable();
        }

        @Override // com.google.protobuf.ListFieldSchema
        <E> void mergeListsAt(java.lang.Object obj, java.lang.Object obj2, long j9) {
            com.google.protobuf.Internal.ProtobufList protobufList = getProtobufList(obj, j9);
            com.google.protobuf.Internal.ProtobufList protobufList2 = getProtobufList(obj2, j9);
            int size = protobufList.size();
            int size2 = protobufList2.size();
            if (size > 0 && size2 > 0) {
                if (!protobufList.isModifiable()) {
                    protobufList = protobufList.mutableCopyWithCapacity2(size2 + size);
                }
                protobufList.addAll(protobufList2);
            }
            if (size > 0) {
                protobufList2 = protobufList;
            }
            com.google.protobuf.UnsafeUtil.putObject(obj, j9, protobufList2);
        }

        @Override // com.google.protobuf.ListFieldSchema
        <L> java.util.List<L> mutableListAt(java.lang.Object obj, long j9) {
            com.google.protobuf.Internal.ProtobufList protobufList = getProtobufList(obj, j9);
            if (protobufList.isModifiable()) {
                return protobufList;
            }
            int size = protobufList.size();
            com.google.protobuf.Internal.ProtobufList mutableCopyWithCapacity2 = protobufList.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
            com.google.protobuf.UnsafeUtil.putObject(obj, j9, mutableCopyWithCapacity2);
            return mutableCopyWithCapacity2;
        }
    }

    static {
        FULL_INSTANCE = new com.google.protobuf.ListFieldSchema.ListFieldSchemaFull();
        LITE_INSTANCE = new com.google.protobuf.ListFieldSchema.ListFieldSchemaLite();
    }

    static com.google.protobuf.ListFieldSchema full() {
        return FULL_INSTANCE;
    }

    static com.google.protobuf.ListFieldSchema lite() {
        return LITE_INSTANCE;
    }

    abstract void makeImmutableListAt(java.lang.Object obj, long j9);

    abstract <L> void mergeListsAt(java.lang.Object obj, java.lang.Object obj2, long j9);

    abstract <L> java.util.List<L> mutableListAt(java.lang.Object obj, long j9);

    private ListFieldSchema() {
    }
}
