package androidx.appcompat.widget.wps.fc.hssf.formula;

import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.AreaPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.AreaPtgBase;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.OperandPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.Ptg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.RefPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.RefPtgBase;
import androidx.appcompat.widget.wps.fc.ss.SpreadsheetVersion;

/* JADX INFO: loaded from: classes.dex */
public class SharedFormula {
    private final int _columnWrappingMask;
    private final int _rowWrappingMask;

    public SharedFormula(SpreadsheetVersion spreadsheetVersion) {
        this._columnWrappingMask = spreadsheetVersion.getLastColumnIndex();
        this._rowWrappingMask = spreadsheetVersion.getLastRowIndex();
    }

    private int fixupRelativeColumn(int i10, int i11, boolean z10) {
        if (!z10) {
            return i11;
        }
        return this._columnWrappingMask & (i11 + i10);
    }

    private int fixupRelativeRow(int i10, int i11, boolean z10) {
        if (!z10) {
            return i11;
        }
        return this._rowWrappingMask & (i11 + i10);
    }

    public Ptg[] convertSharedFormulas(Ptg[] ptgArr, int i10, int i11) {
        Ptg[] ptgArr2 = new Ptg[ptgArr.length];
        for (int i12 = 0; i12 < ptgArr.length; i12++) {
            Ptg ptgCopy = ptgArr[i12];
            byte ptgClass = !ptgCopy.isBaseToken() ? ptgCopy.getPtgClass() : (byte) -1;
            if (ptgCopy instanceof RefPtgBase) {
                RefPtgBase refPtgBase = (RefPtgBase) ptgCopy;
                RefPtg refPtg = new RefPtg(fixupRelativeRow(i10, refPtgBase.getRow(), refPtgBase.isRowRelative()), fixupRelativeColumn(i11, refPtgBase.getColumn(), refPtgBase.isColRelative()), refPtgBase.isRowRelative(), refPtgBase.isColRelative());
                refPtg.setClass(ptgClass);
                ptgCopy = refPtg;
            } else if (ptgCopy instanceof AreaPtgBase) {
                AreaPtgBase areaPtgBase = (AreaPtgBase) ptgCopy;
                AreaPtg areaPtg = new AreaPtg(fixupRelativeRow(i10, areaPtgBase.getFirstRow(), areaPtgBase.isFirstRowRelative()), fixupRelativeRow(i10, areaPtgBase.getLastRow(), areaPtgBase.isLastRowRelative()), fixupRelativeColumn(i11, areaPtgBase.getFirstColumn(), areaPtgBase.isFirstColRelative()), fixupRelativeColumn(i11, areaPtgBase.getLastColumn(), areaPtgBase.isLastColRelative()), areaPtgBase.isFirstRowRelative(), areaPtgBase.isLastRowRelative(), areaPtgBase.isFirstColRelative(), areaPtgBase.isLastColRelative());
                areaPtg.setClass(ptgClass);
                ptgCopy = areaPtg;
            } else if (ptgCopy instanceof OperandPtg) {
                ptgCopy = ((OperandPtg) ptgCopy).copy();
            }
            ptgArr2[i12] = ptgCopy;
        }
        return ptgArr2;
    }
}
