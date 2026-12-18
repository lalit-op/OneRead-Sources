package androidx.appcompat.widget.wps.fc.hslf.record;

import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class List extends PositionDependentRecordContainer {
    private ExtendedPresRuleContainer _extendedPresRuleContainer;
    private byte[] _header;

    public List(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[8];
        this._header = bArr2;
        System.arraycopy(bArr, i10, bArr2, 0, 8);
        Record[] recordArrFindChildRecords = Record.findChildRecords(bArr, i10 + 8, i11 - 8);
        this._children = recordArrFindChildRecords;
        findExtendedPreRuleRecord(recordArrFindChildRecords);
    }

    private void findExtendedPreRuleRecord(Record[] recordArr) {
        for (int i10 = 0; i10 < recordArr.length; i10++) {
            Record record = recordArr[i10];
            if (record instanceof ExtendedPresRuleContainer) {
                this._extendedPresRuleContainer = (ExtendedPresRuleContainer) record;
            } else if (!record.isAnAtom()) {
                findExtendedPreRuleRecord(recordArr[i10].getChildRecords());
            }
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.hslf.record.RecordContainer, androidx.appcompat.widget.wps.fc.hslf.record.Record
    public void dispose() {
        this._header = null;
        ExtendedPresRuleContainer extendedPresRuleContainer = this._extendedPresRuleContainer;
        if (extendedPresRuleContainer != null) {
            extendedPresRuleContainer.dispose();
            this._extendedPresRuleContainer = null;
        }
    }

    public ExtendedPresRuleContainer getExtendedPresRuleContainer() {
        return this._extendedPresRuleContainer;
    }

    @Override // androidx.appcompat.widget.wps.fc.hslf.record.Record
    public long getRecordType() {
        return RecordTypes.List.typeID;
    }

    public void writeOut(OutputStream outputStream) {
    }
}
