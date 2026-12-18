package com.google.common.collect;

import com.google.common.primitives.Ints;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
class CompactHashSet<E> extends AbstractSet<E> implements Serializable {
    static final double HASH_FLOODING_FPP = 0.001d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @CheckForNull
    public transient Object f8231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @CheckForNull
    public transient int[] f8232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient int f8233c;
    public transient int d;

    @CheckForNull
    transient Object[] elements;

    public class a implements Iterator<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f8234a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f8235b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f8236c = -1;

        public a() {
            this.f8234a = CompactHashSet.this.f8233c;
            this.f8235b = CompactHashSet.this.firstEntryIndex();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f8235b >= 0;
        }

        @Override // java.util.Iterator
        public final E next() {
            CompactHashSet compactHashSet = CompactHashSet.this;
            if (compactHashSet.f8233c != this.f8234a) {
                throw new ConcurrentModificationException();
            }
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            int i10 = this.f8235b;
            this.f8236c = i10;
            E e4 = (E) CompactHashSet.access$100(compactHashSet, i10);
            this.f8235b = compactHashSet.getSuccessor(this.f8235b);
            return e4;
        }

        @Override // java.util.Iterator
        public final void remove() {
            CompactHashSet compactHashSet = CompactHashSet.this;
            if (compactHashSet.f8233c != this.f8234a) {
                throw new ConcurrentModificationException();
            }
            rb.a.k(this.f8236c >= 0);
            this.f8234a += 32;
            compactHashSet.remove(CompactHashSet.access$100(compactHashSet, this.f8236c));
            this.f8235b = compactHashSet.adjustAfterRemove(this.f8235b, this.f8236c);
            this.f8236c = -1;
        }
    }

    public CompactHashSet() {
        init(3);
    }

    public CompactHashSet(int i10) {
        init(i10);
    }

    public static Object access$100(CompactHashSet compactHashSet, int i10) {
        return compactHashSet.a()[i10];
    }

    public static <E> CompactHashSet<E> create() {
        return new CompactHashSet<>();
    }

    public static <E> CompactHashSet<E> create(Collection<? extends E> collection) {
        CompactHashSet<E> compactHashSetCreateWithExpectedSize = createWithExpectedSize(collection.size());
        compactHashSetCreateWithExpectedSize.addAll(collection);
        return compactHashSetCreateWithExpectedSize;
    }

    @SafeVarargs
    public static <E> CompactHashSet<E> create(E... eArr) {
        CompactHashSet<E> compactHashSetCreateWithExpectedSize = createWithExpectedSize(eArr.length);
        Collections.addAll(compactHashSetCreateWithExpectedSize, eArr);
        return compactHashSetCreateWithExpectedSize;
    }

    public static <E> CompactHashSet<E> createWithExpectedSize(int i10) {
        return new CompactHashSet<>(i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i10 = objectInputStream.readInt();
        if (i10 < 0) {
            throw new InvalidObjectException(alldocumentreader.office.viewer.filereader.utils.d.a(25, "Invalid size: ", i10));
        }
        init(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            add(objectInputStream.readObject());
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            objectOutputStream.writeObject(it.next());
        }
    }

    public final Object[] a() {
        Object[] objArr = this.elements;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0073 A[EDGE_INSN: B:27:0x0073->B:29:0x0081 BREAK  A[LOOP:0: B:15:0x004e->B:37:0x00a8]] */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(E e4) {
        boolean z10;
        if (needsAllocArrays()) {
            allocArrays();
        }
        Set<E> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            return setDelegateOrNull.add(e4);
        }
        int[] iArrB = b();
        Object[] objArrA = a();
        int i10 = this.d;
        int i11 = i10 + 1;
        int iB = l.b(e4);
        int i12 = 1;
        int iC = (1 << (this.f8233c & 31)) - 1;
        int i13 = iB & iC;
        Object obj = this.f8231a;
        Objects.requireNonNull(obj);
        int iE = g.e(i13, obj);
        if (iE != 0) {
            int i14 = ~iC;
            int i15 = iB & i14;
            int i16 = 0;
            while (true) {
                int i17 = iE - i12;
                int i18 = iArrB[i17];
                int i19 = i18 & i14;
                if (i19 == i15 && com.google.common.base.e.a(e4, objArrA[i17])) {
                    return false;
                }
                int i20 = i18 & iC;
                i16++;
                if (i20 == 0) {
                    if (i16 < 9) {
                        if (i11 <= iC) {
                            iArrB[i17] = (i11 & iC) | i19;
                            break;
                        }
                        iC = c(iC, g.c(iC), iB, i10);
                        break;
                    }
                    return convertToHashFloodingResistantImplementation().add(e4);
                }
                iE = i20;
                i12 = 1;
            }
        } else {
            if (i11 > iC) {
                iC = c(iC, g.c(iC), iB, i10);
                break;
            }
            Object obj2 = this.f8231a;
            Objects.requireNonNull(obj2);
            g.f(i13, i11, obj2);
        }
        int length = b().length;
        if (i11 > length) {
            z10 = true;
            int iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1);
            if (iMin != length) {
                resizeEntries(iMin);
            }
        } else {
            z10 = true;
        }
        insertEntry(i10, e4, iB, iC);
        this.d = i11;
        incrementModCount();
        return z10;
    }

    public int adjustAfterRemove(int i10, int i11) {
        return i10 - 1;
    }

    public int allocArrays() {
        com.google.common.base.f.j("Arrays already allocated", needsAllocArrays());
        int i10 = this.f8233c;
        int iG = g.g(i10);
        this.f8231a = g.b(iG);
        this.f8233c = ((32 - Integer.numberOfLeadingZeros(iG - 1)) & 31) | (this.f8233c & (-32));
        this.f8232b = new int[i10];
        this.elements = new Object[i10];
        return i10;
    }

    public final int[] b() {
        int[] iArr = this.f8232b;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    public final int c(int i10, int i11, int i12, int i13) {
        Object objB = g.b(i11);
        int i14 = i11 - 1;
        if (i13 != 0) {
            g.f(i12 & i14, i13 + 1, objB);
        }
        Object obj = this.f8231a;
        Objects.requireNonNull(obj);
        int[] iArrB = b();
        for (int i15 = 0; i15 <= i10; i15++) {
            int iE = g.e(i15, obj);
            while (iE != 0) {
                int i16 = iE - 1;
                int i17 = iArrB[i16];
                int i18 = ((~i10) & i17) | i15;
                int i19 = i18 & i14;
                int iE2 = g.e(i19, objB);
                g.f(i19, iE, objB);
                iArrB[i16] = ((~i14) & i18) | (iE2 & i14);
                iE = i17 & i10;
            }
        }
        this.f8231a = objB;
        this.f8233c = ((32 - Integer.numberOfLeadingZeros(i14)) & 31) | (this.f8233c & (-32));
        return i14;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        if (needsAllocArrays()) {
            return;
        }
        incrementModCount();
        Set<E> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            this.f8233c = Ints.I(size(), 3);
            setDelegateOrNull.clear();
            this.f8231a = null;
        } else {
            Arrays.fill(a(), 0, this.d, (Object) null);
            Object obj = this.f8231a;
            Objects.requireNonNull(obj);
            if (obj instanceof byte[]) {
                Arrays.fill((byte[]) obj, (byte) 0);
            } else if (obj instanceof short[]) {
                Arrays.fill((short[]) obj, (short) 0);
            } else {
                Arrays.fill((int[]) obj, 0);
            }
            Arrays.fill(b(), 0, this.d, 0);
        }
        this.d = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@CheckForNull Object obj) {
        if (needsAllocArrays()) {
            return false;
        }
        Set<E> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            return setDelegateOrNull.contains(obj);
        }
        int iB = l.b(obj);
        int i10 = (1 << (this.f8233c & 31)) - 1;
        Object obj2 = this.f8231a;
        Objects.requireNonNull(obj2);
        int iE = g.e(iB & i10, obj2);
        if (iE == 0) {
            return false;
        }
        int i11 = ~i10;
        int i12 = iB & i11;
        do {
            int i13 = iE - 1;
            int i14 = b()[i13];
            if ((i14 & i11) == i12 && com.google.common.base.e.a(obj, a()[i13])) {
                return true;
            }
            iE = i14 & i10;
        } while (iE != 0);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Set<E> convertToHashFloodingResistantImplementation() {
        LinkedHashSet linkedHashSet = new LinkedHashSet(((1 << (this.f8233c & 31)) - 1) + 1, 1.0f);
        int iFirstEntryIndex = firstEntryIndex();
        while (iFirstEntryIndex >= 0) {
            linkedHashSet.add(a()[iFirstEntryIndex]);
            iFirstEntryIndex = getSuccessor(iFirstEntryIndex);
        }
        this.f8231a = linkedHashSet;
        this.f8232b = null;
        this.elements = null;
        incrementModCount();
        return linkedHashSet;
    }

    @CheckForNull
    public Set<E> delegateOrNull() {
        Object obj = this.f8231a;
        if (obj instanceof Set) {
            return (Set) obj;
        }
        return null;
    }

    public int firstEntryIndex() {
        return isEmpty() ? -1 : 0;
    }

    public int getSuccessor(int i10) {
        int i11 = i10 + 1;
        if (i11 < this.d) {
            return i11;
        }
        return -1;
    }

    public void incrementModCount() {
        this.f8233c += 32;
    }

    public void init(int i10) {
        com.google.common.base.f.c("Expected size must be >= 0", i10 >= 0);
        this.f8233c = Ints.I(i10, 1);
    }

    public void insertEntry(int i10, E e4, int i11, int i12) {
        b()[i10] = (i11 & (~i12)) | (i12 & 0);
        a()[i10] = e4;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return size() == 0;
    }

    public boolean isUsingHashFloodingResistance() {
        return delegateOrNull() != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        Set<E> setDelegateOrNull = delegateOrNull();
        return setDelegateOrNull != null ? setDelegateOrNull.iterator() : new a();
    }

    public void moveLastEntry(int i10, int i11) {
        Object obj = this.f8231a;
        Objects.requireNonNull(obj);
        int[] iArrB = b();
        Object[] objArrA = a();
        int size = size() - 1;
        if (i10 >= size) {
            objArrA[i10] = null;
            iArrB[i10] = 0;
            return;
        }
        Object obj2 = objArrA[size];
        objArrA[i10] = obj2;
        objArrA[size] = null;
        iArrB[i10] = iArrB[size];
        iArrB[size] = 0;
        int iB = l.b(obj2) & i11;
        int iE = g.e(iB, obj);
        int i12 = size + 1;
        if (iE == i12) {
            g.f(iB, i10 + 1, obj);
            return;
        }
        while (true) {
            int i13 = iE - 1;
            int i14 = iArrB[i13];
            int i15 = i14 & i11;
            if (i15 == i12) {
                iArrB[i13] = ((i10 + 1) & i11) | (i14 & (~i11));
                return;
            }
            iE = i15;
        }
    }

    public boolean needsAllocArrays() {
        return this.f8231a == null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(@CheckForNull Object obj) {
        if (needsAllocArrays()) {
            return false;
        }
        Set<E> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            return setDelegateOrNull.remove(obj);
        }
        int i10 = (1 << (this.f8233c & 31)) - 1;
        Object obj2 = this.f8231a;
        Objects.requireNonNull(obj2);
        int iD = g.d(obj, null, i10, obj2, b(), a(), null);
        if (iD == -1) {
            return false;
        }
        moveLastEntry(iD, i10);
        this.d--;
        incrementModCount();
        return true;
    }

    public void resizeEntries(int i10) {
        this.f8232b = Arrays.copyOf(b(), i10);
        this.elements = Arrays.copyOf(a(), i10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        Set<E> setDelegateOrNull = delegateOrNull();
        return setDelegateOrNull != null ? setDelegateOrNull.size() : this.d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        if (needsAllocArrays()) {
            return new Object[0];
        }
        Set<E> setDelegateOrNull = delegateOrNull();
        return setDelegateOrNull != null ? setDelegateOrNull.toArray() : Arrays.copyOf(a(), this.d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        if (needsAllocArrays()) {
            if (tArr.length > 0) {
                tArr[0] = null;
            }
            return tArr;
        }
        Set<E> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            return (T[]) setDelegateOrNull.toArray(tArr);
        }
        Object[] objArrA = a();
        int i10 = this.d;
        com.google.common.base.f.h(0, i10 + 0, objArrA.length);
        if (tArr.length < i10) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), i10));
        } else if (tArr.length > i10) {
            tArr[i10] = null;
        }
        System.arraycopy(objArrA, 0, tArr, 0, i10);
        return tArr;
    }

    public void trimToSize() {
        if (needsAllocArrays()) {
            return;
        }
        Set<E> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(size(), 1.0f);
            linkedHashSet.addAll(setDelegateOrNull);
            this.f8231a = linkedHashSet;
            return;
        }
        int i10 = this.d;
        if (i10 < b().length) {
            resizeEntries(i10);
        }
        int iG = g.g(i10);
        int i11 = (1 << (this.f8233c & 31)) - 1;
        if (iG < i11) {
            c(i11, iG, 0, 0);
        }
    }
}
