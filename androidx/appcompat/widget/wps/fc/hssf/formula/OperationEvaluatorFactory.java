package androidx.appcompat.widget.wps.fc.hssf.formula;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ConcatEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.IntersectionEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.PercentEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.RangeEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.RelationalOperationEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.TwoOperandNumericOperation;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.UnaryMinusEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.UnaryPlusEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ValueEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.function.Function;
import androidx.appcompat.widget.wps.fc.hssf.formula.function.Indirect;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.AbstractFunctionPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.AddPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.ConcatPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.DividePtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.EqualPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.GreaterEqualPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.GreaterThanPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.IntersectionPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.LessEqualPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.LessThanPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.MultiplyPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.NotEqualPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.OperationPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.PercentPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.PowerPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.RangePtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.SubtractPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.UnaryMinusPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.UnaryPlusPtg;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class OperationEvaluatorFactory {
    private static final Map<OperationPtg, Function> _instancesByPtgClass = initialiseInstancesMap();

    private OperationEvaluatorFactory() {
    }

    public static ValueEval evaluate(OperationPtg operationPtg, ValueEval[] valueEvalArr, OperationEvaluationContext operationEvaluationContext) {
        if (operationPtg == null) {
            throw new IllegalArgumentException("ptg must not be null");
        }
        Function function = _instancesByPtgClass.get(operationPtg);
        if (function != null) {
            return function.evaluate(valueEvalArr, operationEvaluationContext.getRowIndex(), (short) operationEvaluationContext.getColumnIndex());
        }
        if (operationPtg instanceof AbstractFunctionPtg) {
            short functionIndex = ((AbstractFunctionPtg) operationPtg).getFunctionIndex();
            if (functionIndex != 148) {
                return functionIndex != 255 ? FunctionEval.getBasicFunction(functionIndex).evaluate(valueEvalArr, operationEvaluationContext.getRowIndex(), (short) operationEvaluationContext.getColumnIndex()) : UserDefinedFunction.instance.evaluate(valueEvalArr, operationEvaluationContext);
            }
            return Indirect.instance.evaluate(valueEvalArr, operationEvaluationContext);
        }
        throw new RuntimeException("Unexpected operation ptg class (" + operationPtg.getClass().getName() + ")");
    }

    private static Map<OperationPtg, Function> initialiseInstancesMap() {
        HashMap map = new HashMap(32);
        put(map, EqualPtg.instance, RelationalOperationEval.EqualEval);
        put(map, GreaterEqualPtg.instance, RelationalOperationEval.GreaterEqualEval);
        put(map, GreaterThanPtg.instance, RelationalOperationEval.GreaterThanEval);
        put(map, LessEqualPtg.instance, RelationalOperationEval.LessEqualEval);
        put(map, LessThanPtg.instance, RelationalOperationEval.LessThanEval);
        put(map, NotEqualPtg.instance, RelationalOperationEval.NotEqualEval);
        put(map, ConcatPtg.instance, ConcatEval.instance);
        put(map, AddPtg.instance, TwoOperandNumericOperation.AddEval);
        put(map, DividePtg.instance, TwoOperandNumericOperation.DivideEval);
        put(map, MultiplyPtg.instance, TwoOperandNumericOperation.MultiplyEval);
        put(map, PercentPtg.instance, PercentEval.instance);
        put(map, PowerPtg.instance, TwoOperandNumericOperation.PowerEval);
        put(map, SubtractPtg.instance, TwoOperandNumericOperation.SubtractEval);
        put(map, UnaryMinusPtg.instance, UnaryMinusEval.instance);
        put(map, UnaryPlusPtg.instance, UnaryPlusEval.instance);
        put(map, RangePtg.instance, RangeEval.instance);
        put(map, IntersectionPtg.instance, IntersectionEval.instance);
        return map;
    }

    private static void put(Map<OperationPtg, Function> map, OperationPtg operationPtg, Function function) {
        Constructor<?>[] declaredConstructors = operationPtg.getClass().getDeclaredConstructors();
        if (declaredConstructors.length <= 1 && Modifier.isPrivate(declaredConstructors[0].getModifiers())) {
            map.put(operationPtg, function);
            return;
        }
        throw new RuntimeException("Failed to verify instance (" + operationPtg.getClass().getName() + ") is a singleton.");
    }
}
