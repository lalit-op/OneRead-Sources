package nc;

import alldocumentreader.office.viewer.filereader.R;
import android.content.Context;
import android.graphics.Color;
import android.util.TypedValue;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import sc.b;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f14872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f14873b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f14874c;
    public final float d;

    public a(Context context) {
        TypedValue typedValueA = b.a(context, R.attr.elevationOverlayEnabled);
        this.f14872a = (typedValueA == null || typedValueA.type != 18 || typedValueA.data == 0) ? false : true;
        TypedValue typedValueA2 = b.a(context, R.attr.elevationOverlayColor);
        this.f14873b = typedValueA2 != null ? typedValueA2.data : 0;
        TypedValue typedValueA3 = b.a(context, R.attr.colorSurface);
        this.f14874c = typedValueA3 != null ? typedValueA3.data : 0;
        this.d = context.getResources().getDisplayMetrics().density;
    }

    public final int a(float f10, int i10) {
        if (this.f14872a) {
            if (g4.a.d(i10, FunctionEval.FunctionID.EXTERNAL_FUNC) == this.f14874c) {
                float f11 = this.d;
                float fMin = 0.0f;
                if (f11 > 0.0f && f10 > 0.0f) {
                    fMin = Math.min(((((float) Math.log1p(f10 / f11)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
                }
                return g4.a.d(rb.a.O(g4.a.d(i10, FunctionEval.FunctionID.EXTERNAL_FUNC), fMin, this.f14873b), Color.alpha(i10));
            }
        }
        return i10;
    }
}
