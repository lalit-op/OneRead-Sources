package androidx.appcompat.widget.wps.fc.hssf.formula.udf;

import androidx.appcompat.widget.wps.fc.hssf.formula.function.FreeRefFunction;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class DefaultUDFFinder implements UDFFinder {
    private final Map<String, FreeRefFunction> _functionsByName;

    public DefaultUDFFinder(String[] strArr, FreeRefFunction[] freeRefFunctionArr) {
        int length = strArr.length;
        if (freeRefFunctionArr.length != length) {
            throw new IllegalArgumentException("Mismatch in number of function names and implementations");
        }
        HashMap map = new HashMap((length * 3) / 2);
        for (int i10 = 0; i10 < freeRefFunctionArr.length; i10++) {
            map.put(strArr[i10].toUpperCase(), freeRefFunctionArr[i10]);
        }
        this._functionsByName = map;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.udf.UDFFinder
    public FreeRefFunction findFunction(String str) {
        return this._functionsByName.get(str.toUpperCase());
    }
}
