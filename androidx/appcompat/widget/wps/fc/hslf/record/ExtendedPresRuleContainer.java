package androidx.appcompat.widget.wps.fc.hslf.record;

import java.io.OutputStream;
import java.util.Vector;

/* JADX INFO: loaded from: classes.dex */
public class ExtendedPresRuleContainer extends PositionDependentRecordContainer {
    private static long _type = 4014;
    private ExtendedParaAtomsSet[] _extendedAtomsSets;
    private byte[] _header;

    public class ExtendedParaAtomsSet {
        private ExtendedParagraphAtom _extendedParaAtom;
        private ExtendedParagraphHeaderAtom _extendedParaHeaderAtom;

        public ExtendedParaAtomsSet(ExtendedParagraphHeaderAtom extendedParagraphHeaderAtom, ExtendedParagraphAtom extendedParagraphAtom) {
            this._extendedParaHeaderAtom = extendedParagraphHeaderAtom;
            this._extendedParaAtom = extendedParagraphAtom;
        }

        public void dispose() {
            ExtendedParagraphHeaderAtom extendedParagraphHeaderAtom = this._extendedParaHeaderAtom;
            if (extendedParagraphHeaderAtom != null) {
                extendedParagraphHeaderAtom.dispose();
                this._extendedParaHeaderAtom = null;
            }
            ExtendedParagraphAtom extendedParagraphAtom = this._extendedParaAtom;
            if (extendedParagraphAtom != null) {
                extendedParagraphAtom.dispose();
                this._extendedParaAtom = null;
            }
        }

        public ExtendedParagraphAtom getExtendedParaAtom() {
            return this._extendedParaAtom;
        }

        public ExtendedParagraphHeaderAtom getExtendedParaHeaderAtom() {
            return this._extendedParaHeaderAtom;
        }
    }

    public ExtendedPresRuleContainer(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[8];
        this._header = bArr2;
        int i12 = 0;
        System.arraycopy(bArr, i10, bArr2, 0, 8);
        this._children = Record.findChildRecords(bArr, i10 + 8, i11 - 8);
        Vector vector = new Vector();
        while (true) {
            Record[] recordArr = this._children;
            if (i12 >= recordArr.length) {
                this._extendedAtomsSets = (ExtendedParaAtomsSet[]) vector.toArray(new ExtendedParaAtomsSet[vector.size()]);
                return;
            }
            if (recordArr[i12] instanceof ExtendedParagraphAtom) {
                for (int i13 = i12 - 1; i13 >= 0; i13--) {
                    Record[] recordArr2 = this._children;
                    Record record = recordArr2[i13];
                    if (record instanceof ExtendedParagraphHeaderAtom) {
                        vector.add(new ExtendedParaAtomsSet((ExtendedParagraphHeaderAtom) record, (ExtendedParagraphAtom) recordArr2[i12]));
                        break;
                    }
                }
            }
            i12++;
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.hslf.record.RecordContainer, androidx.appcompat.widget.wps.fc.hslf.record.Record
    public void dispose() {
        this._header = null;
        ExtendedParaAtomsSet[] extendedParaAtomsSetArr = this._extendedAtomsSets;
        if (extendedParaAtomsSetArr != null) {
            for (ExtendedParaAtomsSet extendedParaAtomsSet : extendedParaAtomsSetArr) {
                extendedParaAtomsSet.dispose();
            }
            this._extendedAtomsSets = null;
        }
    }

    public ExtendedParaAtomsSet[] getExtendedParaAtomsSets() {
        return this._extendedAtomsSets;
    }

    @Override // androidx.appcompat.widget.wps.fc.hslf.record.Record
    public long getRecordType() {
        return _type;
    }

    public void writeOut(OutputStream outputStream) {
    }
}
