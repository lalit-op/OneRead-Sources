package h;

import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.utils.q;
import android.animation.AnimatorSet;
import android.animation.LayoutTransition;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextWatcher;
import android.util.ArrayMap;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class m extends alldocumentreader.office.viewer.filereader.utils.f implements h.d.b {
    public static final /* synthetic */ int L = 0;
    public View A;
    public final Handler B;
    public boolean C;
    public boolean D;
    public int E;
    public int F;
    public boolean G;
    public boolean H;
    public String I;
    public LinearLayoutManager J;
    public GridLayoutManager K;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Activity f11692k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f11693l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final b f11694m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Integer f11695n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ArrayList<h.e> f11696o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ConstraintLayout f11697p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public AppCompatTextView f11698q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ScrollView f11699r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public RecyclerView f11700s;
    public AppCompatEditText t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public h.d f11701u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public AppCompatTextView f11702v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public AppCompatTextView f11703w;
    public AppCompatImageView x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public AppCompatTextView f11704y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public TextPaint f11705z;

    public static final class a {
    }

    public interface b {
        void a(int i10);

        void b();
    }

    public static final class c extends BottomSheetBehavior.d {
        public c() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.d
        public final void a(View view) {
            fd.b.t("W28RdAltC2hVZXQ=", "ct9efXWB");
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.d
        public final void b(int i10, View view) {
            fd.b.t("Bm85dAttHmhVZXQ=", "tldTllzu");
            if (1 == i10) {
                m mVar = m.this;
                if (mVar.f7573c == null) {
                    mVar.e();
                }
                mVar.f7573c.D(3);
            }
        }
    }

    public static final class d implements TextWatcher {
        public d() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            m mVar = m.this;
            if (editable != null && !kotlin.text.j.n0(editable, mVar.I)) {
                AppCompatEditText appCompatEditText = mVar.t;
                if (appCompatEditText != null) {
                    appCompatEditText.setText(mVar.I);
                }
                AppCompatEditText appCompatEditText2 = mVar.t;
                if (appCompatEditText2 != null) {
                    appCompatEditText2.setSelection(mVar.I.length());
                }
            }
            ScrollView scrollView = mVar.f11699r;
            if (scrollView != null) {
                scrollView.fullScroll(ShapeTypes.DOUBLE_WAVE);
            }
            mVar.n();
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public static final class e implements q.a {
        public e() {
        }

        @Override // alldocumentreader.office.viewer.filereader.utils.q.a
        public final void a() {
            m mVar = m.this;
            mVar.getClass();
            AppCompatTextView appCompatTextView = mVar.f11698q;
            if (appCompatTextView != null) {
                ViewGroup.LayoutParams layoutParams = appCompatTextView.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException(fd.b.t("A3UbbGhjDm5ebz4gMWURYztzAyAEbxZuKW5GbjNsFCAZeQdlaGEBZEJvI2QrLlJvNHMDchFpWHQqYRJvM3RWdwRkEGU8LixvXnM+cjJpX3QWYQ5vBXQYTCd5BHUyUBlyDG1z", "9rmwHo9c"));
                }
                ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
                Activity context = mVar.f11692k;
                kotlin.jvm.internal.f.f(context, "context");
                ((ViewGroup.MarginLayoutParams) bVar).bottomMargin = (int) (((double) (19.0f * context.getResources().getDisplayMetrics().density)) + 0.5d);
                appCompatTextView.setLayoutParams(bVar);
            }
        }

        @Override // alldocumentreader.office.viewer.filereader.utils.q.a
        public final void b(int i10) {
            m mVar = m.this;
            mVar.getClass();
            AppCompatTextView appCompatTextView = mVar.f11698q;
            if (appCompatTextView != null) {
                ViewGroup.LayoutParams layoutParams = appCompatTextView.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException(fd.b.t("HHUCbEVjO24+bwwgMWVIY1JzRiA3b21uIm5BbiRsNiAGeR5lRWE0ZCJvEWQrLgtvXXNGciJpI3QhYRVvJHR0dxtkCWURLhlvPnMMcjJpBnR/YUtvNnRjTCx5A3UlUDtyE21z", "MlQZ5Q3H"));
                }
                ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
                Activity context = mVar.f11692k;
                kotlin.jvm.internal.f.f(context, "context");
                ((ViewGroup.MarginLayoutParams) bVar).bottomMargin = i10 + ((int) (((double) (19.0f * context.getResources().getDisplayMetrics().density)) + 0.5d));
                appCompatTextView.setLayoutParams(bVar);
            }
        }
    }

    public static final class f extends GridLayoutManager.c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ArrayMap<Integer, Integer> f11709c;

        public f(ArrayMap<Integer, Integer> arrayMap) {
            this.f11709c = arrayMap;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public final int c(int i10) {
            Integer num = this.f11709c.get(Integer.valueOf(i10));
            if (num == null) {
                return 0;
            }
            return num.intValue();
        }
    }

    static {
        new a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Activity activity, int i10, b bVar, Integer num) {
        super((Context) activity);
        kotlin.jvm.internal.f.f(activity, fd.b.t("E2MaaRNpLnk=", "5CIfUXy1"));
        this.f11692k = activity;
        this.f11693l = i10;
        this.f11694m = bVar;
        this.f11695n = num;
        this.f11696o = new ArrayList<>();
        this.B = new Handler(Looper.getMainLooper());
        this.E = 5;
        this.I = "";
    }

    @Override // h.d.b
    public final void a(int i10, boolean z10) {
        int i11;
        int i12 = 1;
        if (i10 == this.E) {
            boolean z11 = !this.C;
            this.C = z11;
            Handler handler = this.B;
            int i13 = 2;
            if (z11) {
                AppCompatTextView appCompatTextView = this.f11702v;
                if (appCompatTextView != null) {
                    appCompatTextView.setVisibility(8);
                }
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.play(ObjectAnimator.ofFloat(this.x, fd.b.t("Vmw8aGE=", "lj7LGkNn"), 1.0f, 0.0f).setDuration(200L)).with(ObjectAnimator.ofFloat(this.x, fd.b.t("EHIsbhdsLHRZbyNZ", "EVtieKNM"), 0.0f, 50.0f).setDuration(200L));
                animatorSet.play(ObjectAnimator.ofFloat(this.f11703w, fd.b.t("E2weaGE=", "0FolmoXN"), 1.0f, 0.0f).setDuration(200L)).with(ObjectAnimator.ofFloat(this.f11703w, fd.b.t("PHIrbjtsBHRZbyRZ", "NfHJHeXc"), 0.0f, 30.0f).setDuration(200L));
                animatorSet.play(ObjectAnimator.ofFloat(this.f11700s, fd.b.t("BWw9aGE=", "NbWblJvn"), 1.0f, 0.0f).setDuration(500L)).with(ObjectAnimator.ofFloat(this.f11700s, fd.b.t("BnIPbhZsO3Q5bxZZ", "UsYqz7am"), 0.0f, 100.0f).setDuration(500L));
                animatorSet.play(ObjectAnimator.ofFloat(this.f11700s, fd.b.t("BWw9aGE=", "vlTDnXEo"), 0.3f, 1.0f).setDuration(200L)).with(ObjectAnimator.ofFloat(this.f11700s, fd.b.t("BXIVbipsJHRZbyRZ", "V1qtYEOe"), -100.0f, 0.0f).setDuration(200L)).after(500L);
                animatorSet.play(ObjectAnimator.ofFloat(this.t, fd.b.t("E2weaGE=", "ujw0M2sN"), 0.3f, 1.0f).setDuration(200L)).with(ObjectAnimator.ofFloat(this.t, fd.b.t("BnIPbhZsO3Q5bxZZ", "h0t4jN3d"), 100.0f, 0.0f).setDuration(200L)).after(500L);
                animatorSet.start();
                AppCompatImageView appCompatImageView = this.x;
                if (appCompatImageView != null) {
                    appCompatImageView.postDelayed(new j(this, 0), 200L);
                }
                handler.postDelayed(new defpackage.a(this, i12), 500L);
                AppCompatEditText appCompatEditText = this.t;
                if (appCompatEditText != null) {
                    appCompatEditText.postDelayed(new defpackage.b(this, i12), 600L);
                }
            } else {
                AppCompatEditText appCompatEditText2 = this.t;
                if (appCompatEditText2 != null) {
                    IBinder windowToken = appCompatEditText2.getWindowToken();
                    kotlin.jvm.internal.f.e(windowToken, fd.b.t("DXRjdw1uKW9HVCJrMW4=", "uAu8UIKG"));
                    Activity context = this.f11692k;
                    kotlin.jvm.internal.f.f(context, "context");
                    try {
                        Object systemService = context.getSystemService("input_method");
                        if (systemService == null) {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                        }
                        ((InputMethodManager) systemService).hideSoftInputFromWindow(windowToken, 2);
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.play(ObjectAnimator.ofFloat(this.f11700s, fd.b.t("E2weaGE=", "e1HVRgH5"), 1.0f, 0.0f).setDuration(300L)).with(ObjectAnimator.ofFloat(this.f11700s, fd.b.t("BnIPbhZsO3Q5bxZZ", "HBf3aH2R"), 0.0f, -100.0f).setDuration(300L)).after(200L);
                animatorSet2.play(ObjectAnimator.ofFloat(this.t, fd.b.t("E2weaGE=", "Npe4Ml0T"), 1.0f, 0.0f).setDuration(300L)).with(ObjectAnimator.ofFloat(this.t, fd.b.t("BnIPbhZsO3Q5bxZZ", "UoEk5evi"), 0.0f, 100.0f).setDuration(300L)).after(200L);
                animatorSet2.play(ObjectAnimator.ofFloat(this.f11700s, fd.b.t("BWw9aGE=", "fNzAdO8y"), 0.3f, 1.0f).setDuration(300L)).with(ObjectAnimator.ofFloat(this.f11700s, fd.b.t("BnIPbhZsO3Q5bxZZ", "45j2XTuA"), -100.0f, 0.0f).setDuration(300L)).after(500L);
                animatorSet2.play(ObjectAnimator.ofFloat(this.f11703w, fd.b.t("E2weaGE=", "wS08LEre"), 0.0f, 1.0f).setDuration(200L)).with(ObjectAnimator.ofFloat(this.f11703w, fd.b.t("BnIPbhZsO3Q5bxZZ", "u0zAOj3g"), 30.0f, 0.0f).setDuration(200L)).after(500L);
                animatorSet2.play(ObjectAnimator.ofFloat(this.x, fd.b.t("E2weaGE=", "aVv5UFeD"), 0.0f, 1.0f).setDuration(200L)).with(ObjectAnimator.ofFloat(this.x, fd.b.t("EHIsbhdsLHRZbyNZ", "PTQOQdp4"), 30.0f, 0.0f).setDuration(200L)).after(500L);
                animatorSet2.start();
                handler.postDelayed(new a.h(this, i13), 500L);
                AppCompatImageView appCompatImageView2 = this.x;
                if (appCompatImageView2 != null) {
                    i11 = 1;
                    appCompatImageView2.postDelayed(new a.c(this, i11), 300L);
                } else {
                    i11 = 1;
                }
                AppCompatTextView appCompatTextView2 = this.f11703w;
                if (appCompatTextView2 != null) {
                    appCompatTextView2.postDelayed(new i(this, i11), 200L);
                }
            }
            h.d dVar = this.f11701u;
            if (dVar != null) {
                dVar.f11666k = this.C;
            }
        }
        int i14 = this.F;
        this.F = z10 ? i14 + 1 : i14 - 1;
        n();
    }

    @Override // alldocumentreader.office.viewer.filereader.utils.f, b0.p, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        int i10 = this.f11693l;
        if (i10 == 2 || i10 == 3 || this.G || this.H) {
            if (!this.H) {
                String strT = fd.b.t("FGUPdBByZQ==", "0LvpAITp");
                String strConcat = fd.b.t("AmUsdBFyKF9cYTllJl8pbA9jPV8=", "Vj6E8Thk").concat(l());
                fd.b.t("B28jdAFuOVRJcGU=", "VNAPRLEl");
                kotlin.jvm.internal.f.f(strConcat, fd.b.t("G3QLbSxk", "LJW00fLs"));
                a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, strT, strConcat);
            }
            super.dismiss();
        }
    }

    @Override // alldocumentreader.office.viewer.filereader.utils.f
    public final int g() {
        return R.layout.bottom_dialog_request_feature;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:28:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:31:0x02cd  */
    @Override // alldocumentreader.office.viewer.filereader.utils.f
    public final void h() {
        h.e eVar;
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior;
        c cVar;
        ArrayList<BottomSheetBehavior.d> arrayList;
        Window window = getWindow();
        if (window != null) {
            window.clearFlags(131080);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setSoftInputMode(18);
        }
        Integer num = this.f11695n;
        int iIntValue = num != null ? num.intValue() : (int) Math.floor((Math.random() * ((double) 3)) + ((double) 0));
        ArrayList<h.e> arrayList2 = this.f11696o;
        Activity activity = this.f11692k;
        if (iIntValue == 0) {
            String strT = fd.b.t("CWU/Z2U=", "4JMEcg1o");
            String string = activity.getString(R.string.merge);
            kotlin.jvm.internal.f.e(string, fd.b.t("E2MaaRNpLnl+Zx10AHQaaV1nGlJtczlyPW4tLlxlE2cXKQ==", "TJ1ai6U1"));
            arrayList2.add(new h.e(strT, R.drawable.ic_merge, string));
            String strT2 = fd.b.t("AXACaXQ=", "rfn5KFlM");
            String string2 = activity.getString(R.string.split_pdf_split);
            kotlin.jvm.internal.f.e(string2, fd.b.t("JWMOaTxpEXkeZy90AHRDaTRnX1Jec0JyL24MLjVwFGkwXwpkLF8WcFxpPik=", "6bDzJeeH"));
            arrayList2.add(new h.e(strT2, R.drawable.ic_split, string2));
            String strT3 = fd.b.t("MmQ+dA==", "LRWWH4Hr");
            String string3 = activity.getString(R.string.quotes_text_edit);
            kotlin.jvm.internal.f.e(string3, fd.b.t("E2MaaRNpLnl+Zx10AHQaaV1nGlJtczlyD24RLkB1DXQXczF0AHguXzVkEXQp", "fv1bD5mO"));
            arrayList2.add(new h.e(strT3, R.drawable.ic_edit_text, string3));
            String strT4 = fd.b.t("MG1n", "96YhfLTw");
            String string4 = activity.getString(R.string.pdf_reader1_pdf_to_images);
            kotlin.jvm.internal.f.e(string4, fd.b.t("BWM5aRJpOXkeZyh0B3Q4aQhnflJscwdytoDBZDBfCmUFZChyVV89ZFZfOW8LaSdhAWUlKQ==", "VEwtTgVx"));
            arrayList2.add(new h.e(strT4, R.drawable.ic_pdf_to_img, string4));
            String strT5 = fd.b.t("JGMNbg==", "PXWl4Kq4");
            String string5 = activity.getString(R.string.pdf_reader1_scan_to_pdf);
            kotlin.jvm.internal.f.e(string5, fd.b.t("E2MaaRNpLnl+Zx10AHQaaV1nGlJtczlytYDILh5kNV8AZQ9kAHJrXyNjGW4MdAdfQ2RUKQ==", "WnnSqfMx"));
            eVar = new h.e(strT5, R.drawable.ic_scan, string5);
        } else {
            if (iIntValue != 1) {
                if (iIntValue == 2) {
                    String strT6 = fd.b.t("FGRm", "EKVMciN4");
                    String string6 = activity.getString(R.string.image_to_pdf);
                    kotlin.jvm.internal.f.e(string6, fd.b.t("BWM5aRJpOXkeZyh0B3Q4aQhnflJscwdyIm4kLg9tF2cBXzlvO3ApZik=", "LjLsKCfv"));
                    arrayList2.add(new h.e(strT6, R.drawable.ic_imgtopdf, string6));
                    String strT7 = fd.b.t("B28gcA==", "DYzsmEk2");
                    String string7 = activity.getString(R.string.gallery2_compress);
                    kotlin.jvm.internal.f.e(string7, fd.b.t("BWM5aRJpOXkeZyh0B3Q4aQhnflJscwdyAW4pLiRhJmwBcjQyO2MibUByKHMnKQ==", "26QohNCJ"));
                    arrayList2.add(new h.e(strT7, R.drawable.ic_compress, string7));
                    String strT8 = fd.b.t("B2woYW4=", "1XhgvO3g");
                    String string8 = activity.getString(R.string.pdf_reader1_clear_files);
                    kotlin.jvm.internal.f.e(string8, fd.b.t("E2MaaRNpLnl+Zx10AHQaaV1nGlJtczlyoYDiLkBkDl8AZQ9kAHJrXzNsHWEhXw5pX2VBKQ==", "CD0hSQij"));
                    arrayList2.add(new h.e(strT8, R.drawable.ic_clean_up, string8));
                    String strT9 = fd.b.t("AWgPcmU=", "aMZgDmx8");
                    String string9 = activity.getString(R.string.pdf_reader1_shared_folders);
                    kotlin.jvm.internal.f.e(string9, fd.b.t("E2MaaRNpLnl+Zx10AHQaaV1nGlJtczlytoD1ZipyBmEWZRwxOnMyYSJlHF81bwRkVnJBKQ==", "TSucAhWF"));
                    arrayList2.add(new h.e(strT9, R.drawable.ic_share_floder, string9));
                    String strT10 = fd.b.t("B28=", "IA8GedFi");
                    String string10 = activity.getString(R.string.pdf_reader1_coediting);
                    kotlin.jvm.internal.f.e(string10, fd.b.t("E2MaaRNpLnl+Zx10AHQaaV1nGlJtczlyCG4fLkNkH18AZQ9kAHJrXzNvHWQ6dAFuVCk=", "ax3yaMJH"));
                    eVar = new h.e(strT10, R.drawable.ic_co_editing, string10);
                }
                String strT11 = fd.b.t("HXQGZRdz", "IY6fnea2");
                String string11 = activity.getString(R.string.something_else);
                kotlin.jvm.internal.f.e(string11, fd.b.t("E2MaaRNpLnl+Zx10AHQaaV1nGlJtczlyM24ULhVvXGUGaAduAl8/bCNlKQ==", "Zsf1op0y"));
                arrayList2.add(new h.e(strT11, R.drawable.ic_settings_feature, string11));
                this.E = 5;
                this.f11701u = new h.d(activity, this);
                String string12 = getContext().getString(R.string.feature_want);
                kotlin.jvm.internal.f.e(string12, fd.b.t("EW8AdAB4Li43ZQxTJ3IBblQoYC4wdD9pWGdcZgBhNnUAZTF3BG4uKQ==", "6reBjXap"));
                this.I = string12;
                if (this.f7573c == null) {
                    e();
                }
                bottomSheetBehavior = this.f7573c;
                bottomSheetBehavior.x = false;
                if (bottomSheetBehavior == null) {
                    e();
                }
                BottomSheetBehavior<FrameLayout> bottomSheetBehavior2 = this.f7573c;
                cVar = new c();
                arrayList = bottomSheetBehavior2.I;
                if (!arrayList.contains(cVar)) {
                    arrayList.add(cVar);
                }
                String strT12 = fd.b.t("FmUUdBxyZQ==", "39puiso8");
                String strConcat = fd.b.t("FGUPdBByP18jaBd3Xw==", "fp54bEG1").concat(l());
                fd.b.t("B28jdAFuOVRJcGU=", "VNAPRLEl");
                kotlin.jvm.internal.f.f(strConcat, fd.b.t("G3QLbSxk", "LJW00fLs"));
                a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, strT12, strConcat);
            }
            String strT13 = fd.b.t("GWQCdRh0", "pQxhk76x");
            String string13 = activity.getString(R.string.pdf_reader1_adjust_pages);
            kotlin.jvm.internal.f.e(string13, fd.b.t("LWMhaQ5pTHkeZy90AHRDaTRnX1Jec0JypIDNcCJmJ3IpYTFlCjFnYVRqP3MnX0FhPWUEKQ==", "y7LUx8F2"));
            arrayList2.add(new h.e(strT13, R.drawable.ic_adjust_pages, string13));
            String strT14 = fd.b.t("W28taw==", "1f7NkyMg");
            String string14 = activity.getString(R.string.all_reader1_lock_files_gpt);
            kotlin.jvm.internal.f.e(string14, fd.b.t("E2MaaRNpLnl+Zx10AHQaaV1nGlJtczlysoDnbDVyEWEWZRwxOmw1YztfHmk/ZRtfVHBGKQ==", "PAjtvASI"));
            arrayList2.add(new h.e(strT14, R.drawable.ic_file_lock, string14));
            String strT15 = fd.b.t("AWkJbg==", "yVX1rUd0");
            String string15 = activity.getString(R.string.signature);
            kotlin.jvm.internal.f.e(string15, fd.b.t("E2MaaRNpLnl+Zx10AHQaaV1nGlJtczlyXG4VLglpPm4TdBtyACk=", "5rzY02XT"));
            arrayList2.add(new h.e(strT15, R.drawable.ic_signature, string15));
            String strT16 = fd.b.t("HWNy", "2lFaDVuf");
            String string16 = activity.getString(R.string.ocr);
            kotlin.jvm.internal.f.e(string16, fd.b.t("E2MaaRNpLnl+Zx10AHQaaV1nGlJtczlyCG43LiljGyk=", "aPFiLCnA"));
            arrayList2.add(new h.e(strT16, R.drawable.ic_ocr_pdf, string16));
            String strT17 = fd.b.t("B28jdA==", "EOVKeIKI");
            String string17 = activity.getString(R.string.pdf_reader1_directory);
            kotlin.jvm.internal.f.e(string17, fd.b.t("WGMfaS5pMHkeZy90AHRDaTRnX1Jec0JyL24MLjZkHl9LZQpkPXJ1X1RpOGUwdF5yIyk=", "cf9kXD4N"));
            eVar = new h.e(strT17, R.drawable.ic_contents, string17);
        }
        arrayList2.add(eVar);
        String strT18 = fd.b.t("HXQGZRdz", "IY6fnea2");
        String string18 = activity.getString(R.string.something_else);
        kotlin.jvm.internal.f.e(string18, fd.b.t("E2MaaRNpLnl+Zx10AHQaaV1nGlJtczlyM24ULhVvXGUGaAduAl8/bCNlKQ==", "Zsf1op0y"));
        arrayList2.add(new h.e(strT18, R.drawable.ic_settings_feature, string18));
        this.E = 5;
        this.f11701u = new h.d(activity, this);
        String string19 = getContext().getString(R.string.feature_want);
        kotlin.jvm.internal.f.e(string19, fd.b.t("EW8AdAB4Li43ZQxTJ3IBblQoYC4wdD9pWGdcZgBhNnUAZTF3BG4uKQ==", "6reBjXap"));
        this.I = string19;
        if (this.f7573c == null) {
            e();
        }
        bottomSheetBehavior = this.f7573c;
        bottomSheetBehavior.x = false;
        if (bottomSheetBehavior == null) {
            e();
        }
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior3 = this.f7573c;
        cVar = new c();
        arrayList = bottomSheetBehavior3.I;
        if (!arrayList.contains(cVar)) {
            arrayList.add(cVar);
        }
        String strT19 = fd.b.t("FmUUdBxyZQ==", "39puiso8");
        String strConcat2 = fd.b.t("FGUPdBByP18jaBd3Xw==", "fp54bEG1").concat(l());
        fd.b.t("B28jdAFuOVRJcGU=", "VNAPRLEl");
        kotlin.jvm.internal.f.f(strConcat2, fd.b.t("G3QLbSxk", "LJW00fLs"));
        a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, strT19, strConcat2);
    }

    @Override // alldocumentreader.office.viewer.filereader.utils.f
    @SuppressLint({"StringFormatInvalid"})
    public final void i() {
        View decorView;
        this.A = findViewById(R.id.top_view);
        this.f11697p = (ConstraintLayout) findViewById(R.id.cl_root);
        this.f11704y = (AppCompatTextView) findViewById(R.id.tv_paint);
        this.f11698q = (AppCompatTextView) findViewById(R.id.tv_submit);
        this.f11699r = (ScrollView) findViewById(R.id.sv_root);
        this.t = (AppCompatEditText) findViewById(R.id.et_request);
        this.f11702v = (AppCompatTextView) findViewById(R.id.tv_later);
        this.f11703w = (AppCompatTextView) findViewById(R.id.tv_hint);
        this.x = (AppCompatImageView) findViewById(R.id.iv_image);
        this.f11700s = (RecyclerView) findViewById(R.id.rcv_request_list);
        AppCompatTextView appCompatTextView = this.f11704y;
        this.f11705z = appCompatTextView != null ? appCompatTextView.getPaint() : null;
        RecyclerView recyclerView = this.f11700s;
        int i10 = 0;
        if (recyclerView != null) {
            recyclerView.post(new i(this, i10));
        }
        RecyclerView recyclerView2 = this.f11700s;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.f11701u);
        }
        h.d dVar = this.f11701u;
        if (dVar != null) {
            dVar.a(this.f11696o);
        }
        AppCompatEditText appCompatEditText = this.t;
        if (appCompatEditText != null) {
            appCompatEditText.setText(this.I);
        }
        AppCompatEditText appCompatEditText2 = this.t;
        if (appCompatEditText2 != null) {
            appCompatEditText2.setSelection(this.I.length());
        }
        AppCompatEditText appCompatEditText3 = this.t;
        if (appCompatEditText3 != null) {
            appCompatEditText3.addTextChangedListener(new d());
        }
        AppCompatEditText appCompatEditText4 = this.t;
        if (appCompatEditText4 != null) {
            appCompatEditText4.setOnTouchListener(new k(this, i10));
        }
        View view = this.A;
        int i11 = 2;
        if (view != null) {
            view.setOnClickListener(new a.e(this, i11));
        }
        AppCompatTextView appCompatTextView2 = this.f11702v;
        if (appCompatTextView2 != null) {
            appCompatTextView2.setOnClickListener(new a.f(this, 5));
        }
        AppCompatTextView appCompatTextView3 = this.f11698q;
        int i12 = 3;
        if (appCompatTextView3 != null) {
            appCompatTextView3.setOnClickListener(new a.g(this, i12));
        }
        Window window = getWindow();
        if (window != null && (decorView = window.getDecorView()) != null) {
            e eVar = new e();
            fd.b.t("EW8EdGFpUXc=", "UQck74Bv");
            fd.b.t("C24ebwJ0BmVJQiJhJmQJaAduMWUOaQB0UW4zcg==", "nzXx4VVk");
            new q(decorView).f1049b = eVar;
        }
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.disableTransitionType(2);
        layoutTransition.disableTransitionType(3);
        ConstraintLayout constraintLayout = this.f11697p;
        if (constraintLayout == null) {
            return;
        }
        constraintLayout.setLayoutTransition(layoutTransition);
    }

    public final String l() {
        String str;
        String str2;
        int i10 = this.f11693l;
        if (i10 == 1) {
            str = "BXVedA==";
            str2 = "zyt7liTC";
        } else if (i10 == 2) {
            str = "MGV0";
            str2 = "qzCCcnYl";
        } else {
            if (i10 != 3) {
                return "";
            }
            str = "AmFx";
            str2 = "xDG3X2cn";
        }
        return fd.b.t(str, str2);
    }

    public final void m() {
        ArrayMap arrayMap;
        int i10;
        RecyclerView recyclerView = this.f11700s;
        int i11 = 0;
        Activity context = this.f11692k;
        if (recyclerView != null) {
            kotlin.jvm.internal.f.f(context, "context");
            recyclerView.setPadding((int) (((double) (context.getResources().getDisplayMetrics().density * 19.0f)) + 0.5d), 0, (int) (((double) (context.getResources().getDisplayMetrics().density * 9.0f)) + 0.5d), 0);
        }
        GridLayoutManager gridLayoutManager = this.K;
        ArrayList<h.e> arrayList = this.f11696o;
        if (gridLayoutManager == null) {
            kotlin.jvm.internal.f.f(context, "context");
            int i12 = (context.getResources().getDisplayMetrics().widthPixels - ((int) (((double) (context.getResources().getDisplayMetrics().density * 19.0f)) + 0.5d))) - ((int) (((double) (context.getResources().getDisplayMetrics().density * 9.0f)) + 0.5d));
            if (i12 == 0) {
                this.K = new GridLayoutManager(context, 2);
            } else {
                this.K = new GridLayoutManager(context, i12);
                if (this.f11705z == null) {
                    AppCompatTextView appCompatTextView = this.f11704y;
                    if ((appCompatTextView != null ? appCompatTextView.getPaint() : null) != null) {
                        AppCompatTextView appCompatTextView2 = this.f11704y;
                        this.f11705z = appCompatTextView2 != null ? appCompatTextView2.getPaint() : null;
                    } else {
                        TextPaint textPaint = new TextPaint();
                        this.f11705z = textPaint;
                        textPaint.setTypeface(Build.VERSION.SDK_INT >= 26 ? context.getResources().getFont(R.font.poppins_semibold) : Typeface.DEFAULT_BOLD);
                        TextPaint textPaint2 = this.f11705z;
                        kotlin.jvm.internal.f.c(textPaint2);
                        textPaint2.setTextSize(context.getResources().getDimensionPixelSize(R.dimen.cm_sp_12));
                    }
                }
                TextPaint textPaint3 = this.f11705z;
                kotlin.jvm.internal.f.c(textPaint3);
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.cm_dp_10) + context.getResources().getDimensionPixelSize(R.dimen.cm_dp_8) + (context.getResources().getDimensionPixelSize(R.dimen.cm_dp_23) * 3);
                ArrayMap arrayMap2 = new ArrayMap(arrayList.size());
                float f10 = i12 / 2.0f;
                int i13 = 0;
                int i14 = 0;
                for (h.e eVar : arrayList) {
                    int i15 = i11 + 1;
                    if (i11 < 0) {
                        fd.b.V();
                        throw null;
                    }
                    float f11 = dimensionPixelSize;
                    float fMeasureText = textPaint3.measureText(eVar.f11672c) + f11;
                    int i16 = dimensionPixelSize;
                    int iCeil = (int) Math.ceil(fMeasureText);
                    if (i13 != 0) {
                        arrayMap = arrayMap2;
                        if (i13 == 1 && iCeil > (i10 = i12 - i14)) {
                            h.d dVar = this.f11701u;
                            if (dVar != null) {
                                dVar.f11667l[i11] = i10 - i16;
                            }
                            iCeil = i10;
                        }
                    } else if (fMeasureText <= f10 || i11 == fd.b.E(arrayList)) {
                        arrayMap = arrayMap2;
                    } else {
                        arrayMap = arrayMap2;
                        int iCeil2 = (int) Math.ceil(textPaint3.measureText(arrayList.get(i15).f11672c) + f11);
                        iCeil = ((float) iCeil2) > f10 ? (int) Math.ceil(f10) : Math.min(iCeil, i12 - iCeil2);
                        h.d dVar2 = this.f11701u;
                        if (dVar2 != null) {
                            dVar2.f11667l[i11] = iCeil - i16;
                        }
                    }
                    i14 += iCeil;
                    if (i14 <= i12) {
                        arrayMap2 = arrayMap;
                        arrayMap2.put(Integer.valueOf(i11), Integer.valueOf(iCeil));
                        i13++;
                    } else {
                        arrayMap2 = arrayMap;
                        if (fMeasureText > f10 && i11 != fd.b.E(arrayList)) {
                            int iCeil3 = (int) Math.ceil(textPaint3.measureText(arrayList.get(i15).f11672c) + f11);
                            iCeil = ((float) iCeil3) > f10 ? (int) Math.ceil(f10) : Math.min(iCeil, i12 - iCeil3);
                            h.d dVar3 = this.f11701u;
                            if (dVar3 != null) {
                                dVar3.f11667l[i11] = iCeil - i16;
                            }
                        }
                        arrayMap2.put(Integer.valueOf(i11), Integer.valueOf(iCeil));
                        i14 = iCeil;
                        i13 = 1;
                    }
                    i11 = i15;
                    dimensionPixelSize = i16;
                }
                GridLayoutManager gridLayoutManager2 = this.K;
                if (gridLayoutManager2 != null) {
                    gridLayoutManager2.f3904n = new f(arrayMap2);
                }
            }
        }
        GridLayoutManager gridLayoutManager3 = this.K;
        if (gridLayoutManager3 != null) {
            this.E = 5;
            RecyclerView recyclerView2 = this.f11700s;
            if (recyclerView2 != null) {
                recyclerView2.setLayoutManager(gridLayoutManager3);
            }
            h.d dVar4 = this.f11701u;
            if (dVar4 != null) {
                dVar4.a(arrayList);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003c  */
    public final void n() {
        float f10;
        Editable text;
        String string;
        String string2;
        boolean z10 = false;
        if (this.F > 0) {
            if (this.f11696o.get(5).d) {
                AppCompatEditText appCompatEditText = this.t;
                if (((appCompatEditText == null || (text = appCompatEditText.getText()) == null || (string = text.toString()) == null || (string2 = kotlin.text.j.p0(string).toString()) == null) ? 0 : string2.length()) >= this.I.length() + 1) {
                    z10 = true;
                }
            } else {
                z10 = true;
            }
        }
        this.D = z10;
        AppCompatTextView appCompatTextView = this.f11698q;
        if (z10) {
            if (appCompatTextView == null) {
                return;
            } else {
                f10 = 1.0f;
            }
        } else if (appCompatTextView == null) {
            return;
        } else {
            f10 = 0.5f;
        }
        appCompatTextView.setAlpha(f10);
    }
}
