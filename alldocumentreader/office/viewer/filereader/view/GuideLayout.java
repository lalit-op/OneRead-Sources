package alldocumentreader.office.viewer.filereader.view;

import a.m;
import alldocumentreader.office.viewer.filereader.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.drojian.pdfedit.relation.ui.base.PdfSdPermissionActivity;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.f;
import n.e;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ViewConstructor"})
public final class GuideLayout extends FrameLayout {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f1083n = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Activity f1084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f1086c;
    public View d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1087e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f1088f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f1089g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Shape f1090h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f1091i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public e f1092j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1093k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1094l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1095m;

    public enum Shape {
        CIRCLE,
        RECTANGLE,
        OVAL,
        ROUND_RECTANGLE
    }

    public interface a {
        void a(GuideLayout guideLayout);
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1097a;

        static {
            int[] iArr = new int[Shape.values().length];
            iArr[Shape.CIRCLE.ordinal()] = 1;
            iArr[Shape.OVAL.ordinal()] = 2;
            iArr[Shape.ROUND_RECTANGLE.ordinal()] = 3;
            iArr[Shape.RECTANGLE.ordinal()] = 4;
            f1097a = iArr;
        }
    }

    public GuideLayout(Activity activity, a aVar) {
        f.f(activity, fd.b.t("E2MaaRNpLnk=", "e6BQ0JII"));
        new LinkedHashMap();
        super(activity);
        this.f1084a = activity;
        this.f1085b = R.layout.layout_page_num_horizontal;
        this.f1086c = aVar;
        Paint paint = new Paint();
        this.f1089g = paint;
        this.f1091i = -1308622848;
        paint.setAntiAlias(true);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        setLayerType(1, null);
        setWillNotDraw(false);
        setOnClickListener(new alldocumentreader.office.viewer.filereader.main.f(this, 14));
    }

    private final float getRadius() {
        View view = this.d;
        if (view == null) {
            return 0.0f;
        }
        return Math.max(view.getWidth() / 2.0f, view.getHeight() / 2.0f) + this.f1087e;
    }

    private final float getRound() {
        return this.f1088f;
    }

    public final void a() {
        try {
            e eVar = this.f1092j;
            if (eVar != null) {
                eVar.cancel();
            }
        } catch (Throwable th2) {
            fd.b.P(fd.b.t("FWwNbBJ0", "SI45uD4C"), th2);
        }
    }

