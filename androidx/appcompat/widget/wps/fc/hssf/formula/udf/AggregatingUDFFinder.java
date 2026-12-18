package androidx.appcompat.widget.wps.fc.hssf.formula.udf;

import androidx.appcompat.widget.wps.fc.hssf.formula.function.FreeRefFunction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class AggregatingUDFFinder implements UDFFinder {
    private final Collection<UDFFinder> _usedToolPacks;

    public AggregatingUDFFinder(UDFFinder... uDFFinderArr) {
        ArrayList arrayList = new ArrayList(uDFFinderArr.length);
        this._usedToolPacks = arrayList;
        arrayList.addAll(Arrays.asList(uDFFinderArr));
    }

    public void add(UDFFinder uDFFinder) {
        this._usedToolPacks.add(uDFFinder);
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.udf.UDFFinder
    public FreeRefFunction findFunction(String str) {
        Iterator<UDFFinder> it = this._usedToolPacks.iterator();
        while (it.hasNext()) {
            FreeRefFunction freeRefFunctionFindFunction = it.next().findFunction(str);
            if (freeRefFunctionFindFunction != null) {
                return freeRefFunctionFindFunction;
            }
        }
        return null;
    }
}
