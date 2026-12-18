package s;

import a.m;
import alldocumentreader.office.viewer.filereader.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;

/* JADX INFO: loaded from: classes.dex */
public final class l extends alldocumentreader.office.viewer.filereader.utils.f {
    public static final /* synthetic */ int C = 0;
    public AppCompatImageView A;
    public View B;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Activity f15930k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f15931l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f15932m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f15933n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f15934o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public e0.d f15935p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final b f15936q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public AppCompatImageView f15937r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public AppCompatTextView f15938s;
    public LinearLayout t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public LinearLayout f15939u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public AppCompatTextView f15940v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public AppCompatTextView f15941w;
    public AppCompatTextView x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public AppCompatImageView f15942y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public LinearLayout f15943z;

    public static final class a {
        public static l a(Activity activity, boolean z10, boolean z11, boolean z12, boolean z13, e0.d dVar, b bVar) {
            kotlin.jvm.internal.f.f(activity, fd.b.t("E2MaaRNpLnk=", "7xaoExFW"));
            fd.b.t("AmkhZSlvKWVs", "CiiWAXEI");
            fd.b.t("HmkddABuP3I=", "aZxabvmR");
            l lVar = new l(activity, z10, z11, z12, z13, dVar, bVar);
            lVar.k();
            return lVar;
        }
    }

    public interface b {
        void a(e0.d dVar);

        void b(e0.d dVar);

        void c(e0.d dVar);

        void d(e0.d dVar);

        void e(e0.d dVar);

        void f(e0.d dVar);

        void g(e0.d dVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Activity activity, boolean z10, boolean z11, boolean z12, boolean z13, e0.d dVar, b bVar) {
        super(activity);
        kotlin.jvm.internal.f.f(activity, fd.b.t("E2MaaRNpLnk=", "kH2Tu5gf"));
        fd.b.t("FGkCZShvPmVs", "ZuQfaiKI");
        fd.b.t("JGkRdDxuAHI=", "cUHbYe6l");
        this.f15930k = activity;
        this.f15931l = z10;
        this.f15932m = z11;
        this.f15933n = z12;
        this.f15934o = z13;
        this.f15935p = dVar;
        this.f15936q = bVar;
    }

    @Override // alldocumentreader.office.viewer.filereader.utils.f
    public final int g() {
        return R.layout.bottom_dialog_view_file_more;
    }

    @Override // alldocumentreader.office.viewer.filereader.utils.f
    public final void h() {
    }

