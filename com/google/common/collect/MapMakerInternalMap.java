package com.google.common.collect;

import com.google.common.base.Equivalence;
import com.google.common.collect.MapMakerInternalMap.Segment;
import com.google.common.collect.MapMakerInternalMap.h;
import com.google.common.primitives.Ints;
import com.google.j2objc.annotations.Weak;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes2.dex */
class MapMakerInternalMap<K, V, E extends h<K, V, E>, S extends Segment<K, V, E, S>> extends AbstractMap<K, V> implements ConcurrentMap<K, V>, Serializable {
    static final long CLEANUP_EXECUTOR_DELAY_SECS = 60;
    static final int CONTAINS_VALUE_RETRIES = 3;
    static final int DRAIN_MAX = 16;
    static final int DRAIN_THRESHOLD = 63;
    static final int MAXIMUM_CAPACITY = 1073741824;
    static final int MAX_SEGMENTS = 65536;
    static final v<Object, Object, d> UNSET_WEAK_VALUE_REFERENCE = new a();
    private static final long serialVersionUID = 5;
    final int concurrencyLevel;
    final transient i<K, V, E, S> entryHelper;

    @NullableDecl
    transient Set<Map.Entry<K, V>> entrySet;
    final Equivalence<Object> keyEquivalence;

    @NullableDecl
    transient Set<K> keySet;
    final transient int segmentMask;
    final transient int segmentShift;
    final transient Segment<K, V, E, S>[] segments;

    @NullableDecl
    transient Collection<V> values;

    public static abstract class AbstractSerializationProxy<K, V> extends com.google.common.collect.i<K, V> implements Serializable {
        private static final long serialVersionUID = 3;
        final int concurrencyLevel;
        transient ConcurrentMap<K, V> delegate;
        final Equivalence<Object> keyEquivalence;
        final Strength keyStrength;
        final Equivalence<Object> valueEquivalence;
        final Strength valueStrength;

        public AbstractSerializationProxy(Strength strength, Strength strength2, Equivalence<Object> equivalence, Equivalence<Object> equivalence2, int i10, ConcurrentMap<K, V> concurrentMap) {
            this.keyStrength = strength;
            this.valueStrength = strength2;
            this.keyEquivalence = equivalence;
            this.valueEquivalence = equivalence2;
            this.concurrencyLevel = i10;
            this.delegate = concurrentMap;
        }

        @Override // com.google.common.collect.i, com.google.common.collect.j, com.google.common.collect.k
        public ConcurrentMap<K, V> delegate() {
            return this.delegate;
        }

        public void readEntries(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            while (true) {
                Object object = objectInputStream.readObject();
                if (object == null) {
                    return;
                }
                this.delegate.put((K) object, (V) objectInputStream.readObject());
            }
        }

        public MapMaker readMapMaker(ObjectInputStream objectInputStream) throws IOException {
            int i10 = objectInputStream.readInt();
            MapMaker mapMaker = new MapMaker();
            int i11 = mapMaker.f8281b;
            com.google.common.base.f.i(i11, "initial capacity was already set to %s", i11 == -1);
            com.google.common.base.f.d(i10 >= 0);
            mapMaker.f8281b = i10;
            mapMaker.d(this.keyStrength);
            Strength strength = this.valueStrength;
            Strength strength2 = mapMaker.f8283e;
            com.google.common.base.f.k(strength2 == null, "Value strength was already set to %s", strength2);
            strength.getClass();
            mapMaker.f8283e = strength;
            if (strength != Strength.STRONG) {
                mapMaker.f8280a = true;
            }
            Equivalence<Object> equivalence = this.keyEquivalence;
            Equivalence<Object> equivalence2 = mapMaker.f8284f;
            com.google.common.base.f.k(equivalence2 == null, "key equivalence was already set to %s", equivalence2);
            equivalence.getClass();
            mapMaker.f8284f = equivalence;
            mapMaker.f8280a = true;
            int i12 = this.concurrencyLevel;
            int i13 = mapMaker.f8282c;
            com.google.common.base.f.i(i13, "concurrency level was already set to %s", i13 == -1);
            com.google.common.base.f.d(i12 > 0);
            mapMaker.f8282c = i12;
            return mapMaker;
        }

        public void writeMapTo(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.writeInt(this.delegate.size());
            for (Map.Entry<K, V> entry : this.delegate.entrySet()) {
                objectOutputStream.writeObject(entry.getKey());
                objectOutputStream.writeObject(entry.getValue());
            }
            objectOutputStream.writeObject(null);
        }
    }

    public static abstract class Segment<K, V, E extends h<K, V, E>, S extends Segment<K, V, E, S>> extends ReentrantLock {
        volatile int count;

        @Weak
        final MapMakerInternalMap<K, V, E, S> map;
        final int maxSegmentSize;
        int modCount;
        final AtomicInteger readCount = new AtomicInteger();

        @NullableDecl
        volatile AtomicReferenceArray<E> table;
        int threshold;

        public Segment(MapMakerInternalMap<K, V, E, S> mapMakerInternalMap, int i10, int i11) {
            this.map = mapMakerInternalMap;
            this.maxSegmentSize = i11;
            initTable(newEntryArray(i10));
        }

        public static <K, V, E extends h<K, V, E>> boolean isCollected(E e4) {
            return e4.getValue() == null;
        }

        public abstract E castForTesting(h<K, V, ?> hVar);

        public void clear() {
            if (this.count != 0) {
                lock();
                try {
                    AtomicReferenceArray<E> atomicReferenceArray = this.table;
                    for (int i10 = 0; i10 < atomicReferenceArray.length(); i10++) {
                        atomicReferenceArray.set(i10, null);
                    }
                    maybeClearReferenceQueues();
                    this.readCount.set(0);
                    this.modCount++;
                    this.count = 0;
                } finally {
                    unlock();
                }
            }
        }

        public <T> void clearReferenceQueue(ReferenceQueue<T> referenceQueue) {
            while (referenceQueue.poll() != null) {
            }
        }

