package alldocumentreader.office.viewer.filereader.view;

import a.h;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import defpackage.b;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.f;
import kotlin.random.Random;

/* JADX INFO: loaded from: classes.dex */
public final class FakeLoadingProgressBar extends View {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f1076f = Color.parseColor("#3389909C");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f1077g = Color.parseColor("#F44831");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f1079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1080c;
    public long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f1081e;

    public interface a {
        void a(int i10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FakeLoadingProgressBar(Context context) {
        this(context, null);
        f.f(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FakeLoadingProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        f.f(context, "context");
    }

    public FakeLoadingProgressBar(Context context, AttributeSet attributeSet, int i10) {
        f.f(context, "context");
        new LinkedHashMap();
        super(context, attributeSet, i10);
        this.f1078a = 96;
        Paint paint = new Paint();
        this.f1079b = paint;
        this.d = 5000L;
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        System.currentTimeMillis();
        postDelayed(new b(this, 2), 200L);
    }

    public final void a() {
        if (this.f1080c > this.f1078a) {
            return;
        }
        Random.Default r0 = Random.Default;
        int iNextInt = r0.nextInt(100, 1500);
        int i10 = (int) (((iNextInt * 1.0f) / this.d) * 100);
        int i11 = i10 - 5;
        int i12 = i10 + 5;
        if (i11 < 0) {
            i11 = 0;
        }
        if (i12 < i11) {
            i12 = i11 + 1;
        }
        int iNextInt2 = this.f1080c + r0.nextInt(i11, i12);
        this.f1080c = iNextInt2;
        if (iNextInt2 < 5) {
            this.f1080c = 5;
        } else {
            int i13 = this.f1078a;
            if (iNextInt2 > i13) {
                this.f1080c = i13;
            }
        }
        a aVar = this.f1081e;
        if (aVar != null) {
            aVar.a(this.f1080c);
        }
        invalidate();
        postDelayed(new h(this, 4), iNextInt);
    }

    public final void b(int i10) {
        this.f1080c = i10;
        a aVar = this.f1081e;
        if (aVar != null) {
            aVar.a(i10);
        }
        System.currentTimeMillis();
        invalidate();
    }

    public final int getCurrentProgress() {
        return this.f1080c;
    }

    @Override // android.view.View
    @SuppressLint({"DrawAllocation"})
    public final void onDraw(Canvas canvas) {
        f.f(canvas, "canvas");
        super.onDraw(canvas);
        Paint paint = this.f1079b;
        paint.setColor(f1076f);
        canvas.drawRoundRect(new RectF(0.0f, 0.0f, getWidth(), getHeight()), getHeight() / 2.0f, getHeight() / 2.0f, paint);
        paint.setColor(f1077g);
        float width = (getWidth() * this.f1080c) / 100.0f;
        Context context = getContext();
        f.e(context, "context");
        int i10 = Build.VERSION.SDK_INT;
        Configuration configuration = context.getResources().getConfiguration();
        canvas.drawRoundRect(TextUtils.getLayoutDirectionFromLocale(i10 >= 24 ? configuration.getLocales().get(0) : configuration.locale) == 1 ? new RectF(getWidth() - width, 0.0f, getWidth(), getHeight()) : new RectF(0.0f, 0.0f, width, getHeight()), getHeight() / 2.0f, getHeight() / 2.0f, paint);
    }

    public final void setOnProgressListener(a listener) {
        f.f(listener, "listener");
        this.f1081e = listener;
    }

    public final void setPlanTime(long j10) {
        if (j10 > 0) {
            this.d = j10;
        }
    }

    public final void setStopMaxProgress(int i10) {
        this.f1078a = i10;
    }
}
