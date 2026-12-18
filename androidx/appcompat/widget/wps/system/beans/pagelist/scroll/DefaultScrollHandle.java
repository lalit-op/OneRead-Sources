package androidx.appcompat.widget.wps.system.beans.pagelist.scroll;

import a3.b;
import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.utils.d;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public class DefaultScrollHandle extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2820b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f2821c;
    public final TextView d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f2822e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f2823f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public b f2824g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f2825h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Handler f2826i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a f2827j;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            DefaultScrollHandle.this.setVisibility(4);
        }
    }

    public DefaultScrollHandle(Context context) {
        super(context);
        this.f2819a = 65;
        this.f2820b = 40;
        this.f2821c = 0.0f;
        this.f2826i = new Handler();
        this.f2827j = new a();
        this.f2822e = context;
        this.f2823f = false;
        this.f2819a = (int) TypedValue.applyDimension(1, 48, context.getResources().getDisplayMetrics());
        this.f2820b = (int) TypedValue.applyDimension(1, 34, context.getResources().getDisplayMetrics());
        int iApplyDimension = (int) TypedValue.applyDimension(2, 15, context.getResources().getDisplayMetrics());
        this.d = new TextView(context);
        setVisibility(4);
        setTextColor(-1);
        setTextSize(iApplyDimension);
        setAlpha(0.9f);
    }

    private void setPosition(float f10) {
        float x;
        float width;
        int width2;
        if (Float.isInfinite(f10) || Float.isNaN(f10)) {
            return;
        }
        float height = this.f2824g.h() ? this.f2824g.getHeight() : this.f2824g.getWidth();
        float f11 = f10 - this.f2821c;
        if (f11 < 0.0f) {
            f11 = 0.0f;
        } else {
            float f12 = height - this.f2820b;
            if (f11 > f12) {
                f11 = f12;
            }
        }
        if (this.f2824g.h()) {
            setY(f11);
        } else {
            setX(f11);
        }
        if (this.f2824g.h()) {
            x = getY();
            width = getHeight();
            width2 = this.f2824g.getHeight();
        } else {
            x = getX();
            width = getWidth();
            width2 = this.f2824g.getWidth();
        }
        this.f2821c = ((x + this.f2821c) / width2) * width;
        invalidate();
        setVisibility(0);
        this.f2826i.postDelayed(this.f2827j, 1000L);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x004d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float rawX;
        float x;
        b bVar;
        float f10;
        int width;
        b bVar2 = this.f2824g;
        if (!(bVar2 != null && bVar2.getPageCount() > 1)) {
            return super.onTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        a aVar = this.f2827j;
        Handler handler = this.f2826i;
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        if (action != 5) {
                            if (action != 6) {
                                return super.onTouchEvent(motionEvent);
                            }
                        }
                        this.f2824g.e();
                        handler.removeCallbacks(aVar);
                        if (this.f2824g.h()) {
                            rawX = motionEvent.getRawY();
                            x = getY();
                        } else {
                            rawX = motionEvent.getRawX();
                            x = getX();
                        }
                        this.f2825h = rawX - x;
                    }
                }
            }
            handler.postDelayed(aVar, 1000L);
            this.f2824g.f();
            return true;
        }
        this.f2824g.e();
        handler.removeCallbacks(aVar);
        if (this.f2824g.h()) {
            rawX = motionEvent.getRawY();
            x = getY();
        } else {
            rawX = motionEvent.getRawX();
            x = getX();
        }
        this.f2825h = rawX - x;
        if (this.f2824g.h()) {
            setPosition((motionEvent.getRawY() - this.f2825h) + this.f2821c);
            bVar = this.f2824g;
            f10 = this.f2821c;
            width = getHeight();
        } else {
            setPosition((motionEvent.getRawX() - this.f2825h) + this.f2821c);
            bVar = this.f2824g;
            f10 = this.f2821c;
            width = getWidth();
        }
        bVar.g(f10 / width);
        return true;
    }

    public void setPageNum(int i10) {
        String strB = d.b(" ", i10);
        TextView textView = this.d;
        if (textView.getText().equals(strB)) {
            return;
        }
        textView.setText(strB);
    }

    public void setScroll(float f10) {
        if (getVisibility() == 0) {
            this.f2826i.removeCallbacks(this.f2827j);
        } else {
            setVisibility(0);
        }
        b bVar = this.f2824g;
        if (bVar != null) {
            setPosition((bVar.h() ? this.f2824g.getHeight() : this.f2824g.getWidth()) * f10);
        }
    }

    public void setTextColor(int i10) {
        this.d.setTextColor(i10);
    }

    public void setTextSize(int i10) {
        TextView textView = this.d;
        textView.setTextSize(0, i10);
        textView.setTypeface(Typeface.defaultFromStyle(1));
    }

    public void setupLayout(b bVar) {
        Drawable drawableB;
        int i10;
        boolean zH = bVar.h();
        boolean z10 = this.f2823f;
        int i11 = this.f2819a;
        int i12 = this.f2820b;
        Context context = this.f2822e;
        if (zH) {
            Object obj = androidx.core.content.a.f3557a;
            if (z10) {
                drawableB = androidx.core.content.a.c.b(context, R.drawable.default_scroll_handle_left);
                i10 = 9;
            } else {
                drawableB = androidx.core.content.a.c.b(context, R.drawable.default_scroll_handle_right);
                i10 = 11;
            }
        } else {
            Object obj2 = androidx.core.content.a.f3557a;
            if (z10) {
                drawableB = androidx.core.content.a.c.b(context, R.drawable.default_scroll_handle_top);
                i10 = 10;
            } else {
                drawableB = androidx.core.content.a.c.b(context, R.drawable.default_scroll_handle_bottom);
                i10 = 12;
            }
            i12 = i11;
            i11 = i12;
        }
        setBackground(drawableB);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13, -1);
        addView(this.d, layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(i11, i12);
        layoutParams2.setMargins(0, 0, 0, 0);
        layoutParams2.addRule(i10);
        bVar.addView(this, layoutParams2);
        this.f2824g = bVar;
    }
}
