package alldocumentreader.office.viewer.filereader.viewer.pdf;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: classes.dex */
public final class o implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PDFPreviewActivity f1391a;

    public o(PDFPreviewActivity pDFPreviewActivity) {
        this.f1391a = pDFPreviewActivity;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        PDFPreviewActivity pDFPreviewActivity = this.f1391a;
        LinearLayout linearLayout = pDFPreviewActivity.X;
        if (linearLayout == null || linearLayout.getVisibility() != 0) {
            return;
        }
        if (s2.b.f15972e != null && pDFPreviewActivity.f1241d0.getText() != null && !TextUtils.equals(pDFPreviewActivity.f1241d0.getText().toString(), (String) s2.b.f15972e.f15975c)) {
            e0 e0Var = pDFPreviewActivity.t;
            e0Var.getClass();
            s2.b.f15972e = null;
            th.w.f16379a.clear();
            e0Var.E();
        }
        pDFPreviewActivity.Y.setVisibility(!TextUtils.isEmpty(editable.toString().trim()) ? 0 : 8);
        pDFPreviewActivity.J0(false, false);
        pDFPreviewActivity.f1253j0 = false;
        PDFPreviewActivity.r.f1307b = false;
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }
}
