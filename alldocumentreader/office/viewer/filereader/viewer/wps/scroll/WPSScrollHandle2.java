package alldocumentreader.office.viewer.filereader.viewer.wps.scroll;

import a.h;
import a3.b;
import alldocumentreader.office.viewer.filereader.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.wps.system.beans.pagelist.APageListView;
import kotlin.jvm.internal.f;
import u.a;
import u.d;

/* JADX INFO: loaded from: classes.dex */
public class WPSScrollHandle2 extends RelativeLayout {
    public static long x = 100;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ int f1509y = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f1512c;
    public final AppCompatImageView d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f1513e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b f1514f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f1515g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Handler f1516h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final defpackage.b f1517i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public u.b f1518j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public d f1519k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f1520l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f1521m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f1522n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f1523o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f1524p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f1525q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f1526r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public APageListView f1527s;
    public float t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f1528u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f1529v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f1530w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WPSScrollHandle2(Context context) {
        super(context);
        f.f(context, "context");
        int i10 = Build.VERSION.SDK_INT;
        Configuration configuration = context.getResources().getConfiguration();
        TextUtils.getLayoutDirectionFromLocale(i10 >= 24 ? configuration.getLocales().get(0) : configuration.locale);
        this.f1512c = 0.0f;
        this.f1516h = new Handler();
        this.f1517i = new defpackage.b(this, 10);
        this.f1520l = 0L;
        this.f1521m = 0.0f;
        this.f1522n = 0.0f;
        this.f1523o = false;
        this.f1524p = false;
        this.f1525q = 0.0f;
        this.f1526r = 0;
        this.f1530w = false;
        this.f1513e = context;
        this.f1510a = a(context, 29);
        this.f1511b = a(context, 8);
        x = a(context, 20);
        this.d = new AppCompatImageView(context);
        setVisibility(4);
    }

    public static int a(Context context, int i10) {
        return (int) TypedValue.applyDimension(1, i10, context.getResources().getDisplayMetrics());
    }

    private void setPosition(float f10) {
        float x6;
        float width;
        int width2;
        boolean zIsInfinite = Float.isInfinite(f10);
        defpackage.b bVar = this.f1517i;
        Handler handler = this.f1516h;
        if (zIsInfinite || Float.isNaN(f10) || !this.f1514f.h()) {
            if (this.f1514f.h()) {
                return;
            }
            b();
            handler.postDelayed(bVar, 2000L);
            return;
        }
        int height = this.f1514f.h() ? this.f1514f.getHeight() : this.f1514f.getWidth();
        float f11 = f10 - this.f1512c;
        float f12 = height - this.f1510a;
        if (f11 < 0.0f) {
            f11 = 0.0f;
        } else if (f11 > f12) {
            f11 = f12;
        }
        float f13 = f11 / f12;
        int i10 = this.f1511b;
        float f14 = i10 * 2;
        float f15 = i10;
        float f16 = ((f12 - f14) * f13) + f15;
        this.t = f13;
        if (this.f1514f.h()) {
            setY(f16);
        }
        if (this.f1514f.h()) {
            x6 = getY();
            width = getHeight();
            width2 = this.f1514f.getHeight();
        } else {
            x6 = getX();
            width = getWidth();
            width2 = this.f1514f.getWidth();
        }
        this.f1512c = (((x6 - f15) + this.f1512c) / (width2 - f14)) * width;
        invalidate();
        b();
        handler.postDelayed(bVar, 2000L);
    }