        public boolean clearValueForTesting(K k10, int i10, v<K, V, ? extends h<K, V, ?>> vVar) {
            lock();
            try {
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i10;
                E e4 = atomicReferenceArray.get(length);
                for (h hVarA = e4; hVarA != null; hVarA = hVarA.a()) {
                    Object key = hVarA.getKey();
                    if (hVarA.c() == i10 && key != null && this.map.keyEquivalence.equivalent(k10, key)) {
                        if (((u) hVarA).b() != vVar) {
                            return false;
                        }
                        atomicReferenceArray.set(length, (E) removeFromChain(e4, hVarA));
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        public boolean containsKey(Object obj, int i10) {
            try {
                boolean z10 = false;
                if (this.count == 0) {
                    return false;
                }
                h liveEntry = getLiveEntry(obj, i10);
                if (liveEntry != null && liveEntry.getValue() != null) {
                    z10 = true;
                }
                return z10;
            } finally {
                postReadCleanup();
            }
        }

        public boolean containsValue(Object obj) {
            try {
                if (this.count != 0) {
                    AtomicReferenceArray<E> atomicReferenceArray = this.table;
                    int length = atomicReferenceArray.length();
                    for (int i10 = 0; i10 < length; i10++) {
                        for (E eA = atomicReferenceArray.get(i10); eA != null; eA = eA.a()) {
                            V liveValue = getLiveValue(eA);
                            if (liveValue != null && this.map.valueEquivalence().equivalent(obj, liveValue)) {
                                return true;
                            }
                        }
                    }
                }
                return false;
            } finally {
                postReadCleanup();
            }
        }

        public E copyEntry(E e4, E e10) {
            return (E) this.map.entryHelper.a(self(), e4, e10);
        }

        public E copyForTesting(h<K, V, ?> hVar, @NullableDecl h<K, V, ?> hVar2) {
            return (E) this.map.entryHelper.a(self(), castForTesting(hVar), castForTesting(hVar2));
        }

        public void drainKeyReferenceQueue(ReferenceQueue<K> referenceQueue) {
            int i10 = 0;
            do {
                Reference<? extends K> referencePoll = referenceQueue.poll();
                if (referencePoll == null) {
                    return;
                }
                this.map.reclaimKey((h) referencePoll);
                i10++;
            } while (i10 != 16);
        }

        public void drainValueReferenceQueue(ReferenceQueue<V> referenceQueue) {
            int i10 = 0;
            do {
                Reference<? extends V> referencePoll = referenceQueue.poll();
                if (referencePoll == null) {
                    return;
                }
                this.map.reclaimValue((v) referencePoll);
                i10++;
            } while (i10 != 16);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void expand() {
            AtomicReferenceArray<E> atomicReferenceArray = this.table;
            int length = atomicReferenceArray.length();
            if (length >= MapMakerInternalMap.MAXIMUM_CAPACITY) {
                return;
            }
            int i10 = this.count;
            AtomicReferenceArray<E> atomicReferenceArrayNewEntryArray = newEntryArray(length << 1);
            this.threshold = (atomicReferenceArrayNewEntryArray.length() * 3) / 4;
            int length2 = atomicReferenceArrayNewEntryArray.length() - 1;
            for (int i11 = 0; i11 < length; i11++) {
                E eA = atomicReferenceArray.get(i11);
                if (eA != null) {
                    h hVarA = eA.a();
                    int iC = eA.c() & length2;
                    if (hVarA == null) {
                        atomicReferenceArrayNewEntryArray.set(iC, eA);
                    } else {
                        h hVar = eA;
                        while (hVarA != null) {
                            int iC2 = hVarA.c() & length2;
                            if (iC2 != iC) {
                                hVar = hVarA;
                                iC = iC2;
                            }
                            hVarA = hVarA.a();
                        }
                        atomicReferenceArrayNewEntryArray.set(iC, hVar);
                        while (eA != hVar) {
                            int iC3 = eA.c() & length2;
                            h hVarCopyEntry = copyEntry(eA, (h) atomicReferenceArrayNewEntryArray.get(iC3));
                            if (hVarCopyEntry != null) {
                                atomicReferenceArrayNewEntryArray.set(iC3, hVarCopyEntry);
                            } else {
                                i10--;
                            }
                            eA = eA.a();
                        }
                    }
                }
            }
            this.table = atomicReferenceArrayNewEntryArray;
            this.count = i10;
        }

        public V get(Object obj, int i10) {
            try {
                h liveEntry = getLiveEntry(obj, i10);
                if (liveEntry == null) {
                    return null;
                }
                V v10 = (V) liveEntry.getValue();
                if (v10 == null) {
                    tryDrainReferenceQueues();
                }
                return v10;
            } finally {
                postReadCleanup();
            }
        }

        public E getEntry(Object obj, int i10) {
            if (this.count == 0) {
                return null;
            }
            for (E e4 = (E) getFirst(i10); e4 != null; e4 = (E) e4.a()) {
                if (e4.c() == i10) {
                    Object key = e4.getKey();
                    if (key == null) {
                        tryDrainReferenceQueues();
                    } else if (this.map.keyEquivalence.equivalent(obj, key)) {
                        return e4;
                    }
                }
            }
            return null;
        }

        public E getFirst(int i10) {
            AtomicReferenceArray<E> atomicReferenceArray = this.table;
            return atomicReferenceArray.get(i10 & (atomicReferenceArray.length() - 1));
        }

        public ReferenceQueue<K> getKeyReferenceQueueForTesting() {
            throw new AssertionError();
        }

        public E getLiveEntry(Object obj, int i10) {
            return (E) getEntry(obj, i10);
        }

        @NullableDecl
        public V getLiveValue(E e4) {
            if (e4.getKey() == null) {
                tryDrainReferenceQueues();
                return null;
            }
            V v10 = (V) e4.getValue();
            if (v10 != null) {
                return v10;
            }
            tryDrainReferenceQueues();
            return null;
        }

        @NullableDecl
        public V getLiveValueForTesting(h<K, V, ?> hVar) {
            return getLiveValue(castForTesting(hVar));
        }

        public ReferenceQueue<V> getValueReferenceQueueForTesting() {
            throw new AssertionError();
        }

        public v<K, V, E> getWeakValueReferenceForTesting(h<K, V, ?> hVar) {
            throw new AssertionError();
        }

        public void initTable(AtomicReferenceArray<E> atomicReferenceArray) {
            int length = (atomicReferenceArray.length() * 3) / 4;
            this.threshold = length;
            if (length == this.maxSegmentSize) {
                this.threshold = length + 1;
            }
            this.table = atomicReferenceArray;
        }

        public void maybeClearReferenceQueues() {
        }

        public void maybeDrainReferenceQueues() {
        }

        public AtomicReferenceArray<E> newEntryArray(int i10) {
            return new AtomicReferenceArray<>(i10);
        }

        public E newEntryForTesting(K k10, int i10, @NullableDecl h<K, V, ?> hVar) {
            return (E) this.map.entryHelper.f(self(), k10, i10, castForTesting(hVar));
        }

        public v<K, V, E> newWeakValueReferenceForTesting(h<K, V, ?> hVar, V v10) {
            throw new AssertionError();
        }

        public void postReadCleanup() {
            if ((this.readCount.incrementAndGet() & 63) == 0) {
                runCleanup();
            }
        }

        public void preWriteCleanup() {
            runLockedCleanup();
        }

        public V put(K k10, int i10, V v10, boolean z10) {
            lock();
            try {
                preWriteCleanup();
                int i11 = this.count + 1;
                if (i11 > this.threshold) {
                    expand();
                    i11 = this.count + 1;
                }
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i10;
                E e4 = atomicReferenceArray.get(length);
                for (h hVarA = e4; hVarA != null; hVarA = hVarA.a()) {
                    Object key = hVarA.getKey();
                    if (hVarA.c() == i10 && key != null && this.map.keyEquivalence.equivalent(k10, key)) {
                        V v11 = (V) hVarA.getValue();
                        if (v11 == null) {
                            this.modCount++;
                            setValue(hVarA, v10);
                            this.count = this.count;
                            return null;
                        }
                        if (z10) {
                            return v11;
                        }
                        this.modCount++;
                        setValue(hVarA, v10);
                        return v11;
                    }
                }
                this.modCount++;
                h hVarF = this.map.entryHelper.f(self(), k10, i10, e4);
                setValue(hVarF, v10);
                atomicReferenceArray.set(length, (E) hVarF);
                this.count = i11;
                return null;
            } finally {
                unlock();
            }
        }

        public boolean reclaimKey(E e4, int i10) {
            lock();
            try {
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = i10 & (atomicReferenceArray.length() - 1);
                E e10 = atomicReferenceArray.get(length);
                for (h hVarA = e10; hVarA != null; hVarA = hVarA.a()) {
                    if (hVarA == e4) {
                        this.modCount++;
                        h hVarRemoveFromChain = removeFromChain(e10, hVarA);
                        int i11 = this.count - 1;
                        atomicReferenceArray.set(length, (E) hVarRemoveFromChain);
                        this.count = i11;
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        public boolean reclaimValue(K k10, int i10, v<K, V, E> vVar) {
            lock();
            try {
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i10;
                E e4 = atomicReferenceArray.get(length);
                for (h hVarA = e4; hVarA != null; hVarA = hVarA.a()) {
                    Object key = hVarA.getKey();
                    if (hVarA.c() == i10 && key != null && this.map.keyEquivalence.equivalent(k10, key)) {
                        if (((u) hVarA).b() != vVar) {
                            return false;
                        }
                        this.modCount++;
                        h hVarRemoveFromChain = removeFromChain(e4, hVarA);
                        int i11 = this.count - 1;
                        atomicReferenceArray.set(length, (E) hVarRemoveFromChain);
                        this.count = i11;
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        public V remove(Object obj, int i10) {
            lock();
            try {
                preWriteCleanup();
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i10;
                E e4 = atomicReferenceArray.get(length);
                for (h hVarA = e4; hVarA != null; hVarA = hVarA.a()) {
                    Object key = hVarA.getKey();
                    if (hVarA.c() == i10 && key != null && this.map.keyEquivalence.equivalent(obj, key)) {
                        V v10 = (V) hVarA.getValue();
                        if (v10 == null && !isCollected(hVarA)) {
                            return null;
                        }
                        this.modCount++;
                        h hVarRemoveFromChain = removeFromChain(e4, hVarA);
                        int i11 = this.count - 1;
                        atomicReferenceArray.set(length, (E) hVarRemoveFromChain);
                        this.count = i11;
                        return v10;
                    }
                }
                return null;
            } finally {
                unlock();
            }
        }

        public boolean remove(Object obj, int i10, Object obj2) {
            lock();
            try {
                preWriteCleanup();
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i10;
                E e4 = atomicReferenceArray.get(length);
                h hVarA = e4;
                while (true) {
                    boolean z10 = false;
                    if (hVarA == null) {
                        return false;
                    }
                    Object key = hVarA.getKey();
                    if (hVarA.c() == i10 && key != null && this.map.keyEquivalence.equivalent(obj, key)) {
                        if (this.map.valueEquivalence().equivalent(obj2, hVarA.getValue())) {
                            z10 = true;
                        } else if (!isCollected(hVarA)) {
                            return false;
                        }
                        this.modCount++;
                        h hVarRemoveFromChain = removeFromChain(e4, hVarA);
                        int i11 = this.count - 1;
                        atomicReferenceArray.set(length, (E) hVarRemoveFromChain);
                        this.count = i11;
                        return z10;
                    }
                    hVarA = hVarA.a();
                }
            } finally {
                unlock();
            }
        }

        public boolean removeEntryForTesting(E e4) {
            int iC = e4.c();
            AtomicReferenceArray<E> atomicReferenceArray = this.table;
            int length = iC & (atomicReferenceArray.length() - 1);
            E e10 = atomicReferenceArray.get(length);
            for (h hVarA = e10; hVarA != null; hVarA = hVarA.a()) {
                if (hVarA == e4) {
                    this.modCount++;
                    h hVarRemoveFromChain = removeFromChain(e10, hVarA);
                    int i10 = this.count - 1;
                    atomicReferenceArray.set(length, (E) hVarRemoveFromChain);
                    this.count = i10;
                    return true;
                }
            }
            return false;
        }

        public E removeFromChain(E e4, E e10) {
            int i10 = this.count;
            E e11 = (E) e10.a();
            while (e4 != e10) {
                h hVarCopyEntry = copyEntry(e4, e11);
                if (hVarCopyEntry != null) {
                    e11 = (E) hVarCopyEntry;
                } else {
                    i10--;
                }
                e4 = (E) e4.a();
            }
            this.count = i10;
            return e11;
        }

        public E removeFromChainForTesting(h<K, V, ?> hVar, h<K, V, ?> hVar2) {
            return (E) removeFromChain(castForTesting(hVar), castForTesting(hVar2));
        }

        public boolean removeTableEntryForTesting(h<K, V, ?> hVar) {
            return removeEntryForTesting(castForTesting(hVar));
        }

        public V replace(K k10, int i10, V v10) {
            lock();
            try {
                preWriteCleanup();
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i10;
                E e4 = atomicReferenceArray.get(length);
                for (h hVarA = e4; hVarA != null; hVarA = hVarA.a()) {
                    Object key = hVarA.getKey();
                    if (hVarA.c() == i10 && key != null && this.map.keyEquivalence.equivalent(k10, key)) {
                        V v11 = (V) hVarA.getValue();
                        if (v11 != null) {
                            this.modCount++;
                            setValue(hVarA, v10);
                            return v11;
                        }
                        if (isCollected(hVarA)) {
                            this.modCount++;
                            h hVarRemoveFromChain = removeFromChain(e4, hVarA);
                            int i11 = this.count - 1;
                            atomicReferenceArray.set(length, (E) hVarRemoveFromChain);
                            this.count = i11;
                        }
                        return null;
                    }
                }
                return null;
            } finally {
                unlock();
            }
        }

        public boolean replace(K k10, int i10, V v10, V v11) {
            lock();
            try {
                preWriteCleanup();
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i10;
                E e4 = atomicReferenceArray.get(length);
                for (h hVarA = e4; hVarA != null; hVarA = hVarA.a()) {
                    Object key = hVarA.getKey();
                    if (hVarA.c() == i10 && key != null && this.map.keyEquivalence.equivalent(k10, key)) {
                        Object value = hVarA.getValue();
                        if (value != null) {
                            if (!this.map.valueEquivalence().equivalent(v10, value)) {
                                return false;
                            }
                            this.modCount++;
                            setValue(hVarA, v11);
                            return true;
                        }
                        if (isCollected(hVarA)) {
                            this.modCount++;
                            h hVarRemoveFromChain = removeFromChain(e4, hVarA);
                            int i11 = this.count - 1;
                            atomicReferenceArray.set(length, (E) hVarRemoveFromChain);
                            this.count = i11;
                        }
                        return false;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        public void runCleanup() {
            runLockedCleanup();
        }

        public void runLockedCleanup() {
            if (tryLock()) {
                try {
                    maybeDrainReferenceQueues();
                    this.readCount.set(0);
                } finally {
                    unlock();
                }
            }
        }

        public abstract S self();

        public void setTableEntryForTesting(int i10, h<K, V, ?> hVar) {
            this.table.set(i10, (E) castForTesting(hVar));
        }

        public void setValue(E e4, V v10) {
            this.map.entryHelper.d(self(), e4, v10);
        }

        public void setValueForTesting(h<K, V, ?> hVar, V v10) {
            this.map.entryHelper.d(self(), castForTesting(hVar), v10);
        }

        public void setWeakValueReferenceForTesting(h<K, V, ?> hVar, v<K, V, ? extends h<K, V, ?>> vVar) {
            throw new AssertionError();
        }

        public void tryDrainReferenceQueues() {
            if (tryLock()) {
                try {
                    maybeDrainReferenceQueues();
                } finally {
                    unlock();
                }
            }
        }
    }

    public static final class SerializationProxy<K, V> extends AbstractSerializationProxy<K, V> {
        private static final long serialVersionUID = 3;

        public SerializationProxy(Strength strength, Strength strength2, Equivalence<Object> equivalence, Equivalence<Object> equivalence2, int i10, ConcurrentMap<K, V> concurrentMap) {
            super(strength, strength2, equivalence, equivalence2, i10, concurrentMap);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.delegate = readMapMaker(objectInputStream).c();
            readEntries(objectInputStream);
        }

        private Object readResolve() {
            return this.delegate;
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.defaultWriteObject();
            writeMapTo(objectOutputStream);
        }
    }

    public enum Strength {
        STRONG { // from class: com.google.common.collect.MapMakerInternalMap.Strength.1
            @Override // com.google.common.collect.MapMakerInternalMap.Strength
            public Equivalence<Object> defaultEquivalence() {
                return Equivalence.equals();
            }
        },
        WEAK { // from class: com.google.common.collect.MapMakerInternalMap.Strength.2
            @Override // com.google.common.collect.MapMakerInternalMap.Strength
            public Equivalence<Object> defaultEquivalence() {
                return Equivalence.identity();
            }
        };

        Strength() {
            throw null;
        }

        Strength(a aVar) {
        }

        public abstract Equivalence<Object> defaultEquivalence();
    }

    public static final class StrongKeyDummyValueSegment<K> extends Segment<K, MapMaker.Dummy, m<K>, StrongKeyDummyValueSegment<K>> {
        public StrongKeyDummyValueSegment(MapMakerInternalMap<K, MapMaker.Dummy, m<K>, StrongKeyDummyValueSegment<K>> mapMakerInternalMap, int i10, int i11) {
            super(mapMakerInternalMap, i10, i11);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public m<K> castForTesting(h<K, MapMaker.Dummy, ?> hVar) {
            return (m) hVar;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public StrongKeyDummyValueSegment<K> self() {
            return this;
        }
    }

    public static final class StrongKeyStrongValueSegment<K, V> extends Segment<K, V, n<K, V>, StrongKeyStrongValueSegment<K, V>> {
        public StrongKeyStrongValueSegment(MapMakerInternalMap<K, V, n<K, V>, StrongKeyStrongValueSegment<K, V>> mapMakerInternalMap, int i10, int i11) {
            super(mapMakerInternalMap, i10, i11);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public n<K, V> castForTesting(h<K, V, ?> hVar) {
            return (n) hVar;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public StrongKeyStrongValueSegment<K, V> self() {
            return this;
        }
    }

    public static final class StrongKeyWeakValueSegment<K, V> extends Segment<K, V, o<K, V>, StrongKeyWeakValueSegment<K, V>> {
        private final ReferenceQueue<V> queueForValues;

        public StrongKeyWeakValueSegment(MapMakerInternalMap<K, V, o<K, V>, StrongKeyWeakValueSegment<K, V>> mapMakerInternalMap, int i10, int i11) {
            super(mapMakerInternalMap, i10, i11);
            this.queueForValues = new ReferenceQueue<>();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public o<K, V> castForTesting(h<K, V, ?> hVar) {
            return (o) hVar;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public ReferenceQueue<V> getValueReferenceQueueForTesting() {
            return this.queueForValues;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public v<K, V, o<K, V>> getWeakValueReferenceForTesting(h<K, V, ?> hVar) {
            return castForTesting((h) hVar).d;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void maybeClearReferenceQueues() {
            clearReferenceQueue(this.queueForValues);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void maybeDrainReferenceQueues() {
            drainValueReferenceQueue(this.queueForValues);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public v<K, V, o<K, V>> newWeakValueReferenceForTesting(h<K, V, ?> hVar, V v10) {
            return new w(this.queueForValues, v10, castForTesting((h) hVar));
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public StrongKeyWeakValueSegment<K, V> self() {
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void setWeakValueReferenceForTesting(h<K, V, ?> hVar, v<K, V, ? extends h<K, V, ?>> vVar) {
            o<K, V> oVarCastForTesting = castForTesting((h) hVar);
            v<K, V, o<K, V>> vVar2 = oVarCastForTesting.d;
            oVarCastForTesting.d = vVar;
            vVar2.clear();
        }
    }

    public static final class WeakKeyDummyValueSegment<K> extends Segment<K, MapMaker.Dummy, r<K>, WeakKeyDummyValueSegment<K>> {
        private final ReferenceQueue<K> queueForKeys;

        public WeakKeyDummyValueSegment(MapMakerInternalMap<K, MapMaker.Dummy, r<K>, WeakKeyDummyValueSegment<K>> mapMakerInternalMap, int i10, int i11) {
            super(mapMakerInternalMap, i10, i11);
            this.queueForKeys = new ReferenceQueue<>();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public r<K> castForTesting(h<K, MapMaker.Dummy, ?> hVar) {
            return (r) hVar;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public ReferenceQueue<K> getKeyReferenceQueueForTesting() {
            return this.queueForKeys;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void maybeClearReferenceQueues() {
            clearReferenceQueue(this.queueForKeys);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void maybeDrainReferenceQueues() {
            drainKeyReferenceQueue(this.queueForKeys);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public WeakKeyDummyValueSegment<K> self() {
            return this;
        }
    }

    public static final class WeakKeyStrongValueSegment<K, V> extends Segment<K, V, s<K, V>, WeakKeyStrongValueSegment<K, V>> {
        private final ReferenceQueue<K> queueForKeys;

        public WeakKeyStrongValueSegment(MapMakerInternalMap<K, V, s<K, V>, WeakKeyStrongValueSegment<K, V>> mapMakerInternalMap, int i10, int i11) {
            super(mapMakerInternalMap, i10, i11);
            this.queueForKeys = new ReferenceQueue<>();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public s<K, V> castForTesting(h<K, V, ?> hVar) {
            return (s) hVar;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public ReferenceQueue<K> getKeyReferenceQueueForTesting() {
            return this.queueForKeys;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void maybeClearReferenceQueues() {
            clearReferenceQueue(this.queueForKeys);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void maybeDrainReferenceQueues() {
            drainKeyReferenceQueue(this.queueForKeys);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public WeakKeyStrongValueSegment<K, V> self() {
            return this;
        }
    }

    public static final class WeakKeyWeakValueSegment<K, V> extends Segment<K, V, t<K, V>, WeakKeyWeakValueSegment<K, V>> {
        private final ReferenceQueue<K> queueForKeys;
        private final ReferenceQueue<V> queueForValues;

        public WeakKeyWeakValueSegment(MapMakerInternalMap<K, V, t<K, V>, WeakKeyWeakValueSegment<K, V>> mapMakerInternalMap, int i10, int i11) {
            super(mapMakerInternalMap, i10, i11);
            this.queueForKeys = new ReferenceQueue<>();
            this.queueForValues = new ReferenceQueue<>();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public t<K, V> castForTesting(h<K, V, ?> hVar) {
            return (t) hVar;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public ReferenceQueue<K> getKeyReferenceQueueForTesting() {
            return this.queueForKeys;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public ReferenceQueue<V> getValueReferenceQueueForTesting() {
            return this.queueForValues;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public v<K, V, t<K, V>> getWeakValueReferenceForTesting(h<K, V, ?> hVar) {
            return castForTesting((h) hVar).f8308c;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void maybeClearReferenceQueues() {
            clearReferenceQueue(this.queueForKeys);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void maybeDrainReferenceQueues() {
            drainKeyReferenceQueue(this.queueForKeys);
            drainValueReferenceQueue(this.queueForValues);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public v<K, V, t<K, V>> newWeakValueReferenceForTesting(h<K, V, ?> hVar, V v10) {
            return new w(this.queueForValues, v10, castForTesting((h) hVar));
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public WeakKeyWeakValueSegment<K, V> self() {
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void setWeakValueReferenceForTesting(h<K, V, ?> hVar, v<K, V, ? extends h<K, V, ?>> vVar) {
            t<K, V> tVarCastForTesting = castForTesting((h) hVar);
            v<K, V, t<K, V>> vVar2 = tVarCastForTesting.f8308c;
            tVarCastForTesting.f8308c = vVar;
            vVar2.clear();
        }
    }

    public class a implements v<Object, Object, d> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.MapMakerInternalMap.v
        public final v a(ReferenceQueue referenceQueue, u uVar) {
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.v
        public final /* bridge */ /* synthetic */ h b() {
            return null;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.v
        public final void clear() {
        }

        @Override // com.google.common.collect.MapMakerInternalMap.v
        public final Object get() {
            return null;
        }
    }

    public static abstract class b<K, V, E extends h<K, V, E>> implements h<K, V, E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f8287a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f8288b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NullableDecl
        public final E f8289c;

        public b(K k10, int i10, @NullableDecl E e4) {
            this.f8287a = k10;
            this.f8288b = i10;
            this.f8289c = e4;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public final E a() {
            return this.f8289c;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public final int c() {
            return this.f8288b;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public final K getKey() {
            return this.f8287a;
        }
    }

    public static abstract class c<K, V, E extends h<K, V, E>> extends WeakReference<K> implements h<K, V, E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f8290a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NullableDecl
        public final E f8291b;

        public c(ReferenceQueue<K> referenceQueue, K k10, int i10, @NullableDecl E e4) {
            super(k10, referenceQueue);
            this.f8290a = i10;
            this.f8291b = e4;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public final E a() {
            return this.f8291b;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public final int c() {
            return this.f8290a;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public final K getKey() {
            return get();
        }
    }

    public static final class d implements h<Object, Object, d> {
        public d() {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public final h a() {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public final int c() {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public final Object getKey() {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public final Object getValue() {
            throw new AssertionError();
        }
    }

    public final class e extends MapMakerInternalMap<K, V, E, S>.g<Map.Entry<K, V>> {
        public e(MapMakerInternalMap mapMakerInternalMap) {
            super();
        }

        @Override // java.util.Iterator
        public final Object next() {
            return c();
        }
    }

    public final class f extends l<Map.Entry<K, V>> {
        public f() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            MapMakerInternalMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            Map.Entry entry;
            Object key;
            MapMakerInternalMap mapMakerInternalMap;
            Object obj2;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && (obj2 = (mapMakerInternalMap = MapMakerInternalMap.this).get(key)) != null && mapMakerInternalMap.valueEquivalence().equivalent(entry.getValue(), obj2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean isEmpty() {
            return MapMakerInternalMap.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<Map.Entry<K, V>> iterator() {
            return new e(MapMakerInternalMap.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            Map.Entry entry;
            Object key;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && MapMakerInternalMap.this.remove(key, entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return MapMakerInternalMap.this.size();
        }
    }

    public abstract class g<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f8293a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f8294b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NullableDecl
        public Segment<K, V, E, S> f8295c;

        @NullableDecl
        public AtomicReferenceArray<E> d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NullableDecl
        public E f8296e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @NullableDecl
        public MapMakerInternalMap<K, V, E, S>.x f8297f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @NullableDecl
        public MapMakerInternalMap<K, V, E, S>.x f8298g;

        public g() {
            this.f8293a = MapMakerInternalMap.this.segments.length - 1;
            a();
        }

        public final void a() {
            boolean z10;
            this.f8297f = null;
            E e4 = this.f8296e;
            if (e4 == null) {
                z10 = false;
                break;
            }
            while (true) {
                E e10 = (E) e4.a();
                this.f8296e = e10;
                if (e10 == null) {
                    z10 = false;
                    break;
                } else {
                    if (b(e10)) {
                        z10 = true;
                        break;
                    }
                    e4 = this.f8296e;
                }
            }
            if (z10 || d()) {
                return;
            }
            while (true) {
                int i10 = this.f8293a;
                if (i10 < 0) {
                    return;
                }
                Segment<K, V, E, S>[] segmentArr = MapMakerInternalMap.this.segments;
                this.f8293a = i10 - 1;
                Segment<K, V, E, S> segment = segmentArr[i10];
                this.f8295c = segment;
                if (segment.count != 0) {
                    AtomicReferenceArray<E> atomicReferenceArray = this.f8295c.table;
                    this.d = atomicReferenceArray;
                    this.f8294b = atomicReferenceArray.length() - 1;
                    if (d()) {
                        return;
                    }
                }
            }
        }

        public final boolean b(E e4) {
            Segment<K, V, E, S> segment;
            MapMakerInternalMap mapMakerInternalMap = MapMakerInternalMap.this;
            try {
                Object key = e4.getKey();
                Object liveValue = mapMakerInternalMap.getLiveValue(e4);
                if (liveValue == null) {
                    return false;
                }
                this.f8297f = new x(key, liveValue);
                return true;
            } finally {
                this.f8295c.postReadCleanup();
            }
        }

        public final MapMakerInternalMap<K, V, E, S>.x c() {
            MapMakerInternalMap<K, V, E, S>.x xVar = this.f8297f;
            if (xVar == null) {
                throw new NoSuchElementException();
            }
            this.f8298g = xVar;
            a();
            return this.f8298g;
        }

        public final boolean d() {
            while (true) {
                int i10 = this.f8294b;
                boolean z10 = false;
                if (i10 < 0) {
                    return false;
                }
                AtomicReferenceArray<E> atomicReferenceArray = this.d;
                this.f8294b = i10 - 1;
                E e4 = atomicReferenceArray.get(i10);
                this.f8296e = e4;
                if (e4 != null) {
                    if (!b(e4)) {
                        E e10 = this.f8296e;
                        if (e10 != null) {
                            while (true) {
                                E e11 = (E) e10.a();
                                this.f8296e = e11;
                                if (e11 == null) {
                                    break;
                                }
                                if (b(e11)) {
                                    z10 = true;
                                    break;
                                }
                                e10 = this.f8296e;
                            }
                        }
                        if (z10) {
                        }
                    }
                    return true;
                }
            }
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f8297f != null;
        }

        @Override // java.util.Iterator
        public final void remove() {
            rb.a.k(this.f8298g != null);
            MapMakerInternalMap.this.remove(this.f8298g.f8311a);
            this.f8298g = null;
        }
    }

    public interface h<K, V, E extends h<K, V, E>> {
        E a();

        int c();

        K getKey();

        V getValue();
    }

    public interface i<K, V, E extends h<K, V, E>, S extends Segment<K, V, E, S>> {
        E a(S s10, E e4, @NullableDecl E e10);

        Strength b();

        Strength c();

        void d(S s10, E e4, V v10);

        S e(MapMakerInternalMap<K, V, E, S> mapMakerInternalMap, int i10, int i11);

        E f(S s10, K k10, int i10, @NullableDecl E e4);
    }

    public final class j extends MapMakerInternalMap<K, V, E, S>.g<K> {
        public j(MapMakerInternalMap mapMakerInternalMap) {
            super();
        }

        @Override // java.util.Iterator
        public final K next() {
            return c().f8311a;
        }
    }

    public final class k extends l<K> {
        public k() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            MapMakerInternalMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            return MapMakerInternalMap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean isEmpty() {
            return MapMakerInternalMap.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<K> iterator() {
            return new j(MapMakerInternalMap.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            return MapMakerInternalMap.this.remove(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return MapMakerInternalMap.this.size();
        }
    }

    public static abstract class l<E> extends AbstractSet<E> {
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final Object[] toArray() {
            return MapMakerInternalMap.access$900(this).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final <T> T[] toArray(T[] tArr) {
            return (T[]) MapMakerInternalMap.access$900(this).toArray(tArr);
        }
    }

    public static final class m<K> extends b<K, MapMaker.Dummy, m<K>> {

        public static final class a<K> implements i<K, MapMaker.Dummy, m<K>, StrongKeyDummyValueSegment<K>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a<?> f8301a = new a<>();

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final h a(Segment segment, h hVar, @NullableDecl h hVar2) {
                m mVar = (m) hVar;
                return new m(mVar.f8287a, mVar.f8288b, (m) hVar2);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final Strength b() {
                return Strength.STRONG;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final Strength c() {
                return Strength.STRONG;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final /* bridge */ /* synthetic */ void d(Segment segment, h hVar, MapMaker.Dummy dummy) {
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final Segment e(MapMakerInternalMap mapMakerInternalMap, int i10, int i11) {
                return new StrongKeyDummyValueSegment(mapMakerInternalMap, i10, i11);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final h f(Segment segment, Object obj, int i10, @NullableDecl h hVar) {
                return new m(obj, i10, (m) hVar);
            }
        }

        public m(K k10, int i10, @NullableDecl m<K> mVar) {
            super(k10, i10, mVar);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public final Object getValue() {
            return MapMaker.Dummy.VALUE;
        }
    }

    public static final class n<K, V> extends b<K, V, n<K, V>> {

        @NullableDecl
        public volatile V d;

        public static final class a<K, V> implements i<K, V, n<K, V>, StrongKeyStrongValueSegment<K, V>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a<?, ?> f8302a = new a<>();

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final h a(Segment segment, h hVar, @NullableDecl h hVar2) {
                n nVar = (n) hVar;
                n nVar2 = new n(nVar.f8287a, nVar.f8288b, (n) hVar2);
                nVar2.d = nVar.d;
                return nVar2;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final Strength b() {
                return Strength.STRONG;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final Strength c() {
                return Strength.STRONG;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final void d(Segment segment, h hVar, Object obj) {
                ((n) hVar).d = obj;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final Segment e(MapMakerInternalMap mapMakerInternalMap, int i10, int i11) {
                return new StrongKeyStrongValueSegment(mapMakerInternalMap, i10, i11);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final h f(Segment segment, Object obj, int i10, @NullableDecl h hVar) {
                return new n(obj, i10, (n) hVar);
            }
        }

        public n(K k10, int i10, @NullableDecl n<K, V> nVar) {
            super(k10, i10, nVar);
            this.d = null;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        @NullableDecl
        public final V getValue() {
            return this.d;
        }
    }

    public static final class o<K, V> extends b<K, V, o<K, V>> implements u<K, V, o<K, V>> {
        public volatile v<K, V, o<K, V>> d;

        public static final class a<K, V> implements i<K, V, o<K, V>, StrongKeyWeakValueSegment<K, V>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a<?, ?> f8303a = new a<>();

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final h a(Segment segment, h hVar, @NullableDecl h hVar2) {
                StrongKeyWeakValueSegment strongKeyWeakValueSegment = (StrongKeyWeakValueSegment) segment;
                o oVar = (o) hVar;
                o oVar2 = (o) hVar2;
                if (Segment.isCollected(oVar)) {
                    return null;
                }
                ReferenceQueue referenceQueue = strongKeyWeakValueSegment.queueForValues;
                o oVar3 = new o(oVar.f8287a, oVar.f8288b, oVar2);
                oVar3.d = oVar.d.a(referenceQueue, oVar3);
                return oVar3;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final Strength b() {
                return Strength.STRONG;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final Strength c() {
                return Strength.WEAK;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final void d(Segment segment, h hVar, Object obj) {
                o oVar = (o) hVar;
                ReferenceQueue referenceQueue = ((StrongKeyWeakValueSegment) segment).queueForValues;
                v<K, V, o<K, V>> vVar = oVar.d;
                oVar.d = new w(referenceQueue, obj, oVar);
                vVar.clear();
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final Segment e(MapMakerInternalMap mapMakerInternalMap, int i10, int i11) {
                return new StrongKeyWeakValueSegment(mapMakerInternalMap, i10, i11);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final h f(Segment segment, Object obj, int i10, @NullableDecl h hVar) {
                return new o(obj, i10, (o) hVar);
            }
        }

        public o(K k10, int i10, @NullableDecl o<K, V> oVar) {
            super(k10, i10, oVar);
            this.d = MapMakerInternalMap.unsetWeakValueReference();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.u
        public final v<K, V, o<K, V>> b() {
            return this.d;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public final V getValue() {
            return this.d.get();
        }
    }

    public final class p extends MapMakerInternalMap<K, V, E, S>.g<V> {
        public p(MapMakerInternalMap mapMakerInternalMap) {
            super();
        }

        @Override // java.util.Iterator
        public final V next() {
            return c().f8312b;
        }
    }

    public final class q extends AbstractCollection<V> {
        public q() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final void clear() {
            MapMakerInternalMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean contains(Object obj) {
            return MapMakerInternalMap.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean isEmpty() {
            return MapMakerInternalMap.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final Iterator<V> iterator() {
            return new p(MapMakerInternalMap.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final int size() {
            return MapMakerInternalMap.this.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final Object[] toArray() {
            return MapMakerInternalMap.access$900(this).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final <T> T[] toArray(T[] tArr) {
            return (T[]) MapMakerInternalMap.access$900(this).toArray(tArr);
        }
    }

    public static final class r<K> extends c<K, MapMaker.Dummy, r<K>> {

        public static final class a<K> implements i<K, MapMaker.Dummy, r<K>, WeakKeyDummyValueSegment<K>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a<?> f8305a = new a<>();

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final h a(Segment segment, h hVar, @NullableDecl h hVar2) {
                WeakKeyDummyValueSegment weakKeyDummyValueSegment = (WeakKeyDummyValueSegment) segment;
                r rVar = (r) hVar;
                r rVar2 = (r) hVar2;
                if (rVar.get() == null) {
                    return null;
                }
                return new r(weakKeyDummyValueSegment.queueForKeys, rVar.get(), rVar.f8290a, rVar2);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final Strength b() {
                return Strength.WEAK;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final Strength c() {
                return Strength.STRONG;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final /* bridge */ /* synthetic */ void d(Segment segment, h hVar, MapMaker.Dummy dummy) {
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final Segment e(MapMakerInternalMap mapMakerInternalMap, int i10, int i11) {
                return new WeakKeyDummyValueSegment(mapMakerInternalMap, i10, i11);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final h f(Segment segment, Object obj, int i10, @NullableDecl h hVar) {
                return new r(((WeakKeyDummyValueSegment) segment).queueForKeys, obj, i10, (r) hVar);
            }
        }

        public r(ReferenceQueue<K> referenceQueue, K k10, int i10, @NullableDecl r<K> rVar) {
            super(referenceQueue, k10, i10, rVar);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public final Object getValue() {
            return MapMaker.Dummy.VALUE;
        }
    }

    public static final class s<K, V> extends c<K, V, s<K, V>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NullableDecl
        public volatile V f8306c;

        public static final class a<K, V> implements i<K, V, s<K, V>, WeakKeyStrongValueSegment<K, V>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a<?, ?> f8307a = new a<>();

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final h a(Segment segment, h hVar, @NullableDecl h hVar2) {
                WeakKeyStrongValueSegment weakKeyStrongValueSegment = (WeakKeyStrongValueSegment) segment;
                s sVar = (s) hVar;
                s sVar2 = (s) hVar2;
                if (sVar.get() == null) {
                    return null;
                }
                s sVar3 = new s(weakKeyStrongValueSegment.queueForKeys, sVar.get(), sVar.f8290a, sVar2);
                sVar3.f8306c = sVar.f8306c;
                return sVar3;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final Strength b() {
                return Strength.WEAK;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final Strength c() {
                return Strength.STRONG;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final void d(Segment segment, h hVar, Object obj) {
                ((s) hVar).f8306c = obj;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final Segment e(MapMakerInternalMap mapMakerInternalMap, int i10, int i11) {
                return new WeakKeyStrongValueSegment(mapMakerInternalMap, i10, i11);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final h f(Segment segment, Object obj, int i10, @NullableDecl h hVar) {
                return new s(((WeakKeyStrongValueSegment) segment).queueForKeys, obj, i10, (s) hVar);
            }
        }

        public s(ReferenceQueue<K> referenceQueue, K k10, int i10, @NullableDecl s<K, V> sVar) {
            super(referenceQueue, k10, i10, sVar);
            this.f8306c = null;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        @NullableDecl
        public final V getValue() {
            return this.f8306c;
        }
    }

    public static final class t<K, V> extends c<K, V, t<K, V>> implements u<K, V, t<K, V>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile v<K, V, t<K, V>> f8308c;

        public static final class a<K, V> implements i<K, V, t<K, V>, WeakKeyWeakValueSegment<K, V>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a<?, ?> f8309a = new a<>();

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final h a(Segment segment, h hVar, @NullableDecl h hVar2) {
                WeakKeyWeakValueSegment weakKeyWeakValueSegment = (WeakKeyWeakValueSegment) segment;
                t tVar = (t) hVar;
                t tVar2 = (t) hVar2;
                if (tVar.get() == null || Segment.isCollected(tVar)) {
                    return null;
                }
                ReferenceQueue referenceQueue = weakKeyWeakValueSegment.queueForKeys;
                ReferenceQueue referenceQueue2 = weakKeyWeakValueSegment.queueForValues;
                t tVar3 = new t(referenceQueue, tVar.get(), tVar.f8290a, tVar2);
                tVar3.f8308c = tVar.f8308c.a(referenceQueue2, tVar3);
                return tVar3;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final Strength b() {
                return Strength.WEAK;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final Strength c() {
                return Strength.WEAK;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final void d(Segment segment, h hVar, Object obj) {
                t tVar = (t) hVar;
                ReferenceQueue referenceQueue = ((WeakKeyWeakValueSegment) segment).queueForValues;
                v<K, V, t<K, V>> vVar = tVar.f8308c;
                tVar.f8308c = new w(referenceQueue, obj, tVar);
                vVar.clear();
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final Segment e(MapMakerInternalMap mapMakerInternalMap, int i10, int i11) {
                return new WeakKeyWeakValueSegment(mapMakerInternalMap, i10, i11);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final h f(Segment segment, Object obj, int i10, @NullableDecl h hVar) {
                return new t(((WeakKeyWeakValueSegment) segment).queueForKeys, obj, i10, (t) hVar);
            }
        }

        public t(ReferenceQueue<K> referenceQueue, K k10, int i10, @NullableDecl t<K, V> tVar) {
            super(referenceQueue, k10, i10, tVar);
            this.f8308c = MapMakerInternalMap.unsetWeakValueReference();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.u
        public final v<K, V, t<K, V>> b() {
            return this.f8308c;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public final V getValue() {
            return this.f8308c.get();
        }
    }

    public interface u<K, V, E extends h<K, V, E>> extends h<K, V, E> {
        v<K, V, E> b();
    }

    public interface v<K, V, E extends h<K, V, E>> {
        v a(ReferenceQueue referenceQueue, u uVar);

        E b();

        void clear();

        @NullableDecl
        V get();
    }

    public static final class w<K, V, E extends h<K, V, E>> extends WeakReference<V> implements v<K, V, E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Weak
        public final E f8310a;

        public w(ReferenceQueue<V> referenceQueue, V v10, E e4) {
            super(v10, referenceQueue);
            this.f8310a = e4;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.v
        public final v a(ReferenceQueue referenceQueue, u uVar) {
            return new w(referenceQueue, get(), uVar);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.v
        public final E b() {
            return this.f8310a;
        }
    }

    public final class x extends com.google.common.collect.b<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f8311a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public V f8312b;

        public x(K k10, V v10) {
            this.f8311a = k10;
            this.f8312b = v10;
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public final boolean equals(@NullableDecl Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return this.f8311a.equals(entry.getKey()) && this.f8312b.equals(entry.getValue());
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public final K getKey() {
            return this.f8311a;
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public final V getValue() {
            return this.f8312b;
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public final int hashCode() {
            return this.f8311a.hashCode() ^ this.f8312b.hashCode();
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public final V setValue(V v10) {
            V v11 = (V) MapMakerInternalMap.this.put(this.f8311a, v10);
            this.f8312b = v10;
            return v11;
        }
    }

    public MapMakerInternalMap(MapMaker mapMaker, i<K, V, E, S> iVar) {
        int i10 = mapMaker.f8282c;
        this.concurrencyLevel = Math.min(i10 == -1 ? 4 : i10, MAX_SEGMENTS);
        this.keyEquivalence = (Equivalence) com.google.common.base.d.a(mapMaker.f8284f, mapMaker.a().defaultEquivalence());
        this.entryHelper = iVar;
        int i11 = mapMaker.f8281b;
        int iMin = Math.min(i11 == -1 ? 16 : i11, MAXIMUM_CAPACITY);
        int i12 = 0;
        int i13 = 1;
        int i14 = 1;
        int i15 = 0;
        while (i14 < this.concurrencyLevel) {
            i15++;
            i14 <<= 1;
        }
        this.segmentShift = 32 - i15;
        this.segmentMask = i14 - 1;
        this.segments = newSegmentArray(i14);
        int i16 = iMin / i14;
        while (i13 < (i14 * i16 < iMin ? i16 + 1 : i16)) {
            i13 <<= 1;
        }
        while (true) {
            Segment<K, V, E, S>[] segmentArr = this.segments;
            if (i12 >= segmentArr.length) {
                return;
            }
            segmentArr[i12] = createSegment(i13, -1);
            i12++;
        }
    }

    public static ArrayList access$900(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterators.a(arrayList, collection.iterator());
        return arrayList;
    }

    public static <K, V> MapMakerInternalMap<K, V, ? extends h<K, V, ?>, ?> create(MapMaker mapMaker) {
        Strength strengthA = mapMaker.a();
        Strength strength = Strength.STRONG;
        if (strengthA == strength && mapMaker.b() == strength) {
            return new MapMakerInternalMap<>(mapMaker, n.a.f8302a);
        }
        if (mapMaker.a() == strength && mapMaker.b() == Strength.WEAK) {
            return new MapMakerInternalMap<>(mapMaker, o.a.f8303a);
        }
        Strength strengthA2 = mapMaker.a();
        Strength strength2 = Strength.WEAK;
        if (strengthA2 == strength2 && mapMaker.b() == strength) {
            return new MapMakerInternalMap<>(mapMaker, s.a.f8307a);
        }
        if (mapMaker.a() == strength2 && mapMaker.b() == strength2) {
            return new MapMakerInternalMap<>(mapMaker, t.a.f8309a);
        }
        throw new AssertionError();
    }

    public static <K> MapMakerInternalMap<K, MapMaker.Dummy, ? extends h<K, MapMaker.Dummy, ?>, ?> createWithDummyValues(MapMaker mapMaker) {
        Strength strengthA = mapMaker.a();
        Strength strength = Strength.STRONG;
        if (strengthA == strength && mapMaker.b() == strength) {
            return new MapMakerInternalMap<>(mapMaker, m.a.f8301a);
        }
        Strength strengthA2 = mapMaker.a();
        Strength strength2 = Strength.WEAK;
        if (strengthA2 == strength2 && mapMaker.b() == strength) {
            return new MapMakerInternalMap<>(mapMaker, r.a.f8305a);
        }
        if (mapMaker.b() == strength2) {
            throw new IllegalArgumentException("Map cannot have both weak and dummy values");
        }
        throw new AssertionError();
    }

    public static int rehash(int i10) {
        int i11 = i10 + ((i10 << 15) ^ (-12931));
        int i12 = i11 ^ (i11 >>> 10);
        int i13 = i12 + (i12 << 3);
        int i14 = i13 ^ (i13 >>> 6);
        int i15 = (i14 << 2) + (i14 << 14) + i14;
        return (i15 >>> 16) ^ i15;
    }

    public static <K, V, E extends h<K, V, E>> v<K, V, E> unsetWeakValueReference() {
        return (v<K, V, E>) UNSET_WEAK_VALUE_REFERENCE;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        for (Segment<K, V, E, S> segment : this.segments) {
            segment.clear();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(@NullableDecl Object obj) {
        if (obj == null) {
            return false;
        }
        int iHash = hash(obj);
        return segmentFor(iHash).containsKey(obj, iHash);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(@NullableDecl Object obj) {
        if (obj == null) {
            return false;
        }
        Segment<K, V, E, S>[] segmentArr = this.segments;
        long j10 = -1;
        int i10 = 0;
        while (i10 < 3) {
            long j11 = 0;
            for (Segment<K, V, E, S> segment : segmentArr) {
                int i11 = segment.count;
                AtomicReferenceArray<E> atomicReferenceArray = segment.table;
                for (int i12 = 0; i12 < atomicReferenceArray.length(); i12++) {
                    for (E eA = atomicReferenceArray.get(i12); eA != null; eA = eA.a()) {
                        V liveValue = segment.getLiveValue(eA);
                        if (liveValue != null && valueEquivalence().equivalent(obj, liveValue)) {
                            return true;
                        }
                    }
                }
                j11 += (long) segment.modCount;
            }
            if (j11 == j10) {
                return false;
            }
            i10++;
            j10 = j11;
        }
        return false;
    }

    public E copyEntry(E e4, E e10) {
        return (E) segmentFor(e4.c()).copyEntry(e4, e10);
    }

    public Segment<K, V, E, S> createSegment(int i10, int i11) {
        return this.entryHelper.e(this, i10, i11);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.entrySet;
        if (set != null) {
            return set;
        }
        f fVar = new f();
        this.entrySet = fVar;
        return fVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(@NullableDecl Object obj) {
        if (obj == null) {
            return null;
        }
        int iHash = hash(obj);
        return segmentFor(iHash).get(obj, iHash);
    }

    public E getEntry(@NullableDecl Object obj) {
        if (obj == null) {
            return null;
        }
        int iHash = hash(obj);
        return (E) segmentFor(iHash).getEntry(obj, iHash);
    }

    public V getLiveValue(E e4) {
        if (e4.getKey() == null) {
            return null;
        }
        return (V) e4.getValue();
    }

    public int hash(Object obj) {
        return rehash(this.keyEquivalence.hash(obj));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        Segment<K, V, E, S>[] segmentArr = this.segments;
        long j10 = 0;
        for (int i10 = 0; i10 < segmentArr.length; i10++) {
            if (segmentArr[i10].count != 0) {
                return false;
            }
            j10 += (long) segmentArr[i10].modCount;
        }
        if (j10 == 0) {
            return true;
        }
        for (int i11 = 0; i11 < segmentArr.length; i11++) {
            if (segmentArr[i11].count != 0) {
                return false;
            }
            j10 -= (long) segmentArr[i11].modCount;
        }
        return j10 == 0;
    }

    public boolean isLiveForTesting(h<K, V, ?> hVar) {
        return segmentFor(hVar.c()).getLiveValueForTesting(hVar) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.keySet;
        if (set != null) {
            return set;
        }
        k kVar = new k();
        this.keySet = kVar;
        return kVar;
    }

    public Strength keyStrength() {
        return this.entryHelper.b();
    }

    public final Segment<K, V, E, S>[] newSegmentArray(int i10) {
        return new Segment[i10];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k10, V v10) {
        k10.getClass();
        v10.getClass();
        int iHash = hash(k10);
        return segmentFor(iHash).put(k10, iHash, v10, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V putIfAbsent(K k10, V v10) {
        k10.getClass();
        v10.getClass();
        int iHash = hash(k10);
        return segmentFor(iHash).put(k10, iHash, v10, true);
    }

    public void reclaimKey(E e4) {
        int iC = e4.c();
        segmentFor(iC).reclaimKey(e4, iC);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void reclaimValue(v<K, V, E> vVar) {
        h hVarB = vVar.b();
        int iC = hVarB.c();
        segmentFor(iC).reclaimValue(hVarB.getKey(), iC, vVar);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(@NullableDecl Object obj) {
        if (obj == null) {
            return null;
        }
        int iHash = hash(obj);
        return segmentFor(iHash).remove(obj, iHash);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean remove(@NullableDecl Object obj, @NullableDecl Object obj2) {
        if (obj == null || obj2 == null) {
            return false;
        }
        int iHash = hash(obj);
        return segmentFor(iHash).remove(obj, iHash, obj2);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V replace(K k10, V v10) {
        k10.getClass();
        v10.getClass();
        int iHash = hash(k10);
        return segmentFor(iHash).replace(k10, iHash, v10);
    }

    public Segment<K, V, E, S> segmentFor(int i10) {
        return this.segments[(i10 >>> this.segmentShift) & this.segmentMask];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        long j10 = 0;
        for (Segment<K, V, E, S> segment : this.segments) {
            j10 += (long) segment.count;
        }
        return Ints.J(j10);
    }

    public Equivalence<Object> valueEquivalence() {
        return this.entryHelper.c().defaultEquivalence();
    }

    public Strength valueStrength() {
        return this.entryHelper.c();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.values;
        if (collection != null) {
            return collection;
        }
        q qVar = new q();
        this.values = qVar;
        return qVar;
    }

    public Object writeReplace() {
        return new SerializationProxy(this.entryHelper.b(), this.entryHelper.c(), this.keyEquivalence, this.entryHelper.c().defaultEquivalence(), this.concurrencyLevel, this);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean replace(K k10, @NullableDecl V v10, V v11) {
        k10.getClass();
        v11.getClass();
        if (v10 == null) {
            return false;
        }
        int iHash = hash(k10);
        return segmentFor(iHash).replace(k10, iHash, v10, v11);
    }
}
