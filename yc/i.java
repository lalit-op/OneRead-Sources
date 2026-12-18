package yc;

import android.widget.AutoCompleteTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class i implements AutoCompleteTextView.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.textfield.b f19269a;

    public i(com.google.android.material.textfield.b bVar) {
        this.f19269a = bVar;
    }

    @Override // android.widget.AutoCompleteTextView.OnDismissListener
    public final void onDismiss() {
        com.google.android.material.textfield.b bVar = this.f19269a;
        bVar.f8106i = true;
        bVar.f8108k = System.currentTimeMillis();
        bVar.g(false);
    }
}
