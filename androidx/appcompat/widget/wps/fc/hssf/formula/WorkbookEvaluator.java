package androidx.appcompat.widget.wps.fc.hssf.formula;

import a.j;
import alldocumentreader.office.viewer.filereader.utils.d;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.AreaEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.BlankEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.BoolEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ErrorEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.EvaluationException;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.MissingArgEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.NameEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.NotImplementedException;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.NumberEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.OperandResolver;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.RefEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.StringEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ValueEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.function.Choose;
import androidx.appcompat.widget.wps.fc.hssf.formula.function.FreeRefFunction;
import androidx.appcompat.widget.wps.fc.hssf.formula.function.IfFunc;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.Area3DPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.AreaErrPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.AreaPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.AttrPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.BoolPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.ControlPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.DeletedArea3DPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.DeletedRef3DPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.ErrPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.ExpPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.FuncVarPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.IntPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.MemAreaPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.MemErrPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.MemFuncPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.MissingArgPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.NamePtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.NameXPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.NumberPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.OperationPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.Ptg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.Ref3DPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.RefErrorPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.RefPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.StringPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.UnionPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.UnknownPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.udf.AggregatingUDFFinder;
import androidx.appcompat.widget.wps.fc.hssf.formula.udf.UDFFinder;
import androidx.appcompat.widget.wps.fc.hssf.record.BoolErrRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.LabelSSTRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.NumberRecord;
import androidx.appcompat.widget.wps.fc.hssf.usermodel.HSSFEvaluationWorkbook;
import androidx.appcompat.widget.wps.fc.hssf.usermodel.HSSFRichTextString;
import androidx.appcompat.widget.wps.fc.ss.SpreadsheetVersion;
import androidx.appcompat.widget.wps.fc.ss.util.CellReference;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Map;
import m2.a;
import m2.e;

/* JADX INFO: loaded from: classes.dex */
public final class WorkbookEvaluator {
    private EvaluationCache _cache;
    private CollaboratingWorkbooksEnvironment _collaboratingWorkbookEnvironment;
    private final IEvaluationListener _evaluationListener;
    private final Map<String, Integer> _sheetIndexesByName;
    private final Map<EvaluationSheet, Integer> _sheetIndexesBySheet;
    private final IStabilityClassifier _stabilityClassifier;
    private final AggregatingUDFFinder _udfFinder;
    private final EvaluationWorkbook _workbook;
    private int _workbookIx;
    private EvaluationTracker tracker;

    public WorkbookEvaluator(EvaluationWorkbook evaluationWorkbook, IEvaluationListener iEvaluationListener, IStabilityClassifier iStabilityClassifier, UDFFinder uDFFinder) {
        this._workbook = evaluationWorkbook;
        this._evaluationListener = iEvaluationListener;
        this._cache = new EvaluationCache(iEvaluationListener);
        this._sheetIndexesBySheet = new IdentityHashMap();
        this._sheetIndexesByName = new IdentityHashMap();
        this._collaboratingWorkbookEnvironment = CollaboratingWorkbooksEnvironment.EMPTY;
        this._workbookIx = 0;
        this._stabilityClassifier = iStabilityClassifier;
        AggregatingUDFFinder aggregatingUDFFinder = evaluationWorkbook == null ? null : (AggregatingUDFFinder) evaluationWorkbook.getUDFFinder();
        if (aggregatingUDFFinder != null && uDFFinder != null) {
            aggregatingUDFFinder.add(uDFFinder);
        }
        this._udfFinder = aggregatingUDFFinder;
    }

    public WorkbookEvaluator(EvaluationWorkbook evaluationWorkbook, IStabilityClassifier iStabilityClassifier, UDFFinder uDFFinder) {
        this(evaluationWorkbook, null, iStabilityClassifier, uDFFinder);
    }

    private NotImplementedException addExceptionInfo(NotImplementedException notImplementedException, int i10, int i11, int i12) {
        try {
            return new NotImplementedException("Error evaluating cell " + new CellReference(this._workbook.getSheetName(i10), i11, i12, false, false).formatAsString(), notImplementedException);
        } catch (Exception e4) {
            e4.printStackTrace();
            return notImplementedException;
        }
    }

