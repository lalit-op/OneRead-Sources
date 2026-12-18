package l6;

import android.graphics.Color;
import android.graphics.PointF;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class j implements d0<j6.c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13763a;

    public j(int i10) {
        this.f13763a = i10;
    }

    @Override // l6.d0
    public final j6.c j(JsonReader jsonReader, float f10) {
        int i10;
        int i11;
        ArrayList arrayList = new ArrayList();
        int i12 = 0;
        boolean z10 = jsonReader.J() == JsonReader.Token.BEGIN_ARRAY;
        if (z10) {
            jsonReader.a();
        }
        while (jsonReader.r()) {
            arrayList.add(Float.valueOf((float) jsonReader.D()));
        }
        if (z10) {
            jsonReader.h();
        }
        if (this.f13763a == -1) {
            this.f13763a = arrayList.size() / 4;
        }
        int i13 = this.f13763a;
        float[] fArr = new float[i13];
        int[] iArr = new int[i13];
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        while (true) {
            i10 = this.f13763a * 4;
            if (i14 >= i10) {
                break;
            }
            int i17 = i14 / 4;
            double dFloatValue = ((Float) arrayList.get(i14)).floatValue();
            int i18 = i14 % 4;
            if (i18 == 0) {
                fArr[i17] = (float) dFloatValue;
            } else if (i18 == 1) {
                i15 = (int) (dFloatValue * 255.0d);
            } else if (i18 == 2) {
                i16 = (int) (dFloatValue * 255.0d);
            } else if (i18 == 3) {
                iArr[i17] = Color.argb(FunctionEval.FunctionID.EXTERNAL_FUNC, i15, i16, (int) (dFloatValue * 255.0d));
            }
            i14++;
        }
        j6.c cVar = new j6.c(fArr, iArr);
        if (arrayList.size() > i10) {
            int size = (arrayList.size() - i10) / 2;
            double[] dArr = new double[size];
            double[] dArr2 = new double[size];
            int i19 = 0;
            while (i10 < arrayList.size()) {
                if (i10 % 2 == 0) {
                    dArr[i19] = ((Float) arrayList.get(i10)).floatValue();
                } else {
                    dArr2[i19] = ((Float) arrayList.get(i10)).floatValue();
                    i19++;
                }
                i10++;
            }
            while (true) {
                int[] iArr2 = cVar.f12855b;
                if (i12 >= iArr2.length) {
                    break;
                }
                int i20 = iArr2[i12];
                double d = cVar.f12854a[i12];
                int i21 = 1;
                while (true) {
                    if (i21 >= size) {
                        i11 = (int) (dArr2[size - 1] * 255.0d);
                        break;
                    }
                    int i22 = i21 - 1;
                    double d10 = dArr[i22];
                    double d11 = dArr[i21];
                    if (d11 >= d) {
                        double d12 = (d - d10) / (d11 - d10);
                        PointF pointF = m6.f.f14382a;
                        double dMax = Math.max(0.0d, Math.min(1.0d, d12));
                        double d13 = dArr2[i22];
                        i11 = (int) ((((dArr2[i21] - d13) * dMax) + d13) * 255.0d);
                        break;
                    }
                    i21++;
                }
                iArr2[i12] = Color.argb(i11, Color.red(i20), Color.green(i20), Color.blue(i20));
                i12++;
                cVar = cVar;
            }
        }
        return cVar;
    }
}
