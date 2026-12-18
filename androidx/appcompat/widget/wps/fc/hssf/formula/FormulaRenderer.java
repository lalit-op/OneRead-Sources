package androidx.appcompat.widget.wps.fc.hssf.formula;

import a.a;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.AbstractFunctionPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.AttrPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.MemAreaPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.MemErrPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.MemFuncPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.OperationPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.ParenthesisPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.Ptg;
import java.util.Stack;

/* JADX INFO: loaded from: classes.dex */
public class FormulaRenderer {
    private static String[] getOperands(Stack<String> stack, int i10) {
        String[] strArr = new String[i10];
        for (int i11 = i10 - 1; i11 >= 0; i11--) {
            if (stack.isEmpty()) {
                StringBuilder sbI = a.i("Too few arguments supplied to operation. Expected (", i10, ") operands but got (");
                sbI.append((i10 - i11) - 1);
                sbI.append(")");
                throw new IllegalStateException(sbI.toString());
            }
            strArr[i11] = stack.pop();
        }
        return strArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String toFormulaString(FormulaRenderingWorkbook formulaRenderingWorkbook, Ptg[] ptgArr) {
        String formulaString;
        if (ptgArr == 0 || ptgArr.length == 0) {
            throw new IllegalArgumentException("ptgs must not be null");
        }
        Stack stack = new Stack();
        for (AbstractFunctionPtg abstractFunctionPtg : ptgArr) {
            if (!(abstractFunctionPtg instanceof MemAreaPtg) && !(abstractFunctionPtg instanceof MemFuncPtg) && !(abstractFunctionPtg instanceof MemErrPtg)) {
                if (abstractFunctionPtg instanceof ParenthesisPtg) {
                    formulaString = "(" + ((String) stack.pop()) + ")";
                } else if (abstractFunctionPtg instanceof AttrPtg) {
                    AttrPtg attrPtg = (AttrPtg) abstractFunctionPtg;
                    if (!attrPtg.isOptimizedIf() && !attrPtg.isOptimizedChoose() && !attrPtg.isSkip() && !attrPtg.isSpace() && !attrPtg.isSemiVolatile()) {
                        if (!attrPtg.isSum()) {
                            throw new RuntimeException("Unexpected tAttr: " + attrPtg.toString());
                        }
                        formulaString = attrPtg.toFormulaString(getOperands(stack, attrPtg.getNumberOfOperands()));
                    }
                } else if (abstractFunctionPtg instanceof WorkbookDependentFormula) {
                    formulaString = ((WorkbookDependentFormula) abstractFunctionPtg).toFormulaString(formulaRenderingWorkbook);
                } else if (abstractFunctionPtg instanceof OperationPtg) {
                    AbstractFunctionPtg abstractFunctionPtg2 = abstractFunctionPtg;
                    formulaString = abstractFunctionPtg2.toFormulaString(getOperands(stack, abstractFunctionPtg2.getNumberOfOperands()));
                } else {
                    formulaString = abstractFunctionPtg.toFormulaString();
                }
                stack.push(formulaString);
            }
        }
        if (stack.isEmpty()) {
            throw new IllegalStateException("Stack underflow");
        }
        String str = (String) stack.pop();
        if (stack.isEmpty()) {
            return str;
        }
        throw new IllegalStateException("too much stuff left on the stack");
    }
}
