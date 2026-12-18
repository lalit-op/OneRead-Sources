package w6;

import android.view.View;
import b0.p;

/* JADX INFO: loaded from: classes.dex */
public final class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f17524a;

    public a(p pVar) {
        this.f17524a = pVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        p pVar = this.f17524a;
        if (pVar == null || !pVar.isShowing()) {
            return;
        }
        pVar.dismiss();
    }
}
