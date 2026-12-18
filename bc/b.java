package bc;

import android.animation.TypeEvaluator;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements TypeEvaluator<Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f4763a = new b();

    @Override // android.animation.TypeEvaluator
    public final Integer evaluate(float f10, Integer num, Integer num2) {
        int iIntValue = num.intValue();
        float f11 = ((iIntValue >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC) / 255.0f;
        float f12 = ((iIntValue >> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC) / 255.0f;
        float f13 = ((iIntValue >> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC) / 255.0f;
        float f14 = (iIntValue & FunctionEval.FunctionID.EXTERNAL_FUNC) / 255.0f;
        int iIntValue2 = num2.intValue();
        float f15 = ((iIntValue2 >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC) / 255.0f;
        float f16 = ((iIntValue2 >> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC) / 255.0f;
        float f17 = ((iIntValue2 >> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC) / 255.0f;
        float f18 = (iIntValue2 & FunctionEval.FunctionID.EXTERNAL_FUNC) / 255.0f;
        float fPow = (float) Math.pow(f12, 2.2d);
        float fPow2 = (float) Math.pow(f13, 2.2d);
        float fPow3 = (float) Math.pow(f14, 2.2d);
        float fPow4 = (float) Math.pow(f16, 2.2d);
        float fPow5 = (float) Math.pow(f17, 2.2d);
        float fPow6 = (float) Math.pow(f18, 2.2d);
        float fB = a.i.b(f15, f11, f10, f11);
        float fB2 = a.i.b(fPow4, fPow, f10, fPow);
        float fB3 = a.i.b(fPow5, fPow2, f10, fPow2);
        float fB4 = a.i.b(fPow6, fPow3, f10, fPow3);
        float fPow7 = ((float) Math.pow(fB2, 0.45454545454545453d)) * 255.0f;
        float fPow8 = ((float) Math.pow(fB3, 0.45454545454545453d)) * 255.0f;
        return Integer.valueOf(Math.round(((float) Math.pow(fB4, 0.45454545454545453d)) * 255.0f) | (Math.round(fPow7) << 16) | (Math.round(fB * 255.0f) << 24) | (Math.round(fPow8) << 8));
    }
}
