package androidx.appcompat.widget.wps.fc.hssf.formula;

import a.j;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.AbstractFunctionPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.AttrPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.ControlPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.FuncVarPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.MemAreaPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.MemFuncPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.Ptg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.RangePtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.UnionPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.ValueOperatorPtg;

/* JADX INFO: loaded from: classes.dex */
final class OperandClassTransformer {
    private final int _formulaType;

    public OperandClassTransformer(int i10) {
        this._formulaType = i10;
    }

    private static boolean isSimpleValueFunction(Ptg ptg) {
        if (!(ptg instanceof AbstractFunctionPtg)) {
            return false;
        }
        AbstractFunctionPtg abstractFunctionPtg = (AbstractFunctionPtg) ptg;
        if (abstractFunctionPtg.getDefaultOperandClass() != 32) {
            return false;
        }
        for (int numberOfOperands = abstractFunctionPtg.getNumberOfOperands() - 1; numberOfOperands >= 0; numberOfOperands--) {
            if (abstractFunctionPtg.getParameterClass(numberOfOperands) != 32) {
                return false;
            }
        }
        return true;
    }

    private static boolean isSingleArgSum(Ptg ptg) {
        if (ptg instanceof AttrPtg) {
            return ((AttrPtg) ptg).isSum();
        }
        return false;
    }

    private void setSimpleValueFuncClass(AbstractFunctionPtg abstractFunctionPtg, byte b10, boolean z10) {
        if (z10 || b10 == 64) {
            abstractFunctionPtg.setClass((byte) 64);
        } else {
            abstractFunctionPtg.setClass((byte) 32);
        }
    }

    private byte transformClass(byte b10, byte b11, boolean z10) {
        if (b11 == 0) {
            if (z10) {
                return (byte) 0;
            }
            return b10;
        }
        if (b11 != 32) {
            if (b11 != 64) {
                throw new IllegalStateException(j.h("Unexpected operand class (", b11, ")"));
            }
        } else if (!z10) {
            return (byte) 32;
        }
        return (byte) 64;
    }

    private void transformFunctionNode(AbstractFunctionPtg abstractFunctionPtg, ParseNode[] parseNodeArr, byte b10, boolean z10) {
        byte defaultOperandClass = abstractFunctionPtg.getDefaultOperandClass();
        boolean z11 = true;
        if (z10) {
            if (defaultOperandClass == 0) {
                if (b10 == 0) {
                    abstractFunctionPtg.setClass((byte) 0);
                }
                z11 = false;
            } else if (defaultOperandClass == 32) {
                abstractFunctionPtg.setClass((byte) 64);
            } else if (defaultOperandClass != 64) {
                throw new IllegalStateException(j.h("Unexpected operand class (", defaultOperandClass, ")"));
            }
            abstractFunctionPtg.setClass((byte) 64);
            z11 = false;
        } else {
            if (defaultOperandClass == b10) {
                abstractFunctionPtg.setClass(defaultOperandClass);
            } else {
                if (b10 != 0) {
                    if (b10 != 32) {
                        if (b10 != 64) {
                            throw new IllegalStateException(j.h("Unexpected operand class (", b10, ")"));
                        }
                        if (defaultOperandClass == 0) {
                            abstractFunctionPtg.setClass((byte) 0);
                        } else {
                            if (defaultOperandClass != 32) {
                                throw new IllegalStateException(j.h("Unexpected operand class (", defaultOperandClass, ")"));
                            }
                            abstractFunctionPtg.setClass((byte) 64);
                        }
                        if (defaultOperandClass != 32) {
                        }
                    }
                } else if (defaultOperandClass != 32) {
                    if (defaultOperandClass != 64) {
                        throw new IllegalStateException(j.h("Unexpected operand class (", defaultOperandClass, ")"));
                    }
                    abstractFunctionPtg.setClass((byte) 64);
                }
                abstractFunctionPtg.setClass((byte) 32);
            }
            z11 = false;
        }
        for (int i10 = 0; i10 < parseNodeArr.length; i10++) {
            transformNode(parseNodeArr[i10], abstractFunctionPtg.getParameterClass(i10), z11);
        }
    }

    private void transformNode(ParseNode parseNode, byte b10, boolean z10) {
        Ptg token = parseNode.getToken();
        ParseNode[] children = parseNode.getChildren();
        int i10 = 0;
        if (isSimpleValueFunction(token)) {
            boolean z11 = b10 == 64;
            while (i10 < children.length) {
                transformNode(children[i10], b10, z11);
                i10++;
            }
            setSimpleValueFuncClass((AbstractFunctionPtg) token, b10, z10);
            return;
        }
        if (isSingleArgSum(token)) {
            token = FuncVarPtg.SUM;
        }
        if ((token instanceof ValueOperatorPtg) || (token instanceof ControlPtg) || (token instanceof MemFuncPtg) || (token instanceof MemAreaPtg) || (token instanceof UnionPtg)) {
            if (b10 == 0) {
                b10 = 32;
            }
            while (i10 < children.length) {
                transformNode(children[i10], b10, z10);
                i10++;
            }
            return;
        }
        if (token instanceof AbstractFunctionPtg) {
            transformFunctionNode((AbstractFunctionPtg) token, children, b10, z10);
            return;
        }
        if (children.length > 0) {
            if (token != RangePtg.instance) {
                throw new IllegalStateException("Node should not have any children");
            }
        } else {
            if (token.isBaseToken()) {
                return;
            }
            token.setClass(transformClass(token.getPtgClass(), b10, z10));
        }
    }

    public void transformFormula(ParseNode parseNode) {
        byte b10;
        int i10 = this._formulaType;
        if (i10 == 0) {
            b10 = 32;
        } else if (i10 == 2) {
            b10 = 64;
        } else {
            if (i10 != 4 && i10 != 5) {
                throw new RuntimeException(j.j(new StringBuilder("Incomplete code - formula type ("), this._formulaType, ") not supported yet"));
            }
            b10 = 0;
        }
        transformNode(parseNode, b10, false);
    }
}
