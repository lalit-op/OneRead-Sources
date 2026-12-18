package h;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import com.my.target.f5;
import com.my.target.i8;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11688b;

    public /* synthetic */ k(Object obj, int i10) {
        this.f11687a = i10;
        this.f11688b = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ViewParent parent;
        ViewParent parent2;
        int i10 = this.f11687a;
        Object obj = this.f11688b;
        switch (i10) {
            case 0:
                m mVar = (m) obj;
                kotlin.jvm.internal.f.f(mVar, fd.b.t("BmgHc0Ew", "jYGj7zMa"));
                if (view != null && (parent2 = view.getParent()) != null) {
                    parent2.requestDisallowInterceptTouchEvent(true);
                }
                Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getAction() & FunctionEval.FunctionID.EXTERNAL_FUNC) : null;
                if (numValueOf != null && numValueOf.intValue() == 2) {
                    AppCompatEditText appCompatEditText = mVar.t;
                    if (appCompatEditText != null) {
                        appCompatEditText.setFocusable(false);
                    }
                } else if (numValueOf != null && numValueOf.intValue() == 1) {
                    AppCompatEditText appCompatEditText2 = mVar.t;
                    if (appCompatEditText2 != null) {
                        appCompatEditText2.setFocusable(true);
                    }
                    AppCompatEditText appCompatEditText3 = mVar.t;
                    if (appCompatEditText3 != null) {
                        appCompatEditText3.setFocusableInTouchMode(true);
                    }
                    if (view != null && (parent = view.getParent()) != null) {
                        parent.requestDisallowInterceptTouchEvent(false);
                    }
                }
                return false;
            case 1:
                return f5.a((f5.b) obj, view, motionEvent);
            default:
                return ((i8) obj).a(view, motionEvent);
        }
    }
}
