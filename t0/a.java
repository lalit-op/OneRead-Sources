package t0;

import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.StateSet;
import androidx.appcompat.widget.m0;
import f4.j;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;
import t3.i;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"RestrictedAPI"})
public final class a extends t0.d implements h4.c {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public b f16094p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public f f16095q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f16096r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f16097s;
    public boolean t;

    /* JADX INFO: renamed from: t0.a$a, reason: collision with other inner class name */
    public static class C0197a extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Animatable f16098a;

        public C0197a(Animatable animatable) {
            this.f16098a = animatable;
        }

        @Override // t0.a.f
        public final void c() {
            this.f16098a.start();
        }

        @Override // t0.a.f
        public final void d() {
            this.f16098a.stop();
        }
    }

    public static class b extends t0.d.a {
        public t3.e<Long> I;
        public i<Integer> J;

        public b(b bVar, a aVar, Resources resources) {
            i<Integer> iVar;
            super(bVar, aVar, resources);
            if (bVar != null) {
                this.I = bVar.I;
                iVar = bVar.J;
            } else {
                this.I = new t3.e<>();
                iVar = new i<>();
            }
            this.J = iVar;
        }

        @Override // t0.d.a, t0.b.c
        public final void e() {
            this.I = this.I.clone();
            this.J = this.J.clone();
        }

        @Override // t0.d.a, android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            return new a(this, null);
        }

        @Override // t0.d.a, android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources) {
            return new a(this, resources);
        }
    }

    public static class c extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final k5.b f16099a;

        public c(k5.b bVar) {
            this.f16099a = bVar;
        }

        @Override // t0.a.f
        public final void c() {
            this.f16099a.start();
        }

        @Override // t0.a.f
        public final void d() {
            this.f16099a.stop();
        }
    }

    public static class d extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ObjectAnimator f16100a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f16101b;

        public d(AnimationDrawable animationDrawable, boolean z10, boolean z11) {
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            int i10 = z10 ? numberOfFrames - 1 : 0;
            int i11 = z10 ? 0 : numberOfFrames - 1;
            e eVar = new e(animationDrawable, z10);
            ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i10, i11);
            objectAnimatorOfInt.setAutoCancel(true);
            objectAnimatorOfInt.setDuration(eVar.f16104c);
            objectAnimatorOfInt.setInterpolator(eVar);
            this.f16101b = z11;
            this.f16100a = objectAnimatorOfInt;
        }

        @Override // t0.a.f
        public final boolean a() {
            return this.f16101b;
        }

        @Override // t0.a.f
        public final void b() {
            this.f16100a.reverse();
        }

        @Override // t0.a.f
        public final void c() {
            this.f16100a.start();
        }

        @Override // t0.a.f
        public final void d() {
            this.f16100a.cancel();
        }
    }

    public static class e implements TimeInterpolator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int[] f16102a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f16103b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f16104c;

        public e(AnimationDrawable animationDrawable, boolean z10) {
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            this.f16103b = numberOfFrames;
            int[] iArr = this.f16102a;
            if (iArr == null || iArr.length < numberOfFrames) {
                this.f16102a = new int[numberOfFrames];
            }
            int[] iArr2 = this.f16102a;
            int i10 = 0;
            for (int i11 = 0; i11 < numberOfFrames; i11++) {
                int duration = animationDrawable.getDuration(z10 ? (numberOfFrames - i11) - 1 : i11);
                iArr2[i11] = duration;
                i10 += duration;
            }
            this.f16104c = i10;
        }

        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f10) {
            int i10 = (int) ((f10 * this.f16104c) + 0.5f);
            int i11 = this.f16103b;
            int[] iArr = this.f16102a;
            int i12 = 0;
            while (i12 < i11) {
                int i13 = iArr[i12];
                if (i10 < i13) {
                    break;
                }
                i10 -= i13;
                i12++;
            }
            return (i12 / i11) + (i12 < i11 ? i10 / this.f16104c : 0.0f);
        }
    }

    public static abstract class f {
        public boolean a() {
            return false;
        }

        public void b() {
        }

        public abstract void c();

        public abstract void d();
    }

    public a() {
        this(null, null);
    }

    public a(b bVar, Resources resources) {
        this.f16096r = -1;
        this.f16097s = -1;
        e(new b(bVar, this, resources));
        onStateChange(getState());
        jumpToCurrentState();
    }

    public static a g(Context context, Resources.Theme theme, Resources resources, AttributeSet attributeSet, XmlResourceParser xmlResourceParser) throws XmlPullParserException, IOException {
        int depth;
        Context context2;
        Drawable drawableF;
        int next;
        int next2;
        Resources.Theme theme2 = theme;
        Resources resources2 = resources;
        String name = xmlResourceParser.getName();
        if (!name.equals("animated-selector")) {
            throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": invalid animated-selector tag " + name);
        }
        a aVar = new a();
        TypedArray typedArrayF = j.f(resources2, theme2, attributeSet, rb.a.P);
        int i10 = 1;
        aVar.setVisible(typedArrayF.getBoolean(1, true), true);
        b bVar = aVar.f16094p;
        bVar.d |= typedArrayF.getChangingConfigurations();
        int i11 = 2;
        bVar.f16126i = typedArrayF.getBoolean(2, bVar.f16126i);
        int i12 = 3;
        bVar.f16129l = typedArrayF.getBoolean(3, bVar.f16129l);
        bVar.f16140y = typedArrayF.getInt(4, bVar.f16140y);
        bVar.f16141z = typedArrayF.getInt(5, bVar.f16141z);
        boolean z10 = false;
        aVar.setDither(typedArrayF.getBoolean(0, bVar.f16139w));
        t0.b.c cVar = aVar.f16106a;
        if (resources2 != null) {
            cVar.f16120b = resources2;
            int i13 = resources.getDisplayMetrics().densityDpi;
            if (i13 == 0) {
                i13 = 160;
            }
            int i14 = cVar.f16121c;
            cVar.f16121c = i13;
            if (i14 != i13) {
                cVar.f16130m = false;
                cVar.f16127j = false;
            }
        } else {
            cVar.getClass();
        }
        typedArrayF.recycle();
        int depth2 = xmlResourceParser.getDepth() + 1;
        Context context3 = context;
        Resources.Theme theme3 = theme2;
        while (true) {
            int next3 = xmlResourceParser.next();
            if (next3 == i10 || ((depth = xmlResourceParser.getDepth()) < depth2 && next3 == i12)) {
                break;
            }
            if (next3 == i11 && depth <= depth2) {
                if (xmlResourceParser.getName().equals("item")) {
                    TypedArray typedArrayF2 = j.f(resources2, theme3, attributeSet, rb.a.X);
                    int resourceId = typedArrayF2.getResourceId(z10 ? 1 : 0, z10 ? 1 : 0);
                    int resourceId2 = typedArrayF2.getResourceId(i10, -1);
                    drawableF = resourceId2 > 0 ? m0.d().f(context3, resourceId2) : null;
                    typedArrayF2.recycle();
                    int attributeCount = attributeSet.getAttributeCount();
                    int[] iArr = new int[attributeCount];
                    int i15 = 0;
                    for (int i16 = 0; i16 < attributeCount; i16++) {
                        int attributeNameResource = attributeSet.getAttributeNameResource(i16);
                        if (attributeNameResource != 0 && attributeNameResource != 16842960 && attributeNameResource != 16843161) {
                            int i17 = i15 + 1;
                            if (!attributeSet.getAttributeBooleanValue(i16, z10)) {
                                attributeNameResource = -attributeNameResource;
                            }
                            iArr[i15] = attributeNameResource;
                            i15 = i17;
                        }
                    }
                    int[] iArrTrimStateSet = StateSet.trimStateSet(iArr, i15);
                    if (drawableF == null) {
                        do {
                            next2 = xmlResourceParser.next();
                        } while (next2 == 4);
                        if (next2 != 2) {
                            throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
                        }
                        if (xmlResourceParser.getName().equals("vector")) {
                            drawableF = new k5.f();
                            drawableF.inflate(resources2, xmlResourceParser, attributeSet, theme3);
                        } else {
                            drawableF = Drawable.createFromXmlInner(resources2, xmlResourceParser, attributeSet, theme3);
                        }
                    }
                    if (drawableF == null) {
                        throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
                    }
                    b bVar2 = aVar.f16094p;
                    int iA = bVar2.a(drawableF);
                    bVar2.H[iA] = iArrTrimStateSet;
                    bVar2.J.e(iA, Integer.valueOf(resourceId));
                } else {
                    if (xmlResourceParser.getName().equals("transition")) {
                        TypedArray typedArrayF3 = j.f(resources2, theme3, attributeSet, rb.a.Y);
                        int resourceId3 = typedArrayF3.getResourceId(2, -1);
                        int resourceId4 = typedArrayF3.getResourceId(1, -1);
                        int resourceId5 = typedArrayF3.getResourceId(z10 ? 1 : 0, -1);
                        drawableF = resourceId5 > 0 ? m0.d().f(context3, resourceId5) : null;
                        boolean z11 = typedArrayF3.getBoolean(3, z10);
                        typedArrayF3.recycle();
                        if (drawableF == null) {
                            do {
                                next = xmlResourceParser.next();
                            } while (next == 4);
                            if (next != 2) {
                                throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
                            }
                            if (xmlResourceParser.getName().equals("animated-vector")) {
                                context2 = context;
                                drawableF = new k5.b(context2);
                                drawableF.inflate(resources2, xmlResourceParser, attributeSet, theme2);
                            } else {
                                context2 = context;
                                drawableF = Drawable.createFromXmlInner(resources2, xmlResourceParser, attributeSet, theme3);
                            }
                        } else {
                            context2 = context;
                        }
                        if (drawableF == null) {
                            throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
                        }
                        if (resourceId3 == -1 || resourceId4 == -1) {
                            throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": <transition> tag requires 'fromId' & 'toId' attributes");
                        }
                        b bVar3 = aVar.f16094p;
                        int iA2 = bVar3.a(drawableF);
                        long j10 = resourceId3;
                        long j11 = resourceId4;
                        long j12 = j11 | (j10 << 32);
                        long j13 = z11 ? 8589934592L : 0L;
                        long j14 = iA2;
                        bVar3.I.a(j12, Long.valueOf(j14 | j13));
                        if (z11) {
                            bVar3.I.a((j11 << 32) | j10, Long.valueOf(j14 | 4294967296L | j13));
                        }
                    } else {
                        context2 = context;
                    }
                    theme3 = theme;
                    context3 = context2;
                }
                theme2 = theme;
                resources2 = resources;
                i10 = 1;
                z10 = false;
                i11 = 2;
                i12 = 3;
            }
        }
        aVar.onStateChange(aVar.getState());
        return aVar;
    }

    @Override // t0.d, t0.b
    public final t0.b.c b() {
        return new b(this.f16094p, this, null);
    }

    @Override // t0.d, t0.b
    public final void e(t0.b.c cVar) {
        super.e(cVar);
        if (cVar instanceof b) {
            this.f16094p = (b) cVar;
        }
    }

    @Override // t0.d
    /* JADX INFO: renamed from: f */
    public final t0.d.a b() {
        return new b(this.f16094p, this, null);
    }

    @Override // t0.b, android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
        super.jumpToCurrentState();
        f fVar = this.f16095q;
        if (fVar != null) {
            fVar.d();
            this.f16095q = null;
            d(this.f16096r);
            this.f16096r = -1;
            this.f16097s = -1;
        }
    }

    @Override // t0.d, t0.b, android.graphics.drawable.Drawable
    public final Drawable mutate() {
        if (!this.t) {
            super.mutate();
            this.f16094p.e();
            this.t = true;
        }
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0049  */
    /* JADX WARN: Code duplicated, block: B:22:0x004e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0060  */
    /* JADX WARN: Code duplicated, block: B:25:0x0062  */
    /* JADX WARN: Code duplicated, block: B:32:0x0095  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:38:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f2  */
    @Override // t0.d, t0.b, android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        b bVar;
        int iIntValue;
        int iIntValue2;
        boolean z10;
        long j10;
        int iLongValue;
        boolean z11;
        Object obj;
        f c0197a;
        boolean z12;
        b bVar2 = this.f16094p;
        int iF = bVar2.f(iArr);
        if (iF < 0) {
            iF = bVar2.f(StateSet.WILD_CARD);
        }
        int i10 = this.f16111g;
        boolean z13 = false;
        if (iF != i10) {
            f fVar = this.f16095q;
            if (fVar == null) {
                this.f16095q = null;
                this.f16097s = -1;
                this.f16096r = -1;
                bVar = this.f16094p;
                if (i10 < 0) {
                    bVar.getClass();
                    iIntValue = 0;
                } else {
                    iIntValue = ((Integer) bVar.J.d(i10, 0)).intValue();
                }
                if (iF < 0) {
                    iIntValue2 = 0;
                } else {
                    iIntValue2 = ((Integer) bVar.J.d(iF, 0)).intValue();
                }
                if (iIntValue2 != 0 && iIntValue != 0) {
                    j10 = ((long) iIntValue2) | (((long) iIntValue) << 32);
                    iLongValue = (int) ((Long) bVar.I.e(j10, -1L)).longValue();
                    if (iLongValue >= 0) {
                        if ((((Long) bVar.I.e(j10, -1L)).longValue() & 8589934592L) != 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        d(iLongValue);
                        obj = this.f16108c;
                        if (obj instanceof AnimationDrawable) {
                            if ((((Long) bVar.I.e(j10, -1L)).longValue() & 4294967296L) != 0) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            c0197a = new d((AnimationDrawable) obj, z12, z11);
                        } else if (obj instanceof k5.b) {
                            c0197a = new c((k5.b) obj);
                        } else if (obj instanceof Animatable) {
                            c0197a = new C0197a((Animatable) obj);
                        }
                        c0197a.c();
                        this.f16095q = c0197a;
                        this.f16097s = i10;
                        this.f16096r = iF;
                        z10 = true;
                    }
                }
                z10 = false;
            } else {
                if (iF != this.f16096r) {
                    if (iF == this.f16097s && fVar.a()) {
                        fVar.b();
                        this.f16096r = this.f16097s;
                        this.f16097s = iF;
                    } else {
                        i10 = this.f16096r;
                        fVar.d();
                        this.f16095q = null;
                        this.f16097s = -1;
                        this.f16096r = -1;
                        bVar = this.f16094p;
                        if (i10 < 0) {
                            bVar.getClass();
                            iIntValue = 0;
                        } else {
                            iIntValue = ((Integer) bVar.J.d(i10, 0)).intValue();
                        }
                        if (iF < 0) {
                            iIntValue2 = 0;
                        } else {
                            iIntValue2 = ((Integer) bVar.J.d(iF, 0)).intValue();
                        }
                        if (iIntValue2 != 0) {
                            j10 = ((long) iIntValue2) | (((long) iIntValue) << 32);
                            iLongValue = (int) ((Long) bVar.I.e(j10, -1L)).longValue();
                            if (iLongValue >= 0) {
                                if ((((Long) bVar.I.e(j10, -1L)).longValue() & 8589934592L) != 0) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                d(iLongValue);
                                obj = this.f16108c;
                                if (obj instanceof AnimationDrawable) {
                                    if ((((Long) bVar.I.e(j10, -1L)).longValue() & 4294967296L) != 0) {
                                        z12 = true;
                                    } else {
                                        z12 = false;
                                    }
                                    c0197a = new d((AnimationDrawable) obj, z12, z11);
                                } else if (obj instanceof k5.b) {
                                    c0197a = new c((k5.b) obj);
                                } else if (obj instanceof Animatable) {
                                    c0197a = new C0197a((Animatable) obj);
                                }
                                c0197a.c();
                                this.f16095q = c0197a;
                                this.f16097s = i10;
                                this.f16096r = iF;
                            }
                        }
                        z10 = false;
                    }
                }
                z10 = true;
            }
            if (z10 || d(iF)) {
                z13 = true;
            }
        }
        Drawable drawable = this.f16108c;
        return drawable != null ? z13 | drawable.setState(iArr) : z13;
    }

    @Override // t0.b, android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z10, boolean z11) {
        boolean visible = super.setVisible(z10, z11);
        f fVar = this.f16095q;
        if (fVar != null && (visible || z11)) {
            if (z10) {
                fVar.c();
            } else {
                jumpToCurrentState();
            }
        }
        return visible;
    }
}
