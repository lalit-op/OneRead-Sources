package androidx.appcompat.widget.wps.fc.hssf.usermodel;

import a.j;
import androidx.appcompat.widget.wps.fc.hssf.formula.CollaboratingWorkbooksEnvironment;
import androidx.appcompat.widget.wps.fc.hssf.formula.IStabilityClassifier;
import androidx.appcompat.widget.wps.fc.hssf.formula.WorkbookEvaluator;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.BoolEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ErrorEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.NumberEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.StringEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ValueEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.udf.UDFFinder;
import androidx.appcompat.widget.wps.fc.ss.usermodel.CellValue;
import androidx.appcompat.widget.wps.fc.ss.usermodel.FormulaEvaluator;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ICell;
import androidx.appcompat.widget.wps.fc.ss.usermodel.Workbook;
import m2.a;
import m2.c;
import m2.e;

/* JADX INFO: loaded from: classes.dex */
public class HSSFFormulaEvaluator implements FormulaEvaluator {
    private e _book;
    private WorkbookEvaluator _bookEvaluator;
    private HSSFEvaluationCell hssfEvaluationCell;

    public HSSFFormulaEvaluator(c cVar, e eVar) {
        this(eVar);
        this._book = eVar;
    }

    public HSSFFormulaEvaluator(e eVar) {
        this(eVar, (IStabilityClassifier) null);
        this._book = eVar;
    }

    public HSSFFormulaEvaluator(e eVar, IStabilityClassifier iStabilityClassifier) {
        this(eVar, iStabilityClassifier, null);
    }

    private HSSFFormulaEvaluator(e eVar, IStabilityClassifier iStabilityClassifier, UDFFinder uDFFinder) {
        this.hssfEvaluationCell = null;
        this._bookEvaluator = new WorkbookEvaluator(HSSFEvaluationWorkbook.create(eVar), iStabilityClassifier, uDFFinder);
    }

    public static HSSFFormulaEvaluator create(e eVar, IStabilityClassifier iStabilityClassifier, UDFFinder uDFFinder) {
        return new HSSFFormulaEvaluator(eVar, iStabilityClassifier, uDFFinder);
    }

    public static void evaluateAllFormulaCells(Workbook workbook) {
    }

    private static void evaluateAllFormulaCells(Workbook workbook, FormulaEvaluator formulaEvaluator) {
    }

    public static void evaluateAllFormulaCells(e eVar) {
        evaluateAllFormulaCells(eVar, new HSSFFormulaEvaluator(eVar));
    }

    private static void setCellType(ICell iCell, CellValue cellValue) {
        int cellType = cellValue.getCellType();
        if (cellType != 0 && cellType != 1 && cellType != 4 && cellType != 5) {
            throw new IllegalStateException(j.h("Unexpected cell value type (", cellType, ")"));
        }
        iCell.setCellType(cellType);
    }

    private static void setCellValue(ICell iCell, CellValue cellValue) {
        int cellType = cellValue.getCellType();
        if (cellType == 0) {
            iCell.setCellValue(cellValue.getNumberValue());
            return;
        }
        if (cellType == 1) {
            iCell.setCellValue(new HSSFRichTextString(cellValue.getStringValue()));
        } else if (cellType == 4) {
            iCell.setCellValue(cellValue.getBooleanValue());
        } else {
            if (cellType != 5) {
                throw new IllegalStateException(j.h("Unexpected cell value type (", cellType, ")"));
            }
            iCell.setCellErrorValue(cellValue.getErrorValue());
        }
    }

