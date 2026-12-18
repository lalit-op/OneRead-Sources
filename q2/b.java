package q2;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f15386a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f15387a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f15388b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f15389c;

        public a(int i10, int i11, int i12) {
            this.f15387a = i10;
            this.f15388b = i11;
            this.f15389c = i12;
        }
    }

    public b() {
        a[] aVarArr = {new a(0, 0, 0), new a(FunctionEval.FunctionID.EXTERNAL_FUNC, FunctionEval.FunctionID.EXTERNAL_FUNC, FunctionEval.FunctionID.EXTERNAL_FUNC), new a(FunctionEval.FunctionID.EXTERNAL_FUNC, 0, 0), new a(0, FunctionEval.FunctionID.EXTERNAL_FUNC, 0), new a(0, 0, FunctionEval.FunctionID.EXTERNAL_FUNC), new a(FunctionEval.FunctionID.EXTERNAL_FUNC, FunctionEval.FunctionID.EXTERNAL_FUNC, 0), new a(FunctionEval.FunctionID.EXTERNAL_FUNC, 0, FunctionEval.FunctionID.EXTERNAL_FUNC), new a(0, FunctionEval.FunctionID.EXTERNAL_FUNC, FunctionEval.FunctionID.EXTERNAL_FUNC), new a(128, 0, 0), new a(0, 128, 0), new a(0, 0, 128), new a(128, 128, 0), new a(128, 0, 128), new a(0, 128, 128), new a(192, 192, 192), new a(128, 128, 128), new a(153, 153, FunctionEval.FunctionID.EXTERNAL_FUNC), new a(153, 51, 102), new a(FunctionEval.FunctionID.EXTERNAL_FUNC, FunctionEval.FunctionID.EXTERNAL_FUNC, 204), new a(204, FunctionEval.FunctionID.EXTERNAL_FUNC, FunctionEval.FunctionID.EXTERNAL_FUNC), new a(102, 0, 102), new a(FunctionEval.FunctionID.EXTERNAL_FUNC, 128, 128), new a(0, 102, 204), new a(204, 204, FunctionEval.FunctionID.EXTERNAL_FUNC), new a(0, 0, 128), new a(FunctionEval.FunctionID.EXTERNAL_FUNC, 0, FunctionEval.FunctionID.EXTERNAL_FUNC), new a(FunctionEval.FunctionID.EXTERNAL_FUNC, FunctionEval.FunctionID.EXTERNAL_FUNC, 0), new a(0, FunctionEval.FunctionID.EXTERNAL_FUNC, FunctionEval.FunctionID.EXTERNAL_FUNC), new a(128, 0, 128), new a(128, 0, 0), new a(0, 128, 128), new a(0, 0, FunctionEval.FunctionID.EXTERNAL_FUNC), new a(0, 204, FunctionEval.FunctionID.EXTERNAL_FUNC), new a(204, FunctionEval.FunctionID.EXTERNAL_FUNC, FunctionEval.FunctionID.EXTERNAL_FUNC), new a(204, FunctionEval.FunctionID.EXTERNAL_FUNC, 204), new a(FunctionEval.FunctionID.EXTERNAL_FUNC, FunctionEval.FunctionID.EXTERNAL_FUNC, 153), new a(153, 204, FunctionEval.FunctionID.EXTERNAL_FUNC), new a(FunctionEval.FunctionID.EXTERNAL_FUNC, 153, 204), new a(204, 153, FunctionEval.FunctionID.EXTERNAL_FUNC), new a(FunctionEval.FunctionID.EXTERNAL_FUNC, 204, 153), new a(51, 102, FunctionEval.FunctionID.EXTERNAL_FUNC), new a(51, 204, 204), new a(153, 204, 0), new a(FunctionEval.FunctionID.EXTERNAL_FUNC, 204, 0), new a(FunctionEval.FunctionID.EXTERNAL_FUNC, 153, 0), new a(FunctionEval.FunctionID.EXTERNAL_FUNC, 102, 0), new a(102, 102, 153), new a(ShapeTypes.FLOW_CHART_EXTRACT, ShapeTypes.FLOW_CHART_EXTRACT, ShapeTypes.FLOW_CHART_EXTRACT), new a(0, 51, 102), new a(51, 153, 102), new a(0, 51, 0), new a(51, 51, 0), new a(153, 51, 0), new a(153, 51, 102), new a(51, 51, 153), new a(51, 51, 51)};
        this.f15386a = new ArrayList(56);
        for (int i10 = 0; i10 < 56; i10++) {
            this.f15386a.add(aVarArr[i10]);
        }
    }

    public final byte[] a(int i10) {
        int i11 = i10 - 8;
        if (i11 < 0) {
            return null;
        }
        ArrayList arrayList = this.f15386a;
        if (i11 >= arrayList.size()) {
            return null;
        }
        a aVar = (a) arrayList.get(i11);
        return new byte[]{(byte) aVar.f15387a, (byte) aVar.f15388b, (byte) aVar.f15389c};
    }
}