    private static int countTokensToBeSkipped(Ptg[] ptgArr, int i10, int i11) {
        int i12 = i10;
        while (i11 != 0) {
            i12++;
            i11 -= ptgArr[i12].getSize();
            if (i11 < 0) {
                throw new RuntimeException("Bad skip distance (wrong token size calculation).");
            }
            if (i12 >= ptgArr.length) {
                throw new RuntimeException("Skip distance too far (ran out of formula tokens).");
            }
        }
        return i12 - i10;
    }

    public static ValueEval dereferenceResult(ValueEval valueEval, int i10, int i11) {
        try {
            ValueEval singleValue = OperandResolver.getSingleValue(valueEval, i10, i11);
            return singleValue == BlankEval.instance ? NumberEval.ZERO : singleValue;
        } catch (EvaluationException e4) {
            return e4.getErrorEval();
        }
    }

    private ValueEval evaluateAny(EvaluationCell evaluationCell, int i10, int i11, int i12, EvaluationTracker evaluationTracker) {
        ValueEval valueEvalEvaluateFormula;
        Object objValueOf;
        IStabilityClassifier iStabilityClassifier = this._stabilityClassifier;
        boolean z10 = iStabilityClassifier == null || !iStabilityClassifier.isCellFinal(i10, i11, i12);
        if (evaluationCell == null || evaluationCell.getCellType() != 2) {
            ValueEval valueFromNonFormulaCell = getValueFromNonFormulaCell(evaluationCell);
            if (z10) {
                evaluationTracker.acceptPlainValueDependency(this._workbookIx, i10, i11, i12, valueFromNonFormulaCell);
            }
            return valueFromNonFormulaCell;
        }
        FormulaCellCacheEntry orCreateFormulaCellEntry = this._cache.getOrCreateFormulaCellEntry(evaluationCell);
        if (z10 || orCreateFormulaCellEntry.isInputSensitive()) {
            evaluationTracker.acceptFormulaDependency(orCreateFormulaCellEntry);
        }
        IEvaluationListener iEvaluationListener = this._evaluationListener;
        if (orCreateFormulaCellEntry.getValue() != null) {
            if (iEvaluationListener != null) {
                iEvaluationListener.onCacheHit(i10, i11, i12, orCreateFormulaCellEntry.getValue());
            }
            return orCreateFormulaCellEntry.getValue();
        }
        if (!evaluationTracker.startEvaluate(orCreateFormulaCellEntry)) {
            return ErrorEval.CIRCULAR_REF_ERROR;
        }
        OperationEvaluationContext operationEvaluationContext = new OperationEvaluationContext(this, this._workbook, i10, i11, i12, evaluationTracker);
        try {
            try {
                Ptg[] formulaTokens = this._workbook.getFormulaTokens(evaluationCell);
                if (iEvaluationListener == null) {
                    valueEvalEvaluateFormula = evaluateFormula(operationEvaluationContext, formulaTokens);
                    if (valueEvalEvaluateFormula == null) {
                        evaluationTracker.endEvaluate(orCreateFormulaCellEntry);
                        return null;
                    }
                } else {
                    iEvaluationListener.onStartEvaluate(evaluationCell, orCreateFormulaCellEntry);
                    ValueEval valueEvalEvaluateFormula2 = evaluateFormula(operationEvaluationContext, formulaTokens);
                    iEvaluationListener.onEndEvaluate(orCreateFormulaCellEntry, valueEvalEvaluateFormula2);
                    valueEvalEvaluateFormula = valueEvalEvaluateFormula2;
                }
                evaluationTracker.updateCacheResult(valueEvalEvaluateFormula);
                evaluationTracker.endEvaluate(orCreateFormulaCellEntry);
                if (isDebugLogEnabled()) {
                    String sheetName = getSheetName(i10);
                    CellReference cellReference = new CellReference(i11, i12);
                    StringBuilder sbF = d.f("Evaluated ", sheetName, "!");
                    sbF.append(cellReference.formatAsString());
                    sbF.append(" to ");
                    sbF.append(valueEvalEvaluateFormula.toString());
                    logDebug(sbF.toString());
                }
                a aVar = (a) evaluationCell.getIdentityKey();
                if (valueEvalEvaluateFormula instanceof NumberEval) {
                    aVar.q(0);
                    double numberValue = ((NumberEval) valueEvalEvaluateFormula).getNumberValue();
                    short s10 = aVar.f14661b;
                    if (s10 == 0) {
                        ((NumberRecord) aVar.f14270i).setValue(numberValue);
                        objValueOf = Double.valueOf(numberValue);
                    } else if (s10 == 1) {
                        objValueOf = Integer.valueOf(Math.round((float) numberValue));
                    }
                    aVar.f14664f = objValueOf;
                } else if (valueEvalEvaluateFormula instanceof BoolEval) {
                    aVar.q(4);
                    boolean booleanValue = ((BoolEval) valueEvalEvaluateFormula).getBooleanValue();
                    if (aVar.f14661b == 4) {
                        ((BoolErrRecord) aVar.f14270i).setValue(booleanValue);
                        aVar.f14664f = Boolean.valueOf(booleanValue);
                    }
                } else if (valueEvalEvaluateFormula instanceof StringEval) {
                    aVar.q(1);
                    String stringValue = ((StringEval) valueEvalEvaluateFormula).getStringValue();
                    HSSFRichTextString hSSFRichTextString = stringValue != null ? new HSSFRichTextString(stringValue) : null;
                    int row = aVar.f14270i.getRow();
                    short column = aVar.f14270i.getColumn();
                    short xFIndex = aVar.f14270i.getXFIndex();
                    if (hSSFRichTextString == null) {
                        aVar.r(3, row, column, xFIndex);
                    } else {
                        if (hSSFRichTextString.length() > SpreadsheetVersion.EXCEL97.getMaxTextLength()) {
                            throw new IllegalArgumentException("The maximum length of cell contents (text) is 32,767 characters");
                        }
                        int iAddSSTString = ((e) aVar.f14660a.f14675a).f14277n.addSSTString(hSSFRichTextString.getUnicodeString());
                        ((LabelSSTRecord) aVar.f14270i).setSSTIndex(iAddSSTString);
                        aVar.f14664f = Integer.valueOf(iAddSSTString);
                    }
                } else if (valueEvalEvaluateFormula instanceof ErrorEval) {
                    aVar.q(5);
                    byte errorCode = (byte) ((ErrorEval) valueEvalEvaluateFormula).getErrorCode();
                    if (aVar.f14661b == 5) {
                        ((BoolErrRecord) aVar.f14270i).setValue(errorCode);
                        aVar.f14664f = Byte.valueOf(errorCode);
                    }
                }
                return valueEvalEvaluateFormula;
            } catch (NotImplementedException e4) {
                throw addExceptionInfo(e4, i10, i11, i12);
            } catch (Exception unused) {
                a aVar2 = (a) evaluationCell.getIdentityKey();
                aVar2.q(5);
                byte errorCode2 = (byte) ErrorEval.NA.getErrorCode();
                if (aVar2.f14661b == 5) {
                    ((BoolErrRecord) aVar2.f14270i).setValue(errorCode2);
                    aVar2.f14664f = Byte.valueOf(errorCode2);
                }
                evaluationTracker.endEvaluate(orCreateFormulaCellEntry);
                return null;
            }
        } catch (Throwable th2) {
            evaluationTracker.endEvaluate(orCreateFormulaCellEntry);
            throw th2;
        }
    }

