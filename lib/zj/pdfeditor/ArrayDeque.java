package lib.zj.pdfeditor;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Queue;

/* JADX INFO: loaded from: classes2.dex */
public class ArrayDeque<E> extends AbstractCollection<E> implements Queue, Cloneable, Serializable {
    private static final long serialVersionUID = 2340985798034038923L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient Object[] f13970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient int f13971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient int f13972c;

    public class a implements Iterator<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f13973a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f13974b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f13975c = -1;

        public a() {
            this.f13973a = ArrayDeque.this.f13971b;
            this.f13974b = ArrayDeque.this.f13972c;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f13973a != this.f13974b;
        }

        @Override // java.util.Iterator
        public final E next() {
            if (this.f13973a == this.f13974b) {
                throw new NoSuchElementException();
            }
            ArrayDeque arrayDeque = ArrayDeque.this;
            E e4 = (E) arrayDeque.f13970a[this.f13973a];
            if (arrayDeque.f13972c != this.f13974b || e4 == null) {
                throw new ConcurrentModificationException();
            }
            int i10 = this.f13973a;
            this.f13975c = i10;
            this.f13973a = (arrayDeque.f13970a.length - 1) & (i10 + 1);
            return e4;
        }

        @Override // java.util.Iterator
        public final void remove() {
            int i10 = this.f13975c;
            if (i10 < 0) {
                throw new IllegalStateException();
            }
            ArrayDeque arrayDeque = ArrayDeque.this;
            if (arrayDeque.c(i10)) {
                this.f13973a = (this.f13973a - 1) & (arrayDeque.f13970a.length - 1);
                this.f13974b = arrayDeque.f13972c;
            }
            this.f13975c = -1;
        }
    }

    public class b implements Iterator<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f13976a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f13977b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f13978c = -1;

        public b() {
            this.f13976a = ArrayDeque.this.f13972c;
            this.f13977b = ArrayDeque.this.f13971b;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f13976a != this.f13977b;
        }

        @Override // java.util.Iterator
        public final E next() {
            int i10 = this.f13976a;
            if (i10 == this.f13977b) {
                throw new NoSuchElementException();
            }
            ArrayDeque arrayDeque = ArrayDeque.this;
            this.f13976a = (i10 - 1) & (arrayDeque.f13970a.length - 1);
            E e4 = (E) arrayDeque.f13970a[this.f13976a];
            if (arrayDeque.f13971b != this.f13977b || e4 == null) {
                throw new ConcurrentModificationException();
            }
            this.f13978c = this.f13976a;
            return e4;
        }

        @Override // java.util.Iterator
        public final void remove() {
            int i10 = this.f13978c;
            if (i10 < 0) {
                throw new IllegalStateException();
            }
            ArrayDeque arrayDeque = ArrayDeque.this;
            if (!arrayDeque.c(i10)) {
                this.f13976a = (this.f13976a + 1) & (arrayDeque.f13970a.length - 1);
                this.f13977b = arrayDeque.f13971b;
            }
            this.f13978c = -1;
        }
    }

    public ArrayDeque() {
        this.f13970a = new Object[16];
    }

    public ArrayDeque(int i10) {
        a(i10);
    }

    public ArrayDeque(Collection<? extends E> collection) {
        a(collection.size());
        addAll(collection);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i10 = objectInputStream.readInt();
        a(i10);
        this.f13971b = 0;
        this.f13972c = i10;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f13970a[i11] = objectInputStream.readObject();
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        int length = this.f13970a.length - 1;
        for (int i10 = this.f13971b; i10 != this.f13972c; i10 = (i10 + 1) & length) {
            objectOutputStream.writeObject(this.f13970a[i10]);
        }
    }

    public final void a(int i10) {
        int i11 = 8;
        if (i10 >= 8) {
            int i12 = i10 | (i10 >>> 1);
            int i13 = i12 | (i12 >>> 2);
            int i14 = i13 | (i13 >>> 4);
            int i15 = i14 | (i14 >>> 8);
            i11 = (i15 | (i15 >>> 16)) + 1;
            if (i11 < 0) {
                i11 >>>= 1;
            }
        }
        this.f13970a = new Object[i11];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Queue
    public boolean add(E e4) {
        addLast(e4);
        return true;
    }

    public void addFirst(E e4) {
        if (e4 == null) {
            throw new NullPointerException("e == null");
        }
        Object[] objArr = this.f13970a;
        int length = (this.f13971b - 1) & (objArr.length - 1);
        this.f13971b = length;
        objArr[length] = e4;
        if (length == this.f13972c) {
            d();
        }
    }

    public void addLast(E e4) {
        if (e4 == null) {
            throw new NullPointerException("e == null");
        }
        Object[] objArr = this.f13970a;
        int i10 = this.f13972c;
        objArr[i10] = e4;
        int length = (objArr.length - 1) & (i10 + 1);
        this.f13972c = length;
        if (length == this.f13971b) {
            d();
        }
    }

    public final void b(Object[] objArr) {
        int i10 = this.f13971b;
        int i11 = this.f13972c;
        if (i10 < i11) {
            System.arraycopy(this.f13970a, i10, objArr, 0, size());
        } else if (i10 > i11) {
            Object[] objArr2 = this.f13970a;
            int length = objArr2.length - i10;
            System.arraycopy(objArr2, i10, objArr, 0, length);
            System.arraycopy(this.f13970a, 0, objArr, length, this.f13972c);
        }
    }

    public final boolean c(int i10) {
        Object[] objArr = this.f13970a;
        int length = objArr.length - 1;
        int i11 = this.f13971b;
        int i12 = this.f13972c;
        int i13 = (i10 - i11) & length;
        int i14 = (i12 - i10) & length;
        if (i13 >= ((i12 - i11) & length)) {
            throw new ConcurrentModificationException();
        }
        if (i13 < i14) {
            if (i11 <= i10) {
                System.arraycopy(objArr, i11, objArr, i11 + 1, i13);
            } else {
                System.arraycopy(objArr, 0, objArr, 1, i10);
                objArr[0] = objArr[length];
                System.arraycopy(objArr, i11, objArr, i11 + 1, length - i11);
            }
            objArr[i11] = null;
            this.f13971b = (i11 + 1) & length;
            return false;
        }
        if (i10 < i12) {
            System.arraycopy(objArr, i10 + 1, objArr, i10, i14);
            this.f13972c = i12 - 1;
        } else {
            System.arraycopy(objArr, i10 + 1, objArr, i10, length - i10);
            objArr[length] = objArr[0];
            System.arraycopy(objArr, 1, objArr, 0, i12);
            this.f13972c = (i12 - 1) & length;
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        int i10 = this.f13971b;
        int i11 = this.f13972c;
        if (i10 != i11) {
            this.f13972c = 0;
            this.f13971b = 0;
            int length = this.f13970a.length - 1;
            do {
                this.f13970a[i10] = null;
                i10 = (i10 + 1) & length;
            } while (i10 != i11);
        }
    }

    public ArrayDeque<E> clone() {
        try {
            ArrayDeque<E> arrayDeque = (ArrayDeque) super.clone();
            Object[] objArr = this.f13970a;
            arrayDeque.f13970a = Arrays.copyOf(objArr, objArr.length);
            return arrayDeque;
        } catch (CloneNotSupportedException unused) {
            throw new AssertionError();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        int length = this.f13970a.length - 1;
        int i10 = this.f13971b;
        while (true) {
            Object obj2 = this.f13970a[i10];
            if (obj2 == null) {
                return false;
            }
            if (obj.equals(obj2)) {
                return true;
            }
            i10 = (i10 + 1) & length;
        }
    }

    public final void d() {
        int i10 = this.f13971b;
        Object[] objArr = this.f13970a;
        int length = objArr.length;
        int i11 = length - i10;
        int i12 = length << 1;
        if (i12 < 0) {
            throw new IllegalStateException("Sorry, deque too big");
        }
        Object[] objArr2 = new Object[i12];
        System.arraycopy(objArr, i10, objArr2, 0, i11);
        System.arraycopy(this.f13970a, 0, objArr2, i11, i10);
        this.f13970a = objArr2;
        this.f13971b = 0;
        this.f13972c = length;
    }

    public Iterator<E> descendingIterator() {
        return new b();
    }

    @Override // java.util.Queue
    public E element() {
        return getFirst();
    }

    public E getFirst() {
        E e4 = (E) this.f13970a[this.f13971b];
        if (e4 != null) {
            return e4;
        }
        throw new NoSuchElementException();
    }

    public E getLast() {
        Object[] objArr = this.f13970a;
        E e4 = (E) objArr[(this.f13972c - 1) & (objArr.length - 1)];
        if (e4 != null) {
            return e4;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return this.f13971b == this.f13972c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return new a();
    }

    @Override // java.util.Queue
    public boolean offer(E e4) {
        return offerLast(e4);
    }

    public boolean offerFirst(E e4) {
        addFirst(e4);
        return true;
    }

    public boolean offerLast(E e4) {
        addLast(e4);
        return true;
    }

    @Override // java.util.Queue
    public E peek() {
        return peekFirst();
    }

    public E peekFirst() {
        return (E) this.f13970a[this.f13971b];
    }

    public E peekLast() {
        Object[] objArr = this.f13970a;
        return (E) objArr[(this.f13972c - 1) & (objArr.length - 1)];
    }

    @Override // java.util.Queue
    public E poll() {
        return pollFirst();
    }

    public E pollFirst() {
        int i10 = this.f13971b;
        Object[] objArr = this.f13970a;
        E e4 = (E) objArr[i10];
        if (e4 == null) {
            return null;
        }
        objArr[i10] = null;
        this.f13971b = (i10 + 1) & (objArr.length - 1);
        return e4;
    }

    public E pollLast() {
        int i10 = this.f13972c - 1;
        Object[] objArr = this.f13970a;
        int length = i10 & (objArr.length - 1);
        E e4 = (E) objArr[length];
        if (e4 == null) {
            return null;
        }
        objArr[length] = null;
        this.f13972c = length;
        return e4;
    }

    public E pop() {
        return removeFirst();
    }

    public void push(E e4) {
        addFirst(e4);
    }

    @Override // java.util.Queue
    public E remove() {
        return removeFirst();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        return removeFirstOccurrence(obj);
    }

    public E removeFirst() {
        E ePollFirst = pollFirst();
        if (ePollFirst != null) {
            return ePollFirst;
        }
        throw new NoSuchElementException();
    }

    public boolean removeFirstOccurrence(Object obj) {
        if (obj == null) {
            return false;
        }
        int length = this.f13970a.length - 1;
        int i10 = this.f13971b;
        while (true) {
            Object obj2 = this.f13970a[i10];
            if (obj2 == null) {
                return false;
            }
            if (obj.equals(obj2)) {
                c(i10);
                return true;
            }
            i10 = (i10 + 1) & length;
        }
    }

    public E removeLast() {
        E ePollLast = pollLast();
        if (ePollLast != null) {
            return ePollLast;
        }
        throw new NoSuchElementException();
    }

    public boolean removeLastOccurrence(Object obj) {
        if (obj == null) {
            return false;
        }
        int length = this.f13970a.length - 1;
        int i10 = this.f13972c - 1;
        while (true) {
            int i11 = i10 & length;
            Object obj2 = this.f13970a[i11];
            if (obj2 == null) {
                return false;
            }
            if (obj.equals(obj2)) {
                c(i11);
                return true;
            }
            i10 = i11 - 1;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return (this.f13972c - this.f13971b) & (this.f13970a.length - 1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public Object[] toArray() {
        Object[] objArr = new Object[size()];
        b(objArr);
        return objArr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        int size = size();
        if (tArr.length < size) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), size));
        }
        b(tArr);
        if (tArr.length > size) {
            tArr[size] = null;
        }
        return tArr;
    }
}
