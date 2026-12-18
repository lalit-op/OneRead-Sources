package alldocumentreader.office.viewer.filereader.pages.dialog;

import alldocumentreader.office.viewer.filereader.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;

/* JADX INFO: loaded from: classes.dex */
public final class FileMoreBottomDialog extends alldocumentreader.office.viewer.filereader.utils.f {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f635n = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f636k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final e0.d f637l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final b f638m;

    public static final class a {
        public static FileMoreBottomDialog a(Activity activity, int i10, e0.d dVar, b bVar) {
            kotlin.jvm.internal.f.f(activity, fd.b.t("E2MaaRNpLnk=", "eway1a1J"));
            fd.b.t("AmkhZSlvKWVs", "bjY2D1Gc");
            fd.b.t("HmkddABuP3I=", "YSy7LifC");
            FileMoreBottomDialog fileMoreBottomDialog = new FileMoreBottomDialog(activity, i10, dVar, bVar);
            fileMoreBottomDialog.k();
            return fileMoreBottomDialog;
        }
    }

    public interface b {
        void a(e0.d dVar);

        void b(e0.d dVar);

        void c(e0.d dVar);

        void d(e0.d dVar);

        void e(e0.d dVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileMoreBottomDialog(Activity activity, int i10, e0.d dVar, b bVar) {
        super(activity);
        kotlin.jvm.internal.f.f(activity, fd.b.t("KmM1aTdpBXk=", "orKAAqOq"));
        fd.b.t("AmkhZSlvKWVs", "UNpzMkWu");
        fd.b.t("PGkCdCpuXXI=", "6KPqO8j9");
        this.f636k = i10;
        this.f637l = dVar;
        this.f638m = bVar;
    }

    @Override // alldocumentreader.office.viewer.filereader.utils.f
    public final int g() {
        return R.layout.bottom_dialog_file_more;
    }

    @Override // alldocumentreader.office.viewer.filereader.utils.f
    public final void h() {
    }

    @Override // alldocumentreader.office.viewer.filereader.utils.f
    @SuppressLint({"SetTextI18n", "StringFormatInvalid"})
    public final void i() {
        int i10;
        AppCompatImageView appCompatImageView = (AppCompatImageView) findViewById(R.id.iv_icon);
        AppCompatTextView appCompatTextView = (AppCompatTextView) findViewById(R.id.tv_name);
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) findViewById(R.id.tv_hint);
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) findViewById(R.id.tv_remove);
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) findViewById(R.id.iv_lock);
        View viewFindViewById = findViewById(R.id.lock_line);
        if (appCompatTextView3 != null) {
            appCompatTextView3.setText(getContext().getString(R.string.remove_from_x, getContext().getString(R.string.recent)));
        }
        e0.d fileModel = this.f637l;
        if (appCompatImageView != null) {
            kotlin.jvm.internal.f.f(fileModel, "fileModel");
            switch (fileModel.f10471a) {
                case 1:
                    i10 = R.drawable.ic_cover_pdf;
                    break;
                case 2:
                    i10 = R.drawable.ic_cover_doc;
                    break;
                case 3:
                    i10 = R.drawable.ic_cover_xlx;
                    break;
                case 4:
                    i10 = R.drawable.ic_cover_ppt;
                    break;
                case 5:
                    i10 = R.drawable.ic_cover_txt;
                    break;
                case 6:
                    i10 = R.drawable.ic_cover_pic;
                    break;
                case 7:
                    i10 = R.drawable.ic_cover_rtf;
                    break;
                default:
                    i10 = R.drawable.ic_cover_notsupport;
                    break;
            }
            appCompatImageView.setImageResource(i10);
        }
        if (appCompatTextView != null) {
            appCompatTextView.setText(fileModel.f10475f);
        }
        if (appCompatTextView2 != null) {
            StringBuilder sb2 = new StringBuilder();
            Context context = getContext();
            kotlin.jvm.internal.f.e(context, fd.b.t("Dm9YdDN4dA==", "HVm6V1fe"));
            sb2.append(rb.a.D(context, fileModel.f10474e));
            sb2.append(' ');
            Context context2 = getContext();
            kotlin.jvm.internal.f.e(context2, fd.b.t("B28jdAF4dA==", "6QunyCPW"));
            sb2.append(a.m.U(context2, fileModel.f10477h));
            appCompatTextView2.setText(sb2.toString());
        }
        if (appCompatImageView2 != null) {
            appCompatImageView2.setVisibility(fileModel.d() ? 0 : 8);
        }
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(fileModel.d() ? 0 : 8);
        }
        View viewFindViewById2 = findViewById(R.id.ll_rename);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(new a.f(this, 10));
        }
        View viewFindViewById3 = findViewById(R.id.ll_share);
        if (viewFindViewById3 != null) {
            a.m.r(viewFindViewById3, 2000L, new lh.l<View, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.dialog.FileMoreBottomDialog$initView$2
                {
                    super(1);
                }

                @Override // lh.l
                public /* bridge */ /* synthetic */ eh.d invoke(View view) {
                    invoke2(view);
                    return eh.d.f10775a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(View view) {
                    kotlin.jvm.internal.f.f(view, fd.b.t("DXQ=", "vfsflJzA"));
                    FileMoreBottomDialog fileMoreBottomDialog = this.this$0;
                    fileMoreBottomDialog.f638m.d(fileMoreBottomDialog.f637l);
                    this.this$0.dismiss();
                }
            });
        }
        View viewFindViewById4 = findViewById(R.id.ll_info);
        if (viewFindViewById4 != null) {
            viewFindViewById4.setOnClickListener(new a.g(this, 8));
        }
        View viewFindViewById5 = findViewById(R.id.ll_remove_from_recent);
        if (this.f636k == 1) {
            if (viewFindViewById5 != null) {
                viewFindViewById5.setVisibility(0);
            }
            if (viewFindViewById5 != null) {
                viewFindViewById5.setOnClickListener(new alldocumentreader.office.viewer.filereader.main.d(this, 5));
            }
        } else if (viewFindViewById5 != null) {
            viewFindViewById5.setVisibility(8);
        }
        View viewFindViewById6 = findViewById(R.id.ll_delete);
        if (viewFindViewById6 != null) {
            viewFindViewById6.setOnClickListener(new alldocumentreader.office.viewer.filereader.main.l(this, 4));
        }
    }
}
