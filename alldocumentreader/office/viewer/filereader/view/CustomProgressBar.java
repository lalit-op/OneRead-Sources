package alldocumentreader.office.viewer.filereader.view;

import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.viewer.pdf.PdfEditActivity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import fd.b;

/* JADX INFO: loaded from: classes.dex */
public class CustomProgressBar extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f1060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1061b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1062c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1063e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a f1064f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Path f1065g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Path f1066h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RectF f1067i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f1068j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f1069k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f1070l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f1071m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f1072n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f1073o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f1074p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f1075q;

    public interface a {
    }

    public CustomProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1065g = new Path();
        this.f1066h = new Path();
        this.f1067i = new RectF();
        this.f1073o = -1;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, rb.a.d, 0, 0);
        try {
            this.f1061b = typedArrayObtainStyledAttributes.getColor(3, -65536);
            this.f1062c = typedArrayObtainStyledAttributes.getColor(2, -7829368);
            this.d = typedArrayObtainStyledAttributes.getInt(1, 0);
            this.f1063e = typedArrayObtainStyledAttributes.getInt(0, 100);
            typedArrayObtainStyledAttributes.recycle();
            Paint paint = new Paint(1);
            this.f1060a = paint;
            paint.setStyle(Paint.Style.FILL);
            paint.setDither(true);
            this.f1069k = getResources().getDimensionPixelSize(R.dimen.cm_dp_1);
            this.f1070l = getResources().getDimensionPixelSize(R.dimen.cm_dp_2);
            this.f1071m = getResources().getDimensionPixelSize(R.dimen.cm_dp_6);
            this.f1068j = getResources().getDimensionPixelSize(R.dimen.cm_dp_16);
            this.f1072n = Color.parseColor(b.t("UUYrMFUwMA==", "7uqPZaB9"));
            this.f1074p = getResources().getDimensionPixelSize(R.dimen.cm_dp_2);
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f10;
        int i10;
        super.onDraw(canvas);
        int measuredHeight = (int) (getMeasuredHeight() / 2.0f);
        int i11 = this.f1068j;
        int measuredWidth = i11 / 2;
        int measuredWidth2 = getMeasuredWidth() - (i11 / 2);
        int measuredWidth3 = (int) (((this.d / this.f1063e) * (getMeasuredWidth() - i11)) + measuredWidth);
        float f11 = measuredWidth3 - measuredWidth;
        float measuredWidth4 = (getMeasuredWidth() - i11) - f11;
        int i12 = this.f1069k;
        int i13 = this.f1071m;
        float measuredWidth5 = (((i13 / 2.0f) * f11) + ((i12 * measuredWidth4) * 1.0f)) / (getMeasuredWidth() - i11);
        if (getResources().getConfiguration().getLayoutDirection() == 1) {
            measuredWidth = getMeasuredWidth() - (i11 / 2);
            measuredWidth2 = i11 / 2;
            measuredWidth3 = (int) (((1.0f - (this.d / this.f1063e)) * (getMeasuredWidth() - i11)) + measuredWidth2);
        }
        Paint paint = this.f1060a;
        paint.setColor(this.f1062c);
        Path path = this.f1065g;
        path.reset();
        int layoutDirection = getResources().getConfiguration().getLayoutDirection();
        int i14 = this.f1070l;
        if (layoutDirection == 1) {
            float f12 = measuredWidth;
            path.moveTo(f12, measuredHeight - i12);
            float f13 = measuredHeight;
            path.quadTo(measuredWidth + i12, f13, f12, measuredHeight + i12);
            path.lineTo(measuredWidth2 + i12, (i13 / 2.0f) + f13);
            float f14 = measuredWidth2;
            path.quadTo(f14, (i13 / 2.0f) + f13, f14, ((i13 / 2.0f) + f13) - i14);
            path.lineTo(f14, (f13 - (i13 / 2.0f)) + i14);
            path.quadTo(f14, f13 - (i13 / 2.0f), measuredWidth2 + i14, f13 - (i13 / 2.0f));
        } else {
            float f15 = measuredWidth;
            path.moveTo(f15, measuredHeight - i12);
            float f16 = measuredHeight;
            path.quadTo(measuredWidth - i12, f16, f15, measuredHeight + i12);
            path.lineTo(measuredWidth2 - i12, (i13 / 2.0f) + f16);
            float f17 = measuredWidth2;
            path.quadTo(f17, (i13 / 2.0f) + f16, f17, ((i13 / 2.0f) + f16) - i14);
            path.lineTo(f17, (f16 - (i13 / 2.0f)) + i14);
            path.quadTo(f17, f16 - (i13 / 2.0f), measuredWidth2 - i14, f16 - (i13 / 2.0f));
        }
        path.close();
        canvas.drawPath(path, paint);
        paint.setColor(this.f1061b);
        Path path2 = this.f1066h;
        path2.reset();
        if (getResources().getConfiguration().getLayoutDirection() == 1) {
            f10 = measuredWidth;
            path2.moveTo(f10, measuredHeight - i12);
            i10 = measuredWidth + i12;
        } else {
            f10 = measuredWidth;
            path2.moveTo(f10, measuredHeight - i12);
            i10 = measuredWidth - i12;
        }
        float f18 = measuredHeight;
        path2.quadTo(i10, f18, f10, i12 + measuredHeight);
        float f19 = measuredWidth3;
        path2.lineTo(f19, f18 + measuredWidth5);
        path2.lineTo(f19, f18 - measuredWidth5);
        path2.close();
        canvas.drawPath(path2, paint);
        paint.setColor(this.f1072n);
        float f20 = measuredWidth3;
        float f21 = measuredHeight;
        canvas.drawCircle(f20, f21, i11 / 2.0f, paint);
        paint.setColor(this.f1073o);
        RectF rectF = this.f1067i;
        int i15 = this.f1074p;
        rectF.set((f20 - (i11 / 2.0f)) + i15, (f21 - (i11 / 2.0f)) + i15, ((i11 / 2.0f) + f20) - i15, ((i11 / 2.0f) + f21) - i15);
        canvas.drawArc(rectF, 0.0f, 360.0f, true, paint);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0056  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        ViewGroup viewGroup;
        int x = (int) motionEvent.getX();
        int i10 = this.f1068j;
        int i11 = i10 / 2;
        int width = getWidth() - i10;
        boolean z10 = getResources().getConfiguration().getLayoutDirection() == 1;
        int action = motionEvent.getAction();
        if (action == 0) {
            int i12 = x - i11;
            if (i12 < 0) {
                i12 = 0;
            }
            if (i12 > width) {
                i12 = width;
            }
            float f10 = i12 / width;
            int i13 = z10 ? (int) ((1.0f - f10) * this.f1063e) : (int) (f10 * this.f1063e);
            a aVar2 = this.f1064f;
            if (aVar2 != null) {
                PdfEditActivity pdfEditActivity = PdfEditActivity.this;
                ViewGroup viewGroup2 = pdfEditActivity.L1;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(0);
                }
                pdfEditActivity.W1 = (int) uh.a.C0207a.f16784a.f16783b;
            }
            setProgress(i13);
            this.f1075q = true;
        } else if (action == 1) {
            this.f1075q = false;
            aVar = this.f1064f;
            if (aVar != null && (viewGroup = PdfEditActivity.this.L1) != null) {
                viewGroup.setVisibility(8);
            }
        } else if (action != 2) {
            if (action == 3) {
                this.f1075q = false;
                aVar = this.f1064f;
                if (aVar != null) {
                    viewGroup.setVisibility(8);
                }
            }
        } else if (this.f1075q) {
            int i14 = x - i11;
            int i15 = i14 >= 0 ? i14 : 0;
            if (i15 > width) {
                i15 = width;
            }
            float f11 = i15 / width;
            setProgress(z10 ? (int) ((1.0f - f11) * this.f1063e) : (int) (f11 * this.f1063e));
        }
        return true;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        this.f1062c = i10;
    }

    public void setMaxProgress(int i10) {
        this.f1063e = i10;
    }

    public void setProgress(int i10) {
        this.d = i10;
        a aVar = this.f1064f;
        if (aVar != null) {
            PdfEditActivity.k kVar = (PdfEditActivity.k) aVar;
            kVar.getClass();
            if (i10 <= 0) {
                i10 = 1;
            }
            PdfEditActivity pdfEditActivity = PdfEditActivity.this;
            TextView textView = pdfEditActivity.P1;
            if (textView != null) {
                textView.setText(i10 + "");
            }
            int iA = (int) a.a.a(i10, 1.0f, 100.0f, kVar.f1334a);
            pdfEditActivity.W1 = iA;
            uh.a.C0207a.f16784a.f16783b = iA;
            View view = pdfEditActivity.M1;
            if (view != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
                int i11 = pdfEditActivity.W1;
                layoutParams.width = i11;
                layoutParams.height = i11;
                layoutParams.gravity = 17;
                pdfEditActivity.M1.setLayoutParams(layoutParams);
            }
        }
        invalidate();
    }

    public void setProgressChangeListener(a aVar) {
        this.f1064f = aVar;
    }

    public void setProgressColor(int i10) {
        this.f1061b = i10;
    }
}
