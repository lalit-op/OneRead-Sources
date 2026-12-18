package s;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import androidx.appcompat.widget.AppCompatEditText;

/* JADX INFO: loaded from: classes.dex */
public final class c implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f15910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f15911b;

    public c(b bVar, androidx.fragment.app.e eVar) {
        this.f15910a = bVar;
        this.f15911b = eVar;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0018  */
    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        AppCompatEditText appCompatEditText;
        Editable text;
        boolean z10;
        b bVar = this.f15910a;
        View view = bVar.f15904m0;
        if (view != null) {
            if (editable == null) {
                z10 = false;
            } else {
                if (editable.length() == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
            view.setVisibility(z10 ? 8 : 0);
        }
        if (editable != null) {
            boolean z11 = editable.length() == 0;
            Context context = this.f15911b;
            if (z11) {
                AppCompatEditText appCompatEditText2 = bVar.f15903l0;
                if (appCompatEditText2 != null) {
                    kotlin.jvm.internal.f.f(context, "context");
                    appCompatEditText2.setPaddingRelative((int) (((double) (context.getResources().getDisplayMetrics().density * 12.0f)) + 0.5d), 0, (int) (((double) (context.getResources().getDisplayMetrics().density * 12.0f)) + 0.5d), 0);
                }
            } else {
                AppCompatEditText appCompatEditText3 = bVar.f15903l0;
                if (appCompatEditText3 != null) {
                    kotlin.jvm.internal.f.f(context, "context");
                    appCompatEditText3.setPaddingRelative((int) (((double) (context.getResources().getDisplayMetrics().density * 12.0f)) + 0.5d), 0, (int) (((double) (context.getResources().getDisplayMetrics().density * 40.0f)) + 0.5d), 0);
                }
            }
            if (kotlin.text.j.n0(editable, fd.b.t("MA==", "aAK0UtCi")) && (appCompatEditText = bVar.f15903l0) != null && (text = appCompatEditText.getText()) != null) {
                text.clear();
            }
        }
        View view2 = bVar.f15905n0;
        if (view2 == null) {
            return;
        }
        view2.setVisibility(4);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }
}
