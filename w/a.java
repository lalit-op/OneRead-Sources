package w;

import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.viewer.pdf.PdfEditActivity;
import android.app.Dialog;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class a extends Dialog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f17324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f17325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextView f17326c;

    public a(PdfEditActivity pdfEditActivity) {
        super(pdfEditActivity, R.style.Centerdialog);
        this.f17324a = false;
        this.f17325b = false;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        try {
            super.dismiss();
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dia_center_progress);
        setCancelable(this.f17324a);
        setCanceledOnTouchOutside(this.f17325b);
        Window window = getWindow();
        window.setGravity(17);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -2;
        window.setAttributes(attributes);
        this.f17326c = (TextView) findViewById(R.id.tv_txt);
    }

    @Override // android.app.Dialog
    public final void show() {
        try {
            super.show();
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }
}