    public final void b() {
        Activity activity = this.f1084a;
        try {
            if (getParent() != null) {
                ViewParent parent = getParent();
                if (parent == null) {
                    throw new NullPointerException(fd.b.t("CnUhbERjLG5ebzkgNmVqYwdzIiA2b1NuFm4fbgBsFSAQeT1lRGEjZEJvJGR6diNlES4AaSd3NHIWdXA=", "DoZhy2uy"));
                }
                ((ViewGroup) parent).removeView(this);
                a aVar = this.f1086c;
                if (aVar != null) {
                    aVar.a(this);
                }
            }
            this.f1095m = false;
            if (activity instanceof f8.a) {
                f8.a.L((f8.a) activity, 0);
                Window window = ((f8.a) activity).getWindow();
                if (window != null) {
                    window.setNavigationBarColor(0);
                }
            }
            if (activity instanceof PdfSdPermissionActivity) {
                PdfSdPermissionActivity.M((PdfSdPermissionActivity) activity, 0);
                Window window2 = ((PdfSdPermissionActivity) activity).getWindow();
                if (window2 != null) {
                    window2.setNavigationBarColor(0);
                }
            }
            m.z0(false, activity);
            a();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public final void c() {
        Activity activity = this.f1084a;
        FrameLayout frameLayout = (FrameLayout) activity.findViewById(android.R.id.content);
        if (frameLayout != null) {
            frameLayout.addView(this, new FrameLayout.LayoutParams(-1, -1));
        }
        this.f1095m = true;
        if (activity instanceof f8.a) {
            f8.a aVar = (f8.a) activity;
            f8.a.L(aVar, getContext().getResources().getColor(R.color.guide_bg));
            int color = getContext().getResources().getColor(R.color.guide_bg);
            Window window = aVar.getWindow();
            if (window != null) {
                window.setNavigationBarColor(color);
            }
        } else if (activity instanceof PdfSdPermissionActivity) {
            PdfSdPermissionActivity pdfSdPermissionActivity = (PdfSdPermissionActivity) activity;
            PdfSdPermissionActivity.M(pdfSdPermissionActivity, getContext().getResources().getColor(R.color.guide_bg));
            int color2 = getContext().getResources().getColor(R.color.guide_bg);
            Window window2 = pdfSdPermissionActivity.getWindow();
            if (window2 != null) {
                window2.setNavigationBarColor(color2);
            }
        }
        try {
            e eVar = this.f1092j;
            if (eVar != null) {
                eVar.cancel();
            }
            e eVar2 = new e(this);
            this.f1092j = eVar2;
            eVar2.start();
        } catch (Throwable th2) {
            fd.b.P(fd.b.t("FWwdbBJ0", "qK1d5v3i"), th2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        removeAllViews();
        int i10 = this.f1085b;
        if (i10 != 0) {
            addView(LayoutInflater.from(getContext()).inflate(i10, (ViewGroup) this, false), new RelativeLayout.LayoutParams(-1, -1));
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        RectF rectF;
        f.f(canvas, fd.b.t("LWEhdidz", "LuNOFAqs"));
        super.onDraw(canvas);
        canvas.drawColor(this.f1091i);
        View view = this.d;
        if (view == null) {
            return;
        }
        this.f1093k = view.getWidth();
        this.f1094l = view.getHeight();
        Activity activity = this.f1084a;
        FrameLayout frameLayout = (FrameLayout) activity.findViewById(android.R.id.content);
        if (frameLayout == null) {
            rectF = new RectF();
        } else {
            RectF rectF2 = new RectF();
            View decorView = activity.getWindow().getDecorView();
            f.e(decorView, fd.b.t("E2MaaRNpLnl+dxFuN28fLldlUW8xViRldw==", "KkVBKAKa"));
            Rect rect = new Rect();
            Rect rect2 = new Rect();
            if (f.a(view, frameLayout)) {
                view.getHitRect(rect);
            } else {
                View view2 = view;
                while (view2 != null && !f.a(view2, decorView) && !f.a(view2, frameLayout)) {
                    view2.getHitRect(rect2);
                    rect.left += rect2.left;
                    rect.top += rect2.top;
                    Object parent = view2.getParent();
                    view2 = parent instanceof View ? (View) parent : null;
                }
                rect.right = view.getMeasuredWidth() + rect.left;
                rect.bottom = view.getMeasuredHeight() + rect.top;
            }
            int i10 = rect.left;
            int i11 = this.f1087e;
            rectF2.left = i10 - i11;
            rectF2.top = rect.top - i11;
            rectF2.right = rect.right + i11;
            rectF2.bottom = rect.bottom + i11;
            rectF = rectF2;
        }
        Shape shape = this.f1090h;
        int i12 = shape == null ? -1 : b.f1097a[shape.ordinal()];
        Paint paint = this.f1089g;
        if (i12 == 1) {
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), getRadius(), paint);
            return;
        }
        if (i12 == 2) {
            canvas.drawOval(rectF, paint);
        } else if (i12 != 3) {
            canvas.drawRect(rectF, paint);
        } else {
            canvas.drawRoundRect(rectF, getRound(), getRound(), paint);
        }
    }

    public final void setPadding(int i10) {
        this.f1087e = i10;
    }

    public final void setRound(float f10) {
        this.f1088f = f10;
    }

    public final void setShowing(boolean z10) {
        this.f1095m = z10;
    }
}
