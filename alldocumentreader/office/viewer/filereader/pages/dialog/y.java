package alldocumentreader.office.viewer.filereader.pages.dialog;

import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.data.enumerate.SortContentType;
import alldocumentreader.office.viewer.filereader.data.enumerate.SortOrderType;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;

/* JADX INFO: loaded from: classes.dex */
public final class y extends alldocumentreader.office.viewer.filereader.utils.f {
    public static final /* synthetic */ int F = 0;
    public SortContentType A;
    public SortOrderType B;
    public final int C;
    public final int D;
    public final int E;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final b f717k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public AppCompatImageView f718l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public AppCompatTextView f719m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public AppCompatImageView f720n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public AppCompatImageView f721o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public AppCompatTextView f722p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public AppCompatImageView f723q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public AppCompatImageView f724r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public AppCompatTextView f725s;
    public AppCompatImageView t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public AppCompatImageView f726u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public AppCompatTextView f727v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public AppCompatImageView f728w;
    public AppCompatImageView x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public AppCompatTextView f729y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public AppCompatImageView f730z;

    public static final class a {
        public static y a(m0.b bVar, b bVar2) {
            fd.b.t("VmMXaS9pTXk=", "Lm7cY9P1");
            fd.b.t("A2lEdFNuE3I=", "Ico76vLY");
            y yVar = new y(bVar, bVar2);
            yVar.k();
            return yVar;
        }
    }

    public interface b {
        void a();
    }

    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f731a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f732b;

