package alldocumentreader.office.viewer.filereader.pages;

import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.process.ProcessFileUtil;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.View;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import androidx.recyclerview.widget.RecyclerView;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlinx.coroutines.z0;

/* JADX INFO: loaded from: classes.dex */
public final class FaqActivity extends f8.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f523c;
    public View d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public View f524e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f525f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public View f526g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View f527h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public RecyclerView f528i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public View f529j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public alldocumentreader.office.viewer.filereader.pages.list.e f530k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f531l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f532m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f533n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final a0.a f534o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public z0 f535p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f521r = fd.b.t("D2U0Xw1zEnJRdChfMmFx", "wddjepYP");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String f522s = fd.b.t("D2U0Xw1zEnJRdChfMnIlbQ==", "dYIW3LPm");
    public static final String t = fd.b.t("D2U0XwxhPl9AZT9tPXM5aQluCXcqZR1fOHAobg==", "TlglWM2Q");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final a f520q = new a();

    public static final class a {
        public static void a(Context context, int i10, boolean z10) {
            kotlin.jvm.internal.f.f(context, fd.b.t("Bm8mdCF4dA==", "QueHD8lG"));
            Intent intent = new Intent(context, (Class<?>) FaqActivity.class);
            intent.putExtra(fd.b.t("GWUXXwxzBXIxdB1fNWFx", "0xMjDy9i"), z10);
            intent.putExtra(fd.b.t("GWUXXwxzBXIxdB1fNXIHbQ==", "q2CaILmL"), i10);
            context.startActivity(intent);
        }
    }

    public FaqActivity() {
        new LinkedHashMap();
        this.f533n = true;
        this.f534o = new a0.a();
    }

    public static final void M(FaqActivity faqActivity) {
        faqActivity.getClass();
        Intent intent = new Intent(fd.b.t("Nm4VclhpBi5Zbj5lPXQfYTl0Hm8eLnFFEl8oTwhUPU5U", "zOWq7bBz"));
        intent.setType(fd.b.t("WC8q", "04hj3jHa"));
        intent.addCategory(fd.b.t("Dm5Sch5pBi5Zbj5lPXQfYzt0Emcfck8uCVAuTgdCNEU=", "wCo6qb2k"));
        alldocumentreader.office.viewer.filereader.utils.o.n(faqActivity, intent);
    }

    @Override // f8.a
    public final int I() {
        return R.layout.activity_faq;
    }

    @Override // f8.a
    public final void J() {
        boolean zB;
        String strT;
        a.m.z0(false, this);
        fd.b.t("EW8AdAB4dA==", "H0SMxpEI");
        if (Build.VERSION.SDK_INT >= 30) {
            zB = Environment.isExternalStorageManager();
        } else {
            String[] strArr = com.drojian.pdfscanner.baselib.utils.c.f5678a;
            zB = com.drojian.pdfscanner.baselib.utils.c.b(this);
        }
        this.f533n = zB;
        this.f531l = getIntent().getBooleanExtra(f521r, false);
        this.f532m = getIntent().getIntExtra(f522s, 0);
        String strO = O();
        if (this.f531l) {
            if (!(strO.length() > 0)) {
                return;
            }
            strT = fd.b.t("FGEfXxdhLmUPcxBvJF8=", "NPIhDsSq").concat(strO);
            kotlin.jvm.internal.f.f(strT, fd.b.t("PXRXbTlk", "KUT2pET9"));
        } else {
            strT = fd.b.t("FGEfXxZoNXc=", "SPlGCJKE");
            fd.b.t("PXRXbTlk", "KUT2pET9");
        }
        a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.i.j("AmFx", "ng3k32Cx", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strT);
    }

    @Override // f8.a
    public final void K() {
        char c4;
        this.f523c = findViewById(R.id.toolbar);
        this.d = findViewById(R.id.iv_close);
        this.f524e = findViewById(R.id.iv_request);
        this.f525f = findViewById(R.id.toolbar_shadow);
        this.f526g = findViewById(R.id.iv_close2);
        this.f527h = findViewById(R.id.bg_close_shadow);
        this.f528i = (RecyclerView) findViewById(R.id.rcv_faq_list);
        this.f529j = findViewById(R.id.ll_suggest_btn);
        if (this.f531l) {
            View view = this.f523c;
            if (view != null) {
                view.setVisibility(8);
            }
            View view2 = this.f525f;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            View view3 = this.f526g;
            if (view3 != null) {
                view3.setVisibility(0);
            }
            View view4 = this.f527h;
            if (view4 != null) {
                view4.setVisibility(0);
            }
        } else {
            View view5 = this.f523c;
            if (view5 != null) {
                view5.setVisibility(0);
            }
            View view6 = this.f525f;
            if (view6 != null) {
                view6.setVisibility(0);
            }
            View view7 = this.f526g;
            if (view7 != null) {
                view7.setVisibility(8);
            }
            View view8 = this.f527h;
            if (view8 != null) {
                view8.setVisibility(8);
            }
        }
        View view9 = this.d;
        if (view9 != null) {
            view9.setOnClickListener(new alldocumentreader.office.viewer.filereader.main.d(this, 2));
        }
        View view10 = this.f526g;
        if (view10 != null) {
            view10.setOnClickListener(new alldocumentreader.office.viewer.filereader.main.l(this, 1));
        }
        View view11 = this.f529j;
        if (view11 != null) {
            view11.setOnClickListener(new alldocumentreader.office.viewer.filereader.main.f(this, 2));
        }
        View view12 = this.f524e;
        if (view12 != null) {
            view12.setOnClickListener(new a.e(this, 4));
        }
        alldocumentreader.office.viewer.filereader.pages.list.e eVar = new alldocumentreader.office.viewer.filereader.pages.list.e();
        eVar.f810j = new lh.l<String, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.FaqActivity$initView$5$1
            {
                super(1);
            }

            @Override // lh.l
            public /* bridge */ /* synthetic */ eh.d invoke(String str) {
                invoke2(str);
                return eh.d.f10775a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                kotlin.jvm.internal.f.f(str, fd.b.t("BmFn", "tKd09ZcO"));
                StringBuilder sb2 = new StringBuilder();
                sb2.append(fd.b.t("AmE8XxV1KHNveShzXw==", "LOMp6WAp"));
                sb2.append(this.this$0.f531l ? fd.b.t("AGEaZQ==", "wLE0kQWX") : fd.b.t("AmFx", "vochkJyo"));
                sb2.append('_');
                sb2.append(str);
                String string = sb2.toString();
                a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.a.e("PXRXbTlk", "KUT2pET9", string, "AmFx", "ng3k32Cx", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), string);
            }
        };
        eVar.f808h = new lh.l<String, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.FaqActivity$initView$5$2
            {
                super(1);
            }

            @Override // lh.l
            public /* bridge */ /* synthetic */ eh.d invoke(String str) {
                invoke2(str);
                return eh.d.f10775a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                String str2;
                String str3;
                kotlin.jvm.internal.f.f(str, fd.b.t("BmFn", "ed5e12mx"));
                StringBuilder sb2 = new StringBuilder();
                sb2.append(fd.b.t("AmE8XxV1KHNvbiJf", "lnw8UTTN"));
                if (this.this$0.f531l) {
                    str2 = "AGEaZQ==";
                    str3 = "2mfEma7u";
                } else {
                    str2 = "FGFx";
                    str3 = "ot2hQzSW";
                }
                sb2.append(fd.b.t(str2, str3));
                sb2.append('_');
                sb2.append(str);
                String string = sb2.toString();
                a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.a.e("PXRXbTlk", "KUT2pET9", string, "AmFx", "ng3k32Cx", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), string);
                this.this$0.P();
            }
        };
        eVar.f809i = new lh.l<Integer, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.FaqActivity$initView$5$3
            {
                super(1);
            }

            @Override // lh.l
            public /* bridge */ /* synthetic */ eh.d invoke(Integer num) {
                invoke(num.intValue());
                return eh.d.f10775a;
            }

            public final void invoke(final int i10) {
                final FaqActivity faqActivity = this.this$0;
                RecyclerView recyclerView = faqActivity.f528i;
                if (recyclerView != null) {
                    recyclerView.post(new Runnable() { // from class: alldocumentreader.office.viewer.filereader.pages.f
                        @Override // java.lang.Runnable
                        public final void run() {
                            RecyclerView.o layoutManager;
                            int i11;
                            View viewFindViewByPosition;
                            String strT = fd.b.t("EGgkc0Aw", "8Dd4ceeO");
                            FaqActivity faqActivity2 = faqActivity;
                            kotlin.jvm.internal.f.f(faqActivity2, strT);
                            RecyclerView recyclerView2 = faqActivity2.f528i;
                            if (recyclerView2 == null || (layoutManager = recyclerView2.getLayoutManager()) == null || (viewFindViewByPosition = layoutManager.findViewByPosition((i11 = i10))) == null || layoutManager.isViewPartiallyVisible(viewFindViewByPosition, true, true)) {
                                return;
                            }
                            layoutManager.scrollToPosition(i11);
                        }
                    });
                }
            }
        };
        this.f530k = eVar;
        RecyclerView recyclerView = this.f528i;
        if (recyclerView != null) {
            recyclerView.setAdapter(eVar);
        }
        bg.a.c(this);
        try {
            String strSubstring = nf.a.b(this).substring(86, ShapeTypes.WEDGE_RECT_CALLOUT);
            kotlin.jvm.internal.f.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            Charset charset = kotlin.text.a.f13524a;
            byte[] bytes = strSubstring.getBytes(charset);
            kotlin.jvm.internal.f.e(bytes, "this as java.lang.String).getBytes(charset)");
            byte[] bytes2 = "f70d01010b05003074310b300906035".getBytes(charset);
            kotlin.jvm.internal.f.e(bytes2, "this as java.lang.String).getBytes(charset)");
            if (System.currentTimeMillis() % ((long) 2) == 0) {
                int iNextInt = nf.a.f14922a.nextInt(0, bytes.length / 2);
                int i10 = 0;
                while (true) {
                    if (i10 > iNextInt) {
                        c4 = 0;
                        break;
                    } else {
                        if (bytes[i10] != bytes2[i10]) {
                            c4 = 16;
                            break;
                        }
                        i10++;
                    }
                }
                if ((c4 ^ 0) != 0) {
                    nf.a.a();
                    throw null;
                }
            } else if (!Arrays.equals(bytes2, bytes)) {
                nf.a.a();
                throw null;
            }
            ArrayList<Object> arrayList = new ArrayList<>();
            if (this.f531l) {
                String string = getString(R.string.pdf_reader1_low_rating_to_faq_hint_gpt, getString(R.string.feedback_or_suggestion));
                kotlin.jvm.internal.f.e(string, fd.b.t("FWUaUxFyM243KCouIHQaaV1nHHAnZhJyj4DhLjJlAWQQYQ1rOm8oXyN1H2c2cxxpXG4bKQ==", "mGTd60I6"));
                arrayList.add(new i.f(string));
            }
            String string2 = getString(R.string.pdf_reader1_faq_view_edit_gpt);
            kotlin.jvm.internal.f.e(string2, fd.b.t("FWUaUxFyM243KCouIHQaaV1nHHAnZhJyUmE9ZUIxCGYTcTF2DGUtXzVkEXQMZxh0KQ==", "7Y0W8qgM"));
            arrayList.add(new i.h(string2));
            String string3 = getString(R.string.all_reader1_faq_cannot_edit_gpt);
            kotlin.jvm.internal.f.e(string3, fd.b.t("FWUaUxFyM243KCouIHQaaV1nHGEvbBJyt4DUZDZyQ18UYR9fBmE0bj90J2U3aRxfVHBGKQ==", "UrSrnCBN"));
            this.f534o.getClass();
            fd.b.t("B28jdAF4dA==", "EEwFJAOc");
            String strT = fd.b.t("HG0Bamk=", "ghynOw7h");
            String string4 = getString(R.string.save);
            kotlin.jvm.internal.f.e(string4, fd.b.t("EW8AdAB4Li43ZQxTJ3IBblQoYC4wdD9pLWd8czd2BCk=", "CRVaH4Tg"));
            String string5 = getString(R.string.save_changes);
            kotlin.jvm.internal.f.e(string5, fd.b.t("KG83dBN4Oi5XZT5TJ3JYbj0oJS4DdERpKGdFcyd2HV8oaDhuEWU9KQ==", "G6KYvN7X"));
            String string6 = getString(R.string.all_reader1_faq_cannot_edit_desc_gpt, strT, string4, string5);
            kotlin.jvm.internal.f.e(string6, fd.b.t("L28ldA14DC5XZT5TJ3JYbj0oJS4DdERppIDNbypkHXJgIDhhHmVUIENhPGUQaFBuPWUEKQ==", "qVLKhxfE"));
            int iG0 = kotlin.text.j.g0(string6, strT, 0, false, 6);
            SpannableString spannableString = new SpannableString(string6);
            spannableString.setSpan(new n.a(this, R.drawable.ic_check_done), iG0, strT.length() + iG0, 33);
            spannableString.setSpan(new n.a(this, R.drawable.img_faq_smile_emoji), spannableString.length() - 1, spannableString.length(), 33);
            arrayList.add(new i.g(string3, R.drawable.ic_faq_edit, spannableString, fd.b.t("U2QMdA==", "X46eBQ76"), 48));
            String string7 = getString(R.string.pdf_reader1_faq_display_ask_gpt);
            kotlin.jvm.internal.f.e(string7, fd.b.t("X2VNUwZyK25XKBguIHRDaTRnWXAUZmlypIDNZCNySV9eYUhfFmkxcFxhM18yc1pfPXADKQ==", "v989rB1f"));
            lh.a<eh.d> aVar = new lh.a<eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.FaqActivity$loadData$1
                {
                    super(0);
                }

                @Override // lh.a
                public /* bridge */ /* synthetic */ eh.d invoke() {
                    invoke2();
                    return eh.d.f10775a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    FaqActivity faqActivity = this.this$0;
                    FaqActivity.a aVar2 = FaqActivity.f520q;
                    faqActivity.P();
                }
            };
            fd.b.t("B28jdAF4dA==", "gyFspOcZ");
            fd.b.t("HW4tbAxjaw==", "JBe5NwG9");
            String string8 = getString(R.string.main_setting);
            kotlin.jvm.internal.f.e(string8, fd.b.t("B28jdAF4OS5XZTlTIHIjbgEoBC4xdAFpGmdabQVpX18XZTl0DW4qKQ==", "3F6Dttd1"));
            String string9 = getString(R.string.feedback);
            kotlin.jvm.internal.f.e(string9, fd.b.t("B28jdAF4OS5XZTlTIHIjbgEoBC4xdAFpN2d/ZiJlAGIFYyYp", "gKxdYQGd"));
            String string10 = getString(R.string.all_reader1_faq_display_desc_gpt, string8, string9);
            kotlin.jvm.internal.f.e(string10, fd.b.t("NW8ndBx4Ny5XZT5TJ3JYbj0oJS4DdERppIDNYxlnCHR6IDplDXQqblcsamY2ZVViO2McKQ==", "qDVIyCQI"));
            int iG1 = kotlin.text.j.g0(string10, string8, 0, false, 6);
            int length = string9.length() + kotlin.text.j.g0(string10, string9, 0, false, 6);
            SpannableString spannableString2 = new SpannableString(string10);
            spannableString2.setSpan(new StyleSpan(1), iG1, length, 33);
            spannableString2.setSpan(new ForegroundColorSpan(androidx.core.content.a.b(this, R.color.faq_content_link)), iG1, length, 33);
            spannableString2.setSpan(new i.c(aVar), iG1, length, 33);
            spannableString2.setSpan(new n.a(this, R.drawable.img_faq_smile_emoji), spannableString2.length() - 1, spannableString2.length(), 33);
            arrayList.add(new i.g(string7, R.drawable.ic_faq_display, spannableString2, fd.b.t("AGk+cAhheQ==", "MIAQJjTR"), 48));
            String string11 = getString(R.string.all_reader1_faq_unable_copy_gpt);
            kotlin.jvm.internal.f.e(string11, fd.b.t("FWUaUxFyM243KCouIHQaaV1nHGEvbBJytYDlZFFyQl8UYR9fEG47YjxlJ2M8cBFfVHBGKQ==", "WC4s9Yxa"));
            String string12 = getString(R.string.all_reader1_faq_unable_copy_desc_gpt);
            kotlin.jvm.internal.f.e(string12, fd.b.t("L2UzUx1yC25XKBguIHRDaTRnWWEcbGlypIDNZidxJ3UmYSVsDF8Bb0B5FWQ2c1JfPXADKQ==", "ppHGibKy"));
            arrayList.add(new i.g(string11, R.drawable.ic_faq_copy, string12, fd.b.t("EW8eeQ==", "hzO5DS4g"), 48));
            String string13 = getString(R.string.pdf_reader1_faq_search_ask_gpt);
            kotlin.jvm.internal.f.e(string13, fd.b.t("UGUBUxtyE25XKBguIHRDaTRnWXAUZmlyI2EPZTQxJ2ZWcSpzCmEIY1hfK3M4X1ZwLik=", "4O7uozNY"));
            fd.b.t("EW8AdAB4dA==", "b0TUHi6b");
            String strT2 = fd.b.t("F20Bamk=", "uJoYng5g");
            String string14 = getString(R.string.pdf_reader1_faq_search_answer_gpt, strT2);
            kotlin.jvm.internal.f.e(string14, fd.b.t("EW8AdAB4Li43ZQxTJ3IBblQoYC4wdD9pgIDMZStfUnAGLE5lCG8waQBsGWM2aAdsV2VAKQ==", "bjY5TsAl"));
            int iG2 = kotlin.text.j.g0(string14, fd.b.t("WGI+", "xBxsGAio"), 0, false, 6);
            int iG3 = kotlin.text.j.g0(string14, fd.b.t("Ti8MPg==", "yCjUTQ0k"), 0, false, 6) - 3;
            String strA0 = kotlin.text.i.a0(kotlin.text.i.a0(string14, fd.b.t("WGI+", "vDiOpED2"), ""), fd.b.t("WC8vPg==", "wrjdB3cI"), "");
            int iG4 = kotlin.text.j.g0(strA0, strT2, 0, false, 6);
            SpannableString spannableString3 = new SpannableString(strA0);
            spannableString3.setSpan(new StyleSpan(1), iG2, iG3, 33);
            spannableString3.setSpan(new n.a(this, R.drawable.img_faq_search_emoji), iG4, strT2.length() + iG4, 33);
            arrayList.add(new i.g(string13, R.drawable.ic_faq_searchtxt, spannableString3, fd.b.t("AGU1chto", "hEsTxE89"), 48));
            String string15 = getString(R.string.pdf_reader1_faq_file_manage_gpt);
            kotlin.jvm.internal.f.e(string15, fd.b.t("FWUaUxFyM243KCouIHQaaV1nHHAnZhJyhoCWZBNyfF8UYR9fA2k2ZQ9tGW4yZw1fVHBGKQ==", "d0vMKkrP"));
            arrayList.add(new i.h(string15));
            String string16 = getString(R.string.pdf_reader1_faq_open_ask_gpt);
            kotlin.jvm.internal.f.e(string16, fd.b.t("EWUAUwByHW5XKBguIHRDaTRnWXAUZmlyI2EPZTQxJ2YXcStvBGUaX1FzIV80cEUp", "Prvttt7p"));
            lh.a<eh.d> aVar2 = new lh.a<eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.FaqActivity$loadData$2
                {
                    super(0);
                }

                @Override // lh.a
                public /* bridge */ /* synthetic */ eh.d invoke() {
                    invoke2();
                    return eh.d.f10775a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    FaqActivity faqActivity = this.this$0;
                    FaqActivity.a aVar3 = FaqActivity.f520q;
                    faqActivity.P();
                }
            };
            fd.b.t("Im8hdAt4dA==", "CTAOnfZq");
            fd.b.t("C24ObA1jaw==", "pMjPAbYL");
            String string17 = getString(R.string.main_setting);
            kotlin.jvm.internal.f.e(string17, fd.b.t("EW8AdAB4Li43ZQxTJ3IBblQoYC4wdD9pPWcZbRBpWF8BZRp0DG49KQ==", "S7q6624g"));
            String string18 = getString(R.string.feedback);
            kotlin.jvm.internal.f.e(string18, fd.b.t("EW8AdAB4Li43ZQxTJ3IBblQoYC4wdD9pV2dFZjdlVGITYwUp", "9kR0XCCY"));
            String string19 = getString(R.string.all_reader1_faq_open_desc_gpt, string17, string18);
            kotlin.jvm.internal.f.e(string19, fd.b.t("EW8AdAB4Li43ZQxTJ3IBblQoYC4wdD9ppYDtYz1nCXReIB1lEXQzbjcsWGY2ZQxiUmNZKQ==", "GKbyZ5SQ"));
            int iG5 = kotlin.text.j.g0(string19, string17, 0, false, 6);
            int length2 = string18.length() + kotlin.text.j.g0(string19, string18, 0, false, 6);
            SpannableString spannableString4 = new SpannableString(string19);
            spannableString4.setSpan(new StyleSpan(1), iG5, length2, 33);
            spannableString4.setSpan(new ForegroundColorSpan(androidx.core.content.a.b(this, R.color.faq_content_link)), iG5, length2, 33);
            spannableString4.setSpan(new i.e(aVar2), iG5, length2, 33);
            spannableString4.setSpan(new n.a(this, R.drawable.img_faq_smile_emoji), spannableString4.length() - 1, spannableString4.length(), 33);
            arrayList.add(new i.g(string16, R.drawable.ic_faq_openfaile, spannableString4, fd.b.t("HXALbg==", "5vhVcfGE"), 48));
            String string20 = getString(R.string.faq_forget_password_title);
            kotlin.jvm.internal.f.e(string20, fd.b.t("A2U5UxByJG5XKB8uJ3Q4aQhneGYjcSxmInIiZR1fF2EXczpvFmQSdFl0IWUp", "tV3hMEig"));
            String string21 = getString(R.string.all_reader1_faq_password_desc_gpt);
            kotlin.jvm.internal.f.e(string21, fd.b.t("U2U3U0NyKm5XKBguIHRDaTRnWWEcbGlypIDNcndfHmFFXzNhRHM0b0JkFWQ2c1JfPXADKQ==", "LL4C7Clj"));
            arrayList.add(new i.g(string20, R.drawable.ic_faq_filelock, string21, fd.b.t("FG8cZwB0", "m5Dw6Le4"), 48));
            String string22 = getString(R.string.all_reader1_faq_print_gpt);
            kotlin.jvm.internal.f.e(string22, fd.b.t("FWUaUxFyM243KCouIHQaaV1nHGEvbBJyB2FcZTQxZmYTcTFwF2k0dA9nCHQp", "b8F9Raov"));
            fd.b.t("B28jdAF4dA==", "TeuuLVnQ");
            String strT3 = fd.b.t("F20Bamk=", "qp9SH8bc");
            String string23 = getString(R.string.print);
            kotlin.jvm.internal.f.e(string23, fd.b.t("B28jdAF4OS5XZTlTIHIjbgEoBC4xdAFpJWdkcBxpXHQp", "kjPVKJn2"));
            String string24 = getString(R.string.all_reader1_faq_print_desc_gpt, strT3, string23);
            kotlin.jvm.internal.f.e(string24, fd.b.t("EW8AdAB4Li43ZQxTJ3IBblQoYC4wdD9puIDuIDZtIWobUAJhBmUybzxkHXJ/IBhyWm5GKQ==", "ZHSNZtDe"));
            int iG6 = kotlin.text.j.g0(string24, strT3, 0, false, 6);
            SpannableString spannableString5 = new SpannableString(string24);
            spannableString5.setSpan(new n.a(this, R.drawable.ic_more), iG6, strT3.length() + iG6, 33);
            spannableString5.setSpan(new n.a(this, R.drawable.img_faq_smile_emoji), spannableString5.length() - 1, spannableString5.length(), 33);
            arrayList.add(new i.g(string22, R.drawable.ic_faq_print, spannableString5, fd.b.t("AnIHbnQ=", "VSnJXRfh"), 48));
            String string25 = getString(R.string.pdf_reader1_faq_find_ask_gpt);
            kotlin.jvm.internal.f.e(string25, fd.b.t("FWUaUxFyM243KCouIHQaaV1nHHAnZhJyIWERZTUxbGYTcTFmDG4+XzFzE180cBwp", "DuG3VwSs"));
            lh.a<eh.d> aVar3 = new lh.a<eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.FaqActivity$loadData$3
                {
                    super(0);
                }

                @Override // lh.a
                public /* bridge */ /* synthetic */ eh.d invoke() {
                    invoke2();
                    return eh.d.f10775a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    String strConcat = fd.b.t("C2EgXwphBmFXZThfMGxYYzFf", "jHmQghdn").concat(this.this$0.f531l ? fd.b.t("JmFFZQ==", "Z9T1dk4F") : fd.b.t("AmFx", "VfgxpCPB"));
                    a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.a.e("PXRXbTlk", "KUT2pET9", strConcat, "AmFx", "ng3k32Cx", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strConcat);
                    FaqActivity.M(this.this$0);
                }
            };
            fd.b.t("NW8odC14dA==", "CVVFHruU");
            fd.b.t("C24ObA1jaw==", "sRVkOYJt");
            String string26 = getString(R.string.main_setting);
            kotlin.jvm.internal.f.e(string26, fd.b.t("EW8AdAB4Li43ZQxTJ3IBblQoYC4wdD9pD2d8bTFpKV8BZRp0DG49KQ==", "aRPGjMDF"));
            String string27 = getString(R.string.file_manager);
            kotlin.jvm.internal.f.e(string27, fd.b.t("B28jdAF4OS5XZTlTIHIjbgEoBC4xdAFpBWcdZh1sNV8JYSNhA2U/KQ==", "YFGxk3tP"));
            String string28 = getString(R.string.all_reader1_faq_find_desc_gpt, string26, string27);
            kotlin.jvm.internal.f.e(string28, fd.b.t("B28jdAF4OS5XZTlTIHIjbgEoBC4xdAFptoDPcAQsR3MBdDlpCmdhIFZpIWUZYSRhAWUkKQ==", "ELF2Tipg"));
            int iG7 = kotlin.text.j.g0(string28, string26, 0, false, 6);
            int length3 = string27.length() + kotlin.text.j.g0(string28, string27, 0, false, 6);
            SpannableString spannableString6 = new SpannableString(string28);
            spannableString6.setSpan(new StyleSpan(1), iG7, length3, 33);
            spannableString6.setSpan(new ForegroundColorSpan(androidx.core.content.a.b(this, R.color.faq_content_link)), iG7, length3, 33);
            spannableString6.setSpan(new i.d(aVar3), iG7, length3, 33);
            arrayList.add(new i.g(string25, R.drawable.ic_faq_unablefind, spannableString6, fd.b.t("KmkWZA==", "L2Lx8n7W"), 48));
            String string29 = getString(R.string.about_app);
            kotlin.jvm.internal.f.e(string29, fd.b.t("A2U5UxByJG5XKB8uJ3Q4aQhneGEgbwZ0MWFCcCk=", "QRXRn2nv"));
            arrayList.add(new i.h(string29));
            String string30 = getString(R.string.pdf_reader1_faq_slow_ask_gpt);
            kotlin.jvm.internal.f.e(string30, fd.b.t("FWUaUxFyM243KCouIHQaaV1nHHAnZhJyEmElZUIxDGYTcTFzCW8tXzFzE180cBwp", "wA0SpU76"));
            fd.b.t("B28jdAF4dA==", "oUKIuhhs");
            String string31 = getString(R.string.pdf_reader1_faq_slow_answer_gpt);
            kotlin.jvm.internal.f.e(string31, fd.b.t("F28ZdB14MS5XZT5TJ3JYbj0oJS4DdERppIDNZCNySV8SYQZfC2wqd29hJHMkZUNfPXADKQ==", "ostwxEjq"));
            int iG8 = kotlin.text.j.g0(string31, fd.b.t("UGI+", "kqlphypy"), 0, false, 6);
            int iG9 = kotlin.text.j.g0(string31, fd.b.t("WC8vPg==", "kltEtFfT"), 0, false, 6) - 3;
            SpannableString spannableString7 = new SpannableString(kotlin.text.i.a0(kotlin.text.i.a0(string31, fd.b.t("TmI+", "S4lhgL0P"), ""), fd.b.t("Ti8MPg==", "vjqqMgSi"), ""));
            spannableString7.setSpan(new StyleSpan(1), iG8, iG9, 33);
            arrayList.add(new i.g(string30, R.drawable.ic_faq_loading, spannableString7, fd.b.t("AWwBdw==", "H0ndrIOY"), 48));
            String string32 = getString(R.string.permission_explained_title);
            kotlin.jvm.internal.f.e(string32, fd.b.t("PWUmUzByWm5XKBguIHRDaTRnWXAVcltpNXMCbyhfHXgqbDNpKmVXX0RpPmw2KQ==", "t7ZRD33W"));
            arrayList.add(new i.g(string32, R.drawable.ic_faq_authorize, N(), fd.b.t("AmUcbQ==", "9TnJbrAS"), 48));
            alldocumentreader.office.viewer.filereader.pages.list.e eVar2 = this.f530k;
            if (eVar2 != null) {
                fd.b.t("VWFDYSlpBnQ=", "PB17euCW");
                eVar2.f807g = arrayList;
                eVar2.notifyDataSetChanged();
            }
        } catch (Exception e4) {
            e4.printStackTrace();
            nf.a.a();
            throw null;
        }
    }

    public final SpannableString N() {
        boolean zB;
        lh.a<eh.d> aVar = new lh.a<eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.FaqActivity$getAskPermissionContent$1
            {
                super(0);
            }

            @Override // lh.a
            public /* bridge */ /* synthetic */ eh.d invoke() {
                invoke2();
                return eh.d.f10775a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                String strT;
                String str;
                FaqActivity faqActivity = this.this$0;
                kotlin.jvm.internal.f.f(faqActivity, fd.b.t("EW8AdAB4dA==", "H0SMxpEI"));
                int i10 = Build.VERSION.SDK_INT;
                if (i10 >= 30 ? Environment.isExternalStorageManager() : com.drojian.pdfscanner.baselib.utils.c.b(faqActivity)) {
                    return;
                }
                String str2 = "FGFx";
                if (i10 >= 30) {
                    strT = fd.b.t("FGEfXwRjOWUjcydjP2kLa18=", "7hefO65n");
                    if (this.this$0.f531l) {
                        str2 = "FmE5ZQ==";
                        str = "KNfUYRvI";
                    } else {
                        str = "D9FSk4zr";
                    }
                } else {
                    strT = fd.b.t("AmE8Xxd0InJRZyhfN2wjYw1f", "4bpBXo6N");
                    if (this.this$0.f531l) {
                        str2 = "AGEaZQ==";
                        str = "o8D2Jpca";
                    } else {
                        str = "CKrClVHj";
                    }
                }
                String strConcat = strT.concat(fd.b.t(str2, str));
                String strE = a.a.e("PXRXbTlk", "KUT2pET9", strConcat, "AmFx", "ng3k32Cx", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs");
                v6.a aVar2 = v6.a.f17007a;
                a.i.n("AGUrYRFsdA==", "kgPGMxTv", aVar2, strE, strConcat);
                FaqActivity faqActivity2 = this.this$0;
                FaqActivity.a aVar3 = FaqActivity.f520q;
                if (i10 >= 30) {
                    z0 z0Var = faqActivity2.f535p;
                    if (z0Var != null) {
                        z0Var.N(null);
                    }
                    faqActivity2.f535p = fd.b.L(faqActivity2, null, new FaqActivity$autoCheckPermission$1(faqActivity2, null), 3);
                    alldocumentreader.office.viewer.filereader.utils.o.l(faqActivity2);
                    return;
                }
                faqActivity2.getClass();
                String[] strArr = com.drojian.pdfscanner.baselib.utils.c.f5678a;
                int iD = com.drojian.pdfscanner.baselib.utils.c.d(faqActivity2, 1345, true);
                if (iD == 1) {
                    alldocumentreader.office.viewer.filereader.data.b.a aVar4 = alldocumentreader.office.viewer.filereader.data.b.x;
                    if (com.drojian.pdfscanner.baselib.utils.d.f5680b.a(aVar4.a(faqActivity2).f380a).a(alldocumentreader.office.viewer.filereader.data.b.U, false)) {
                        return;
                    }
                    String strT2 = fd.b.t("EW8cZQ==", "nWqiBxas");
                    String strT3 = fd.b.t("FGU/bQ1zPmlfbhJzPG89XwBpJHN0", "G6dW2ggO");
                    fd.b.t("B28jdAFuOVRJcGU=", "VNAPRLEl");
                    fd.b.t("G3QLbSxk", "LJW00fLs");
                    a.i.n("AGUrYRFsdA==", "kgPGMxTv", aVar2, strT2, strT3);
                    aVar4.a(faqActivity2).l();
                    return;
                }
                if (iD == 2) {
                    com.drojian.pdfscanner.baselib.utils.c.d(faqActivity2, 1345, false);
                    return;
                }
                if (iD != 3) {
                    return;
                }
                z0 z0Var2 = faqActivity2.f535p;
                if (z0Var2 != null) {
                    z0Var2.N(null);
                }
                faqActivity2.f535p = fd.b.L(faqActivity2, null, new FaqActivity$autoCheckPermission$1(faqActivity2, null), 3);
                com.drojian.pdfscanner.baselib.utils.c.e(faqActivity2);
            }
        };
        lh.a<eh.d> aVar2 = new lh.a<eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.FaqActivity$getAskPermissionContent$2
            {
                super(0);
            }

            @Override // lh.a
            public /* bridge */ /* synthetic */ eh.d invoke() {
                invoke2();
                return eh.d.f10775a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                String str;
                String str2;
                String strT = fd.b.t("AmE8XwlhI2FXZT9fN2wjYw1f", "FWLPByBG");
                if (this.this$0.f531l) {
                    str = "AGEaZQ==";
                    str2 = "E1dU5OsC";
                } else {
                    str = "CGFx";
                    str2 = "nLnvG7bv";
                }
                String strConcat = strT.concat(fd.b.t(str, str2));
                a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.a.e("PXRXbTlk", "KUT2pET9", strConcat, "AmFx", "ng3k32Cx", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strConcat);
                FaqActivity.M(this.this$0);
            }
        };
        this.f534o.getClass();
        fd.b.t("B28jdAF4dA==", "yUYsn3od");
        fd.b.t("H24BZTptIXNDaSVu", "AbpQHHkq");
        fd.b.t("HW4tbAxjaw==", "bYeTqWNa");
        int i10 = Build.VERSION.SDK_INT;
        String string = getString(i10 >= 30 ? R.string.all_files_access_permission : R.string.pdf_reader1_vivo_storage);
        kotlin.jvm.internal.f.e(string, fd.b.t("G2ZOKCd1M2w0Li5FAVMhT30uYUQIXwROr4DSMTR2PHYdXx10CnI7ZzUpciBzIEggEyASfQ==", "MtkU5LPb"));
        String string2 = getString(R.string.main_setting);
        kotlin.jvm.internal.f.e(string2, fd.b.t("B28jdAF4OS5XZTlTIHIjbgEoBC4xdAFpLGcabQxpP18XZTl0DW4qKQ==", "LhyMB4mQ"));
        String string3 = getString(R.string.file_manager);
        kotlin.jvm.internal.f.e(string3, fd.b.t("EW8AdAB4Li43ZQxTJ3IBblQoYC4wdD9pWWdsZgpsUF8fYQBhAmUoKQ==", "7Bc57iYm"));
        String string4 = getString(R.string.all_reader1_faq_permission_desc_gpt, string, string2, string3);
        kotlin.jvm.internal.f.e(string4, fd.b.t("EW8AdAB4Li43ZQxTJ3IBblQoYC4wdD9p14Dlb1osdnMXdBppC2d2IDZpFGUeYQZhVGVAKQ==", "5C4VAJO7"));
        int iG0 = kotlin.text.j.g0(string4, string, 0, false, 6);
        int length = string.length() + iG0;
        int iG1 = kotlin.text.j.g0(string4, string2, 0, false, 6);
        int length2 = string3.length() + kotlin.text.j.g0(string4, string3, 0, false, 6);
        fd.b.t("EW8AdAB4dA==", "H0SMxpEI");
        if (i10 >= 30) {
            zB = Environment.isExternalStorageManager();
        } else {
            String[] strArr = com.drojian.pdfscanner.baselib.utils.c.f5678a;
            zB = com.drojian.pdfscanner.baselib.utils.c.b(this);
        }
        SpannableString spannableString = new SpannableString(string4);
        spannableString.setSpan(new StyleSpan(1), iG0, length, 33);
        if (!zB) {
            spannableString.setSpan(new ForegroundColorSpan(androidx.core.content.a.b(this, R.color.faq_content_link)), iG0, length, 33);
            spannableString.setSpan(new i.a(aVar), iG0, length, 33);
        }
        spannableString.setSpan(new StyleSpan(1), iG1, length2, 33);
        spannableString.setSpan(new ForegroundColorSpan(androidx.core.content.a.b(this, R.color.faq_content_link)), iG1, length2, 33);
        spannableString.setSpan(new i.b(aVar2), iG1, length2, 33);
        return spannableString;
    }

    public final String O() {
        String str;
        String str2;
        int i10 = this.f532m;
        if (i10 == 1) {
            str = "AGEaZQ==";
            str2 = "hCErSK8J";
        } else if (i10 == 2) {
            str = "E3Nr";
            str2 = "VNHRk5jt";
        } else {
            if (i10 != 3) {
                return "";
            }
            str = "CGkmZQ==";
            str2 = "G4XKxkJt";
        }
        return fd.b.t(str, str2);
    }

    public final void P() {
        int i10 = alldocumentreader.office.viewer.filereader.main.n.f489m0;
        alldocumentreader.office.viewer.filereader.main.n.a.a(this, this.f531l ? 7 : 6);
    }

    public final void Q() {
        Object obj;
        Integer numValueOf;
        ArrayList<Object> arrayList;
        alldocumentreader.office.viewer.filereader.pages.list.e eVar = this.f530k;
        if (eVar != null) {
            Iterator<T> it = eVar.f807g.iterator();
            int i10 = 0;
            while (true) {
                obj = null;
                if (!it.hasNext()) {
                    numValueOf = null;
                    break;
                }
                Object next = it.next();
                int i11 = i10 + 1;
                if (i10 < 0) {
                    fd.b.V();
                    throw null;
                }
                if ((next instanceof i.g) && kotlin.jvm.internal.f.a(((i.g) next).d, fd.b.t("AmUcbQ==", "EQ0ayw3F"))) {
                    numValueOf = Integer.valueOf(i10);
                    break;
                }
                i10 = i11;
            }
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                alldocumentreader.office.viewer.filereader.pages.list.e eVar2 = this.f530k;
                if (eVar2 == null || (arrayList = eVar2.f807g) == null) {
                    return;
                }
                if (iIntValue >= 0 && iIntValue <= fd.b.E(arrayList)) {
                    obj = arrayList.get(iIntValue);
                }
                if (obj == null || !(obj instanceof i.g)) {
                    return;
                }
                SpannableString spannableStringN = N();
                fd.b.t("fnMUdEA/Pg==", "NOBqm3Vx");
                ((i.g) obj).f12254c = spannableStringN;
                alldocumentreader.office.viewer.filereader.pages.list.e eVar3 = this.f530k;
                if (eVar3 != null) {
                    eVar3.notifyItemChanged(iIntValue, fd.b.t("AmUcbQxzKWk/bg==", "uuakw5If"));
                }
            }
        }
    }

    @Override // androidx.fragment.app.e, android.app.Activity
    public final void onActivityResult(int i10, int i11, Intent intent) {
        Uri data;
        super.onActivityResult(i10, i11, intent);
        if (a0.b.p(this, i10, i11) || i11 != -1 || i10 != 101 || intent == null || (data = intent.getData()) == null) {
            return;
        }
        ProcessFileUtil.f922a.i(this, fd.b.t("FHIBbTp0I3A1Xx5pP2U3bVJuU2cmcg==", "fvxK5SNs"), data, data);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
        if (this.f531l) {
            String strO = O();
            if (strO.length() > 0) {
                String strConcat = fd.b.t("AmE8XxZhOWVvYyFvJ2UVYwppNWtf", "WdRmXfCD").concat(strO);
                a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.a.e("PXRXbTlk", "KUT2pET9", strConcat, "AmFx", "ng3k32Cx", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strConcat);
            }
        }
    }

    @Override // f8.a, b0.g, androidx.fragment.app.e, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        z0 z0Var = this.f535p;
        if (z0Var != null) {
            z0Var.N(null);
        }
    }

    @Override // androidx.fragment.app.e, android.app.Activity, d4.c.a
    public final void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        String str;
        String str2;
        kotlin.jvm.internal.f.f(strArr, fd.b.t("FGU/bQ1zPmlfbnM=", "x2rsU3OL"));
        kotlin.jvm.internal.f.f(iArr, fd.b.t("FXIPbhFSP3MlbAxz", "Ka8Yxo3v"));
        super.onRequestPermissionsResult(i10, strArr, iArr);
        if (i10 == 1345) {
            String[] strArr2 = com.drojian.pdfscanner.baselib.utils.c.f5678a;
            if (!com.drojian.pdfscanner.baselib.utils.c.a(this, strArr, iArr)) {
                String[] strArr3 = com.drojian.pdfscanner.baselib.utils.c.f5678a;
                int length = strArr3.length;
                int i11 = 0;
                while (i11 < length) {
                    String str3 = strArr3[i11];
                    i11++;
                    int i12 = d4.c.f10169b;
                    if (Build.VERSION.SDK_INT >= 23 ? shouldShowRequestPermissionRationale(str3) : false) {
                        return;
                    }
                }
                return;
            }
            String strT = fd.b.t("FGEfXxZ0NXIxZx1fN28GZV8=", "71aR0lPp");
            if (this.f531l) {
                str = "AGEaZQ==";
                str2 = "QfMPKStc";
            } else {
                str = "HGFx";
                str2 = "BHzVYN9m";
            }
            String strConcat = strT.concat(fd.b.t(str, str2));
            a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.a.e("PXRXbTlk", "KUT2pET9", strConcat, "AmFx", "ng3k32Cx", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strConcat);
            this.f533n = true;
            Q();
        }
    }

    @Override // android.app.Activity
    public final void onRestoreInstanceState(Bundle bundle) {
        kotlin.jvm.internal.f.f(bundle, fd.b.t("BmE6ZSNJLHNEYSRjNlNFYS5l", "AquLGBl2"));
        super.onRestoreInstanceState(bundle);
        this.f531l = bundle.getBoolean(f521r, false);
        this.f532m = bundle.getInt(f522s, 0);
        this.f533n = bundle.getBoolean(t, true);
    }

    @Override // f8.a, androidx.fragment.app.e, android.app.Activity
    public final void onResume() {
        boolean zB;
        String strT;
        String str;
        String str2;
        String strT2;
        super.onResume();
        if (!this.f533n) {
            fd.b.t("EW8AdAB4dA==", "H0SMxpEI");
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30) {
                zB = Environment.isExternalStorageManager();
            } else {
                String[] strArr = com.drojian.pdfscanner.baselib.utils.c.f5678a;
                zB = com.drojian.pdfscanner.baselib.utils.c.b(this);
            }
            if (zB) {
                this.f533n = true;
                if (i10 >= 30) {
                    strT = fd.b.t("FGEfXwRjOWUjcydkPG4NXw==", "eH0cwK2R");
                    if (this.f531l) {
                        str2 = "IW0XoJpb";
                        strT2 = fd.b.t("AGEaZQ==", str2);
                    } else {
                        str = "4JmD7gSc";
                        strT2 = fd.b.t("FGFx", str);
                    }
                } else {
                    strT = fd.b.t("AmE8Xxd0InJRZyhfMG8kZV8=", "nCD3ikMA");
                    if (this.f531l) {
                        str2 = "h5fAU7qN";
                        strT2 = fd.b.t("AGEaZQ==", str2);
                    } else {
                        str = "kFaBNMcT";
                        strT2 = fd.b.t("FGFx", str);
                    }
                }
                String strConcat = strT.concat(strT2);
                a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.a.e("PXRXbTlk", "KUT2pET9", strConcat, "AmFx", "ng3k32Cx", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strConcat);
                Q();
            }
        }
        if (a0.a.f61k0) {
            a0.a.f61k0 = false;
            a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("FGUPdBByZQ==", "52DqlvQN"), a.i.j("AmUsdBFyKF9EaCxuP3MVcw5vIV8kYXE=", "PQnelXGn", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"));
            int i11 = h.f.f11673l;
            h.f.a.a(this, null).show();
        }
    }

    @Override // b0.g, androidx.fragment.app.e, androidx.activity.ComponentActivity, d4.g, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        kotlin.jvm.internal.f.f(bundle, fd.b.t("HXUaUxFhLmU=", "MZMhShTN"));
        super.onSaveInstanceState(bundle);
        bundle.putBoolean(f521r, this.f531l);
        bundle.putInt(f522s, this.f532m);
        bundle.putBoolean(t, this.f533n);
    }
}
