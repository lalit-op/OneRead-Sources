package alldocumentreader.office.viewer.filereader.viewer.wps.scroll;

import a.c;
import a.d;
import a.h;
import a3.b;
import alldocumentreader.office.viewer.filereader.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.animation.RotateAnimation;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.wps.system.beans.pagelist.APageListView;
import h.j;
import kotlin.jvm.internal.f;
import u.a;

/* JADX INFO: loaded from: classes.dex */
public class WPSScrollHandle extends RelativeLayout {
    public static long F = 100;
    public static final /* synthetic */ int G = 0;
    public int A;
    public boolean B;
    public final c C;
    public boolean D;
    public RotateAnimation E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1488c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f1489e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f1490f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ProgressBar f1491g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Context f1492h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f1493i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public b f1494j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f1495k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Handler f1496l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final h f1497m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public a f1498n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public u.b f1499o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f1500p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f1501q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f1502r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f1503s;
    public boolean t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f1504u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f1505v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f1506w;
    public int x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public APageListView f1507y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f1508z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WPSScrollHandle(Context context) {
        super(context);
        f.f(context, "context");
        int i10 = Build.VERSION.SDK_INT;
        Configuration configuration = context.getResources().getConfiguration();
        boolean z10 = TextUtils.getLayoutDirectionFromLocale(i10 >= 24 ? configuration.getLocales().get(0) : configuration.locale) == 1;
        this.f1489e = 0.0f;
        this.f1496l = new Handler();
        this.f1497m = new h(this, 8);
        this.f1500p = 0L;
        this.f1501q = 0.0f;
        this.f1502r = 0.0f;
        this.f1503s = false;
        this.t = false;
        this.f1504u = false;
        this.f1505v = 0.0f;
        this.f1506w = false;
        this.x = 0;
        this.B = false;
        this.C = new c(this, 11);
        this.f1492h = context;
        this.f1493i = z10;
        a(context, 42);
        this.f1486a = a(context, 29);
        this.d = a(context, 16);
        this.f1488c = a(context, 16);
        this.f1487b = a(context, 8);
        int iApplyDimension = (int) TypedValue.applyDimension(2, 13, context.getResources().getDisplayMetrics());
        this.f1490f = new TextView(context);
        this.f1491g = new ProgressBar(context);
        setVisibility(4);
        setTextColor(-1);
        setTextSize(iApplyDimension);
        setAlpha(0.9f);
        F = a(context, 20);
    }

    public static int a(Context context, int i10) {
        return (int) TypedValue.applyDimension(1, i10, context.getResources().getDisplayMetrics());
    }

    private void setPosition(float f10) {
        float x;
        float width;
        int width2;
        boolean zIsInfinite = Float.isInfinite(f10);
        h hVar = this.f1497m;
        Handler handler = this.f1496l;
        if (zIsInfinite || Float.isNaN(f10) || !this.f1494j.h()) {
            if (this.f1494j.h()) {
                return;
            }
            b();
            handler.postDelayed(hVar, 2000L);
            return;
        }
        int height = this.f1494j.h() ? this.f1494j.getHeight() : this.f1494j.getWidth();
        float f11 = f10 - this.f1489e;
        float f12 = height - this.f1486a;
        if (f11 < 0.0f) {
            f11 = 0.0f;
        } else if (f11 > f12) {
            f11 = f12;
        }
        float f13 = f11 / f12;
        int i10 = this.f1487b;
        float f14 = i10 * 2;
        float f15 = i10;
        float f16 = ((f12 - f14) * f13) + f15;
        this.f1508z = f13;
        if (this.f1494j.h()) {
            setY(f16);
        } else {
            setX(f16);
        }
        if (this.B) {
            this.B = false;
            ProgressBar progressBar = this.f1491g;
            progressBar.clearAnimation();
            progressBar.setVisibility(4);
            this.f1490f.setVisibility(0);
        }
        if (this.f1494j.h()) {
            x = getY();
            width = getHeight();
            width2 = this.f1494j.getHeight();
        } else {
            x = getX();
            width = getWidth();
            width2 = this.f1494j.getWidth();
        }
        this.f1489e = (((x - f15) + this.f1489e) / (width2 - f14)) * width;
        invalidate();
        b();
        handler.postDelayed(hVar, 2000L);
    }

