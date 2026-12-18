package x2;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.Scroller;
import android.widget.Toast;
import androidx.appcompat.widget.wps.system.g;
import androidx.appcompat.widget.wps.system.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements View.OnTouchListener, GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener, View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f18683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f18684b;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f18686e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f18687f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f18688g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f18689h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public g f18692k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public GestureDetector f18693l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public VelocityTracker f18694m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Scroller f18695n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Toast f18696o;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f18685c = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f18690i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f18691j = 0.0f;

    public b(Context context, g gVar) {
        this.f18696o = null;
        this.f18692k = gVar;
        this.f18693l = new GestureDetector(context, this, null, true);
        this.f18695n = new Scroller(context);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f18686e = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f18687f = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f18696o = Toast.makeText(context, "", 0);
    }

    public void c() {
        if (this.f18692k != null && this.f18683a && this.f18695n.isFinished()) {
            this.f18683a = false;
            this.f18692k.h(536870922, null);
            this.f18692k.h(20, null);
        }
    }

    public abstract void d(int i10, int i11);

    public final void e() {
        Scroller scroller = this.f18695n;
        if (scroller == null || scroller.isFinished()) {
            return;
        }
        this.f18683a = true;
        this.f18695n.abortAnimation();
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0127  */
    /* JADX WARN: Code duplicated, block: B:55:0x0153 A[DONT_INVERT] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final boolean f(MotionEvent motionEvent) {
        boolean z10;
        boolean z11;
        g gVar = this.f18692k;
        if (gVar == null || gVar.i() == null) {
            return false;
        }
        this.f18692k.i().getClass();
        float fFloatValue = ((Float) this.f18692k.n(536870917)).floatValue();
        float fFloatValue2 = ((Float) this.f18692k.n(536870918)).floatValue();
        float f10 = (x1.a.f18675k * 1.0f) / 10000.0f;
        boolean z12 = ((int) (fFloatValue * 10000.0f)) == ((int) (fFloatValue2 * 10000.0f));
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 2) {
            if (actionMasked == 5) {
                float x = motionEvent.getX(0);
                float y7 = motionEvent.getY(0);
                float x6 = motionEvent.getX(1);
                float y10 = motionEvent.getY(1);
                float fMin = Math.min(x, x6);
                float f11 = x - x6;
                this.f18688g = (int) ((Math.abs(f11) / 2.0f) + fMin);
                float fMin2 = Math.min(y7, y10);
                float f12 = y7 - y10;
                this.f18689h = (int) ((Math.abs(f12) / 2.0f) + fMin2);
                this.f18691j = (float) (Math.sqrt((f12 * f12) + (f11 * f11)) / 2.0d);
                z11 = true;
            }
            z10 = false;
            if (!z10) {
                if (z11) {
                }
                return true;
            }
            this.f18684b = true;
            this.d = true;
            this.f18692k.h(536870917, new int[]{(int) (10000.0f * fFloatValue), this.f18688g, this.f18689h});
            this.f18692k.getView().postInvalidate();
            this.f18692k.i().getClass();
            ((alldocumentreader.office.viewer.filereader.viewer.wps.g) this.f18692k.i()).i(fFloatValue);
            return true;
        }
        float x10 = motionEvent.getX(0);
        float y11 = motionEvent.getY(0);
        float x11 = x10 - motionEvent.getX(1);
        float y12 = y11 - motionEvent.getY(1);
        float fSqrt = (float) (Math.sqrt((y12 * y12) + (x11 * x11)) / 2.0d);
        if (Math.abs(this.f18691j - fSqrt) > 8.0f) {
            boolean z13 = fSqrt > this.f18691j;
            if ((Math.abs(fFloatValue - fFloatValue2) >= 0.01d || z13 || !z12) && (Math.abs(fFloatValue - f10) >= 0.001d || !z13)) {
                float f13 = z13 ? fFloatValue + 0.1f : fFloatValue - 0.1f;
                if (f13 > f10) {
                    fFloatValue2 = f10;
                } else if (f13 >= fFloatValue2) {
                    fFloatValue2 = f13;
                }
                if (z13 && z12) {
                    fFloatValue2 = ((int) (fFloatValue2 * 10.0f)) / 10.0f;
                }
                fFloatValue = fFloatValue2;
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                fSqrt = this.f18691j;
            }
            this.f18691j = fSqrt;
            z11 = false;
        }
        if (!z10) {
            if (z11) {
            }
            return true;
        }
        this.f18684b = true;
        this.d = true;
        this.f18692k.h(536870917, new int[]{(int) (10000.0f * fFloatValue), this.f18688g, this.f18689h});
        this.f18692k.getView().postInvalidate();
        this.f18692k.i().getClass();
        ((alldocumentreader.office.viewer.filereader.viewer.wps.g) this.f18692k.i()).i(fFloatValue);
        return true;
        z11 = false;
        z10 = false;
        if (!z10) {
            if (z11) {
            }
            return true;
        }
        this.f18684b = true;
        this.d = true;
        this.f18692k.h(536870917, new int[]{(int) (10000.0f * fFloatValue), this.f18688g, this.f18689h});
        this.f18692k.getView().postInvalidate();
        this.f18692k.i().getClass();
        ((alldocumentreader.office.viewer.filereader.viewer.wps.g) this.f18692k.i()).i(fFloatValue);
        return true;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        g gVar = this.f18692k;
        if (gVar == null || gVar.i() == null) {
            return;
        }
        j jVarI = this.f18692k.i();
        this.f18692k.getView();
        jVarI.getClass();
    }

    public boolean onDoubleTap(MotionEvent motionEvent) {
        g gVar = this.f18692k;
        if (gVar != null && gVar.i() != null) {
            j jVarI = this.f18692k.i();
            this.f18692k.getView();
            jVarI.getClass();
        }
        return false;
    }

    public boolean onDoubleTapEvent(MotionEvent motionEvent) {
        g gVar = this.f18692k;
        if (gVar != null && gVar.i() != null) {
            j jVarI = this.f18692k.i();
            this.f18692k.getView();
            jVarI.getClass();
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        g gVar = this.f18692k;
        if (gVar != null && gVar.i() != null) {
            j jVarI = this.f18692k.i();
            this.f18692k.getView();
            jVarI.getClass();
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        g gVar = this.f18692k;
        if (gVar != null && gVar.i() != null) {
            j jVarI = this.f18692k.i();
            this.f18692k.getView();
            jVarI.getClass();
        }
        return false;
    }

    public void onLongPress(MotionEvent motionEvent) {
        g gVar = this.f18692k;
        if (gVar == null || gVar.i() == null) {
            return;
        }
        j jVarI = this.f18692k.i();
        this.f18692k.getView();
        jVarI.getClass();
    }

    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        g gVar = this.f18692k;
        if (gVar != null && gVar.i() != null) {
            this.f18684b = true;
            j jVarI = this.f18692k.i();
            this.f18692k.getView();
            jVarI.getClass();
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
        g gVar = this.f18692k;
        if (gVar == null || gVar.i() == null) {
            return;
        }
        j jVarI = this.f18692k.i();
        this.f18692k.getView();
        jVarI.getClass();
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        g gVar = this.f18692k;
        if (gVar != null && gVar.i() != null) {
            j jVarI = this.f18692k.i();
            this.f18692k.getView();
            jVarI.getClass();
        }
        return false;
    }

    public boolean onSingleTapUp(MotionEvent motionEvent) {
        g gVar = this.f18692k;
        if (gVar != null && gVar.i() != null) {
            if (!this.f18684b) {
                this.f18685c = true;
            }
            j jVarI = this.f18692k.i();
            this.f18692k.getView();
            jVarI.getClass();
        }
        return false;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z10;
        g gVar = this.f18692k;
        if (gVar == null || gVar.i() == null) {
            return false;
        }
        try {
            if (this.f18693l == null) {
                return false;
            }
            this.f18692k.i().getClass();
            if (motionEvent.getPointerCount() == 2) {
                return f(motionEvent);
            }
            this.f18693l.onTouchEvent(motionEvent);
            if (this.f18694m == null) {
                this.f18694m = VelocityTracker.obtain();
            }
            this.f18694m.addMovement(motionEvent);
            int action = motionEvent.getAction();
            if (action == 0) {
                e();
                this.f18690i = motionEvent.getPointerId(0);
                return false;
            }
            z10 = true;
            if (action != 1) {
                if (action != 3) {
                    return false;
                }
                this.f18690i = -1;
                VelocityTracker velocityTracker = this.f18694m;
                if (velocityTracker == null) {
                    return false;
                }
                velocityTracker.recycle();
                this.f18694m = null;
                return false;
            }
            if (this.f18685c) {
                z10 = false;
            } else {
                VelocityTracker velocityTracker2 = this.f18694m;
                velocityTracker2.computeCurrentVelocity(1000, this.f18687f);
                int yVelocity = (int) velocityTracker2.getYVelocity(this.f18690i);
                int xVelocity = (int) velocityTracker2.getXVelocity(this.f18690i);
                int iAbs = Math.abs(yVelocity);
                int i10 = this.f18686e;
                if (iAbs > i10 || Math.abs(xVelocity) > i10) {
                    if (!this.f18684b) {
                        this.f18684b = this.f18692k.g() == 2;
                    }
                    if (!this.d) {
                        d(-xVelocity, -yVelocity);
                    }
                } else {
                    z10 = false;
                }
                try {
                    this.f18688g = -1;
                    this.f18689h = -1;
                    this.f18690i = -1;
                    VelocityTracker velocityTracker3 = this.f18694m;
                    if (velocityTracker3 != null) {
                        velocityTracker3.recycle();
                        this.f18694m = null;
                    }
                    this.f18696o.cancel();
                    if (this.f18684b) {
                        this.f18684b = false;
                        if (this.f18692k.g() == 0 && this.d) {
                            this.f18692k.i().getClass();
                        }
                        if (this.f18692k.g() != 2 || !this.f18692k.o()) {
                            g gVar2 = this.f18692k;
                            gVar2.h(536870922, null);
                        }
                        this.f18692k.h(20, null);
                    }
                    if (this.f18692k.g() != 0) {
                        this.d = false;
                    }
                } catch (Exception e4) {
                    e = e4;
                    g gVar3 = this.f18692k;
                    if (gVar3 != null && gVar3.c() != null && this.f18692k.c().c() != null) {
                        this.f18692k.c().c().a(false, e);
                    }
                }
            }
            this.f18685c = false;
            return z10;
        } catch (Exception e10) {
            e = e10;
            z10 = false;
        }
    }
}