    private ValueEval getEvalForPtg(Ptg ptg, OperationEvaluationContext operationEvaluationContext) {
        if (ptg instanceof NamePtg) {
            EvaluationName name = this._workbook.getName((NamePtg) ptg);
            if (name.isFunctionName()) {
                return new NameEval(name.getNameText());
            }
            if (name.hasFormula()) {
                return evaluateNameFormula(name.getNameDefinition(), operationEvaluationContext);
            }
            throw new RuntimeException("Don't now how to evalate name '" + name.getNameText() + "'");
        }
        if (ptg instanceof NameXPtg) {
            EvaluationName name2 = ((HSSFEvaluationWorkbook) this._workbook).getName((NameXPtg) ptg);
            if (name2.isFunctionName()) {
                return new NameEval(name2.getNameText());
            }
            if (name2.hasFormula()) {
                return evaluateNameFormula(name2.getNameDefinition(), operationEvaluationContext);
            }
            throw new RuntimeException("Don't now how to evalate name '" + name2.getNameText() + "'");
        }
        if (ptg instanceof IntPtg) {
            return new NumberEval(((IntPtg) ptg).getValue());
        }
        if (ptg instanceof NumberPtg) {
            return new NumberEval(((NumberPtg) ptg).getValue());
        }
        if (ptg instanceof StringPtg) {
            return new StringEval(((StringPtg) ptg).getValue());
        }
        if (ptg instanceof BoolPtg) {
            return BoolEval.valueOf(((BoolPtg) ptg).getValue());
        }
        if (ptg instanceof ErrPtg) {
            return ErrorEval.valueOf(((ErrPtg) ptg).getErrorCode());
        }
        if (ptg instanceof MissingArgPtg) {
            return MissingArgEval.instance;
        }
        if ((ptg instanceof AreaErrPtg) || (ptg instanceof RefErrorPtg) || (ptg instanceof DeletedArea3DPtg) || (ptg instanceof DeletedRef3DPtg)) {
            return ErrorEval.REF_INVALID;
        }
        if (ptg instanceof Ref3DPtg) {
            Ref3DPtg ref3DPtg = (Ref3DPtg) ptg;
            return operationEvaluationContext.getRef3DEval(ref3DPtg.getRow(), ref3DPtg.getColumn(), ref3DPtg.getExternSheetIndex());
        }
        if (ptg instanceof Area3DPtg) {
            Area3DPtg area3DPtg = (Area3DPtg) ptg;
            return operationEvaluationContext.getArea3DEval(area3DPtg.getFirstRow(), area3DPtg.getFirstColumn(), area3DPtg.getLastRow(), area3DPtg.getLastColumn(), area3DPtg.getExternSheetIndex());
        }
        if (ptg instanceof RefPtg) {
            RefPtg refPtg = (RefPtg) ptg;
            return operationEvaluationContext.getRefEval(refPtg.getRow(), refPtg.getColumn());
        }
        if (ptg instanceof AreaPtg) {
            AreaPtg areaPtg = (AreaPtg) ptg;
            return operationEvaluationContext.getAreaEval(areaPtg.getFirstRow(), areaPtg.getFirstColumn(), areaPtg.getLastRow(), areaPtg.getLastColumn());
        }
        if (ptg instanceof UnknownPtg) {
            throw new RuntimeException("UnknownPtg not allowed");
        }
        if (ptg instanceof ExpPtg) {
            throw new RuntimeException("ExpPtg currently not supported");
        }
        throw new RuntimeException("Unexpected ptg class (" + ptg.getClass().getName() + ")");
    }