    public static void setupEnvironment(String[] strArr, HSSFFormulaEvaluator[] hSSFFormulaEvaluatorArr) {
        int length = hSSFFormulaEvaluatorArr.length;
        WorkbookEvaluator[] workbookEvaluatorArr = new WorkbookEvaluator[length];
        for (int i10 = 0; i10 < length; i10++) {
            workbookEvaluatorArr[i10] = hSSFFormulaEvaluatorArr[i10]._bookEvaluator;
        }
        CollaboratingWorkbooksEnvironment.setup(strArr, workbookEvaluatorArr);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.FormulaEvaluator
    public void clearAllCachedResultValues() {
        this._bookEvaluator.clearAllCachedResultValues();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.FormulaEvaluator
    public CellValue evaluate(ICell iCell) {
        if (iCell == null) {
            return null;
        }
        int cellType = iCell.getCellType();
        if (cellType == 0) {
            return new CellValue(iCell.getNumericCellValue());
        }
        if (cellType == 1) {
            return new CellValue(iCell.getRichStringCellValue().getString());
        }
        if (cellType == 2) {
            return evaluateFormulaCellValue(iCell);
        }
        if (cellType == 3) {
            return null;
        }
        if (cellType == 4) {
            return CellValue.valueOf(iCell.getBooleanCellValue());
        }
        if (cellType == 5) {
            return CellValue.getError(iCell.getErrorCellValue());
        }
        throw new IllegalStateException("Bad cell type (" + iCell.getCellType() + ")");
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.FormulaEvaluator
    public void evaluateAll() {
        evaluateAllFormulaCells(this._book, this);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.FormulaEvaluator
    public int evaluateFormulaCell(ICell iCell) {
        if (iCell == null || iCell.getCellType() != 2) {
            return -1;
        }
        CellValue cellValueEvaluateFormulaCellValue = evaluateFormulaCellValue(iCell);
        setCellValue(iCell, cellValueEvaluateFormulaCellValue);
        return cellValueEvaluateFormulaCellValue.getCellType();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CellValue evaluateFormulaCellValue(ICell iCell) {
        HSSFEvaluationCell hSSFEvaluationCell = this.hssfEvaluationCell;
        if (hSSFEvaluationCell != null) {
            hSSFEvaluationCell.setHSSFCell((a) iCell);
        } else {
            this.hssfEvaluationCell = new HSSFEvaluationCell((a) iCell);
        }
        this._bookEvaluator.clearAllCachedResultValues();
        ValueEval valueEvalEvaluate = this._bookEvaluator.evaluate(this.hssfEvaluationCell);
        if (valueEvalEvaluate instanceof NumberEval) {
            return new CellValue(((NumberEval) valueEvalEvaluate).getNumberValue());
        }
        if (valueEvalEvaluate instanceof BoolEval) {
            return CellValue.valueOf(((BoolEval) valueEvalEvaluate).getBooleanValue());
        }
        if (valueEvalEvaluate instanceof StringEval) {
            return new CellValue(((StringEval) valueEvalEvaluate).getStringValue());
        }
        if (valueEvalEvaluate instanceof ErrorEval) {
            return CellValue.getError(((ErrorEval) valueEvalEvaluate).getErrorCode());
        }
        if (valueEvalEvaluate == null) {
            return null;
        }
        throw new RuntimeException(androidx.appcompat.widget.wps.fc.codec.a.f(valueEvalEvaluate, new StringBuilder("Unexpected eval class ("), ")"));
    }

    public ValueEval evaluateFormulaValueEval(HSSFName hSSFName) {
        return null;
    }

    public ValueEval evaluateFormulaValueEval(a aVar) {
        HSSFEvaluationCell hSSFEvaluationCell = this.hssfEvaluationCell;
        if (hSSFEvaluationCell != null) {
            hSSFEvaluationCell.setHSSFCell(aVar);
        } else {
            this.hssfEvaluationCell = new HSSFEvaluationCell(aVar);
        }
        this._bookEvaluator.clearAllCachedResultValues();
        return this._bookEvaluator.evaluate(this.hssfEvaluationCell);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.FormulaEvaluator
    public HSSFCell evaluateInCell(ICell iCell) {
        if (iCell == null) {
            return null;
        }
        HSSFCell hSSFCell = (HSSFCell) iCell;
        if (iCell.getCellType() == 2) {
            CellValue cellValueEvaluateFormulaCellValue = evaluateFormulaCellValue(iCell);
            setCellValue(iCell, cellValueEvaluateFormulaCellValue);
            setCellType(iCell, cellValueEvaluateFormulaCellValue);
        }
        return hSSFCell;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.FormulaEvaluator
    public void notifyDeleteCell(ICell iCell) {
        this._bookEvaluator.notifyDeleteCell(new HSSFEvaluationCell((a) iCell));
    }

    public void notifyDeleteCell(a aVar) {
        this._bookEvaluator.notifyDeleteCell(new HSSFEvaluationCell(aVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.FormulaEvaluator
    public void notifySetFormula(ICell iCell) {
        this._bookEvaluator.notifyUpdateCell(new HSSFEvaluationCell((a) iCell));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.FormulaEvaluator
    public void notifyUpdateCell(ICell iCell) {
        this._bookEvaluator.notifyUpdateCell(new HSSFEvaluationCell((a) iCell));
    }

    public void notifyUpdateCell(a aVar) {
        this._bookEvaluator.notifyUpdateCell(new HSSFEvaluationCell(aVar));
    }

    public void setCurrentRow(HSSFRow hSSFRow) {
    }
}
