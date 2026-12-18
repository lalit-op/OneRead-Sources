package androidx.appcompat.widget.wps.fc.hssf.formula.udf;

import androidx.appcompat.widget.wps.fc.hssf.formula.atp.AnalysisToolPak;
import androidx.appcompat.widget.wps.fc.hssf.formula.function.FreeRefFunction;

/* JADX INFO: loaded from: classes.dex */
public interface UDFFinder {
    public static final UDFFinder DEFAULT = new AggregatingUDFFinder(AnalysisToolPak.instance);

    FreeRefFunction findFunction(String str);
}