    @Override // alldocumentreader.office.viewer.filereader.utils.f
    @SuppressLint({"SetTextI18n"})
    public final void i() {
        int i10;
        Context context;
        int i11;
        int i12;
        AppCompatImageView appCompatImageView = (AppCompatImageView) findViewById(R.id.iv_icon);
        this.f15940v = (AppCompatTextView) findViewById(R.id.tv_name);
        this.f15941w = (AppCompatTextView) findViewById(R.id.tv_hint);
        this.A = (AppCompatImageView) findViewById(R.id.iv_lock);
        this.B = findViewById(R.id.lock_line);
        this.f15943z = (LinearLayout) findViewById(R.id.ll_print);
        if (appCompatImageView != null) {
            e0.d fileModel = this.f15935p;
            kotlin.jvm.internal.f.f(fileModel, "fileModel");
            switch (fileModel.f10471a) {
                case 1:
                    i12 = R.drawable.ic_cover_pdf;
                    break;
                case 2:
                    i12 = R.drawable.ic_cover_doc;
                    break;
                case 3:
                    i12 = R.drawable.ic_cover_xlx;
                    break;
                case 4:
                    i12 = R.drawable.ic_cover_ppt;
                    break;
                case 5:
                    i12 = R.drawable.ic_cover_txt;
                    break;
                case 6:
                    i12 = R.drawable.ic_cover_pic;
                    break;
                case 7:
                    i12 = R.drawable.ic_cover_rtf;
                    break;
                default:
                    i12 = R.drawable.ic_cover_notsupport;
                    break;
            }
            appCompatImageView.setImageResource(i12);
        }
        AppCompatTextView appCompatTextView = this.f15940v;
        if (appCompatTextView != null) {
            appCompatTextView.setText(this.f15935p.f10475f);
        }
        AppCompatTextView appCompatTextView2 = this.f15941w;
        if (appCompatTextView2 != null) {
            StringBuilder sb2 = new StringBuilder();
            Context context2 = getContext();
            kotlin.jvm.internal.f.e(context2, fd.b.t("Wm8ZdAJ4dA==", "Ku9wgkw3"));
            sb2.append(rb.a.D(context2, this.f15935p.f10474e));
            sb2.append(' ');
            Context context3 = getContext();
            kotlin.jvm.internal.f.e(context3, fd.b.t("OW8JdCR4dA==", "wQZgAqWv"));
            sb2.append(m.U(context3, this.f15935p.f10477h));
            appCompatTextView2.setText(sb2.toString());
        }
        AppCompatImageView appCompatImageView2 = this.A;
        boolean z10 = false;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setVisibility(this.f15935p.d() ? 0 : 8);
        }
        View view = this.B;
        if (view != null) {
            view.setVisibility(this.f15935p.d() ? 0 : 8);
        }
        if (this.f15932m) {
            LinearLayout linearLayout = this.f15943z;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
        } else {
            LinearLayout linearLayout2 = this.f15943z;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
            }
        }
        View viewFindViewById = findViewById(R.id.ll_rename);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new k(this, 0));
        }
        this.t = (LinearLayout) findViewById(R.id.ll_go_to_page);
        LinearLayout linearLayout3 = (LinearLayout) findViewById(R.id.ll_switch_view_mode);
        this.f15939u = linearLayout3;
        if (linearLayout3 != null) {
            linearLayout3.setOnClickListener(new a.e(this, 15));
        }
        LinearLayout linearLayout4 = this.f15939u;
        if (linearLayout4 != null) {
            linearLayout4.setVisibility(this.f15933n ? 0 : 8);
        }
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) findViewById(R.id.tv_view_mode);
        AppCompatImageView appCompatImageView3 = null;
        if (appCompatTextView3 != null) {
            if (this.f15934o) {
                context = appCompatTextView3.getContext();
                i11 = R.string.view_setting_continuous_pages;
            } else {
                context = appCompatTextView3.getContext();
                i11 = R.string.view_setting_s_by_page;
            }
            appCompatTextView3.setText(context.getText(i11));
        } else {
            appCompatTextView3 = null;
        }
        this.x = appCompatTextView3;
        AppCompatImageView appCompatImageView4 = (AppCompatImageView) findViewById(R.id.iv_view_mode);
        if (appCompatImageView4 != null) {
            appCompatImageView4.setImageResource(this.f15934o ? R.drawable.ic_more_continuous : R.drawable.ic_more_pagebypage);
            appCompatImageView3 = appCompatImageView4;
        }
        this.f15942y = appCompatImageView3;
        View viewFindViewById2 = findViewById(R.id.ll_info);
        int i13 = 19;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(new a.f(this, i13));
        }
        View viewFindViewById3 = findViewById(R.id.ll_delete);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(new a.g(this, 19));
        }
        LinearLayout linearLayout5 = this.f15943z;
        if (linearLayout5 != null) {
            linearLayout5.setOnClickListener(new alldocumentreader.office.viewer.filereader.main.d(this, 16));
        }
        View viewFindViewById4 = findViewById(R.id.ll_favorite);
        e0.d dVar = this.f15935p;
        if (dVar != null && ((i10 = dVar.f10471a) == 1 || i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 7)) {
            z10 = true;
        }
        if (!z10) {
            if (viewFindViewById4 == null) {
                return;
            }
            viewFindViewById4.setVisibility(8);
        } else {
            this.f15937r = (AppCompatImageView) findViewById(R.id.iv_favorite);
            this.f15938s = (AppCompatTextView) findViewById(R.id.tv_favorite);
            if (viewFindViewById4 != null) {
                viewFindViewById4.setOnClickListener(new alldocumentreader.office.viewer.filereader.main.l(this, 14));
            }
            l();
        }
    }

    public final void l() {
        AppCompatTextView appCompatTextView;
        int i10;
        boolean zE = this.f15935p.e();
        Activity activity = this.f15930k;
        if (zE) {
            AppCompatImageView appCompatImageView = this.f15937r;
            if (appCompatImageView != null) {
                appCompatImageView.setImageResource(R.drawable.ic_more_favorites_cancel);
            }
            appCompatTextView = this.f15938s;
            if (appCompatTextView == null) {
                return;
            } else {
                i10 = R.string.select_unfavorite;
            }
        } else {
            AppCompatImageView appCompatImageView2 = this.f15937r;
            if (appCompatImageView2 != null) {
                appCompatImageView2.setImageResource(R.drawable.ic_more_favorites);
            }
            appCompatTextView = this.f15938s;
            if (appCompatTextView == null) {
                return;
            } else {
                i10 = R.string.favorite;
            }
        }
        appCompatTextView.setText(activity.getString(i10));
    }

    @SuppressLint({"SetTextI18n"})
    public final void m(e0.d dVar) {
        fd.b.t("FGkCZShvPmVs", "WoXaaB2o");
        this.f15935p = dVar;
        AppCompatTextView appCompatTextView = this.f15940v;
        if (appCompatTextView != null) {
            appCompatTextView.setText(dVar.f10475f);
        }
        AppCompatTextView appCompatTextView2 = this.f15941w;
        if (appCompatTextView2 == null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        Context context = getContext();
        kotlin.jvm.internal.f.e(context, fd.b.t("B28jdAF4dA==", "do1jevmx"));
        sb2.append(rb.a.D(context, dVar.f10474e));
        sb2.append(' ');
        Context context2 = getContext();
        kotlin.jvm.internal.f.e(context2, fd.b.t("EW8AdAB4dA==", "aHfmEUbd"));
        sb2.append(m.U(context2, dVar.f10477h));
        appCompatTextView2.setText(sb2.toString());
    }

    public final void n(boolean z10, boolean z11) {
        this.f15933n = z10;
        this.f15934o = z11;
        LinearLayout linearLayout = this.f15939u;
        if (linearLayout != null) {
            linearLayout.setVisibility(z10 ? 0 : 8);
        }
        AppCompatTextView appCompatTextView = this.x;
        if (appCompatTextView != null) {
            appCompatTextView.setText(getContext().getText(z11 ? R.string.view_setting_continuous_pages : R.string.view_setting_s_by_page));
        }
        AppCompatImageView appCompatImageView = this.f15942y;
        if (appCompatImageView != null) {
            appCompatImageView.setImageResource(z11 ? R.drawable.ic_more_continuous : R.drawable.ic_more_pagebypage);
        }
    }

    @Override // alldocumentreader.office.viewer.filereader.utils.f, android.app.Dialog
    public final void show() {
        super.show();
        if (!this.f15931l) {
            LinearLayout linearLayout = this.t;
            if (linearLayout == null) {
                return;
            }
            linearLayout.setVisibility(8);
            return;
        }
        LinearLayout linearLayout2 = this.t;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(0);
        }
        LinearLayout linearLayout3 = this.t;
        if (linearLayout3 != null) {
            linearLayout3.setOnClickListener(new k(this, 1));
        }
    }
}