    private int getSheetIndex(EvaluationSheet evaluationSheet) {
        Integer numValueOf = this._sheetIndexesBySheet.get(evaluationSheet);
        if (numValueOf == null) {
            int sheetIndex = this._workbook.getSheetIndex(evaluationSheet);
            if (sheetIndex < 0) {
                throw new RuntimeException("Specified sheet from a different book");
            }
            numValueOf = Integer.valueOf(sheetIndex);
            this._sheetIndexesBySheet.put(evaluationSheet, numValueOf);
        }
        return numValueOf.intValue();
    }

    public static ValueEval getValueFromNonFormulaCell(EvaluationCell evaluationCell) {
        if (evaluationCell == null) {
            return BlankEval.instance;
        }
        int cellType = evaluationCell.getCellType();
        if (cellType == 0) {
            return new NumberEval(evaluationCell.getNumericCellValue());
        }
        if (cellType == 1) {
            return new StringEval(evaluationCell.getStringCellValue());
        }
        if (cellType == 3) {
            return BlankEval.instance;
        }
        if (cellType == 4) {
            return BoolEval.valueOf(evaluationCell.getBooleanCellValue());
        }
        if (cellType == 5) {
            return ErrorEval.valueOf(evaluationCell.getErrorCellValue());
        }
        throw new RuntimeException(j.h("Unexpected cell type (", cellType, ")"));
    }

