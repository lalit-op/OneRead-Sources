package androidx.appcompat.widget.wps.system.beans.CalloutView;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.wps.system.g;
import java.util.ArrayList;
import java.util.List;
import y2.b;
import y2.c;
import y2.d;
import y2.e;

/* JADX INFO: loaded from: classes.dex */
public class CalloutView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f2763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f2764b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f2765c;
    public List<e> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public e f2766e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f2767f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2768g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2769h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public y2.a f2770i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public b f2771j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2772k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public d f2773l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Rect f2774m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Canvas f2775n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Bitmap f2776o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Paint f2777p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Paint f2778q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Path f2779r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Path f2780s;
    public List<Path> t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public List<Boolean> f2781u;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ArrayList arrayList = new ArrayList();
            CalloutView calloutView = CalloutView.this;
            calloutView.t = arrayList;
            calloutView.f2781u = new ArrayList();
            calloutView.f2776o = Bitmap.createBitmap(calloutView.getWidth(), calloutView.getHeight(), Bitmap.Config.ARGB_4444);
            calloutView.f2775n = new Canvas(calloutView.f2776o);
            calloutView.f2777p = new Paint();
            calloutView.f2778q = new Paint();
            calloutView.f2779r = new Path();
            calloutView.f2780s = new Path();
            calloutView.f2777p.setColor(-65536);
            calloutView.f2777p.setStyle(Paint.Style.STROKE);
            calloutView.f2778q.setStyle(Paint.Style.STROKE);
            calloutView.f2777p.setStrokeWidth(20.0f);
            calloutView.f2777p.setAntiAlias(true);
            calloutView.f2777p.setStrokeCap(Paint.Cap.ROUND);
            calloutView.f2777p.setStrokeJoin(Paint.Join.ROUND);
            calloutView.f2778q.setStrokeWidth(20.0f);
            calloutView.f2778q.setStrokeCap(Paint.Cap.ROUND);
            calloutView.f2778q.setStrokeJoin(Paint.Join.ROUND);
            calloutView.f2778q.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        }
    }

    public CalloutView(Context context) {
        super(context);
        this.f2763a = 1.0f;
        this.d = null;
        this.f2766e = null;
        this.f2768g = 0;
        this.f2769h = 0;
        this.f2771j = null;
        this.f2772k = 0;
        a();
    }

    public CalloutView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2763a = 1.0f;
        this.d = null;
        this.f2766e = null;
        this.f2768g = 0;
        this.f2769h = 0;
        this.f2771j = null;
        this.f2772k = 0;
        a();
    }

    public CalloutView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f2763a = 1.0f;
        this.d = null;
        this.f2766e = null;
        this.f2768g = 0;
        this.f2769h = 0;
        this.f2771j = null;
        this.f2772k = 0;
        a();
    }

    public CalloutView(Context context, g gVar, c cVar) {
        super(context);
        this.f2763a = 1.0f;
        this.d = null;
        this.f2766e = null;
        this.f2768g = 0;
        this.f2769h = 0;
        this.f2771j = null;
        this.f2772k = 0;
        this.f2767f = cVar;
        this.f2770i = gVar.c().b();
        a();
    }

    public final void a() {
        this.f2773l = new d();
        this.f2774m = new Rect();
        post(new a());
    }

    public int getMode() {
        y2.a aVar = this.f2770i;
        if (aVar != null) {
            return aVar.f18838b;
        }
        return -1;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int mode = getMode();
        int i10 = 0;
        if (mode != 0 && mode != 1 && mode != 2) {
            if (mode == 3 || mode == 4 || mode == 5) {
                this.f2776o.eraseColor(0);
                while (i10 < this.t.size()) {
                    this.f2775n.drawPath(this.t.get(i10), this.f2781u.get(i10).booleanValue() ? this.f2778q : this.f2777p);
                    i10++;
                }
                canvas.drawBitmap(this.f2776o, 0.0f, 0.0f, this.f2777p);
                return;
            }
            return;
        }
        canvas.getClipBounds(this.f2774m);
        y2.a aVar = this.f2770i;
        if (aVar != null) {
            this.d = aVar.b(this.f2772k, false);
        }
        if (this.d != null) {
            while (i10 < this.d.size()) {
                e eVar = this.d.get(i10);
                this.f2773l.setStrokeWidth(eVar.f18842b);
                this.f2773l.setColor(eVar.f18843c);
                canvas.save();
                int i11 = this.f2768g;
                int i12 = this.f2769h;
                Rect rect = this.f2774m;
                canvas.clipRect(i11, i12, rect.right, rect.bottom);
                float f10 = this.f2763a;
                canvas.scale(f10, f10);
                canvas.drawPath(eVar.f18841a, this.f2773l);
                canvas.restore();
                i10++;
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        List listB;
        Object obj;
        e eVar;
        Path path;
        Path path2;
        y2.a aVar = this.f2770i;
        if (aVar == null || aVar.f18838b == 0) {
            return false;
        }
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                y2.a aVar2 = this.f2770i;
                if (aVar2 != null && (eVar = this.f2766e) != null) {
                    int i10 = aVar2.f18838b;
                    if (i10 == 1) {
                        eVar.f18841a.lineTo(this.f2764b, this.f2765c);
                        e eVar2 = this.f2766e;
                        eVar2.d = this.f2764b + 1.0f;
                        eVar2.f18844e = this.f2765c + 1.0f;
                    } else if (i10 != 2) {
                        if (i10 == 3) {
                            path = this.f2779r;
                        } else if (i10 == 4) {
                            path = this.f2780s;
                        }
                        path.lineTo(this.f2764b, this.f2765c);
                    } else if (this.d != null) {
                        for (int i11 = 0; i11 < this.d.size(); i11++) {
                            e eVar3 = this.d.get(i11);
                            Path path3 = new Path(eVar3.f18841a);
                            path3.lineTo(eVar3.d, eVar3.f18844e);
                            RectF rectF = new RectF();
                            path3.computeBounds(rectF, false);
                            Region region = new Region();
                            region.setPath(path3, new Region((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom));
                            int i12 = (int) this.f2764b;
                            int i13 = (int) this.f2765c;
                            if (region.op(new Region(i12 - 5, i13 - 5, i12 + 5, i13 + 5), Region.Op.INTERSECT)) {
                                this.d.remove(i11);
                            }
                        }
                    }
                }
                invalidate();
                Runnable runnable = this.f2771j;
                if (runnable != null) {
                    removeCallbacks(runnable);
                }
                b bVar = new b(this);
                this.f2771j = bVar;
                postDelayed(bVar, 1000L);
            } else if (action == 2) {
                if (this.f2770i != null) {
                    float f10 = this.f2763a;
                    float f11 = rawX / f10;
                    float f12 = rawY / f10;
                    float fAbs = Math.abs(f11 - this.f2764b);
                    float fAbs2 = Math.abs(f12 - this.f2765c);
                    int i14 = this.f2770i.f18838b;
                    if (i14 != 1) {
                        if (i14 != 3) {
                            if (i14 == 4 && (fAbs >= 4.0f || fAbs2 >= 4.0f)) {
                                path2 = this.f2780s;
                                float f13 = this.f2764b;
                                float f14 = this.f2765c;
                                path2.quadTo(f13, f14, (f11 + f13) / 2.0f, (f12 + f14) / 2.0f);
                                this.f2764b = f11;
                                this.f2765c = f12;
                            }
                        } else if (fAbs >= 4.0f || fAbs2 >= 4.0f) {
                            path2 = this.f2779r;
                            float f15 = this.f2764b;
                            float f16 = this.f2765c;
                            path2.quadTo(f15, f16, (f11 + f15) / 2.0f, (f12 + f16) / 2.0f);
                            this.f2764b = f11;
                            this.f2765c = f12;
                        }
                    } else if (((fAbs >= 4.0f || fAbs2 >= 4.0f) && fAbs <= 160.0f) || fAbs2 <= 160.0f) {
                        path2 = this.f2766e.f18841a;
                        float f17 = this.f2764b;
                        float f18 = this.f2765c;
                        path2.quadTo(f17, f18, (f11 + f17) / 2.0f, (f12 + f18) / 2.0f);
                        this.f2764b = f11;
                        this.f2765c = f12;
                    }
                }
            }
            return true;
        }
        float f19 = this.f2763a;
        float f20 = rawX / f19;
        float f21 = rawY / f19;
        this.f2764b = f20;
        this.f2765c = f21;
        int i15 = this.f2770i.f18838b;
        if (i15 == 1) {
            e eVar4 = new e();
            this.f2766e = eVar4;
            eVar4.f18841a.moveTo(f20, f21);
            e eVar5 = this.f2766e;
            y2.a aVar3 = this.f2770i;
            eVar5.f18843c = aVar3.f18837a;
            eVar5.f18842b = 10;
            listB = aVar3.b(this.f2772k, true);
            this.d = listB;
            obj = this.f2766e;
        } else if (i15 == 3) {
            Path path4 = new Path();
            this.f2779r = path4;
            path4.moveTo(f20, f21);
            this.t.add(this.f2779r);
            listB = this.f2781u;
            obj = Boolean.FALSE;
        } else if (i15 == 4) {
            Path path5 = new Path();
            this.f2780s = path5;
            path5.moveTo(f20, f21);
            this.t.add(this.f2780s);
            listB = this.f2781u;
            obj = Boolean.TRUE;
        }
        listB.add(obj);
        invalidate();
        return true;
    }

    public void setColor(int i10) {
        y2.a aVar = this.f2770i;
        if (aVar != null) {
            aVar.f18837a = i10;
        }
    }

    public void setControl(g gVar) {
        y2.a aVarB = gVar.c().b();
        this.f2770i = aVarB;
        aVarB.getClass();
        aVarB.f18838b = 0;
    }

    public void setExportListener(c cVar) {
        this.f2767f = cVar;
    }

    public void setIndex(int i10) {
        this.f2772k = i10;
        invalidate();
    }

    public void setMode(int i10) {
        y2.a aVar = this.f2770i;
        if (aVar == null || i10 < 0 || i10 > 5) {
            return;
        }
        aVar.f18838b = i10;
    }

    public void setZoom(float f10) {
        this.f2763a = f10;
    }
}
