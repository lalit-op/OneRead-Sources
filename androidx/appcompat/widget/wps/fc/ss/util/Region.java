package androidx.appcompat.widget.wps.fc.ss.util;

/* JADX INFO: loaded from: classes.dex */
public class Region implements Comparable<Region> {
    private short _colFrom;
    private short _colTo;
    private int _rowFrom;
    private int _rowTo;

    public Region() {
    }

    public Region(int i10, short s10, int i11, short s11) {
        this._rowFrom = i10;
        this._rowTo = i11;
        this._colFrom = s10;
        this._colTo = s11;
    }

    public Region(String str) {
        CellReference cellReference = new CellReference(str.substring(0, str.indexOf(":")));
        CellReference cellReference2 = new CellReference(str.substring(str.indexOf(":") + 1));
        this._rowFrom = cellReference.getRow();
        this._colFrom = cellReference.getCol();
        this._rowTo = cellReference2.getRow();
        this._colTo = cellReference2.getCol();
    }

    public static Region[] convertCellRangesToRegions(HSSFCellRangeAddress[] hSSFCellRangeAddressArr) {
        int length = hSSFCellRangeAddressArr.length;
        if (length < 1) {
            return new Region[0];
        }
        Region[] regionArr = new Region[length];
        for (int i10 = 0; i10 != length; i10++) {
            regionArr[i10] = convertToRegion(hSSFCellRangeAddressArr[i10]);
        }
        return regionArr;
    }

    public static HSSFCellRangeAddress[] convertRegionsToCellRanges(Region[] regionArr) {
        int length = regionArr.length;
        if (length < 1) {
            return new HSSFCellRangeAddress[0];
        }
        HSSFCellRangeAddress[] hSSFCellRangeAddressArr = new HSSFCellRangeAddress[length];
        for (int i10 = 0; i10 != length; i10++) {
            hSSFCellRangeAddressArr[i10] = convertToCellRangeAddress(regionArr[i10]);
        }
        return hSSFCellRangeAddressArr;
    }

    public static HSSFCellRangeAddress convertToCellRangeAddress(Region region) {
        return new HSSFCellRangeAddress(region.getRowFrom(), region.getRowTo(), region.getColumnFrom(), region.getColumnTo());
    }

    private static Region convertToRegion(HSSFCellRangeAddress hSSFCellRangeAddress) {
        return new Region(hSSFCellRangeAddress.getFirstRow(), (short) hSSFCellRangeAddress.getFirstColumn(), hSSFCellRangeAddress.getLastRow(), (short) hSSFCellRangeAddress.getLastColumn());
    }

    @Override // java.lang.Comparable
    public int compareTo(Region region) {
        if (getRowFrom() == region.getRowFrom() && getColumnFrom() == region.getColumnFrom() && getRowTo() == region.getRowTo() && getColumnTo() == region.getColumnTo()) {
            return 0;
        }
        return (getRowFrom() < region.getRowFrom() || getColumnFrom() < region.getColumnFrom() || getRowTo() < region.getRowTo() || getColumnTo() < region.getColumnTo()) ? 1 : -1;
    }

    public boolean contains(int i10, short s10) {
        return this._rowFrom <= i10 && this._rowTo >= i10 && this._colFrom <= s10 && this._colTo >= s10;
    }

    public boolean equals(Region region) {
        return compareTo(region) == 0;
    }

    public int getArea() {
        return ((this._colTo - this._colFrom) + 1) * ((this._rowTo - this._rowFrom) + 1);
    }

    public short getColumnFrom() {
        return this._colFrom;
    }

    public short getColumnTo() {
        return this._colTo;
    }

    public String getRegionRef() {
        return new CellReference(this._rowFrom, this._colFrom).formatAsString() + ":" + new CellReference(this._rowTo, this._colTo).formatAsString();
    }

    public int getRowFrom() {
        return this._rowFrom;
    }

    public int getRowTo() {
        return this._rowTo;
    }

    public void setColumnFrom(short s10) {
        this._colFrom = s10;
    }

    public void setColumnTo(short s10) {
        this._colTo = s10;
    }

    public void setRowFrom(int i10) {
        this._rowFrom = i10;
    }

    public void setRowTo(int i10) {
        this._rowTo = i10;
    }
}
