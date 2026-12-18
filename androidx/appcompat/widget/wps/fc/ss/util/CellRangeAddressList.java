package androidx.appcompat.widget.wps.fc.ss.util;

import a.a;
import androidx.appcompat.widget.wps.fc.hssf.record.RecordInputStream;
import androidx.appcompat.widget.wps.fc.util.LittleEndianByteArrayOutputStream;
import androidx.appcompat.widget.wps.fc.util.LittleEndianOutput;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class CellRangeAddressList {
    protected final List _list;

    public CellRangeAddressList() {
        this._list = new ArrayList();
    }

    public CellRangeAddressList(int i10, int i11, int i12, int i13) {
        this();
        addCellRangeAddress(i10, i12, i11, i13);
    }

    public CellRangeAddressList(RecordInputStream recordInputStream) {
        this();
        int uShort = recordInputStream.readUShort();
        for (int i10 = 0; i10 < uShort; i10++) {
            this._list.add(new HSSFCellRangeAddress(recordInputStream));
        }
    }

    public static int getEncodedSize(int i10) {
        return HSSFCellRangeAddress.getEncodedSize(i10) + 2;
    }

    public void addCellRangeAddress(int i10, int i11, int i12, int i13) {
        addCellRangeAddress(new HSSFCellRangeAddress(i10, i12, i11, i13));
    }

    public void addCellRangeAddress(HSSFCellRangeAddress hSSFCellRangeAddress) {
        this._list.add(hSSFCellRangeAddress);
    }

    public CellRangeAddressList copy() {
        CellRangeAddressList cellRangeAddressList = new CellRangeAddressList();
        int size = this._list.size();
        for (int i10 = 0; i10 < size; i10++) {
            cellRangeAddressList.addCellRangeAddress(((HSSFCellRangeAddress) this._list.get(i10)).copy());
        }
        return cellRangeAddressList;
    }

    public int countRanges() {
        return this._list.size();
    }

    public HSSFCellRangeAddress getCellRangeAddress(int i10) {
        return (HSSFCellRangeAddress) this._list.get(i10);
    }

    public HSSFCellRangeAddress[] getCellRangeAddresses() {
        HSSFCellRangeAddress[] hSSFCellRangeAddressArr = new HSSFCellRangeAddress[this._list.size()];
        this._list.toArray(hSSFCellRangeAddressArr);
        return hSSFCellRangeAddressArr;
    }

    public int getSize() {
        return getEncodedSize(this._list.size());
    }

    public HSSFCellRangeAddress remove(int i10) {
        if (this._list.isEmpty()) {
            throw new RuntimeException("List is empty");
        }
        if (i10 >= 0 && i10 < this._list.size()) {
            return (HSSFCellRangeAddress) this._list.remove(i10);
        }
        StringBuilder sbI = a.i("Range index (", i10, ") is outside allowable range (0..");
        sbI.append(this._list.size() - 1);
        sbI.append(")");
        throw new RuntimeException(sbI.toString());
    }

    public int serialize(int i10, byte[] bArr) {
        int size = getSize();
        serialize(new LittleEndianByteArrayOutputStream(bArr, i10, size));
        return size;
    }

    public void serialize(LittleEndianOutput littleEndianOutput) {
        int size = this._list.size();
        littleEndianOutput.writeShort(size);
        for (int i10 = 0; i10 < size; i10++) {
            ((HSSFCellRangeAddress) this._list.get(i10)).serialize(littleEndianOutput);
        }
    }
}
