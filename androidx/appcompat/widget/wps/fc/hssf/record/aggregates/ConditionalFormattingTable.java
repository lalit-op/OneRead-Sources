package androidx.appcompat.widget.wps.fc.hssf.record.aggregates;

import a.a;
import androidx.appcompat.widget.wps.fc.hssf.formula.FormulaShifter;
import androidx.appcompat.widget.wps.fc.hssf.model.RecordStream;
import androidx.appcompat.widget.wps.fc.hssf.record.CFHeaderRecord;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ConditionalFormattingTable extends RecordAggregate {
    private final List _cfHeaders;

    public ConditionalFormattingTable() {
        this._cfHeaders = new ArrayList();
    }

    public ConditionalFormattingTable(RecordStream recordStream) {
        ArrayList arrayList = new ArrayList();
        while (recordStream.peekNextClass() == CFHeaderRecord.class) {
            arrayList.add(CFRecordsAggregate.createCFAggregate(recordStream));
        }
        this._cfHeaders = arrayList;
    }

    private void checkIndex(int i10) {
        if (i10 < 0 || i10 >= this._cfHeaders.size()) {
            StringBuilder sbI = a.i("Specified CF index ", i10, " is outside the allowable range (0..");
            sbI.append(this._cfHeaders.size() - 1);
            sbI.append(")");
            throw new IllegalArgumentException(sbI.toString());
        }
    }

    public int add(CFRecordsAggregate cFRecordsAggregate) {
        this._cfHeaders.add(cFRecordsAggregate);
        return this._cfHeaders.size() - 1;
    }

    public CFRecordsAggregate get(int i10) {
        checkIndex(i10);
        return (CFRecordsAggregate) this._cfHeaders.get(i10);
    }

    public void remove(int i10) {
        checkIndex(i10);
        this._cfHeaders.remove(i10);
    }

    public int size() {
        return this._cfHeaders.size();
    }

    public void updateFormulasAfterCellShift(FormulaShifter formulaShifter, int i10) {
        int i11 = 0;
        while (i11 < this._cfHeaders.size()) {
            if (!((CFRecordsAggregate) this._cfHeaders.get(i11)).updateFormulasAfterCellShift(formulaShifter, i10)) {
                this._cfHeaders.remove(i11);
                i11--;
            }
            i11++;
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.record.aggregates.RecordAggregate
    public void visitContainedRecords(RecordAggregate.RecordVisitor recordVisitor) {
        for (int i10 = 0; i10 < this._cfHeaders.size(); i10++) {
            ((CFRecordsAggregate) this._cfHeaders.get(i10)).visitContainedRecords(recordVisitor);
        }
    }
}
