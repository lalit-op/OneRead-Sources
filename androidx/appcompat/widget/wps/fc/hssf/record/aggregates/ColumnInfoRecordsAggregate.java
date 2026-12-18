package androidx.appcompat.widget.wps.fc.hssf.record.aggregates;

import a.a;
import alldocumentreader.office.viewer.filereader.utils.d;
import androidx.appcompat.widget.wps.fc.hssf.model.RecordStream;
import androidx.appcompat.widget.wps.fc.hssf.record.ColumnInfoRecord;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ColumnInfoRecordsAggregate extends RecordAggregate {
    private final List records;

    public static final class CIRComparator implements Comparator {
        public static final Comparator instance = new CIRComparator();

        private CIRComparator() {
        }

        public static int compareColInfos(ColumnInfoRecord columnInfoRecord, ColumnInfoRecord columnInfoRecord2) {
            return columnInfoRecord.getFirstColumn() - columnInfoRecord2.getFirstColumn();
        }

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            return compareColInfos((ColumnInfoRecord) obj, (ColumnInfoRecord) obj2);
        }
    }

    public ColumnInfoRecordsAggregate() {
        this.records = new ArrayList();
    }

    public ColumnInfoRecordsAggregate(RecordStream recordStream) {
        this();
        ColumnInfoRecord columnInfoRecord = null;
        boolean z10 = true;
        while (recordStream.peekNextClass() == ColumnInfoRecord.class) {
            ColumnInfoRecord columnInfoRecord2 = (ColumnInfoRecord) recordStream.getNext();
            this.records.add(columnInfoRecord2);
            if (columnInfoRecord != null && CIRComparator.compareColInfos(columnInfoRecord, columnInfoRecord2) > 0) {
                z10 = false;
            }
            columnInfoRecord = columnInfoRecord2;
        }
        if (this.records.size() < 1) {
            throw new RuntimeException("No column info records found");
        }
        if (z10) {
            return;
        }
        Collections.sort(this.records, CIRComparator.instance);
    }

    private void attemptMergeColInfoRecords(int i10) {
        int size = this.records.size();
        if (i10 < 0 || i10 >= size) {
            StringBuilder sbI = a.i("colInfoIx ", i10, " is out of range (0..");
            sbI.append(size - 1);
            sbI.append(")");
            throw new IllegalArgumentException(sbI.toString());
        }
        ColumnInfoRecord colInfo = getColInfo(i10);
        int i11 = i10 + 1;
        if (i11 < size && mergeColInfoRecords(colInfo, getColInfo(i11))) {
            this.records.remove(i11);
        }
        if (i10 <= 0 || !mergeColInfoRecords(getColInfo(i10 - 1), colInfo)) {
            return;
        }
        this.records.remove(i10);
    }

    private static ColumnInfoRecord copyColInfo(ColumnInfoRecord columnInfoRecord) {
        return (ColumnInfoRecord) columnInfoRecord.clone();
    }

    private int findColInfoIdx(int i10, int i11) {
        if (i10 < 0) {
            throw new IllegalArgumentException(d.b("column parameter out of range: ", i10));
        }
        if (i11 < 0) {
            throw new IllegalArgumentException(d.b("fromIdx parameter out of range: ", i11));
        }
        while (i11 < this.records.size()) {
            ColumnInfoRecord colInfo = getColInfo(i11);
            if (colInfo.containsColumn(i10)) {
                return i11;
            }
            if (colInfo.getFirstColumn() > i10) {
                return -1;
            }
            i11++;
        }
        return -1;
    }

    private int findEndOfColumnOutlineGroup(int i10) {
        ColumnInfoRecord columnInfoRecord = (ColumnInfoRecord) this.records.get(i10);
        int outlineLevel = columnInfoRecord.getOutlineLevel();
        while (i10 < this.records.size() - 1) {
            int i11 = i10 + 1;
            ColumnInfoRecord columnInfoRecord2 = (ColumnInfoRecord) this.records.get(i11);
            if (!columnInfoRecord.isAdjacentBefore(columnInfoRecord2) || columnInfoRecord2.getOutlineLevel() < outlineLevel) {
                break;
            }
            columnInfoRecord = columnInfoRecord2;
            i10 = i11;
        }
        return i10;
    }

    private int findStartOfColumnOutlineGroup(int i10) {
        ColumnInfoRecord columnInfoRecord = (ColumnInfoRecord) this.records.get(i10);
        int outlineLevel = columnInfoRecord.getOutlineLevel();
        while (i10 != 0) {
            ColumnInfoRecord columnInfoRecord2 = (ColumnInfoRecord) this.records.get(i10 - 1);
            if (!columnInfoRecord2.isAdjacentBefore(columnInfoRecord) || columnInfoRecord2.getOutlineLevel() < outlineLevel) {
                break;
            }
            i10--;
            columnInfoRecord = columnInfoRecord2;
        }
        return i10;
    }

    private void insertColumn(int i10, ColumnInfoRecord columnInfoRecord) {
        this.records.add(i10, columnInfoRecord);
    }

    private boolean isColumnGroupCollapsed(int i10) {
        int iFindEndOfColumnOutlineGroup = findEndOfColumnOutlineGroup(i10);
        int i11 = iFindEndOfColumnOutlineGroup + 1;
        if (i11 >= this.records.size()) {
            return false;
        }
        ColumnInfoRecord colInfo = getColInfo(i11);
        if (getColInfo(iFindEndOfColumnOutlineGroup).isAdjacentBefore(colInfo)) {
            return colInfo.getCollapsed();
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0047  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    private boolean isColumnGroupHiddenByParent(int i10) {
        int outlineLevel;
        boolean hidden;
        boolean hidden2;
        int iFindEndOfColumnOutlineGroup = findEndOfColumnOutlineGroup(i10);
        int outlineLevel2 = 0;
        if (iFindEndOfColumnOutlineGroup < this.records.size()) {
            ColumnInfoRecord colInfo = getColInfo(iFindEndOfColumnOutlineGroup + 1);
            if (getColInfo(iFindEndOfColumnOutlineGroup).isAdjacentBefore(colInfo)) {
                outlineLevel = colInfo.getOutlineLevel();
                hidden = colInfo.getHidden();
            } else {
                outlineLevel = 0;
                hidden = false;
            }
        } else {
            outlineLevel = 0;
            hidden = false;
        }
        int iFindStartOfColumnOutlineGroup = findStartOfColumnOutlineGroup(i10);
        if (iFindStartOfColumnOutlineGroup > 0) {
            ColumnInfoRecord colInfo2 = getColInfo(iFindStartOfColumnOutlineGroup - 1);
            if (colInfo2.isAdjacentBefore(getColInfo(iFindStartOfColumnOutlineGroup))) {
                outlineLevel2 = colInfo2.getOutlineLevel();
                hidden2 = colInfo2.getHidden();
            } else {
                hidden2 = false;
            }
        } else {
            hidden2 = false;
        }
        return outlineLevel > outlineLevel2 ? hidden : hidden2;
    }

    private static boolean mergeColInfoRecords(ColumnInfoRecord columnInfoRecord, ColumnInfoRecord columnInfoRecord2) {
        if (!columnInfoRecord.isAdjacentBefore(columnInfoRecord2) || !columnInfoRecord.formatMatches(columnInfoRecord2)) {
            return false;
        }
        columnInfoRecord.setLastColumn(columnInfoRecord2.getLastColumn());
        return true;
    }

    private static void setColumnInfoFields(ColumnInfoRecord columnInfoRecord, Short sh2, Integer num, Integer num2, Boolean bool, Boolean bool2) {
        if (sh2 != null) {
            columnInfoRecord.setXFIndex(sh2.shortValue());
        }
        if (num != null) {
            columnInfoRecord.setColumnWidth(num.intValue());
        }
        if (num2 != null) {
            columnInfoRecord.setOutlineLevel(num2.shortValue());
        }
        if (bool != null) {
            columnInfoRecord.setHidden(bool.booleanValue());
        }
        if (bool2 != null) {
            columnInfoRecord.setCollapsed(bool2.booleanValue());
        }
    }

    private int setGroupHidden(int i10, int i11, boolean z10) {
        ColumnInfoRecord colInfo = getColInfo(i10);
        while (i10 < this.records.size()) {
            colInfo.setHidden(z10);
            i10++;
            if (i10 < this.records.size()) {
                ColumnInfoRecord colInfo2 = getColInfo(i10);
                if (!colInfo.isAdjacentBefore(colInfo2) || colInfo2.getOutlineLevel() < i11) {
                    break;
                }
                colInfo = colInfo2;
            }
        }
        return colInfo.getLastColumn();
    }

    public Object clone() {
        ColumnInfoRecordsAggregate columnInfoRecordsAggregate = new ColumnInfoRecordsAggregate();
        for (int i10 = 0; i10 < this.records.size(); i10++) {
            columnInfoRecordsAggregate.records.add(((ColumnInfoRecord) this.records.get(i10)).clone());
        }
        return columnInfoRecordsAggregate;
    }

    public void collapseColumn(int i10) {
        int iFindColInfoIdx = findColInfoIdx(i10, 0);
        if (iFindColInfoIdx == -1) {
            return;
        }
        int iFindStartOfColumnOutlineGroup = findStartOfColumnOutlineGroup(iFindColInfoIdx);
        setColumn(setGroupHidden(iFindStartOfColumnOutlineGroup, getColInfo(iFindStartOfColumnOutlineGroup).getOutlineLevel(), true) + 1, null, null, null, null, Boolean.TRUE);
    }

    public void expandColumn(int i10) {
        int iFindColInfoIdx = findColInfoIdx(i10, 0);
        if (iFindColInfoIdx != -1 && isColumnGroupCollapsed(iFindColInfoIdx)) {
            int iFindEndOfColumnOutlineGroup = findEndOfColumnOutlineGroup(iFindColInfoIdx);
            ColumnInfoRecord colInfo = getColInfo(iFindEndOfColumnOutlineGroup);
            if (!isColumnGroupHiddenByParent(iFindColInfoIdx)) {
                int outlineLevel = colInfo.getOutlineLevel();
                for (int iFindStartOfColumnOutlineGroup = findStartOfColumnOutlineGroup(iFindColInfoIdx); iFindStartOfColumnOutlineGroup <= iFindEndOfColumnOutlineGroup; iFindStartOfColumnOutlineGroup++) {
                    ColumnInfoRecord colInfo2 = getColInfo(iFindStartOfColumnOutlineGroup);
                    if (outlineLevel == colInfo2.getOutlineLevel()) {
                        colInfo2.setHidden(false);
                    }
                }
            }
            setColumn(colInfo.getLastColumn() + 1, null, null, null, null, Boolean.FALSE);
        }
    }

    public ColumnInfoRecord findColumnInfo(int i10) {
        int size = this.records.size();
        for (int i11 = 0; i11 < size; i11++) {
            ColumnInfoRecord colInfo = getColInfo(i11);
            if (colInfo.containsColumn(i10)) {
                return colInfo;
            }
        }
        return null;
    }

    public ColumnInfoRecord getColInfo(int i10) {
        return (ColumnInfoRecord) this.records.get(i10);
    }

    public int getMaxOutlineLevel() {
        int size = this.records.size();
        int iMax = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iMax = Math.max(getColInfo(i10).getOutlineLevel(), iMax);
        }
        return iMax;
    }

    public int getNumColumns() {
        return this.records.size();
    }

    public void groupColumnRange(int i10, int i11, boolean z10) {
        int iMax;
        int iMin;
        int i12 = 0;
        while (i10 <= i11) {
            int iFindColInfoIdx = findColInfoIdx(i10, i12);
            if (iFindColInfoIdx != -1) {
                int outlineLevel = getColInfo(iFindColInfoIdx).getOutlineLevel();
                iMin = Math.min(7, Math.max(0, z10 ? outlineLevel + 1 : outlineLevel - 1));
                iMax = Math.max(0, iFindColInfoIdx - 1);
            } else {
                iMax = i12;
                iMin = 1;
            }
            setColumn(i10, null, null, Integer.valueOf(iMin), null, null);
            i10++;
            i12 = iMax;
        }
    }

    public void insertColumn(ColumnInfoRecord columnInfoRecord) {
        this.records.add(columnInfoRecord);
        Collections.sort(this.records, CIRComparator.instance);
    }

    public void setColumn(int i10, Short sh2, Integer num, Integer num2, Boolean bool, Boolean bool2) {
        ColumnInfoRecord columnInfoRecord;
        int i11 = 0;
        while (true) {
            if (i11 < this.records.size()) {
                columnInfoRecord = (ColumnInfoRecord) this.records.get(i11);
                if (columnInfoRecord.containsColumn(i10)) {
                    break;
                } else if (columnInfoRecord.getFirstColumn() <= i10) {
                    i11++;
                }
            }
            columnInfoRecord = null;
            break;
        }
        ColumnInfoRecord columnInfoRecord2 = columnInfoRecord;
        if (columnInfoRecord2 == null) {
            ColumnInfoRecord columnInfoRecord3 = new ColumnInfoRecord();
            columnInfoRecord3.setFirstColumn(i10);
            columnInfoRecord3.setLastColumn(i10);
            setColumnInfoFields(columnInfoRecord3, sh2, num, num2, bool, bool2);
            insertColumn(i11, columnInfoRecord3);
        } else {
            if (!((sh2 != null && columnInfoRecord2.getXFIndex() != sh2.shortValue()) || (num != null && columnInfoRecord2.getColumnWidth() != num.shortValue()) || (num2 != null && columnInfoRecord2.getOutlineLevel() != num2.intValue()) || (bool != null && columnInfoRecord2.getHidden() != bool.booleanValue()) || (bool2 != null && columnInfoRecord2.getCollapsed() != bool2.booleanValue()))) {
                return;
            }
            if (columnInfoRecord2.getFirstColumn() != i10 || columnInfoRecord2.getLastColumn() != i10) {
                if (columnInfoRecord2.getFirstColumn() == i10 || columnInfoRecord2.getLastColumn() == i10) {
                    if (columnInfoRecord2.getFirstColumn() == i10) {
                        columnInfoRecord2.setFirstColumn(i10 + 1);
                    } else {
                        columnInfoRecord2.setLastColumn(i10 - 1);
                        i11++;
                    }
                    ColumnInfoRecord columnInfoRecordCopyColInfo = copyColInfo(columnInfoRecord2);
                    columnInfoRecordCopyColInfo.setFirstColumn(i10);
                    columnInfoRecordCopyColInfo.setLastColumn(i10);
                    setColumnInfoFields(columnInfoRecordCopyColInfo, sh2, num, num2, bool, bool2);
                    insertColumn(i11, columnInfoRecordCopyColInfo);
                    attemptMergeColInfoRecords(i11);
                    return;
                }
                ColumnInfoRecord columnInfoRecordCopyColInfo2 = copyColInfo(columnInfoRecord2);
                ColumnInfoRecord columnInfoRecordCopyColInfo3 = copyColInfo(columnInfoRecord2);
                int lastColumn = columnInfoRecord2.getLastColumn();
                columnInfoRecord2.setLastColumn(i10 - 1);
                columnInfoRecordCopyColInfo2.setFirstColumn(i10);
                columnInfoRecordCopyColInfo2.setLastColumn(i10);
                setColumnInfoFields(columnInfoRecordCopyColInfo2, sh2, num, num2, bool, bool2);
                int i12 = i11 + 1;
                insertColumn(i12, columnInfoRecordCopyColInfo2);
                columnInfoRecordCopyColInfo3.setFirstColumn(i10 + 1);
                columnInfoRecordCopyColInfo3.setLastColumn(lastColumn);
                insertColumn(i12 + 1, columnInfoRecordCopyColInfo3);
                return;
            }
            setColumnInfoFields(columnInfoRecord2, sh2, num, num2, bool, bool2);
        }
        attemptMergeColInfoRecords(i11);
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.record.aggregates.RecordAggregate
    public void visitContainedRecords(RecordAggregate.RecordVisitor recordVisitor) {
        int size = this.records.size();
        if (size < 1) {
            return;
        }
        ColumnInfoRecord columnInfoRecord = null;
        int i10 = 0;
        while (i10 < size) {
            ColumnInfoRecord columnInfoRecord2 = (ColumnInfoRecord) this.records.get(i10);
            recordVisitor.visitRecord(columnInfoRecord2);
            if (columnInfoRecord != null && CIRComparator.compareColInfos(columnInfoRecord, columnInfoRecord2) > 0) {
                throw new RuntimeException("Column info records are out of order");
            }
            i10++;
            columnInfoRecord = columnInfoRecord2;
        }
    }
}
