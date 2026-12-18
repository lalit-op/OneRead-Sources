package alldocumentreader.office.viewer.filereader.pages;

import alldocumentreader.office.viewer.filereader.FeedbackActivity;
import alldocumentreader.office.viewer.filereader.R;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import androidx.core.widget.NestedScrollView;
import java.util.LinkedHashMap;
import n4.w;
import n4.y;

/* JADX INFO: loaded from: classes.dex */
public final class AllFeedbackActivity extends FeedbackActivity {
    public static final a G;
    public final a8.b E;
    public final Handler F;

    public static final class a {
    }

    public static final class b implements k0.a {
        public b() {
        }

        @Override // k0.a
        public final void a(int i10) {
            String strConcat;
            String str;
            String str2;
            AllFeedbackActivity allFeedbackActivity = AllFeedbackActivity.this;
            if (i10 == 5) {
                strConcat = fd.b.t("FGULZAdhOWsPcw1iPmkcX1BsW2MoXw==", "7jLSPorm").concat(AllFeedbackActivity.S(allFeedbackActivity));
            } else {
                if (i10 == 6) {
                    String strConcat2 = fd.b.t("AmUoZAZhLmtvczhiOWk+XwJvOGVf", "BkVYKVfz").concat(AllFeedbackActivity.S(allFeedbackActivity));
                    a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.a.e("C3QobTNk", "eqbMznHr", strConcat2, "FGULZAdhOWs=", "gyijuS2K", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strConcat2);
                    int i11 = 0;
                    for (i0.b bVar : allFeedbackActivity.d) {
                        int i12 = i11 + 1;
                        if (i11 < 0) {
                            fd.b.V();
                            throw null;
                        }
                        if (bVar.f12262b) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(fd.b.t("AmUoZAZhLmtvczhiOWk+XxJ5JmVf", "8dTckilX"));
                            if (i11 == 0) {
                                str = "FGUPdBByZQ==";
                                str2 = "1W1Cjt0R";
                            } else if (i11 == 1) {
                                str = "O3I3c2g=";
                                str2 = "TYXVX9Bb";
                            } else if (i11 == 2) {
                                str = "HXALbg==";
                                str2 = "yb6aspRU";
                            } else if (i11 != 3) {
                                str = "LnQgZXI=";
                                str2 = "onAHqUpA";
                            } else {
                                str = "AGk+cAhheQ==";
                                str2 = "elFFPUKY";
                            }
                            sb2.append(fd.b.t(str, str2));
                            String string = sb2.toString();
                            a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.a.e("C3QobTNk", "eqbMznHr", string, "FGULZAdhOWs=", "gyijuS2K", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), string);
                        }
                        i11 = i12;
                    }
                    return;
                }
                if (i10 != 7) {
                    return;
                } else {
                    strConcat = fd.b.t("FGULZAdhOWsPcxBvJF8=", "tPQpaSQv").concat(AllFeedbackActivity.S(allFeedbackActivity));
                }
            }
            a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.a.e("C3QobTNk", "eqbMznHr", strConcat, "FGULZAdhOWs=", "gyijuS2K", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strConcat);
        }
    }

    static {
        fd.b.t("N3NoZmU=", "zuR7MEcK");
        fd.b.t("AXMScGE=", "6fBbJd1B");
        fd.b.t("XHMCX3I=", "qJ9nxoXq");
        fd.b.t("F3MxZnI=", "0bQe7xsD");
        fd.b.t("F2IxZmQ=", "HzvczJaM");
        fd.b.t("CmlsZgtwcw==", "A9o3fwZn");
        fd.b.t("BmkJcjdj", "2ncVD7tv");
        G = new a();
    }

    public AllFeedbackActivity() {
        new LinkedHashMap();
        this.E = new a8.b();
        this.F = new Handler(Looper.getMainLooper());
    }

    public static final String S(AllFeedbackActivity allFeedbackActivity) {
        String str;
        String str2;
        int i10 = allFeedbackActivity.f11406s;
        if (i10 == 1) {
            str = "Gm8DZQ==";
            str2 = "5B0WaZr1";
        } else if (i10 == 2) {
            str = "F2U5dA1uZw==";
            str2 = "LGugL8iD";
        } else if (i10 == 6) {
            str = "AmFx";
            str2 = "lk8KAltv";
        } else {
            if (i10 != 7) {
                return "";
            }
            str = "AGEaZQ==";
            str2 = "WDxIc6x5";
        }
        return fd.b.t(str, str2);
    }

    @Override // g0.b, f8.a
    public final int I() {
        return R.layout.fb_activity_feedback;
    }

    @Override // g0.b, f8.a
    public final void K() {
        ViewTreeObserver viewTreeObserver;
        a.m.z0(false, this);
        k.a.d.a(this);
        boolean zB = k.a.b(this);
        y yVarA = w.a(getWindow(), getWindow().getDecorView());
        if (yVarA != null) {
            yVarA.f14775a.b(!zB);
        }
        y yVarA2 = w.a(getWindow(), getWindow().getDecorView());
        if (yVarA2 != null) {
            yVarA2.f14775a.a(!zB);
        }
        super.K();
        g0.c.a aVar = g0.c.f11409b;
        g0.c cVar = g0.c.f11410c;
        if (cVar == null) {
            synchronized (aVar) {
                cVar = g0.c.f11410c;
                if (cVar == null) {
                    cVar = new g0.c();
                    g0.c.f11410c = cVar;
                }
            }
        }
        cVar.f11411a = new b();
        View viewFindViewById = findViewById(R.id.ll_toolbar);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: alldocumentreader.office.viewer.filereader.pages.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AllFeedbackActivity.a aVar2 = AllFeedbackActivity.G;
                }
            });
        }
        View viewFindViewById2 = findViewById(R.id.iv_back);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(new alldocumentreader.office.viewer.filereader.main.d(this, 1));
        }
        View viewFindViewById3 = findViewById(R.id.scrollView);
        final NestedScrollView nestedScrollView = viewFindViewById3 instanceof NestedScrollView ? (NestedScrollView) viewFindViewById3 : null;
        View viewFindViewById4 = findViewById(R.id.et_input);
        final AppCompatEditText appCompatEditText = viewFindViewById4 instanceof AppCompatEditText ? (AppCompatEditText) viewFindViewById4 : null;
        lh.l<Boolean, eh.d> lVar = new lh.l<Boolean, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.AllFeedbackActivity$initView$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // lh.l
            public /* bridge */ /* synthetic */ eh.d invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return eh.d.f10775a;
            }

            public final void invoke(boolean z10) {
                if (z10) {
                    Handler handler = this.this$0.F;
                    final NestedScrollView nestedScrollView2 = nestedScrollView;
                    final AppCompatEditText appCompatEditText2 = appCompatEditText;
                    handler.post(new Runnable() { // from class: alldocumentreader.office.viewer.filereader.pages.c
                        @Override // java.lang.Runnable
                        public final void run() {
                            NestedScrollView nestedScrollView3 = nestedScrollView2;
                            if (nestedScrollView3 != null) {
                                nestedScrollView3.g(ShapeTypes.DOUBLE_WAVE);
                            }
                            AppCompatEditText appCompatEditText3 = appCompatEditText2;
                            if (appCompatEditText3 != null) {
                                appCompatEditText3.requestFocus();
                            }
                        }
                    });
                }
            }
        };
        a8.b bVar = this.E;
        bVar.getClass();
        View viewFindViewById5 = findViewById(android.R.id.content);
        bVar.f176b = viewFindViewById5;
        if (viewFindViewById5 != null) {
            if (bVar.f175a == null) {
                bVar.f175a = new a8.b.a(viewFindViewById5, new a8.c(lVar));
            }
            a8.b.a aVar2 = bVar.f175a;
            if (aVar2 != null && (viewTreeObserver = viewFindViewById5.getViewTreeObserver()) != null) {
                viewTreeObserver.addOnGlobalLayoutListener(aVar2);
            }
        }
        if (appCompatEditText != null) {
            appCompatEditText.setOnTouchListener(new View.OnTouchListener() { // from class: alldocumentreader.office.viewer.filereader.pages.b
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    ViewParent parent;
                    ViewParent parent2;
                    AllFeedbackActivity.a aVar3 = AllFeedbackActivity.G;
                    if (view != null && (parent2 = view.getParent()) != null) {
                        parent2.requestDisallowInterceptTouchEvent(true);
                    }
                    Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getAction() & FunctionEval.FunctionID.EXTERNAL_FUNC) : null;
                    AppCompatEditText appCompatEditText2 = appCompatEditText;
                    if (numValueOf != null && numValueOf.intValue() == 2) {
                        if (appCompatEditText2 != null) {
                            appCompatEditText2.setFocusable(false);
                        }
                    } else if (numValueOf != null && numValueOf.intValue() == 1) {
                        if (appCompatEditText2 != null) {
                            appCompatEditText2.setFocusable(true);
                        }
                        if (appCompatEditText2 != null) {
                            appCompatEditText2.setFocusableInTouchMode(true);
                        }
                        if (view != null && (parent = view.getParent()) != null) {
                            parent.requestDisallowInterceptTouchEvent(false);
                        }
                    }
                    return false;
                }
            });
        }
        qf.a.c(this);
        bg.a.c(this);
    }

    @Override // f8.a, b0.g, androidx.fragment.app.e, android.app.Activity
    public final void onDestroy() {
        a8.b.a aVar;
        ViewTreeObserver viewTreeObserver;
        super.onDestroy();
        a8.b bVar = this.E;
        View view = bVar.f176b;
        if (view == null || (aVar = bVar.f175a) == null || (viewTreeObserver = view.getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.removeOnGlobalLayoutListener(aVar);
    }
}