        static {
            int[] iArr = new int[SortOrderType.values().length];
            iArr[SortOrderType.DESCENDING.ordinal()] = 1;
            iArr[SortOrderType.ASCENDING.ordinal()] = 2;
            f731a = iArr;
            int[] iArr2 = new int[SortContentType.values().length];
            iArr2[SortContentType.MODIFIED_DATE.ordinal()] = 1;
            iArr2[SortContentType.FILE_NAME.ordinal()] = 2;
            iArr2[SortContentType.FILE_SIZE.ordinal()] = 3;
            f732b = iArr2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(m0.b bVar, b bVar2) {
        super((Activity) bVar);
        fd.b.t("E2MaaRNpLnk=", "w0JPa4ys");
        fd.b.t("HmkddABuP3I=", "6Hhj5VA6");
        this.f717k = bVar2;
        this.A = SortContentType.MODIFIED_DATE;
        this.B = SortOrderType.DESCENDING;
        this.C = Color.parseColor(fd.b.t("TkZgNGIzMQ==", "y3mTZDL7"));
        this.D = getContext().getResources().getColor(R.color.text_main_color);
        this.E = Color.parseColor(fd.b.t("UThXOVU5Qw==", "ae7TrfK3"));
    }

    @Override // alldocumentreader.office.viewer.filereader.utils.f
    public final int g() {
        return R.layout.bottom_dialog_sort;
    }

    @Override // alldocumentreader.office.viewer.filereader.utils.f
    public final void h() {
        alldocumentreader.office.viewer.filereader.data.b.a aVar = alldocumentreader.office.viewer.filereader.data.b.x;
        Context context = getContext();
        kotlin.jvm.internal.f.e(context, fd.b.t("B28jdAF4dA==", "vUpUxe4T"));
        this.A = aVar.a(context).h();
        Context context2 = getContext();
        kotlin.jvm.internal.f.e(context2, fd.b.t("B28jdAF4dA==", "OdUyM8sZ"));
        this.B = aVar.a(context2).i();
    }

    @Override // alldocumentreader.office.viewer.filereader.utils.f
    public final void i() {
        this.f718l = (AppCompatImageView) findViewById(R.id.iv_modified_date);
        this.f719m = (AppCompatTextView) findViewById(R.id.tv_modified_date);
        this.f720n = (AppCompatImageView) findViewById(R.id.iv_modified_date_selected);
        this.f721o = (AppCompatImageView) findViewById(R.id.iv_name);
        this.f722p = (AppCompatTextView) findViewById(R.id.tv_name);
        this.f723q = (AppCompatImageView) findViewById(R.id.iv_name_selected);
        this.f724r = (AppCompatImageView) findViewById(R.id.iv_file_size);
        this.f725s = (AppCompatTextView) findViewById(R.id.tv_file_size);
        this.t = (AppCompatImageView) findViewById(R.id.iv_file_size_selected);
        this.f726u = (AppCompatImageView) findViewById(R.id.iv_descending);
        this.f727v = (AppCompatTextView) findViewById(R.id.tv_descending);
        this.f728w = (AppCompatImageView) findViewById(R.id.iv_descending_selected);
        this.x = (AppCompatImageView) findViewById(R.id.iv_ascending);
        this.f729y = (AppCompatTextView) findViewById(R.id.tv_ascending);
        this.f730z = (AppCompatImageView) findViewById(R.id.iv_ascending_selected);
        View viewFindViewById = findViewById(R.id.ll_modified_date);
        if (viewFindViewById != null) {
            final int i10 = 0;
            viewFindViewById.setOnClickListener(new View.OnClickListener(this) { // from class: alldocumentreader.office.viewer.filereader.pages.dialog.x

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ y f716b;

                {
                    this.f716b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i11 = i10;
                    y yVar = this.f716b;
                    switch (i11) {
                        case 0:
                            kotlin.jvm.internal.f.f(yVar, fd.b.t("BmgHc0Ew", "5M02f8PX"));
                            yVar.A = SortContentType.MODIFIED_DATE;
                            yVar.l();
                            break;
                        default:
                            kotlin.jvm.internal.f.f(yVar, fd.b.t("EGgkc0Aw", "lEC8zxXE"));
                            yVar.dismiss();
                            break;
                    }
                }
            });
        }
        View viewFindViewById2 = findViewById(R.id.ll_name);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(new alldocumentreader.office.viewer.filereader.main.f(this, 10));
        }
        View viewFindViewById3 = findViewById(R.id.ll_file_size);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(new a.e(this, 10));
        }
        View viewFindViewById4 = findViewById(R.id.ll_descending);
        if (viewFindViewById4 != null) {
            viewFindViewById4.setOnClickListener(new a.f(this, 13));
        }
        View viewFindViewById5 = findViewById(R.id.ll_ascending);
        if (viewFindViewById5 != null) {
            viewFindViewById5.setOnClickListener(new a.g(this, 10));
        }
        View viewFindViewById6 = findViewById(R.id.tv_bt_positive);
        if (viewFindViewById6 != null) {
            viewFindViewById6.setOnClickListener(new alldocumentreader.office.viewer.filereader.main.d(this, 8));
        }
        View viewFindViewById7 = findViewById(R.id.tv_bt_negative);
        if (viewFindViewById7 != null) {
            final int i11 = 1;
            viewFindViewById7.setOnClickListener(new View.OnClickListener(this) { // from class: alldocumentreader.office.viewer.filereader.pages.dialog.x

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ y f716b;

                {
                    this.f716b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i12 = i11;
                    y yVar = this.f716b;
                    switch (i12) {
                        case 0:
                            kotlin.jvm.internal.f.f(yVar, fd.b.t("BmgHc0Ew", "5M02f8PX"));
                            yVar.A = SortContentType.MODIFIED_DATE;
                            yVar.l();
                            break;
                        default:
                            kotlin.jvm.internal.f.f(yVar, fd.b.t("EGgkc0Aw", "lEC8zxXE"));
                            yVar.dismiss();
                            break;
                    }
                }
            });
        }
        l();
    }

    public final void l() {
        AppCompatTextView appCompatTextView;
        Context context;
        int i10;
        int i11 = c.f732b[this.A.ordinal()];
        int i12 = this.D;
        int i13 = this.E;
        int i14 = this.C;
        if (i11 == 1) {
            AppCompatImageView appCompatImageView = this.f718l;
            if (appCompatImageView != null) {
                appCompatImageView.setImageTintList(ColorStateList.valueOf(i14));
            }
            AppCompatTextView appCompatTextView2 = this.f719m;
            if (appCompatTextView2 != null) {
                appCompatTextView2.setTextColor(i14);
            }
            AppCompatImageView appCompatImageView2 = this.f720n;
            if (appCompatImageView2 != null) {
                appCompatImageView2.setVisibility(0);
            }
            AppCompatImageView appCompatImageView3 = this.f721o;
            if (appCompatImageView3 != null) {
                appCompatImageView3.setImageTintList(ColorStateList.valueOf(i13));
            }
            AppCompatTextView appCompatTextView3 = this.f722p;
            if (appCompatTextView3 != null) {
                appCompatTextView3.setTextColor(i12);
            }
            AppCompatImageView appCompatImageView4 = this.f723q;
            if (appCompatImageView4 != null) {
                appCompatImageView4.setVisibility(4);
            }
            AppCompatImageView appCompatImageView5 = this.f724r;
            if (appCompatImageView5 != null) {
                appCompatImageView5.setImageTintList(ColorStateList.valueOf(i13));
            }
            AppCompatTextView appCompatTextView4 = this.f725s;
            if (appCompatTextView4 != null) {
                appCompatTextView4.setTextColor(i12);
            }
            AppCompatImageView appCompatImageView6 = this.t;
            if (appCompatImageView6 != null) {
                appCompatImageView6.setVisibility(4);
            }
            AppCompatImageView appCompatImageView7 = this.f726u;
            if (appCompatImageView7 != null) {
                appCompatImageView7.setImageResource(R.drawable.ic_more_sort_down);
            }
            AppCompatTextView appCompatTextView5 = this.f727v;
            if (appCompatTextView5 != null) {
                appCompatTextView5.setText(getContext().getString(R.string.from_new_to_old));
            }
            AppCompatImageView appCompatImageView8 = this.x;
            if (appCompatImageView8 != null) {
                appCompatImageView8.setImageResource(R.drawable.ic_more_sort_up);
            }
            appCompatTextView = this.f729y;
            if (appCompatTextView != null) {
                context = getContext();
                i10 = R.string.from_old_to_new;
                appCompatTextView.setText(context.getString(i10));
            }
        } else if (i11 == 2) {
            AppCompatImageView appCompatImageView9 = this.f718l;
            if (appCompatImageView9 != null) {
                appCompatImageView9.setImageTintList(ColorStateList.valueOf(i13));
            }
            AppCompatTextView appCompatTextView6 = this.f719m;
            if (appCompatTextView6 != null) {
                appCompatTextView6.setTextColor(i12);
            }
            AppCompatImageView appCompatImageView10 = this.f720n;
            if (appCompatImageView10 != null) {
                appCompatImageView10.setVisibility(4);
            }
            AppCompatImageView appCompatImageView11 = this.f721o;
            if (appCompatImageView11 != null) {
                appCompatImageView11.setImageTintList(ColorStateList.valueOf(i14));
            }
            AppCompatTextView appCompatTextView7 = this.f722p;
            if (appCompatTextView7 != null) {
                appCompatTextView7.setTextColor(i14);
            }
            AppCompatImageView appCompatImageView12 = this.f723q;
            if (appCompatImageView12 != null) {
                appCompatImageView12.setVisibility(0);
            }
            AppCompatImageView appCompatImageView13 = this.f724r;
            if (appCompatImageView13 != null) {
                appCompatImageView13.setImageTintList(ColorStateList.valueOf(i13));
            }
            AppCompatTextView appCompatTextView8 = this.f725s;
            if (appCompatTextView8 != null) {
                appCompatTextView8.setTextColor(i12);
            }
            AppCompatImageView appCompatImageView14 = this.t;
            if (appCompatImageView14 != null) {
                appCompatImageView14.setVisibility(4);
            }
            AppCompatImageView appCompatImageView15 = this.f726u;
            if (appCompatImageView15 != null) {
                appCompatImageView15.setImageResource(R.drawable.ic_more_sort_name_down);
            }
            AppCompatTextView appCompatTextView9 = this.f727v;
            if (appCompatTextView9 != null) {
                appCompatTextView9.setText(getContext().getString(R.string.a_to_z));
            }
            AppCompatImageView appCompatImageView16 = this.x;
            if (appCompatImageView16 != null) {
                appCompatImageView16.setImageResource(R.drawable.ic_more_sort_name_up);
            }
            appCompatTextView = this.f729y;
            if (appCompatTextView != null) {
                context = getContext();
                i10 = R.string.z_to_a;
                appCompatTextView.setText(context.getString(i10));
            }
        } else if (i11 == 3) {
            AppCompatImageView appCompatImageView17 = this.f718l;
            if (appCompatImageView17 != null) {
                appCompatImageView17.setImageTintList(ColorStateList.valueOf(i13));
            }
            AppCompatTextView appCompatTextView10 = this.f719m;
            if (appCompatTextView10 != null) {
                appCompatTextView10.setTextColor(i12);
            }
            AppCompatImageView appCompatImageView18 = this.f720n;
            if (appCompatImageView18 != null) {
                appCompatImageView18.setVisibility(4);
            }
            AppCompatImageView appCompatImageView19 = this.f721o;
            if (appCompatImageView19 != null) {
                appCompatImageView19.setImageTintList(ColorStateList.valueOf(i13));
            }
            AppCompatTextView appCompatTextView11 = this.f722p;
            if (appCompatTextView11 != null) {
                appCompatTextView11.setTextColor(i12);
            }
            AppCompatImageView appCompatImageView20 = this.f723q;
            if (appCompatImageView20 != null) {
                appCompatImageView20.setVisibility(4);
            }
            AppCompatImageView appCompatImageView21 = this.f724r;
            if (appCompatImageView21 != null) {
                appCompatImageView21.setImageTintList(ColorStateList.valueOf(i14));
            }
            AppCompatTextView appCompatTextView12 = this.f725s;
            if (appCompatTextView12 != null) {
                appCompatTextView12.setTextColor(i14);
            }
            AppCompatImageView appCompatImageView22 = this.t;
            if (appCompatImageView22 != null) {
                appCompatImageView22.setVisibility(0);
            }
            AppCompatImageView appCompatImageView23 = this.f726u;
            if (appCompatImageView23 != null) {
                appCompatImageView23.setImageResource(R.drawable.ic_more_sort_down);
            }
            AppCompatTextView appCompatTextView13 = this.f727v;
            if (appCompatTextView13 != null) {
                appCompatTextView13.setText(getContext().getString(R.string.sort_order_big_small));
            }
            AppCompatImageView appCompatImageView24 = this.x;
            if (appCompatImageView24 != null) {
                appCompatImageView24.setImageResource(R.drawable.ic_more_sort_up);
            }
            appCompatTextView = this.f729y;
            if (appCompatTextView != null) {
                context = getContext();
                i10 = R.string.sort_order_small_big;
                appCompatTextView.setText(context.getString(i10));
            }
        }
        int i15 = c.f731a[this.B.ordinal()];
        if (i15 == 1) {
            AppCompatImageView appCompatImageView25 = this.f726u;
            if (appCompatImageView25 != null) {
                appCompatImageView25.setImageTintList(ColorStateList.valueOf(i14));
            }
            AppCompatTextView appCompatTextView14 = this.f727v;
            if (appCompatTextView14 != null) {
                appCompatTextView14.setTextColor(i14);
            }
            AppCompatImageView appCompatImageView26 = this.f728w;
            if (appCompatImageView26 != null) {
                appCompatImageView26.setVisibility(0);
            }
            AppCompatImageView appCompatImageView27 = this.x;
            if (appCompatImageView27 != null) {
                appCompatImageView27.setImageTintList(ColorStateList.valueOf(i13));
            }
            AppCompatTextView appCompatTextView15 = this.f729y;
            if (appCompatTextView15 != null) {
                appCompatTextView15.setTextColor(i12);
            }
            AppCompatImageView appCompatImageView28 = this.f730z;
            if (appCompatImageView28 == null) {
                return;
            }
            appCompatImageView28.setVisibility(4);
            return;
        }
        if (i15 != 2) {
            return;
        }
        AppCompatImageView appCompatImageView29 = this.f726u;
        if (appCompatImageView29 != null) {
            appCompatImageView29.setImageTintList(ColorStateList.valueOf(i13));
        }
        AppCompatTextView appCompatTextView16 = this.f727v;
        if (appCompatTextView16 != null) {
            appCompatTextView16.setTextColor(i12);
        }
        AppCompatImageView appCompatImageView30 = this.f728w;
        if (appCompatImageView30 != null) {
            appCompatImageView30.setVisibility(4);
        }
        AppCompatImageView appCompatImageView31 = this.x;
        if (appCompatImageView31 != null) {
            appCompatImageView31.setImageTintList(ColorStateList.valueOf(i14));
        }
        AppCompatTextView appCompatTextView17 = this.f729y;
        if (appCompatTextView17 != null) {
            appCompatTextView17.setTextColor(i14);
        }
        AppCompatImageView appCompatImageView32 = this.f730z;
        if (appCompatImageView32 == null) {
            return;
        }
        appCompatImageView32.setVisibility(0);
    }

    @Override // alldocumentreader.office.viewer.filereader.utils.f, android.app.Dialog
    public final void show() {
        super.show();
        a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("AW8cdEVieQ==", "9oU0ILpD"), fd.b.t("F28/dDtzJW93", "tX2uVYhe"));
    }
}
