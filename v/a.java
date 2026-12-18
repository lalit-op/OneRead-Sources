package v;

import alldocumentreader.office.viewer.filereader.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import w.e;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends AlertDialog implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f16785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f16786b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f16787c;
    public final TextView d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Activity f16788e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ConstraintLayout f16789f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public InterfaceC0208a f16790g;

    /* JADX INFO: renamed from: v.a$a, reason: collision with other inner class name */
    public interface InterfaceC0208a {
        void a();

        void cancel();
    }

    static {
        fd.b.t("JGEDZQNsFHJERCNhP29n", "Z6fpBqqg");
    }

    public a(Context context) {
        super(context, R.style.BottomUpDialog);
        if (context instanceof Activity) {
            this.f16788e = (Activity) context;
        } else {
            Log.e(fd.b.t("JmE+ZSVsKHJERCRhOG9n", "gzbl2EOY"), fd.b.t("JmE+ZSVsKHJERCRhOG8tOoOK9+X9hZe8x+XIpSNjDmkSaTl5IA==", "RBBjgMBz"));
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        ViewGroup viewGroup = (ViewGroup) layoutInflaterFrom.inflate(R.layout.base_dialog, (ViewGroup) null);
        this.f16785a = viewGroup;
        this.f16789f = (ConstraintLayout) viewGroup.findViewById(R.id.root);
        this.f16786b = (TextView) viewGroup.findViewById(R.id.tv_title);
        TextView textView = (TextView) viewGroup.findViewById(R.id.tv_cancel);
        this.f16787c = textView;
        LinearLayout linearLayout = (LinearLayout) viewGroup.findViewById(R.id.ll_content);
        TextView textView2 = (TextView) viewGroup.findViewById(R.id.tv_ok);
        this.d = textView2;
        ViewGroup viewGroup2 = (ViewGroup) layoutInflaterFrom.inflate(R.layout.dialog_file_readonly, (ViewGroup) null);
        e eVar = (e) this;
        if (viewGroup2 == null) {
            eVar.cancel();
        }
        eVar.f16786b.setText(viewGroup2.getContext().getString(R.string.read_only_file));
        eVar.d.setText(viewGroup2.getContext().getString(R.string.save));
        eVar.f16787c.setText(viewGroup2.getContext().getString(R.string.view_read_only));
        ((TextView) viewGroup2.findViewById(R.id.tv_desc)).setText(viewGroup2.getContext().getString(R.string.read_only_file_toast));
        ConstraintLayout constraintLayout = eVar.f16789f;
        if (constraintLayout != null) {
            constraintLayout.setBackgroundResource(R.drawable.bg_pdf_converter_setting);
        }
        linearLayout.addView(viewGroup2);
        textView2.setOnClickListener(this);
        textView.setOnClickListener(this);
        Window window = getWindow();
        if (window != null) {
            Context context2 = getContext();
            Object obj = androidx.core.content.a.f3557a;
            window.setBackgroundDrawable(androidx.core.content.a.c.b(context2, R.color.no_color));
        }
        setCanceledOnTouchOutside(false);
        setCancelable(true);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        try {
            super.dismiss();
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.tv_cancel) {
            InterfaceC0208a interfaceC0208a = this.f16790g;
            if (interfaceC0208a != null) {
                interfaceC0208a.cancel();
            }
        } else {
            if (id2 != R.id.tv_ok) {
                return;
            }
            InterfaceC0208a interfaceC0208a2 = this.f16790g;
            if (interfaceC0208a2 != null) {
                interfaceC0208a2.a();
            }
        }
        dismiss();
    }

    @Override // android.app.Dialog
    public final void show() {
        try {
            super.show();
            ViewGroup viewGroup = this.f16785a;
            if (viewGroup != null) {
                setContentView(viewGroup);
            }
            getWindow().clearFlags(131072);
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }
}
