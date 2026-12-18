package androidx.appcompat.widget.wps.fc.hssf.eventusermodel;

import androidx.appcompat.widget.wps.fc.hssf.eventusermodel.dummyrecord.LastCellOfRowDummyRecord;
import androidx.appcompat.widget.wps.fc.hssf.eventusermodel.dummyrecord.MissingCellDummyRecord;
import androidx.appcompat.widget.wps.fc.hssf.eventusermodel.dummyrecord.MissingRowDummyRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.BOFRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.CellValueRecordInterface;
import androidx.appcompat.widget.wps.fc.hssf.record.MulBlankRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.MulRKRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.NoteRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.Record;
import androidx.appcompat.widget.wps.fc.hssf.record.RecordFactory;
import androidx.appcompat.widget.wps.fc.hssf.record.RowRecord;

/* JADX INFO: loaded from: classes.dex */
public final class MissingRecordAwareHSSFListener implements HSSFListener {
    private HSSFListener childListener;
    private int lastCellColumn;
    private int lastCellRow;
    private int lastRowRow;

    public MissingRecordAwareHSSFListener(HSSFListener hSSFListener) {
        resetCounts();
        this.childListener = hSSFListener;
    }

    private void resetCounts() {
        this.lastRowRow = -1;
        this.lastCellRow = -1;
        this.lastCellColumn = -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.appcompat.widget.wps.fc.hssf.eventusermodel.HSSFListener
    public void processRecord(Record record) {
        int row;
        int column;
        int i10;
        Object[] objArr = 0;
        objArr = 0;
        objConvertRKRecords = null;
        objConvertRKRecords = null;
        objConvertRKRecords = null;
        Object objConvertRKRecords = null;
        if (record instanceof CellValueRecordInterface) {
            CellValueRecordInterface cellValueRecordInterface = (CellValueRecordInterface) record;
            row = cellValueRecordInterface.getRow();
            column = cellValueRecordInterface.getColumn();
        } else {
            short sid = record.getSid();
            if (sid != 28) {
                if (sid == 520) {
                    RowRecord rowRecord = (RowRecord) record;
                    if (this.lastRowRow + 1 < rowRecord.getRowNumber()) {
                        int i11 = this.lastRowRow;
                        while (true) {
                            i11++;
                            if (i11 >= rowRecord.getRowNumber()) {
                                break;
                            } else {
                                this.childListener.processRecord(new MissingRowDummyRecord(i11));
                            }
                        }
                    }
                    this.lastRowRow = rowRecord.getRowNumber();
                } else {
                    if (sid == 1212) {
                        this.childListener.processRecord(record);
                        return;
                    }
                    if (sid == 2057) {
                        BOFRecord bOFRecord = (BOFRecord) record;
                        if (bOFRecord.getType() == 5 || bOFRecord.getType() == 16) {
                            resetCounts();
                        }
                    } else if (sid == 189) {
                        objConvertRKRecords = RecordFactory.convertRKRecords((MulRKRecord) record);
                    } else if (sid == 190) {
                        objConvertRKRecords = RecordFactory.convertBlankRecords((MulBlankRecord) record);
                    }
                }
                column = -1;
                row = -1;
                objArr = objConvertRKRecords;
            } else {
                NoteRecord noteRecord = (NoteRecord) record;
                row = noteRecord.getRow();
                column = noteRecord.getColumn();
            }
        }
        if (objArr != 0 && objArr.length > 0) {
            row = objArr[0].getRow();
            column = objArr[0].getColumn();
        }
        int i12 = this.lastCellRow;
        if (row != i12 && i12 > -1) {
            while (i12 < row) {
                this.childListener.processRecord(new LastCellOfRowDummyRecord(i12, i12 == this.lastCellRow ? this.lastCellColumn : -1));
                i12++;
            }
        }
        int i13 = this.lastCellRow;
        if (i13 != -1 && (i10 = this.lastCellColumn) != -1 && row == -1) {
            this.childListener.processRecord(new LastCellOfRowDummyRecord(i13, i10));
            this.lastCellRow = -1;
            this.lastCellColumn = -1;
        }
        if (row != this.lastCellRow) {
            this.lastCellColumn = -1;
        }
        int i14 = this.lastCellColumn;
        if (i14 != column - 1) {
            while (true) {
                i14++;
                if (i14 >= column) {
                    break;
                } else {
                    this.childListener.processRecord(new MissingCellDummyRecord(row, i14));
                }
            }
        }
        if (objArr != 0 && objArr.length > 0) {
            column = objArr[objArr.length - 1].getColumn();
        }
        if (column != -1) {
            this.lastCellColumn = column;
            this.lastCellRow = row;
        }
        if (objArr == 0 || objArr.length <= 0) {
            this.childListener.processRecord(record);
            return;
        }
        for (LastCellOfRowDummyRecord lastCellOfRowDummyRecord : objArr) {
            this.childListener.processRecord(lastCellOfRowDummyRecord);
        }
    }
}
