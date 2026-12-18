package alldocumentreader.office.viewer.filereader.view;

import a.i;
import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.data.DbHelper;
import alldocumentreader.office.viewer.filereader.utils.o;
import alldocumentreader.office.viewer.filereader.view.NaviLastPageView;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.app.b.DBDataRepo;
import e0.g;
import eh.d;
import h.j;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.f;
import lh.l;
import lh.p;

/* JADX INFO: loaded from: classes.dex */
public final class NaviLastPageView extends LinearLayout {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f1107p = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1109b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f1110c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1111e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ImageView f1112f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Handler f1113g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ObjectAnimator f1114h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final DbHelper f1115i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1116j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f1117k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public l<? super Integer, d> f1118l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public p<? super Integer, ? super Boolean, d> f1119m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public lh.a<d> f1120n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final j f1121o;

    public static final class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            f.f(animator, fd.b.t("E24HbQR0M29u", "d9redpSr"));
            NaviLastPageView naviLastPageView = NaviLastPageView.this;
            if (naviLastPageView != null) {
                naviLastPageView.setVisibility(8);
            }
        }
    }

    public static final class b implements View.OnTouchListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f1123a;

        public b() {
        }

        /* JADX WARN: Code duplicated, block: B:28:0x005b  */
        /* JADX WARN: Code duplicated, block: B:43:0x008e  */
        /* JADX WARN: Code duplicated, block: B:50:0x009f  */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x0027, code lost:
        
            if (r6 != 3) goto L53;
         */
        @Override // android.view.View.OnTouchListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean onTouch(android.view.View r6, android.view.MotionEvent r7) {
            /*
                r5 = this;
                java.lang.String r0 = "dg=="
                java.lang.String r1 = "wzmXCE8z"
                java.lang.String r0 = fd.b.t(r0, r1)
                kotlin.jvm.internal.f.f(r6, r0)
                java.lang.String r6 = "F3YLbnQ="
                java.lang.String r0 = "FpgGssu0"
                java.lang.String r6 = fd.b.t(r6, r0)
                kotlin.jvm.internal.f.f(r7, r6)
                int r6 = r7.getAction()
                alldocumentreader.office.viewer.filereader.view.NaviLastPageView r0 = alldocumentreader.office.viewer.filereader.view.NaviLastPageView.this
                r1 = 0
                r2 = 1
                if (r6 == 0) goto La3
                r3 = 0
                if (r6 == r2) goto L5f
                r4 = 2
                if (r6 == r4) goto L2b
                r4 = 3
                if (r6 == r4) goto L5f
                goto Lab
            L2b:
                float r6 = r7.getRawX()
                float r7 = r5.f1123a
                float r6 = r6 - r7
                boolean r7 = r0.d
                if (r7 == 0) goto L4a
                float r7 = (float) r1
                int r4 = r0.getWidth()
                float r4 = (float) r4
                float r7 = r7 - r4
                int r7 = (r7 > r6 ? 1 : (r7 == r6 ? 0 : -1))
                if (r7 > 0) goto L46
                int r7 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
                if (r7 > 0) goto L46
                goto L47
            L46:
                r2 = 0
            L47:
                if (r2 == 0) goto Lab
                goto L5b
            L4a:
                int r7 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
                if (r7 > 0) goto L58
                int r7 = r0.getWidth()
                float r7 = (float) r7
                int r7 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
                if (r7 > 0) goto L58
                goto L59
            L58:
                r2 = 0
            L59:
                if (r2 == 0) goto Lab
            L5b:
                r0.setTranslationX(r6)
                goto Lab
            L5f:
                r0.f1116j = r1
                boolean r6 = r0.f1117k
                if (r6 == 0) goto L69
                r0.c()
                return r2
            L69:
                float r6 = r7.getRawX()
                float r7 = r5.f1123a
                float r6 = r6 - r7
                float r7 = java.lang.Math.abs(r6)
                int r4 = r0.f1108a
                float r4 = (float) r4
                int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
                if (r7 >= 0) goto L7c
                return r1
            L7c:
                boolean r7 = r0.d
                if (r7 == 0) goto L92
                int r7 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
                if (r7 <= 0) goto L85
                return r2
            L85:
                int r7 = r0.f1109b
                float r7 = (float) r7
                float r7 = r3 - r7
                int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
                if (r6 > 0) goto L9f
            L8e:
                r0.c()
                goto La2
            L92:
                int r7 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
                if (r7 >= 0) goto L97
                return r2
            L97:
                int r7 = r0.f1109b
                float r7 = (float) r7
                int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
                if (r6 < 0) goto L9f
                goto L8e
            L9f:
                r0.setTranslationX(r3)
            La2:
                return r2
            La3:
                r0.f1116j = r2
                float r6 = r7.getRawX()
                r5.f1123a = r6
            Lab:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: alldocumentreader.office.viewer.filereader.view.NaviLastPageView.b.onTouch(android.view.View, android.view.MotionEvent):boolean");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NaviLastPageView(Context context) {
        this(context, null, 6, 0);
        f.f(context, fd.b.t("EW8AdAB4dA==", "Lu05UHS0"));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NaviLastPageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        f.f(context, fd.b.t("B28jdAF4dA==", "AlilyEAj"));
    }

    public NaviLastPageView(Context context, AttributeSet attributeSet, int i10) {
        f.f(context, fd.b.t("B28jdAF4dA==", "wUGjMlnf"));
        new LinkedHashMap();
        super(context, attributeSet, i10);
        this.f1108a = o.e(context, 6);
        this.f1109b = o.e(context, 20);
        this.f1110c = 5000L;
        this.f1118l = new l<Integer, d>() { // from class: alldocumentreader.office.viewer.filereader.view.NaviLastPageView$mayAutoNavigate$1
            @Override // lh.l
            public /* bridge */ /* synthetic */ d invoke(Integer num) {
                invoke(num.intValue());
                return d.f10775a;
            }

            public final void invoke(int i11) {
            }
        };
        this.f1119m = new p<Integer, Boolean, d>() { // from class: alldocumentreader.office.viewer.filereader.view.NaviLastPageView$onNavigate$1
            @Override // lh.p
            public /* bridge */ /* synthetic */ d invoke(Integer num, Boolean bool) {
                invoke(num.intValue(), bool.booleanValue());
                return d.f10775a;
            }

            public final void invoke(int i11, boolean z10) {
            }
        };
        this.f1120n = new lh.a<d>() { // from class: alldocumentreader.office.viewer.filereader.view.NaviLastPageView$canShowNaviView$1
            @Override // lh.a
            public /* bridge */ /* synthetic */ d invoke() {
                invoke2();
                return d.f10775a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
            }
        };
        LayoutInflater.from(context).inflate(R.layout.layout_navi_last_page, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.imageNaviPage);
        f.e(viewFindViewById, fd.b.t("FGkAZDNpP3cSeTFke1JGaVcuW20iZyhOUXYaUCBnNSk=", "0sAPeEg9"));
        this.f1112f = (ImageView) viewFindViewById;
        this.f1115i = new DbHelper(context);
        this.f1121o = new j(this, 3);
    }

    public /* synthetic */ NaviLastPageView(Context context, AttributeSet attributeSet, int i10, int i11) {
        this(context, (i10 & 2) != 0 ? null : attributeSet, 0);
    }

    public final boolean a(String str) {
        if (str == null) {
            return false;
        }
        if (str.length() == 0) {
            return false;
        }
        if (!(this.f1111e || j.a.f12640j.a().a() > 0)) {
            return false;
        }
        DBDataRepo.a aVar = DBDataRepo.f1654l;
        Context context = getContext();
        f.e(context, fd.b.t("VG8XdCx4dA==", "sR7yIub2"));
        g gVarM = aVar.a(context).m(str);
        int i10 = gVarM != null ? gVarM.f10508c : 0;
        boolean zC = this.f1115i.c(str);
        if (i10 <= 0) {
            setVisibility(8);
            return false;
        }
        if (!zC || !b()) {
            this.f1120n.invoke();
            return false;
        }
        setVisibility(8);
        this.f1119m.invoke(Integer.valueOf(i10), Boolean.FALSE);
        return true;
    }

    public final boolean b() {
        if (!this.f1111e) {
            return j.a.f12640j.a().a() == 1;
        }
        alldocumentreader.office.viewer.filereader.utils.debug.j.a aVar = alldocumentreader.office.viewer.filereader.utils.debug.j.f998e;
        Context context = getContext();
        f.e(context, fd.b.t("EW8AdAB4dA==", "z0e9HomF"));
        aVar.a(context);
        return true;
    }

    public final void c() {
        ObjectAnimator objectAnimator = this.f1114h;
        if (objectAnimator != null) {
            f.c(objectAnimator);
            if (objectAnimator.isRunning()) {
                return;
            }
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, fd.b.t("EHIsbhdsLHRZbyNY", "RpZE3EIj"), getTranslationX(), this.d ? 0 - getWidth() : getWidth());
        this.f1114h = objectAnimatorOfFloat;
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setDuration(500L);
        }
        ObjectAnimator objectAnimator2 = this.f1114h;
        if (objectAnimator2 != null) {
            objectAnimator2.addListener(new a());
        }
        ObjectAnimator objectAnimator3 = this.f1114h;
        if (objectAnimator3 != null) {
            objectAnimator3.start();
        }
    }

    public final void d(String str) {
        if (str == null) {
            return;
        }
        boolean z10 = true;
        if (str.length() == 0) {
            return;
        }
        if (!this.f1111e && j.a.f12640j.a().a() <= 0) {
            z10 = false;
        }
        if (z10) {
            DBDataRepo.a aVar = DBDataRepo.f1654l;
            Context context = getContext();
            f.e(context, fd.b.t("BG8hdDB4dA==", "xngOUqog"));
            g gVarM = aVar.a(context).m(str);
            int i10 = gVarM != null ? gVarM.f10508c : 0;
            if (this.f1115i.c(str) && i10 > 0 && b()) {
                this.f1118l.invoke(Integer.valueOf(i10));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0070  */
    /* JADX WARN: Code duplicated, block: B:27:0x0074  */
    /* JADX WARN: Code duplicated, block: B:30:0x0091  */
    /* JADX WARN: Code duplicated, block: B:31:0x0099  */
    public final void e(final String str, String str2, final Handler handler) {
        String str3;
        String str4;
        String strT;
        g gVarM;
        final int i10;
        float width;
        f.f(handler, fd.b.t("CWEkbixhI2RcZXI=", "KwR2t8ng"));
        this.f1113g = handler;
        if (str == null || str2 == null) {
            return;
        }
        fd.b.t("FGkCZSthN2U=", "aQ4Sd0Jb");
        int iC = e0.d.a.c(str2);
        if (iC == 1) {
            str3 = "AmRm";
            str4 = "2gV7EjDS";
        } else if (iC == 2) {
            str3 = "BW8cZA==";
            str4 = "PPepJHai";
        } else if (iC == 3) {
            str3 = "AXguZWw=";
            str4 = "3ycoekR2";
        } else if (iC == 4) {
            str3 = "AnB0";
            str4 = "MEy5B9YT";
        } else {
            if (iC != 5) {
                if (iC != 7) {
                    strT = "";
                } else {
                    str3 = "AHRm";
                    str4 = "56uwbtGc";
                }
                DBDataRepo.a aVar = DBDataRepo.f1654l;
                Context context = getContext();
                f.e(context, fd.b.t("EW8AdAB4dA==", "0WErx8tI"));
                gVarM = aVar.a(context).m(str);
                if (gVarM != null) {
                    i10 = gVarM.f10508c;
                } else {
                    i10 = 0;
                }
                setOnTouchListener(new b());
                final String str5 = strT;
                setOnClickListener(new View.OnClickListener() { // from class: n.f
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i11 = NaviLastPageView.f1107p;
                        String strT2 = fd.b.t("Vm0PaQtIO240bB1y", "ajViaetd");
                        Handler handler2 = handler;
                        kotlin.jvm.internal.f.f(handler2, strT2);
                        String strT3 = fd.b.t("BmgHc0Ew", "e5U2zaml");
                        NaviLastPageView naviLastPageView = this;
                        kotlin.jvm.internal.f.f(naviLastPageView, strT3);
                        String strT4 = fd.b.t("QGYkbAFUNHBl", "hAdQTjp3");
                        String str6 = str5;
                        kotlin.jvm.internal.f.f(str6, strT4);
                        handler2.removeCallbacks(naviLastPageView.f1121o);
                        naviLastPageView.c();
                        naviLastPageView.f1115i.f(str);
                        String strT5 = fd.b.t("FHIodg1ldw==", "XIGFgMoz");
                        String strConcat = fd.b.t("BGkLdzpsO3MkXxtsOmMDXw==", "DBJICaz6").concat(str6);
                        fd.b.t("B28jdAFuOVRJcGU=", "VNAPRLEl");
                        kotlin.jvm.internal.f.f(strConcat, fd.b.t("G3QLbSxk", "LJW00fLs"));
                        a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, strT5, strConcat);
                        naviLastPageView.f1119m.invoke(Integer.valueOf(i10), Boolean.TRUE);
                    }
                });
                setVisibility(4);
                if (this.d) {
                    width = 0 - getWidth();
                } else {
                    width = getWidth();
                }
                setTranslationX(width);
                post(new defpackage.b(this, 3));
                String strT2 = fd.b.t("FHIodg1ldw==", "ADrEgWWb");
                String strConcat = fd.b.t("BGkLdzpsO3MkXwtoPHdf", "NZSF3FUF").concat(strT);
                fd.b.t("B28jdAFuOVRJcGU=", "VNAPRLEl");
                f.f(strConcat, fd.b.t("G3QLbSxk", "LJW00fLs"));
                i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, strT2, strConcat);
                handler.postDelayed(this.f1121o, this.f1110c);
            }
            str3 = "EHh0";
            str4 = "RAcR2BTG";
        }
        strT = fd.b.t(str3, str4);
        DBDataRepo.a aVar2 = DBDataRepo.f1654l;
        Context context2 = getContext();
        f.e(context2, fd.b.t("EW8AdAB4dA==", "0WErx8tI"));
        gVarM = aVar2.a(context2).m(str);
        if (gVarM != null) {
            i10 = gVarM.f10508c;
        } else {
            i10 = 0;
        }
        setOnTouchListener(new b());
        final String str6 = strT;
        setOnClickListener(new View.OnClickListener() { // from class: n.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i11 = NaviLastPageView.f1107p;
                String strT3 = fd.b.t("Vm0PaQtIO240bB1y", "ajViaetd");
                Handler handler2 = handler;
                kotlin.jvm.internal.f.f(handler2, strT3);
                String strT4 = fd.b.t("BmgHc0Ew", "e5U2zaml");
                NaviLastPageView naviLastPageView = this;
                kotlin.jvm.internal.f.f(naviLastPageView, strT4);
                String strT5 = fd.b.t("QGYkbAFUNHBl", "hAdQTjp3");
                String str7 = str6;
                kotlin.jvm.internal.f.f(str7, strT5);
                handler2.removeCallbacks(naviLastPageView.f1121o);
                naviLastPageView.c();
                naviLastPageView.f1115i.f(str);
                String strT6 = fd.b.t("FHIodg1ldw==", "XIGFgMoz");
                String strConcat2 = fd.b.t("BGkLdzpsO3MkXxtsOmMDXw==", "DBJICaz6").concat(str7);
                fd.b.t("B28jdAFuOVRJcGU=", "VNAPRLEl");
                kotlin.jvm.internal.f.f(strConcat2, fd.b.t("G3QLbSxk", "LJW00fLs"));
                a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, strT6, strConcat2);
                naviLastPageView.f1119m.invoke(Integer.valueOf(i10), Boolean.TRUE);
            }
        });
        setVisibility(4);
        if (this.d) {
            width = 0 - getWidth();
        } else {
            width = getWidth();
        }
        setTranslationX(width);
        post(new defpackage.b(this, 3));
        String strT3 = fd.b.t("FHIodg1ldw==", "ADrEgWWb");
        String strConcat2 = fd.b.t("BGkLdzpsO3MkXwtoPHdf", "NZSF3FUF").concat(strT);
        fd.b.t("B28jdAFuOVRJcGU=", "VNAPRLEl");
        f.f(strConcat2, fd.b.t("G3QLbSxk", "LJW00fLs"));
        i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, strT3, strConcat2);
        handler.postDelayed(this.f1121o, this.f1110c);
    }

    public final lh.a<d> getCanShowNaviView() {
        return this.f1120n;
    }

    public final l<Integer, d> getMayAutoNavigate() {
        return this.f1118l;
    }

    public final p<Integer, Boolean, d> getOnNavigate() {
        return this.f1119m;
    }

    public final void setArrowImage(boolean z10) {
        this.f1112f.setImageResource(z10 ? R.drawable.ic_navi_arrow_right : R.drawable.ic_navi_arrow_down);
    }

    public final void setCanShowNaviView(lh.a<d> aVar) {
        f.f(aVar, fd.b.t("bHMXdBo/Pg==", "p9Pr7Fns"));
        this.f1120n = aVar;
    }

    public final void setIsPdf(boolean z10) {
        this.f1111e = z10;
    }

    public final void setMayAutoNavigate(l<? super Integer, d> lVar) {
        f.f(lVar, fd.b.t("BXMcdH0/Pg==", "Cd9yPgG2"));
        this.f1118l = lVar;
    }

    public final void setOnNavigate(p<? super Integer, ? super Boolean, d> pVar) {
        f.f(pVar, fd.b.t("UHMydGU/Pg==", "ZKlWHvQz"));
        this.f1119m = pVar;
    }

    public final void setRtl(boolean z10) {
        this.d = z10;
    }
}