    private static boolean isDebugLogEnabled() {
        return false;
    }

    private static void logDebug(String str) {
        if (isDebugLogEnabled()) {
            System.out.println(str);
        }
    }

    public void attachToEnvironment(CollaboratingWorkbooksEnvironment collaboratingWorkbooksEnvironment, EvaluationCache evaluationCache, int i10) {
        this._collaboratingWorkbookEnvironment = collaboratingWorkbooksEnvironment;
        this._cache = evaluationCache;
        this._workbookIx = i10;
    }

    public void clearAllCachedResultValues() {
        this._cache.clear();
        this._sheetIndexesBySheet.clear();
    }

    public void detachFromEnvironment() {
        this._collaboratingWorkbookEnvironment = CollaboratingWorkbooksEnvironment.EMPTY;
        this._cache = new EvaluationCache(this._evaluationListener);
        this._workbookIx = 0;
    }

    public ValueEval evaluate(EvaluationCell evaluationCell) {
        int sheetIndex = getSheetIndex(evaluationCell.getSheet());
        if (this.tracker == null) {
            this.tracker = new EvaluationTracker(this._cache);
        }
        return evaluateAny(evaluationCell, sheetIndex, evaluationCell.getRowIndex(), evaluationCell.getColumnIndex(), this.tracker);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00f1 A[PHI: r4
  0x00f1: PHI (r4v1 androidx.appcompat.widget.wps.fc.hssf.formula.ptg.Ptg) = 
  (r4v0 androidx.appcompat.widget.wps.fc.hssf.formula.ptg.Ptg)
  (r4v7 androidx.appcompat.widget.wps.fc.hssf.formula.ptg.Ptg)
 binds: [B:6:0x000e, B:39:0x00ca] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:57:0x0108  */
    /* JADX WARN: Code duplicated, block: B:60:0x010f  */
    /* JADX WARN: Code duplicated, block: B:62:0x0118 A[LOOP:1: B:61:0x0116->B:62:0x0118, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:64:0x012d  */
    /* JADX WARN: Code duplicated, block: B:86:0x0133 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x0135 A[SYNTHETIC] */
    public ValueEval evaluateFormula(OperationEvaluationContext operationEvaluationContext, Ptg[] ptgArr) {
        ValueEval evalForPtg;
        OperationPtg operationPtg;
        ValueEval[] valueEvalArr;
        int i10;
        int data;
        int chooseFuncOffset;
        int i11;
        ArrayList arrayList = new ArrayList();
        int length = ptgArr.length;
        int iCountTokensToBeSkipped = 0;
        while (iCountTokensToBeSkipped < length) {
            Ptg ptg = ptgArr[iCountTokensToBeSkipped];
            if (ptg instanceof AttrPtg) {
                AttrPtg attrPtg = (AttrPtg) ptg;
                if (attrPtg.isSum()) {
                    ptg = FuncVarPtg.SUM;
                }
                if (attrPtg.isOptimizedChoose()) {
                    ValueEval valueEval = (ValueEval) arrayList.remove(arrayList.size() - 1);
                    int[] jumpTable = attrPtg.getJumpTable();
                    int length2 = jumpTable.length;
                    try {
                        int iEvaluateFirstArg = Choose.evaluateFirstArg(valueEval, operationEvaluationContext.getRowIndex(), operationEvaluationContext.getColumnIndex());
                        if (iEvaluateFirstArg < 1 || iEvaluateFirstArg > length2) {
                            arrayList.add(ErrorEval.VALUE_INVALID);
                            chooseFuncOffset = attrPtg.getChooseFuncOffset();
                            i11 = chooseFuncOffset + 4;
                        } else {
                            i11 = jumpTable[iEvaluateFirstArg - 1];
                        }
                    } catch (EvaluationException e4) {
                        arrayList.add(e4.getErrorEval());
                        chooseFuncOffset = attrPtg.getChooseFuncOffset();
                    }
                    data = i11 - ((length2 * 2) + 2);
                } else if (attrPtg.isOptimizedIf()) {
                    try {
                        if (!IfFunc.evaluateFirstArg((ValueEval) arrayList.remove(arrayList.size() - 1), operationEvaluationContext.getRowIndex(), operationEvaluationContext.getColumnIndex())) {
                            iCountTokensToBeSkipped += countTokensToBeSkipped(ptgArr, iCountTokensToBeSkipped, attrPtg.getData());
                            int i12 = iCountTokensToBeSkipped + 1;
                            Ptg ptg2 = ptgArr[i12];
                            if ((ptgArr[iCountTokensToBeSkipped] instanceof AttrPtg) && (ptg2 instanceof FuncVarPtg)) {
                                arrayList.add(BoolEval.FALSE);
                                iCountTokensToBeSkipped = i12;
                            }
                        }
                    } catch (EvaluationException e10) {
                        arrayList.add(e10.getErrorEval());
                        iCountTokensToBeSkipped += countTokensToBeSkipped(ptgArr, iCountTokensToBeSkipped, attrPtg.getData());
                        data = ((AttrPtg) ptgArr[iCountTokensToBeSkipped]).getData() + 1;
                        iCountTokensToBeSkipped += countTokensToBeSkipped(ptgArr, iCountTokensToBeSkipped, data);
                    }
                } else if (attrPtg.isSkip()) {
                    iCountTokensToBeSkipped += countTokensToBeSkipped(ptgArr, iCountTokensToBeSkipped, attrPtg.getData() + 1);
                    if (arrayList.get(arrayList.size() - 1) == MissingArgEval.instance) {
                        arrayList.remove(arrayList.size() - 1);
                        evalForPtg = BlankEval.instance;
                        arrayList.add(evalForPtg);
                    }
                } else if ((ptg instanceof ControlPtg) && !(ptg instanceof MemFuncPtg) && !(ptg instanceof MemAreaPtg) && !(ptg instanceof MemErrPtg)) {
                    if (ptg instanceof OperationPtg) {
                        operationPtg = (OperationPtg) ptg;
                        if (operationPtg instanceof UnionPtg) {
                            continue;
                        } else {
                            int numberOfOperands = operationPtg.getNumberOfOperands();
                            valueEvalArr = new ValueEval[numberOfOperands];
                            for (i10 = numberOfOperands - 1; i10 >= 0; i10--) {
                                valueEvalArr[i10] = (ValueEval) arrayList.remove(arrayList.size() - 1);
                            }
                            evalForPtg = OperationEvaluatorFactory.evaluate(operationPtg, valueEvalArr, operationEvaluationContext);
                        }
                    } else {
                        evalForPtg = getEvalForPtg(ptg, operationEvaluationContext);
                    }
                    if (evalForPtg == null) {
                        return null;
                    }
                    arrayList.add(evalForPtg);
                }
                iCountTokensToBeSkipped += countTokensToBeSkipped(ptgArr, iCountTokensToBeSkipped, data);
            } else if (ptg instanceof ControlPtg) {
                continue;
            } else {
                if (ptg instanceof OperationPtg) {
                    operationPtg = (OperationPtg) ptg;
                    if (operationPtg instanceof UnionPtg) {
                        continue;
                    } else {
                        int numberOfOperands2 = operationPtg.getNumberOfOperands();
                        valueEvalArr = new ValueEval[numberOfOperands2];
                        while (i10 >= 0) {
                            valueEvalArr[i10] = (ValueEval) arrayList.remove(arrayList.size() - 1);
                        }
                        evalForPtg = OperationEvaluatorFactory.evaluate(operationPtg, valueEvalArr, operationEvaluationContext);
                    }
                } else {
                    evalForPtg = getEvalForPtg(ptg, operationEvaluationContext);
                }
                if (evalForPtg == null) {
                    return null;
                }
                arrayList.add(evalForPtg);
            }
            iCountTokensToBeSkipped++;
        }
        ValueEval valueEval2 = (ValueEval) arrayList.remove(arrayList.size() - 1);
        if (arrayList.isEmpty()) {
            return ((valueEval2 instanceof AreaEval) || (valueEval2 instanceof RefEval)) ? valueEval2 : dereferenceResult(valueEval2, operationEvaluationContext.getRowIndex(), operationEvaluationContext.getColumnIndex());
        }
        throw new IllegalStateException("evaluation stack not empty");
    }

    public ValueEval evaluateNameFormula(Ptg[] ptgArr, OperationEvaluationContext operationEvaluationContext) {
        return ptgArr.length == 1 ? getEvalForPtg(ptgArr[0], operationEvaluationContext) : evaluateFormula(operationEvaluationContext, ptgArr);
    }

    public ValueEval evaluateReference(EvaluationSheet evaluationSheet, int i10, int i11, int i12, EvaluationTracker evaluationTracker) {
        return evaluateAny(evaluationSheet.getCell(i11, i12), i10, i11, i12, evaluationTracker);
    }

    public FreeRefFunction findUserDefinedFunction(String str) {
        return this._udfFinder.findFunction(str);
    }

    public CollaboratingWorkbooksEnvironment getEnvironment() {
        return this._collaboratingWorkbookEnvironment;
    }

    public IEvaluationListener getEvaluationListener() {
        return this._evaluationListener;
    }

    public EvaluationName getName(String str, int i10) {
        NamePtg namePtgCreatePtg = this._workbook.getName(str, i10).createPtg();
        if (namePtgCreatePtg == null) {
            return null;
        }
        return this._workbook.getName(namePtgCreatePtg);
    }

    public WorkbookEvaluator getOtherWorkbookEvaluator(String str) {
        return this._collaboratingWorkbookEnvironment.getWorkbookEvaluator(str);
    }

    public EvaluationSheet getSheet(int i10) {
        for (EvaluationSheet evaluationSheet : this._sheetIndexesBySheet.keySet()) {
            if (this._sheetIndexesBySheet.get(evaluationSheet).intValue() == i10) {
                return evaluationSheet;
            }
        }
        EvaluationSheet sheet = this._workbook.getSheet(i10);
        this._sheetIndexesBySheet.put(sheet, Integer.valueOf(i10));
        return sheet;
    }

    public int getSheetIndex(String str) {
        Integer numValueOf = this._sheetIndexesByName.get(str);
        if (numValueOf == null) {
            int sheetIndex = this._workbook.getSheetIndex(str);
            if (sheetIndex < 0) {
                return -1;
            }
            numValueOf = Integer.valueOf(sheetIndex);
            this._sheetIndexesByName.put(str, numValueOf);
        }
        return numValueOf.intValue();
    }

    public int getSheetIndexByExternIndex(int i10) {
        return this._workbook.convertFromExternSheetIndex(i10);
    }

    public String getSheetName(int i10) {
        return this._workbook.getSheetName(i10);
    }

    public EvaluationWorkbook getWorkbook() {
        return this._workbook;
    }

    public void notifyDeleteCell(EvaluationCell evaluationCell) {
        this._cache.notifyDeleteCell(this._workbookIx, getSheetIndex(evaluationCell.getSheet()), evaluationCell);
    }

    public void notifyUpdateCell(EvaluationCell evaluationCell) {
        this._cache.notifyUpdateCell(this._workbookIx, getSheetIndex(evaluationCell.getSheet()), evaluationCell);
    }
}