    @SuppressLint({"SetTextI18n"})
    public final void b() {
        b bVar;
        if (this.f1530w || (bVar = this.f1514f) == null || bVar.a() || this.f1514f.getPageCount() <= 0) {
            return;
        }
        setVisibility(0);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        post(new h(this, 9));
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c5  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float rawX;
        float x6;
        b bVar = this.f1514f;
        boolean z10 = false;
        if (!(bVar != null && bVar.getPageCount() > 1)) {
            return super.onTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f1520l = System.currentTimeMillis();
            this.f1523o = false;
            this.f1521m = motionEvent.getRawX();
            this.f1522n = motionEvent.getRawY();
        } else if (action == 1) {
            if (!this.f1523o && Math.abs(motionEvent.getRawX() - this.f1521m) < x && Math.abs(motionEvent.getRawY() - this.f1522n) < x) {
                return true;
            }
            this.f1527s.setCurrentIndex((int) (this.t * (this.f1526r - 1)));
            if (this.f1529v && this.t > 0.95d) {
                setScroll((this.f1528u * 1.0f) / this.f1526r);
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
                        this.f1514f.e();
                        this.f1516h.removeCallbacks(this.f1517i);
                        if (this.f1514f.h()) {
                            rawX = motionEvent.getRawY();
                            x6 = getY();
                        } else {
                            rawX = motionEvent.getRawX();
                            x6 = getX();
                        }
                        this.f1515g = rawX - x6;
                    }
                }
            }
            this.f1514f.f();
            return true;
        }
        this.f1514f.e();
        this.f1516h.removeCallbacks(this.f1517i);
        if (this.f1514f.h()) {
            rawX = motionEvent.getRawY();
            x6 = getY();
        } else {
            rawX = motionEvent.getRawX();
            x6 = getX();
        }
        this.f1515g = rawX - x6;
        if (System.currentTimeMillis() - this.f1520l > 300) {
            this.f1523o = true;
        }
        float f10 = 20L;
        if (Math.abs(motionEvent.getRawX() - this.f1521m) < f10 && Math.abs(motionEvent.getRawY() - this.f1522n) < f10) {
            z10 = true;
        }
        if (!z10 && this.f1514f.h()) {
            setPosition((motionEvent.getRawY() - this.f1515g) + this.f1512c);
            this.f1514f.g(this.f1512c / getHeight());
            u.b bVar2 = this.f1518j;
            if (bVar2 != null) {
                bVar2.s();
            }
            this.f1527s.setCurrentIndex((int) (this.t * (this.f1526r - 1)));
            this.f1524p = true;
        }
        return true;
    }

    public void setForceHide(boolean z10) {
        this.f1530w = z10;
    }

    public void setIgnoreThisScroll(boolean z10) {
        this.f1524p = z10;
    }

    public void setIsFullScreen(boolean z10) {
        defpackage.b bVar = this.f1517i;
        try {
            if (z10) {
                Handler handler = this.f1516h;
                handler.removeCallbacks(bVar);
                handler.postDelayed(bVar, 2000L);
            } else {
                b bVar2 = this.f1514f;
                if (bVar2 != null && !bVar2.a()) {
                    b();
                }
            }
            requestLayout();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public void setListView(APageListView aPageListView) {
        this.f1527s = aPageListView;
    }

    public void setPageCount(int i10) {
        this.f1526r = i10;
    }

    @SuppressLint({"SetTextI18n"})
    public void setPageNum(int i10) {
        try {
            this.f1528u = i10;
            d dVar = this.f1519k;
            if (dVar != null) {
                dVar.a();
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public void setPageNumChangeListener(d dVar) {
        this.f1519k = dVar;
    }

    public void setPageNumViewClickListener(a aVar) {
    }

    public void setPageNumViewScrollListener(u.b bVar) {
        this.f1518j = bVar;
    }

    public void setScroll(float f10) {
        if (Float.isInfinite(f10) || Float.isNaN(f10) || System.currentTimeMillis() - this.f1520l < 200 || System.currentTimeMillis() - 0 < 200) {
            return;
        }
        Handler handler = this.f1516h;
        defpackage.b bVar = this.f1517i;
        handler.removeCallbacks(bVar);
        b bVar2 = this.f1514f;
        if (bVar2 == null || this.f1524p) {
            handler.postDelayed(bVar, 2000L);
        } else {
            setPosition((bVar2.h() ? this.f1514f.getHeight() : this.f1514f.getWidth()) * f10);
        }
        this.f1524p = false;
        this.f1525q = f10;
    }

    public void setupLayout(b bVar) {
        this.f1514f = bVar;
        if (bVar.h()) {
            Context context = this.f1513e;
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, a(context, 36));
            layoutParams.addRule(21);
            layoutParams.setMargins(0, 0, 0, 0);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -1);
            layoutParams2.addRule(13, -1);
            AppCompatImageView appCompatImageView = this.d;
            appCompatImageView.setImageResource(R.drawable.ic_slider_bar);
            appCompatImageView.setPadding(a(context, 8), 0, a(context, 8), 0);
            addView(appCompatImageView, layoutParams2);
            bVar.addView(this, layoutParams);
            b();
        }
    }
}
