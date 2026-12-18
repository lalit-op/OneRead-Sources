package s;

import alldocumentreader.office.viewer.filereader.R;
import android.app.Dialog;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class d extends f8.b {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final /* synthetic */ int f15912o0 = 0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public b f15914m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final LinkedHashMap f15915n0 = new LinkedHashMap();

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f15913l0 = 4;

    public static final class a {
        public static d a(int i10, b bVar) {
            fd.b.t("HmkddABuP3I=", "VrgJE5rw");
            d dVar = new d();
            dVar.f15913l0 = i10;
            dVar.f15914m0 = bVar;
            return dVar;
        }
    }

    public interface b {
        void a();
    }

    @Override // androidx.fragment.app.c, androidx.fragment.app.Fragment
    public final void T() {
        super.T();
        this.f15915n0.clear();
    }

    @Override // f8.b
    public final int w0() {
        return R.layout.dialog_load_file_error;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:25:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:27:? A[RETURN, SYNTHETIC] */
    @Override // f8.b
    public final void x0(androidx.fragment.app.e eVar, View view) {
        int i10;
        int i11;
        View viewFindViewById;
        Dialog dialog;
        fd.b.t("AG8BdA==", "JnBSVCR2");
        fd.b.t("GW8hdA94dA==", "HAzOjnUu");
        t0(false);
        AppCompatTextView appCompatTextView = (AppCompatTextView) view.findViewById(R.id.tv_content);
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) view.findViewById(R.id.tv_title);
        int i12 = this.f15913l0;
        if (i12 == 1) {
            a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("AnILdgxldw==", "tWUITSwW"), fd.b.t("QWkfd2xlO3JfchVzO29GXy53bw==", "HR7z3IcF"));
            i10 = R.string.due_to_insufficient_memory;
        } else {
            if (i12 != 2) {
                if (i12 != 3) {
                    if (i12 == 4) {
                        a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("FHIodg1ldw==", "mxlIiJJT"), fd.b.t("BGkLdzplKHI/cidzO28fX0doQGVl", "AsF0e5mz"));
                        i10 = R.string.due_to_system_error;
                    } else if (i12 == 5) {
                        appCompatTextView.setText(L(R.string.all_reader1_print_error_toast));
                        i11 = R.string.unable_print;
                    }
                    viewFindViewById = view.findViewById(R.id.tv_bt_ok);
                    if (viewFindViewById != null) {
                        viewFindViewById.setOnClickListener(new a.e(this, 14));
                    }
                    dialog = this.f3693g0;
                    if (dialog != null) {
                        dialog.setOnKeyListener(new e(this));
                    }
                }
                appCompatTextView.setText(L(R.string.due_to_encrypted_file));
                i11 = R.string.unsupported_file;
                appCompatTextView2.setText(L(i11));
                viewFindViewById = view.findViewById(R.id.tv_bt_ok);
                if (viewFindViewById != null) {
                    viewFindViewById.setOnClickListener(new a.e(this, 14));
                }
                dialog = this.f3693g0;
                if (dialog != null) {
                    dialog.setOnKeyListener(new e(this));
                }
            }
            a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("AnILdgxldw==", "65cN62b6"), fd.b.t("BWkjd2llFHJfchVzO29GXzVuZQ==", "TTsF6fI7"));
            i10 = R.string.due_to_format_error;
        }
        appCompatTextView.setText(L(i10));
        i11 = R.string.loading_failed_1;
        appCompatTextView2.setText(L(i11));
        viewFindViewById = view.findViewById(R.id.tv_bt_ok);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new a.e(this, 14));
        }
        dialog = this.f3693g0;
        if (dialog != null) {
            dialog.setOnKeyListener(new e(this));
        }
    }
}
