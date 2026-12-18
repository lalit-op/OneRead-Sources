package androidx.appcompat.widget.wps.fc.hslf.model;

import androidx.appcompat.widget.wps.fc.hslf.model.textproperties.TextProp;
import androidx.appcompat.widget.wps.fc.hslf.model.textproperties.TextPropCollection;
import androidx.appcompat.widget.wps.fc.hslf.record.MainMaster;
import androidx.appcompat.widget.wps.fc.hslf.record.TxMasterStyleAtom;
import androidx.appcompat.widget.wps.fc.hslf.usermodel.SlideShow;

/* JADX INFO: loaded from: classes.dex */
public final class SlideMaster extends MasterSheet {
    private TextRun[] _runs;
    private TxMasterStyleAtom[] _txmaster;

    public SlideMaster(MainMaster mainMaster, int i10) {
        super(mainMaster, i10);
        this._runs = Sheet.findTextRuns(getPPDrawing());
        int i11 = 0;
        while (true) {
            TextRun[] textRunArr = this._runs;
            if (i11 >= textRunArr.length) {
                return;
            }
            textRunArr[i11].setSheet(this);
            i11++;
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.hslf.model.Sheet
    public void dispose() {
        super.dispose();
        TextRun[] textRunArr = this._runs;
        if (textRunArr != null) {
            for (TextRun textRun : textRunArr) {
                textRun.dispose();
            }
            this._runs = null;
        }
        TxMasterStyleAtom[] txMasterStyleAtomArr = this._txmaster;
        if (txMasterStyleAtomArr != null) {
            for (TxMasterStyleAtom txMasterStyleAtom : txMasterStyleAtomArr) {
                if (txMasterStyleAtom != null) {
                    txMasterStyleAtom.dispose();
                }
            }
            this._txmaster = null;
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.hslf.model.Sheet
    public MasterSheet getMasterSheet() {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0044  */
    @Override // androidx.appcompat.widget.wps.fc.hslf.model.MasterSheet
    public TextProp getStyleAttribute(int i10, int i11, String str, boolean z10) {
        TextPropCollection textPropCollection;
        TextProp textPropFindByName = null;
        for (int i12 = i11; i12 >= 0; i12--) {
            TxMasterStyleAtom[] txMasterStyleAtomArr = this._txmaster;
            TextPropCollection[] characterStyles = z10 ? txMasterStyleAtomArr[i10].getCharacterStyles() : txMasterStyleAtomArr[i10].getParagraphStyles();
            if (i12 < characterStyles.length && (textPropCollection = characterStyles[i12]) != null) {
                textPropFindByName = textPropCollection.findByName(str);
            }
            if (textPropFindByName != null) {
                break;
            }
        }
        if (textPropFindByName != null) {
            return textPropFindByName;
        }
        int i13 = 0;
        if (z10) {
            if (i10 == 5) {
                i13 = 1;
            } else if (i10 != 6) {
                if (i10 != 7 && i10 != 8) {
                    return null;
                }
                i13 = 1;
            }
        } else if (i10 == 5) {
            i13 = 1;
        } else if (i10 != 6) {
            if (i10 != 7 && i10 != 8) {
                return null;
            }
            i13 = 1;
        }
        return getStyleAttribute(i13, i11, str, z10);
    }

    @Override // androidx.appcompat.widget.wps.fc.hslf.model.Sheet
    public TextRun[] getTextRuns() {
        return this._runs;
    }

    public TxMasterStyleAtom[] getTxMasterStyleAtoms() {
        return this._txmaster;
    }

    @Override // androidx.appcompat.widget.wps.fc.hslf.model.Sheet
    public void onAddTextShape(TextShape textShape) {
        TextRun textRun = textShape.getTextRun();
        TextRun[] textRunArr = this._runs;
        if (textRunArr == null) {
            this._runs = new TextRun[]{textRun};
            return;
        }
        int length = textRunArr.length + 1;
        TextRun[] textRunArr2 = new TextRun[length];
        System.arraycopy(textRunArr, 0, textRunArr2, 0, textRunArr.length);
        textRunArr2[length - 1] = textRun;
        this._runs = textRunArr2;
    }

    @Override // androidx.appcompat.widget.wps.fc.hslf.model.Sheet
    public void setSlideShow(SlideShow slideShow) {
        super.setSlideShow(slideShow);
        if (this._txmaster == null) {
            this._txmaster = new TxMasterStyleAtom[9];
            TxMasterStyleAtom[] txMasterStyleAtoms = ((MainMaster) getSheetContainer()).getTxMasterStyleAtoms();
            for (int i10 = 0; i10 < txMasterStyleAtoms.length; i10++) {
                this._txmaster[txMasterStyleAtoms[i10].getTextType()] = txMasterStyleAtoms[i10];
            }
            TxMasterStyleAtom txMasterStyleAtom = getSlideShow().getDocumentRecord().getEnvironment().getTxMasterStyleAtom();
            this._txmaster[txMasterStyleAtom.getTextType()] = txMasterStyleAtom;
        }
    }
}
