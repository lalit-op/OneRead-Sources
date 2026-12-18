package androidx.appcompat.widget.wps.fc.hssf.usermodel;

import a.i;
import a.j;
import androidx.appcompat.widget.wps.fc.hpsf.Variant;
import androidx.appcompat.widget.wps.fc.hssf.record.CellValueRecordInterface;
import androidx.appcompat.widget.wps.fc.hssf.record.RowRecord;
import androidx.appcompat.widget.wps.fc.ss.SpreadsheetVersion;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ICell;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ICellStyle;
import androidx.appcompat.widget.wps.fc.ss.usermodel.IFont;
import androidx.appcompat.widget.wps.fc.ss.usermodel.IRow;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class HSSFRow implements IRow {
    public static final int INITIAL_CAPACITY = 5;
    private HSSFWorkbook book;
    private HSSFCell[] cells;
    private RowRecord row;
    private int rowNum;
    private int rowPixelHeight;
    private HSSFSheet sheet;

    public class CellIterator implements Iterator<ICell> {
        int thisId = -1;
        int nextId = -1;

        public CellIterator() {
            findNext();
        }

        private void findNext() {
            int i10 = this.nextId;
            do {
                i10++;
                if (i10 >= HSSFRow.this.cells.length) {
                    break;
                }
            } while (HSSFRow.this.cells[i10] == null);
            this.nextId = i10;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.nextId < HSSFRow.this.cells.length;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public ICell next() {
            if (!hasNext()) {
                throw new NoSuchElementException("At last element");
            }
            HSSFCell[] hSSFCellArr = HSSFRow.this.cells;
            int i10 = this.nextId;
            HSSFCell hSSFCell = hSSFCellArr[i10];
            this.thisId = i10;
            findNext();
            return hSSFCell;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.thisId == -1) {
                throw new IllegalStateException("remove() called before next()");
            }
            HSSFRow.this.cells[this.thisId] = null;
        }
    }

    public HSSFRow(HSSFWorkbook hSSFWorkbook, HSSFSheet hSSFSheet, int i10) {
        this(hSSFWorkbook, hSSFSheet, new RowRecord(i10));
    }

    public HSSFRow(HSSFWorkbook hSSFWorkbook, HSSFSheet hSSFSheet, RowRecord rowRecord) {
        this.rowPixelHeight = 18;
        this.book = hSSFWorkbook;
        this.sheet = hSSFSheet;
        this.row = rowRecord;
        setRowNum(rowRecord.getRowNumber());
        this.cells = new HSSFCell[rowRecord.getLastCol() + 5];
        rowRecord.setEmpty();
    }

    private void addCell(HSSFCell hSSFCell) {
        int columnIndex = hSSFCell.getColumnIndex();
        HSSFCell[] hSSFCellArr = this.cells;
        if (columnIndex >= hSSFCellArr.length) {
            int iD = j.d(hSSFCellArr.length, 3, 2, 1);
            if (iD < columnIndex + 1) {
                iD = columnIndex + 5;
            }
            HSSFCell[] hSSFCellArr2 = new HSSFCell[iD];
            this.cells = hSSFCellArr2;
            System.arraycopy(hSSFCellArr, 0, hSSFCellArr2, 0, hSSFCellArr.length);
        }
        this.cells[columnIndex] = hSSFCell;
        if (this.row.isEmpty() || columnIndex < this.row.getFirstCol()) {
            this.row.setFirstCol((short) columnIndex);
        }
        if (this.row.isEmpty() || columnIndex >= this.row.getLastCol()) {
            this.row.setLastCol((short) (columnIndex + 1));
        }
    }

    private int calculateNewFirstCell(int i10) {
        do {
            i10++;
            if (retrieveCell(i10) != null) {
                return i10;
            }
        } while (i10 > this.cells.length);
        return 0;
    }

    private int calculateNewLastCellPlusOne(int i10) {
        do {
            i10--;
            if (retrieveCell(i10) != null) {
                return i10 + 1;
            }
        } while (i10 >= 0);
        return 0;
    }

    private void removeCell(HSSFCell hSSFCell, boolean z10) {
        int columnIndex = hSSFCell.getColumnIndex();
        if (columnIndex < 0) {
            throw new RuntimeException("Negative cell indexes not allowed");
        }
        HSSFCell[] hSSFCellArr = this.cells;
        if (columnIndex >= hSSFCellArr.length || hSSFCell != hSSFCellArr[columnIndex]) {
            throw new RuntimeException("Specified cell is not from this row");
        }
        if (hSSFCell.isPartOfArrayFormulaGroup()) {
            hSSFCell.notifyArrayFormulaChanging();
        }
        this.cells[columnIndex] = null;
        if (z10) {
            this.sheet.getSheet().removeValueRecord(getRowNum(), hSSFCell.getCellValueRecord());
        }
        if (hSSFCell.getColumnIndex() + 1 == this.row.getLastCol()) {
            RowRecord rowRecord = this.row;
            rowRecord.setLastCol(calculateNewLastCellPlusOne(rowRecord.getLastCol()));
        }
        if (hSSFCell.getColumnIndex() == this.row.getFirstCol()) {
            RowRecord rowRecord2 = this.row;
            rowRecord2.setFirstCol(calculateNewFirstCell(rowRecord2.getFirstCol()));
        }
    }

    private HSSFCell retrieveCell(int i10) {
        if (i10 < 0) {
            return null;
        }
        HSSFCell[] hSSFCellArr = this.cells;
        if (i10 >= hSSFCellArr.length) {
            return null;
        }
        return hSSFCellArr[i10];
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.IRow
    public Iterator<ICell> cellIterator() {
        return new CellIterator();
    }

    public int compareTo(Object obj) {
        HSSFRow hSSFRow = (HSSFRow) obj;
        if (getRowNum() == hSSFRow.getRowNum()) {
            return 0;
        }
        return (getRowNum() >= hSSFRow.getRowNum() && getRowNum() > hSSFRow.getRowNum()) ? 1 : -1;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.IRow
    public HSSFCell createCell(int i10) {
        return createCell(i10, 3);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.IRow
    public HSSFCell createCell(int i10, int i11) {
        short s10 = (short) i10;
        if (i10 > 32767) {
            s10 = (short) (Variant.VT_ILLEGAL - i10);
        }
        HSSFCell hSSFCell = new HSSFCell(this.book, this.sheet, getRowNum(), s10, i11);
        addCell(hSSFCell);
        this.sheet.getSheet().addValueRecord(getRowNum(), hSSFCell.getCellValueRecord());
        return hSSFCell;
    }

    public HSSFCell createCell(short s10) {
        return createCell((int) s10);
    }

    public HSSFCell createCell(short s10, int i10) {
        return createCell((int) s10, i10);
    }

    public HSSFCell createCellFromRecord(CellValueRecordInterface cellValueRecordInterface) {
        HSSFCell hSSFCell = new HSSFCell(this.book, this.sheet, cellValueRecordInterface);
        addCell(hSSFCell);
        short column = cellValueRecordInterface.getColumn();
        if (!this.row.isEmpty()) {
            if (column < this.row.getFirstCol()) {
                this.row.setFirstCol(column);
            } else if (column > this.row.getLastCol()) {
            }
            return hSSFCell;
        }
        this.row.setFirstCol(column);
        this.row.setLastCol(column + 1);
        return hSSFCell;
    }

    public boolean equals(Object obj) {
        return (obj instanceof HSSFRow) && getRowNum() == ((HSSFRow) obj).getRowNum();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.IRow
    public HSSFCell getCell(int i10) {
        return getCell(i10, this.book.getMissingCellPolicy());
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.IRow
    public HSSFCell getCell(int i10, IRow.MissingCellPolicy missingCellPolicy) {
        HSSFCell hSSFCellRetrieveCell = retrieveCell(i10);
        if (missingCellPolicy == IRow.RETURN_NULL_AND_BLANK) {
            return hSSFCellRetrieveCell;
        }
        if (missingCellPolicy == IRow.RETURN_BLANK_AS_NULL) {
            if (hSSFCellRetrieveCell != null && hSSFCellRetrieveCell.getCellType() == 3) {
                return null;
            }
            return hSSFCellRetrieveCell;
        }
        if (missingCellPolicy == IRow.CREATE_NULL_AS_BLANK) {
            return hSSFCellRetrieveCell == null ? createCell(i10, 3) : hSSFCellRetrieveCell;
        }
        StringBuilder sb2 = new StringBuilder("Illegal policy ");
        sb2.append(missingCellPolicy);
        sb2.append(" (");
        throw new IllegalArgumentException(j.j(sb2, missingCellPolicy.f2534id, ")"));
    }

    public HSSFCell getCell(short s10) {
        return getCell(s10 & 65535);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.IRow
    public short getFirstCellNum() {
        if (this.row.isEmpty()) {
            return (short) -1;
        }
        return (short) this.row.getFirstCol();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.IRow
    public short getHeight() {
        short height = this.row.getHeight();
        return (Short.MIN_VALUE & height) != 0 ? this.sheet.getSheet().getDefaultRowHeight() : (short) (height & IFont.COLOR_NORMAL);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.IRow
    public float getHeightInPoints() {
        return getHeight() / 20.0f;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.IRow
    public short getLastCellNum() {
        if (this.row.isEmpty()) {
            return (short) -1;
        }
        return (short) this.row.getLastCol();
    }

    public int getOutlineLevel() {
        return this.row.getOutlineLevel();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.IRow
    public int getPhysicalNumberOfCells() {
        int i10 = 0;
        int i11 = 0;
        while (true) {
            HSSFCell[] hSSFCellArr = this.cells;
            if (i10 >= hSSFCellArr.length) {
                return i11;
            }
            if (hSSFCellArr[i10] != null) {
                i11++;
            }
            i10++;
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.IRow
    public int getRowNum() {
        return this.rowNum;
    }

    public int getRowPixelHeight() {
        return this.rowPixelHeight;
    }

    public RowRecord getRowRecord() {
        return this.row;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.IRow
    public HSSFCellStyle getRowStyle() {
        if (!isFormatted()) {
            return null;
        }
        short xFIndex = this.row.getXFIndex();
        return new HSSFCellStyle(xFIndex, this.book.getWorkbook().getExFormatAt(xFIndex), this.book);
    }

    public int getRowStyleIndex() {
        if (isFormatted()) {
            return this.row.getXFIndex();
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.IRow
    public HSSFSheet getSheet() {
        return this.sheet;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.IRow
    public boolean getZeroHeight() {
        return this.row.getZeroHeight();
    }

    public boolean isEmpty() {
        return this.row.isEmpty();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.IRow
    public boolean isFormatted() {
        return this.row.getFormatted();
    }

    @Override // java.lang.Iterable
    public Iterator<ICell> iterator() {
        return cellIterator();
    }

    public void moveCell(HSSFCell hSSFCell, short s10) {
        HSSFCell[] hSSFCellArr = this.cells;
        if (hSSFCellArr.length > s10 && hSSFCellArr[s10] != null) {
            throw new IllegalArgumentException(j.h("Asked to move cell to column ", s10, " but there's already a cell there"));
        }
        if (!hSSFCellArr[hSSFCell.getColumnIndex()].equals(hSSFCell)) {
            throw new IllegalArgumentException("Asked to move a cell, but it didn't belong to our row");
        }
        removeCell(hSSFCell, false);
        hSSFCell.updateCellNum(s10);
        addCell(hSSFCell);
    }

    public void removeAllCells() {
        int i10 = 0;
        while (true) {
            HSSFCell[] hSSFCellArr = this.cells;
            if (i10 >= hSSFCellArr.length) {
                this.cells = new HSSFCell[5];
                return;
            }
            HSSFCell hSSFCell = hSSFCellArr[i10];
            if (hSSFCell != null) {
                removeCell(hSSFCell, true);
            }
            i10++;
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.IRow
    public void removeCell(ICell iCell) {
        if (iCell == null) {
            throw new IllegalArgumentException("cell must not be null");
        }
        removeCell((HSSFCell) iCell, true);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.IRow
    public void setHeight(short s10) {
        if (s10 == -1) {
            this.row.setHeight((short) -32513);
        } else {
            this.row.setBadFontHeight(true);
            this.row.setHeight(s10);
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.IRow
    public void setHeightInPoints(float f10) {
        if (f10 == -1.0f) {
            this.row.setHeight((short) -32513);
        } else {
            this.row.setBadFontHeight(true);
            this.row.setHeight((short) (f10 * 20.0f));
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.IRow
    public void setRowNum(int i10) {
        int lastRowIndex = SpreadsheetVersion.EXCEL97.getLastRowIndex();
        if (i10 < 0 || i10 > lastRowIndex) {
            throw new IllegalArgumentException(i.h("Invalid row number (", i10, ") outside allowable range (0..", lastRowIndex, ")"));
        }
        this.rowNum = i10;
        RowRecord rowRecord = this.row;
        if (rowRecord != null) {
            rowRecord.setRowNumber(i10);
        }
    }

    public void setRowPixelHeight(int i10) {
        this.rowPixelHeight = i10;
    }

    public void setRowStyle(HSSFCellStyle hSSFCellStyle) {
        this.row.setFormatted(true);
        this.row.setXFIndex(hSSFCellStyle.getIndex());
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.IRow
    public void setRowStyle(ICellStyle iCellStyle) {
        setRowStyle((HSSFCellStyle) iCellStyle);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.IRow
    public void setZeroHeight(boolean z10) {
        this.row.setZeroHeight(z10);
    }
}
