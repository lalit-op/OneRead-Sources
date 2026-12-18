package androidx.appcompat.widget.wps.fc.ss.util;

import a.a;
import androidx.appcompat.widget.wps.fc.ss.usermodel.CellRange;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ICell;
import androidx.appcompat.widget.wps.fc.util.Internal;
import java.lang.reflect.Array;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
@Internal
public final class SSCellRange<K extends ICell> implements CellRange<K> {
    private final int _firstColumn;
    private final int _firstRow;
    private final K[] _flattenedArray;
    private final int _height;
    private final int _width;

    public static final class ArrayIterator<D> implements Iterator<D> {
        private final D[] _array;
        private int _index = 0;

        public ArrayIterator(D[] dArr) {
            this._array = dArr;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this._index < this._array.length;
        }

        @Override // java.util.Iterator
        public D next() {
            int i10 = this._index;
            D[] dArr = this._array;
            if (i10 >= dArr.length) {
                throw new NoSuchElementException(String.valueOf(this._index));
            }
            this._index = i10 + 1;
            return dArr[i10];
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Cannot remove cells from this CellRange.");
        }
    }

    private SSCellRange(int i10, int i11, int i12, int i13, K[] kArr) {
        this._firstRow = i10;
        this._firstColumn = i11;
        this._height = i12;
        this._width = i13;
        this._flattenedArray = kArr;
    }

    public static <B extends ICell> SSCellRange<B> create(int i10, int i11, int i12, int i13, List<B> list, Class<B> cls) {
        int size = list.size();
        if (i12 * i13 != size) {
            throw new IllegalArgumentException("Array size mismatch.");
        }
        ICell[] iCellArr = (ICell[]) Array.newInstance((Class<?>) cls, size);
        list.toArray(iCellArr);
        return new SSCellRange<>(i10, i11, i12, i13, iCellArr);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.CellRange
    public K getCell(int i10, int i11) {
        int i12;
        if (i10 < 0 || i10 >= this._height) {
            StringBuilder sbI = a.i("Specified row ", i10, " is outside the allowable range (0..");
            sbI.append(this._height - 1);
            sbI.append(").");
            throw new ArrayIndexOutOfBoundsException(sbI.toString());
        }
        if (i11 >= 0 && i11 < (i12 = this._width)) {
            return this._flattenedArray[(i12 * i10) + i11];
        }
        StringBuilder sbI2 = a.i("Specified colummn ", i11, " is outside the allowable range (0..");
        sbI2.append(this._width - 1);
        sbI2.append(").");
        throw new ArrayIndexOutOfBoundsException(sbI2.toString());
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.CellRange
    public K[][] getCells() {
        Class<?> cls = this._flattenedArray.getClass();
        K[][] kArr = (K[][]) ((ICell[][]) Array.newInstance(cls, this._height));
        Class<?> componentType = cls.getComponentType();
        for (int i10 = this._height - 1; i10 >= 0; i10--) {
            ICell[] iCellArr = (ICell[]) Array.newInstance(componentType, this._width);
            int i11 = this._width;
            System.arraycopy(this._flattenedArray, i11 * i10, iCellArr, 0, i11);
        }
        return kArr;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.CellRange
    public K[] getFlattenedCells() {
        return (K[]) ((ICell[]) this._flattenedArray.clone());
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.CellRange
    public int getHeight() {
        return this._height;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.CellRange
    public String getReferenceText() {
        int i10 = this._firstRow;
        int i11 = (this._height + i10) - 1;
        int i12 = this._firstColumn;
        return new HSSFCellRangeAddress(i10, i11, i12, (this._width + i12) - 1).formatAsString();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.CellRange
    public K getTopLeftCell() {
        return this._flattenedArray[0];
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.CellRange
    public int getWidth() {
        return this._width;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.CellRange, java.lang.Iterable
    public Iterator<K> iterator() {
        return new ArrayIterator(this._flattenedArray);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.CellRange
    public int size() {
        return this._height * this._width;
    }
}