    @SuppressLint({"SetTextI18n"})
    public final void b() {
        String strT;
        TextView textView = this.f1490f;
        if (TextUtils.isEmpty(textView.getText())) {
            b bVar = this.f1494j;
            if (bVar == null) {
                strT = fd.b.t("MQ==", "2RXxTZfY");
            } else if (bVar.h()) {
                strT = String.valueOf(1);
            } else {
                strT = fd.b.t("Qy8=", "uySVFgZt") + this.f1494j.getPageCount();
            }
            textView.setText(strT);
        }
        b bVar2 = this.f1494j;
        if (bVar2 == null || bVar2.a() || this.f1494j.getPageCount() <= 0) {
            return;
        }
        setVisibility(0);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        post(new defpackage.a(this, 9));
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fd  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float rawX;
        float x;
        b bVar = this.f1494j;
        if (!(bVar != null && bVar.getPageCount() > 1)) {
            return super.onTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        Handler handler = this.f1496l;
        if (action == 0) {
            this.f1500p = System.currentTimeMillis();
            this.f1503s = false;
            this.f1501q = motionEvent.getRawX();
            this.f1502r = motionEvent.getRawY();
        } else if (action == 1) {
            if (!this.f1503s && Math.abs(motionEvent.getRawX() - this.f1501q) < F && Math.abs(motionEvent.getRawY() - this.f1502r) < F) {
                a aVar = this.f1498n;
                if (aVar != null) {
                    aVar.n(false);
                }
                return true;
            }
            this.f1507y.setCurrentIndex((int) (this.f1508z * (this.x - 1)));
            if (this.f1508z > 0.93d) {
                handler.postDelayed(this.C, 500L);
                RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
                this.E = rotateAnimation;
                rotateAnimation.setDuration(500L);
                this.E.setRepeatCount(-1);
                this.E.setRepeatMode(1);
                ProgressBar progressBar = this.f1491g;
                progressBar.startAnimation(this.E);
                progressBar.setVisibility(0);
                this.f1490f.setVisibility(4);
                handler.postDelayed(new d(this, 8), 3000L);
            }
        }
        int action2 = motionEvent.getAction();
        if (action2 != 0) {
            if (action2 != 1) {
                if (action2 != 2) {
                    if (action2 != 3) {
                        if (action2 != 5) {
                            if (action2 != 6) {
                                return super.onTouchEvent(motionEvent);
                            }
                        }
                        this.f1494j.e();
                        handler.removeCallbacks(this.f1497m);
                        if (this.f1494j.h()) {
                            rawX = motionEvent.getRawY();
                            x = getY();
                        } else {
                            rawX = motionEvent.getRawX();
                            x = getX();
                        }
                        this.f1495k = rawX - x;
                    }
                }
            }
            this.f1494j.f();
            return true;
        }
        this.f1494j.e();
        handler.removeCallbacks(this.f1497m);
        if (this.f1494j.h()) {
            rawX = motionEvent.getRawY();
            x = getY();
        } else {
            rawX = motionEvent.getRawX();
            x = getX();
        }
        this.f1495k = rawX - x;
        if (System.currentTimeMillis() - this.f1500p > 300) {
            this.f1503s = true;
            if (this.f1494j.h()) {
                setPosition((motionEvent.getRawY() - this.f1495k) + this.f1489e);
                this.f1494j.g(this.f1489e / getHeight());
                u.b bVar2 = this.f1499o;
                if (bVar2 != null) {
                    bVar2.s();
                }
                this.f1507y.setCurrentIndex((int) (this.f1508z * (this.x - 1)));
                this.f1504u = true;
            }
        }
        return true;
    }

    public void setIgnoreThisScroll(boolean z10) {
        this.f1504u = z10;
    }

    public void setIsFullScreen(boolean z10) {
        this.t = z10;
        try {
            if (z10) {
                this.f1496l.postDelayed(this.f1497m, 2000L);
            } else {
                b bVar = this.f1494j;
                if (bVar != null && !bVar.a()) {
                    b();
                }
            }
            requestLayout();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public void setIsOnePageCanShow(boolean z10) {
    }

    public void setListView(APageListView aPageListView) {
        this.f1507y = aPageListView;
    }

    public void setMayNavigateOtherPage(boolean z10) {
        this.D = z10;
    }

    public void setPageCount(int i10) {
        this.x = i10;
    }

    @SuppressLint({"SetTextI18n"})
    public void setPageNum(int i10) {
        b bVar;
        String strValueOf;
        Context context = this.f1492h;
        try {
            this.A = i10;
            b bVar2 = this.f1494j;
            if (bVar2 != null) {
                if (bVar2.h()) {
                    strValueOf = String.valueOf(i10);
                } else {
                    strValueOf = i10 + fd.b.t("Lw==", "COggxsmj") + this.f1494j.getPageCount();
                }
                TextView textView = this.f1490f;
                if (textView.getText() == null || textView.getText().length() != strValueOf.length()) {
                    textView.setText(strValueOf);
                    textView.post(new j(this, 8));
                } else {
                    textView.setText(strValueOf);
                }
            }
            if (!(context instanceof Activity) || i10 == 0 || this.f1506w || (bVar = this.f1494j) == null) {
                return;
            }
            if ((bVar.h() && this.D) || this.f1494j.a()) {
                return;
            }
            this.f1494j.h();
            a0.a.F((Activity) context, this, null);
            this.f1506w = true;
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public void setPageNumViewClickListener(a aVar) {
        this.f1498n = aVar;
    }

    public void setPageNumViewScrollListener(u.b bVar) {
        this.f1499o = bVar;
    }

    public void setScroll(float f10) {
        if (Float.isInfinite(f10) || Float.isNaN(f10) || System.currentTimeMillis() - this.f1500p < 200 || System.currentTimeMillis() - 0 < 200) {
            return;
        }
        Handler handler = this.f1496l;
        h hVar = this.f1497m;
        handler.removeCallbacks(hVar);
        b bVar = this.f1494j;
        if (bVar == null || this.f1504u) {
            handler.postDelayed(hVar, 2000L);
        } else {
            setPosition((bVar.h() ? this.f1494j.getHeight() : this.f1494j.getWidth()) * f10);
        }
        this.f1504u = false;
        this.f1505v = f10;
    }

    public void setTextColor(int i10) {
        this.f1490f.setTextColor(i10);
    }

    public void setTextContent(String str) {
        this.f1490f.setText(str);
    }

    public void setTextSize(int i10) {
        TextView textView = this.f1490f;
        textView.setTextSize(0, i10);
        textView.setTypeface(Typeface.defaultFromStyle(1));
    }

    public void setupLayout(b bVar) {
        Drawable drawableB;
        RelativeLayout.LayoutParams layoutParams;
        boolean zH = bVar.h();
        int i10 = 11;
        boolean z10 = this.f1493i;
        Context context = this.f1492h;
        if (zH) {
            Object obj = androidx.core.content.a.f3557a;
            if (z10) {
                drawableB = androidx.core.content.a.c.b(context, R.drawable.default_scroll_handle_left);
                i10 = 9;
            } else {
                drawableB = androidx.core.content.a.c.b(context, R.drawable.default_scroll_handle_right);
            }
            layoutParams = new RelativeLayout.LayoutParams(-2, a(context, 30));
            layoutParams.addRule(i10);
            layoutParams.setMargins(0, 0, 0, 0);
        } else {
            Object obj2 = androidx.core.content.a.f3557a;
            drawableB = androidx.core.content.a.c.b(context, R.drawable.bg_viewer_scroll_handle_page_by_page_mode);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, a(context, 30));
            if (z10) {
                layoutParams2.addRule(11);
                layoutParams2.addRule(12);
                layoutParams2.setMargins(0, 0, a(context, 16), a(context, 14));
            } else {
                layoutParams2.addRule(9);
                layoutParams2.addRule(12);
                layoutParams2.setMargins(a(context, 16), 0, 0, a(context, 14));
            }
            layoutParams = layoutParams2;
        }
        setBackground(drawableB);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams3.addRule(13, -1);
        TextView textView = this.f1490f;
        textView.setPadding(a(context, 8), 0, a(context, 8), 0);
        textView.setGravity(17);
        textView.setTypeface(Typeface.defaultFromStyle(1));
        textView.setMaxLines(1);
        textView.setMinWidth(a(context, 44));
        addView(textView, layoutParams3);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(this.f1488c, this.d);
        layoutParams4.addRule(13, -1);
        Drawable drawableB2 = androidx.core.content.a.c.b(context, R.drawable.ic_wps_loading);
        ProgressBar progressBar = this.f1491g;
        progressBar.setIndeterminateDrawable(drawableB2);
        addView(progressBar, layoutParams4);
        progressBar.setVisibility(4);
        bVar.addView(this, layoutParams);
        this.f1494j = bVar;
        b();
    }
}
