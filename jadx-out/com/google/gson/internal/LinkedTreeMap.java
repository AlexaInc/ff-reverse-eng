package com.google.gson.internal;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class LinkedTreeMap<K, V> extends java.util.AbstractMap<K, V> implements java.io.Serializable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final java.util.Comparator<java.lang.Comparable> NATURAL_ORDER = new java.util.Comparator<java.lang.Comparable>() { // from class: com.google.gson.internal.LinkedTreeMap.1
        @Override // java.util.Comparator
        public int compare(java.lang.Comparable comparable, java.lang.Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    };
    private final boolean allowNullValues;
    private final java.util.Comparator<? super K> comparator;
    private com.google.gson.internal.LinkedTreeMap<K, V>.EntrySet entrySet;
    final com.google.gson.internal.LinkedTreeMap.Node<K, V> header;
    private com.google.gson.internal.LinkedTreeMap<K, V>.KeySet keySet;
    int modCount;
    com.google.gson.internal.LinkedTreeMap.Node<K, V> root;
    int size;

    class EntrySet extends java.util.AbstractSet<java.util.Map.Entry<K, V>> {
        EntrySet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            com.google.gson.internal.LinkedTreeMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(java.lang.Object obj) {
            return (obj instanceof java.util.Map.Entry) && com.google.gson.internal.LinkedTreeMap.this.findByEntry((java.util.Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public java.util.Iterator<java.util.Map.Entry<K, V>> iterator() {
            return new com.google.gson.internal.LinkedTreeMap<K, V>.LinkedTreeMapIterator<java.util.Map.Entry<K, V>>() { // from class: com.google.gson.internal.LinkedTreeMap.EntrySet.1
                {
                    com.google.gson.internal.LinkedTreeMap linkedTreeMap = com.google.gson.internal.LinkedTreeMap.this;
                }

                @Override // java.util.Iterator
                public java.util.Map.Entry<K, V> next() {
                    return nextNode();
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(java.lang.Object obj) {
            com.google.gson.internal.LinkedTreeMap.Node<K, V> findByEntry;
            if (!(obj instanceof java.util.Map.Entry) || (findByEntry = com.google.gson.internal.LinkedTreeMap.this.findByEntry((java.util.Map.Entry) obj)) == null) {
                return false;
            }
            com.google.gson.internal.LinkedTreeMap.this.removeInternal(findByEntry, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return com.google.gson.internal.LinkedTreeMap.this.size;
        }
    }

    final class KeySet extends java.util.AbstractSet<K> {
        KeySet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            com.google.gson.internal.LinkedTreeMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(java.lang.Object obj) {
            return com.google.gson.internal.LinkedTreeMap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public java.util.Iterator<K> iterator() {
            return new com.google.gson.internal.LinkedTreeMap<K, V>.LinkedTreeMapIterator<K>() { // from class: com.google.gson.internal.LinkedTreeMap.KeySet.1
                {
                    com.google.gson.internal.LinkedTreeMap linkedTreeMap = com.google.gson.internal.LinkedTreeMap.this;
                }

                @Override // java.util.Iterator
                public K next() {
                    return nextNode().key;
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(java.lang.Object obj) {
            return com.google.gson.internal.LinkedTreeMap.this.removeInternalByKey(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return com.google.gson.internal.LinkedTreeMap.this.size;
        }
    }

    private abstract class LinkedTreeMapIterator<T> implements java.util.Iterator<T> {
        int expectedModCount;
        com.google.gson.internal.LinkedTreeMap.Node<K, V> lastReturned = null;
        com.google.gson.internal.LinkedTreeMap.Node<K, V> next;

        LinkedTreeMapIterator() {
            this.next = com.google.gson.internal.LinkedTreeMap.this.header.next;
            this.expectedModCount = com.google.gson.internal.LinkedTreeMap.this.modCount;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.next != com.google.gson.internal.LinkedTreeMap.this.header;
        }

        final com.google.gson.internal.LinkedTreeMap.Node<K, V> nextNode() {
            com.google.gson.internal.LinkedTreeMap.Node<K, V> node = this.next;
            com.google.gson.internal.LinkedTreeMap linkedTreeMap = com.google.gson.internal.LinkedTreeMap.this;
            if (node == linkedTreeMap.header) {
                throw new java.util.NoSuchElementException();
            }
            if (linkedTreeMap.modCount != this.expectedModCount) {
                throw new java.util.ConcurrentModificationException();
            }
            this.next = node.next;
            this.lastReturned = node;
            return node;
        }

        @Override // java.util.Iterator
        public final void remove() {
            com.google.gson.internal.LinkedTreeMap.Node<K, V> node = this.lastReturned;
            if (node == null) {
                throw new java.lang.IllegalStateException();
            }
            com.google.gson.internal.LinkedTreeMap.this.removeInternal(node, true);
            this.lastReturned = null;
            this.expectedModCount = com.google.gson.internal.LinkedTreeMap.this.modCount;
        }
    }

    public LinkedTreeMap() {
        this(NATURAL_ORDER, true);
    }

    private static boolean equal(java.lang.Object obj, java.lang.Object obj2) {
        return j$.util.Objects.equals(obj, obj2);
    }

    private void readObject(java.io.ObjectInputStream objectInputStream) throws java.io.IOException {
        throw new java.io.InvalidObjectException("Deserialization is unsupported");
    }

    private void rebalance(com.google.gson.internal.LinkedTreeMap.Node<K, V> node, boolean z9) {
        while (node != null) {
            com.google.gson.internal.LinkedTreeMap.Node<K, V> node2 = node.left;
            com.google.gson.internal.LinkedTreeMap.Node<K, V> node3 = node.right;
            int i9 = node2 != null ? node2.height : 0;
            int i10 = node3 != null ? node3.height : 0;
            int i11 = i9 - i10;
            if (i11 == -2) {
                com.google.gson.internal.LinkedTreeMap.Node<K, V> node4 = node3.left;
                com.google.gson.internal.LinkedTreeMap.Node<K, V> node5 = node3.right;
                int i12 = (node4 != null ? node4.height : 0) - (node5 != null ? node5.height : 0);
                if (i12 == -1 || (i12 == 0 && !z9)) {
                    rotateLeft(node);
                } else {
                    rotateRight(node3);
                    rotateLeft(node);
                }
                if (z9) {
                    return;
                }
            } else if (i11 == 2) {
                com.google.gson.internal.LinkedTreeMap.Node<K, V> node6 = node2.left;
                com.google.gson.internal.LinkedTreeMap.Node<K, V> node7 = node2.right;
                int i13 = (node6 != null ? node6.height : 0) - (node7 != null ? node7.height : 0);
                if (i13 == 1 || (i13 == 0 && !z9)) {
                    rotateRight(node);
                } else {
                    rotateLeft(node2);
                    rotateRight(node);
                }
                if (z9) {
                    return;
                }
            } else if (i11 == 0) {
                node.height = i9 + 1;
                if (z9) {
                    return;
                }
            } else {
                node.height = java.lang.Math.max(i9, i10) + 1;
                if (!z9) {
                    return;
                }
            }
            node = node.parent;
        }
    }

    private void replaceInParent(com.google.gson.internal.LinkedTreeMap.Node<K, V> node, com.google.gson.internal.LinkedTreeMap.Node<K, V> node2) {
        com.google.gson.internal.LinkedTreeMap.Node<K, V> node3 = node.parent;
        node.parent = null;
        if (node2 != null) {
            node2.parent = node3;
        }
        if (node3 == null) {
            this.root = node2;
        } else if (node3.left == node) {
            node3.left = node2;
        } else {
            node3.right = node2;
        }
    }

    private void rotateLeft(com.google.gson.internal.LinkedTreeMap.Node<K, V> node) {
        com.google.gson.internal.LinkedTreeMap.Node<K, V> node2 = node.left;
        com.google.gson.internal.LinkedTreeMap.Node<K, V> node3 = node.right;
        com.google.gson.internal.LinkedTreeMap.Node<K, V> node4 = node3.left;
        com.google.gson.internal.LinkedTreeMap.Node<K, V> node5 = node3.right;
        node.right = node4;
        if (node4 != null) {
            node4.parent = node;
        }
        replaceInParent(node, node3);
        node3.left = node;
        node.parent = node3;
        int max = java.lang.Math.max(node2 != null ? node2.height : 0, node4 != null ? node4.height : 0) + 1;
        node.height = max;
        node3.height = java.lang.Math.max(max, node5 != null ? node5.height : 0) + 1;
    }

    private void rotateRight(com.google.gson.internal.LinkedTreeMap.Node<K, V> node) {
        com.google.gson.internal.LinkedTreeMap.Node<K, V> node2 = node.left;
        com.google.gson.internal.LinkedTreeMap.Node<K, V> node3 = node.right;
        com.google.gson.internal.LinkedTreeMap.Node<K, V> node4 = node2.left;
        com.google.gson.internal.LinkedTreeMap.Node<K, V> node5 = node2.right;
        node.left = node5;
        if (node5 != null) {
            node5.parent = node;
        }
        replaceInParent(node, node2);
        node2.right = node;
        node.parent = node2;
        int max = java.lang.Math.max(node3 != null ? node3.height : 0, node5 != null ? node5.height : 0) + 1;
        node.height = max;
        node2.height = java.lang.Math.max(max, node4 != null ? node4.height : 0) + 1;
    }

    private java.lang.Object writeReplace() throws java.io.ObjectStreamException {
        return new java.util.LinkedHashMap(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.root = null;
        this.size = 0;
        this.modCount++;
        com.google.gson.internal.LinkedTreeMap.Node<K, V> node = this.header;
        node.prev = node;
        node.next = node;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(java.lang.Object obj) {
        return findByObject(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public java.util.Set<java.util.Map.Entry<K, V>> entrySet() {
        com.google.gson.internal.LinkedTreeMap<K, V>.EntrySet entrySet = this.entrySet;
        if (entrySet != null) {
            return entrySet;
        }
        com.google.gson.internal.LinkedTreeMap<K, V>.EntrySet entrySet2 = new com.google.gson.internal.LinkedTreeMap.EntrySet();
        this.entrySet = entrySet2;
        return entrySet2;
    }

    com.google.gson.internal.LinkedTreeMap.Node<K, V> find(K k9, boolean z9) {
        int i9;
        com.google.gson.internal.LinkedTreeMap.Node<K, V> node;
        java.util.Comparator<? super K> comparator = this.comparator;
        com.google.gson.internal.LinkedTreeMap.Node<K, V> node2 = this.root;
        if (node2 != null) {
            java.lang.Comparable comparable = comparator == NATURAL_ORDER ? (java.lang.Comparable) k9 : null;
            while (true) {
                i9 = comparable != null ? comparable.compareTo(node2.key) : comparator.compare(k9, node2.key);
                if (i9 == 0) {
                    return node2;
                }
                com.google.gson.internal.LinkedTreeMap.Node<K, V> node3 = i9 < 0 ? node2.left : node2.right;
                if (node3 == null) {
                    break;
                }
                node2 = node3;
            }
        } else {
            i9 = 0;
        }
        com.google.gson.internal.LinkedTreeMap.Node<K, V> node4 = node2;
        if (!z9) {
            return null;
        }
        com.google.gson.internal.LinkedTreeMap.Node<K, V> node5 = this.header;
        if (node4 != null) {
            node = new com.google.gson.internal.LinkedTreeMap.Node<>(this.allowNullValues, node4, k9, node5, node5.prev);
            if (i9 < 0) {
                node4.left = node;
            } else {
                node4.right = node;
            }
            rebalance(node4, true);
        } else {
            if (comparator == NATURAL_ORDER && !(k9 instanceof java.lang.Comparable)) {
                throw new java.lang.ClassCastException(k9.getClass().getName() + " is not Comparable");
            }
            node = new com.google.gson.internal.LinkedTreeMap.Node<>(this.allowNullValues, node4, k9, node5, node5.prev);
            this.root = node;
        }
        this.size++;
        this.modCount++;
        return node;
    }

    com.google.gson.internal.LinkedTreeMap.Node<K, V> findByEntry(java.util.Map.Entry<?, ?> entry) {
        com.google.gson.internal.LinkedTreeMap.Node<K, V> findByObject = findByObject(entry.getKey());
        if (findByObject == null || !equal(findByObject.value, entry.getValue())) {
            return null;
        }
        return findByObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    com.google.gson.internal.LinkedTreeMap.Node<K, V> findByObject(java.lang.Object obj) {
        if (obj != 0) {
            try {
                return find(obj, false);
            } catch (java.lang.ClassCastException unused) {
            }
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(java.lang.Object obj) {
        com.google.gson.internal.LinkedTreeMap.Node<K, V> findByObject = findByObject(obj);
        if (findByObject != null) {
            return findByObject.value;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public java.util.Set<K> keySet() {
        com.google.gson.internal.LinkedTreeMap<K, V>.KeySet keySet = this.keySet;
        if (keySet != null) {
            return keySet;
        }
        com.google.gson.internal.LinkedTreeMap<K, V>.KeySet keySet2 = new com.google.gson.internal.LinkedTreeMap.KeySet();
        this.keySet = keySet2;
        return keySet2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k9, V v9) {
        if (k9 == null) {
            throw new java.lang.NullPointerException("key == null");
        }
        if (v9 == null && !this.allowNullValues) {
            throw new java.lang.NullPointerException("value == null");
        }
        com.google.gson.internal.LinkedTreeMap.Node<K, V> find = find(k9, true);
        V v10 = find.value;
        find.value = v9;
        return v10;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(java.lang.Object obj) {
        com.google.gson.internal.LinkedTreeMap.Node<K, V> removeInternalByKey = removeInternalByKey(obj);
        if (removeInternalByKey != null) {
            return removeInternalByKey.value;
        }
        return null;
    }

    void removeInternal(com.google.gson.internal.LinkedTreeMap.Node<K, V> node, boolean z9) {
        int i9;
        if (z9) {
            com.google.gson.internal.LinkedTreeMap.Node<K, V> node2 = node.prev;
            node2.next = node.next;
            node.next.prev = node2;
        }
        com.google.gson.internal.LinkedTreeMap.Node<K, V> node3 = node.left;
        com.google.gson.internal.LinkedTreeMap.Node<K, V> node4 = node.right;
        com.google.gson.internal.LinkedTreeMap.Node<K, V> node5 = node.parent;
        int i10 = 0;
        if (node3 == null || node4 == null) {
            if (node3 != null) {
                replaceInParent(node, node3);
                node.left = null;
            } else if (node4 != null) {
                replaceInParent(node, node4);
                node.right = null;
            } else {
                replaceInParent(node, null);
            }
            rebalance(node5, false);
            this.size--;
            this.modCount++;
            return;
        }
        com.google.gson.internal.LinkedTreeMap.Node<K, V> last = node3.height > node4.height ? node3.last() : node4.first();
        removeInternal(last, false);
        com.google.gson.internal.LinkedTreeMap.Node<K, V> node6 = node.left;
        if (node6 != null) {
            i9 = node6.height;
            last.left = node6;
            node6.parent = last;
            node.left = null;
        } else {
            i9 = 0;
        }
        com.google.gson.internal.LinkedTreeMap.Node<K, V> node7 = node.right;
        if (node7 != null) {
            i10 = node7.height;
            last.right = node7;
            node7.parent = last;
            node.right = null;
        }
        last.height = java.lang.Math.max(i9, i10) + 1;
        replaceInParent(node, last);
    }

    com.google.gson.internal.LinkedTreeMap.Node<K, V> removeInternalByKey(java.lang.Object obj) {
        com.google.gson.internal.LinkedTreeMap.Node<K, V> findByObject = findByObject(obj);
        if (findByObject != null) {
            removeInternal(findByObject, true);
        }
        return findByObject;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }

    public LinkedTreeMap(boolean z9) {
        this(NATURAL_ORDER, z9);
    }

    public LinkedTreeMap(java.util.Comparator<? super K> comparator, boolean z9) {
        this.size = 0;
        this.modCount = 0;
        this.comparator = comparator == null ? NATURAL_ORDER : comparator;
        this.allowNullValues = z9;
        this.header = new com.google.gson.internal.LinkedTreeMap.Node<>(z9);
    }

    static final class Node<K, V> implements java.util.Map.Entry<K, V> {
        final boolean allowNullValue;
        int height;
        final K key;
        com.google.gson.internal.LinkedTreeMap.Node<K, V> left;
        com.google.gson.internal.LinkedTreeMap.Node<K, V> next;
        com.google.gson.internal.LinkedTreeMap.Node<K, V> parent;
        com.google.gson.internal.LinkedTreeMap.Node<K, V> prev;
        com.google.gson.internal.LinkedTreeMap.Node<K, V> right;
        V value;

        Node(boolean z9) {
            this.key = null;
            this.allowNullValue = z9;
            this.prev = this;
            this.next = this;
        }

        @Override // java.util.Map.Entry
        public boolean equals(java.lang.Object obj) {
            if (obj instanceof java.util.Map.Entry) {
                java.util.Map.Entry entry = (java.util.Map.Entry) obj;
                K k9 = this.key;
                if (k9 != null ? k9.equals(entry.getKey()) : entry.getKey() == null) {
                    V v9 = this.value;
                    if (v9 == null) {
                        if (entry.getValue() == null) {
                            return true;
                        }
                    } else if (v9.equals(entry.getValue())) {
                        return true;
                    }
                }
            }
            return false;
        }

        public com.google.gson.internal.LinkedTreeMap.Node<K, V> first() {
            com.google.gson.internal.LinkedTreeMap.Node<K, V> node = this;
            for (com.google.gson.internal.LinkedTreeMap.Node<K, V> node2 = this.left; node2 != null; node2 = node2.left) {
                node = node2;
            }
            return node;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.key;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.value;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k9 = this.key;
            int hashCode = k9 == null ? 0 : k9.hashCode();
            V v9 = this.value;
            return hashCode ^ (v9 != null ? v9.hashCode() : 0);
        }

        public com.google.gson.internal.LinkedTreeMap.Node<K, V> last() {
            com.google.gson.internal.LinkedTreeMap.Node<K, V> node = this;
            for (com.google.gson.internal.LinkedTreeMap.Node<K, V> node2 = this.right; node2 != null; node2 = node2.right) {
                node = node2;
            }
            return node;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v9) {
            if (v9 == null && !this.allowNullValue) {
                throw new java.lang.NullPointerException("value == null");
            }
            V v10 = this.value;
            this.value = v9;
            return v10;
        }

        public java.lang.String toString() {
            return this.key + "=" + this.value;
        }

        Node(boolean z9, com.google.gson.internal.LinkedTreeMap.Node<K, V> node, K k9, com.google.gson.internal.LinkedTreeMap.Node<K, V> node2, com.google.gson.internal.LinkedTreeMap.Node<K, V> node3) {
            this.parent = node;
            this.key = k9;
            this.allowNullValue = z9;
            this.height = 1;
            this.next = node2;
            this.prev = node3;
            node3.next = this;
            node2.prev = this;
        }
    }
}
