package alldocumentreader.office.viewer.filereader.pages.dialog;

import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.pages.RecycleBinActivity;
import alldocumentreader.office.viewer.filereader.pages.RecycleBinActivity$initView$2$3;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;

/* JADX INFO: loaded from: classes.dex */
public final class FileRecycleOperateBottomDialog extends alldocumentreader.office.viewer.filereader.utils.f {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f639m = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final e0.d f640k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final n f641l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileRecycleOperateBottomDialog(RecycleBinActivity recycleBinActivity, e0.d dVar, RecycleBinActivity$initView$2$3.a aVar) {
        super((Activity) recycleBinActivity);
        fd.b.t("FGNFaTBpQ3k=", "Eou1F7YW");
        kotlin.jvm.internal.f.f(dVar, fd.b.t("AmkhZSlvKWVs", "o4tGUvyZ"));
        fd.b.t("CGk+dAFuKHI=", "iMbroe6d");
        this.f640k = dVar;
        this.f641l = aVar;
    }

    @Override // alldocumentreader.office.viewer.filereader.utils.f
    public final int g() {
        return R.layout.dialog_recycle_operate;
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
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) findViewById(R.id.iv_lock);
        View viewFindViewById = findViewById(R.id.lock_line);
        e0.d fileModel = this.f640k;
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
        kotlin.jvm.internal.f.f(fileModel, "<this>");
        int iC = 30 - fileModel.c();
        if (iC < 0) {
            iC = 0;
        }
        Context context = getContext();
        String string = iC > 1 ? context.getString(R.string.x_days, String.valueOf(iC)) : context.getString(R.string.x_day, String.valueOf(iC));
        kotlin.jvm.internal.f.e(string, fd.b.t("DWZtKBZlIGFZbglhLXNqPkYxfyA5ClMgmoDVYUtzQnQLUzlyDW4qKBkpRyB0IGogRiB2fQ==", "bxfmxs2l"));
        if (appCompatTextView2 != null) {
            appCompatTextView2.setText(string);
        }
        if (appCompatImageView2 != null) {
            appCompatImageView2.setVisibility(fileModel.d() ? 0 : 8);
        }
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(fileModel.d() ? 0 : 8);
        }
        View viewFindViewById2 = findViewById(R.id.ll_recover);
        if (viewFindViewById2 != null) {
            a.m.r(viewFindViewById2, 600L, new lh.l<View, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.dialog.FileRecycleOperateBottomDialog$initView$1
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
                    kotlin.jvm.internal.f.f(view, fd.b.t("DXQ=", "MUkiuFe3"));
                    FileRecycleOperateBottomDialog fileRecycleOperateBottomDialog = this.this$0;
                    fileRecycleOperateBottomDialog.f641l.a(fileRecycleOperateBottomDialog.f640k);
                    this.this$0.dismiss();
                }
            });
        }
        View viewFindViewById3 = findViewById(R.id.ll_delete);
        if (viewFindViewById3 != null) {
            a.m.r(viewFindViewById3, 600L, new lh.l<View, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.dialog.FileRecycleOperateBottomDialog$initView$2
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
                    kotlin.jvm.internal.f.f(view, fd.b.t("G3Q=", "vGe58MEf"));
                    FileRecycleOperateBottomDialog fileRecycleOperateBottomDialog = this.this$0;
                    fileRecycleOperateBottomDialog.f641l.b(fileRecycleOperateBottomDialog.f640k);
                    this.this$0.dismiss();
                }
            });
        }
    }
}
