package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import androidx.appcompat.widget.wps.fc.ss.util.CellUtil;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.util.HashMap;
import u3.h;
import v3.g;
import v3.n;
import v3.o;
import v3.p;
import v3.q;
import wc.a;

/* JADX INFO: loaded from: classes.dex */
public class MotionTelltales extends MockView {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Paint f3346l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public MotionLayout f3347m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float[] f3348n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Matrix f3349o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f3350p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f3351q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f3352r;

    public MotionTelltales(Context context) {
        super(context);
        this.f3346l = new Paint();
        this.f3348n = new float[2];
        this.f3349o = new Matrix();
        this.f3350p = 0;
        this.f3351q = -65281;
        this.f3352r = 0.25f;
        a(context, null);
    }

    public MotionTelltales(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3346l = new Paint();
        this.f3348n = new float[2];
        this.f3349o = new Matrix();
        this.f3350p = 0;
        this.f3351q = -65281;
        this.f3352r = 0.25f;
        a(context, attributeSet);
    }

    public MotionTelltales(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f3346l = new Paint();
        this.f3348n = new float[2];
        this.f3349o = new Matrix();
        this.f3350p = 0;
        this.f3351q = -65281;
        this.f3352r = 0.25f;
        a(context, attributeSet);
    }

    private void a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f18521s);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 0) {
                    this.f3351q = typedArrayObtainStyledAttributes.getColor(index, this.f3351q);
                } else if (index == 2) {
                    this.f3350p = typedArrayObtainStyledAttributes.getInt(index, this.f3350p);
                } else if (index == 1) {
                    this.f3352r = typedArrayObtainStyledAttributes.getFloat(index, this.f3352r);
                }
            }
        }
        int i11 = this.f3351q;
        Paint paint = this.f3346l;
        paint.setColor(i11);
        paint.setStrokeWidth(5.0f);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // androidx.constraintlayout.utils.widget.MockView, android.view.View
    public final void onDraw(Canvas canvas) {
        int i10;
        int i11;
        int i12;
        float[] fArr;
        double[] dArr;
        super.onDraw(canvas);
        Matrix matrix = getMatrix();
        Matrix matrix2 = this.f3349o;
        matrix.invert(matrix2);
        if (this.f3347m == null) {
            ViewParent parent = getParent();
            if (parent instanceof MotionLayout) {
                this.f3347m = (MotionLayout) parent;
                return;
            }
            return;
        }
        int width = getWidth();
        int height = getHeight();
        int i13 = 5;
        float[] fArr2 = {0.1f, 0.25f, 0.5f, 0.75f, 0.9f};
        MotionTelltales motionTelltales = this;
        int i14 = 0;
        while (i14 < i13) {
            float f10 = fArr2[i14];
            int i15 = 0;
            while (i15 < i13) {
                float f11 = fArr2[i15];
                MotionLayout motionLayout = motionTelltales.f3347m;
                float[] fArr3 = motionTelltales.f3348n;
                int i16 = motionTelltales.f3350p;
                float fA = motionLayout.f3013s;
                float f12 = motionLayout.D;
                if (motionLayout.f3012r != null) {
                    float fSignum = Math.signum(motionLayout.F - f12);
                    float interpolation = motionLayout.f3012r.getInterpolation(motionLayout.D + 1.0E-5f);
                    float interpolation2 = motionLayout.f3012r.getInterpolation(motionLayout.D);
                    fA = (((interpolation - interpolation2) / 1.0E-5f) * fSignum) / motionLayout.B;
                    f12 = interpolation2;
                }
                Interpolator interpolator = motionLayout.f3012r;
                if (interpolator instanceof o) {
                    fA = ((o) interpolator).a();
                }
                float f13 = fA;
                n nVar = motionLayout.f3024z.get(motionTelltales);
                if ((i16 & 1) == 0) {
                    int width2 = getWidth();
                    int height2 = getHeight();
                    float[] fArr4 = nVar.t;
                    float fA2 = nVar.a(f12, fArr4);
                    HashMap<String, q> map = nVar.f16962w;
                    q qVar = map == null ? null : map.get("translationX");
                    HashMap<String, q> map2 = nVar.f16962w;
                    i11 = i14;
                    q qVar2 = map2 == null ? null : map2.get("translationY");
                    HashMap<String, q> map3 = nVar.f16962w;
                    i10 = width;
                    q qVar3 = map3 == null ? null : map3.get(CellUtil.ROTATION);
                    HashMap<String, q> map4 = nVar.f16962w;
                    q qVar4 = map4 == null ? null : map4.get("scaleX");
                    HashMap<String, q> map5 = nVar.f16962w;
                    q qVar5 = map5 == null ? null : map5.get("scaleY");
                    HashMap<String, g> map6 = nVar.x;
                    g gVar = map6 == null ? null : map6.get("translationX");
                    HashMap<String, g> map7 = nVar.x;
                    g gVar2 = map7 == null ? null : map7.get("translationY");
                    HashMap<String, g> map8 = nVar.x;
                    g gVar3 = map8 == null ? null : map8.get(CellUtil.ROTATION);
                    HashMap<String, g> map9 = nVar.x;
                    g gVar4 = map9 == null ? null : map9.get("scaleX");
                    HashMap<String, g> map10 = nVar.x;
                    g gVar5 = map10 != null ? map10.get("scaleY") : null;
                    h hVar = new h();
                    hVar.f16467e = 0.0f;
                    hVar.d = 0.0f;
                    hVar.f16466c = 0.0f;
                    hVar.f16465b = 0.0f;
                    hVar.f16464a = 0.0f;
                    if (qVar3 != null) {
                        hVar.f16467e = (float) qVar3.f16979a.e(fA2);
                        hVar.f16468f = qVar3.a(fA2);
                    }
                    if (qVar != null) {
                        hVar.f16466c = (float) qVar.f16979a.e(fA2);
                    }
                    if (qVar2 != null) {
                        hVar.d = (float) qVar2.f16979a.e(fA2);
                    }
                    if (qVar4 != null) {
                        hVar.f16464a = (float) qVar4.f16979a.e(fA2);
                    }
                    if (qVar5 != null) {
                        hVar.f16465b = (float) qVar5.f16979a.e(fA2);
                    }
                    if (gVar3 != null) {
                        hVar.f16467e = gVar3.b(fA2);
                    }
                    if (gVar != null) {
                        hVar.f16466c = gVar.b(fA2);
                    }
                    g gVar6 = gVar2;
                    if (gVar2 != null) {
                        hVar.d = gVar6.b(fA2);
                    }
                    if (gVar4 != null || gVar5 != null) {
                        if (gVar4 == null) {
                            hVar.f16464a = gVar4.b(fA2);
                        }
                        if (gVar5 == null) {
                            hVar.f16465b = gVar5.b(fA2);
                        }
                    }
                    u3.a aVar = nVar.f16949i;
                    p pVar = nVar.d;
                    if (aVar != null) {
                        double[] dArr2 = nVar.f16954n;
                        if (dArr2.length > 0) {
                            double d = fA2;
                            aVar.c(d, dArr2);
                            nVar.f16949i.f(d, nVar.f16955o);
                            int[] iArr = nVar.f16953m;
                            double[] dArr3 = nVar.f16955o;
                            double[] dArr4 = nVar.f16954n;
                            pVar.getClass();
                            p.d(f11, f10, fArr3, iArr, dArr3, dArr4);
                        }
                        hVar.a(f11, f10, width2, height2, 
                        /*  JADX ERROR: Method code generation error
                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0219: INVOKE 
                              (r11v7 'hVar' u3.h)
                              (r13v0 'f11' float)
                              (r15v0 'f10' float)
                              (r8v6 'width2' int)
                              (r18v0 'height2' int)
                              (r19v4 float[])
                             VIRTUAL call: u3.h.a(float, float, int, int, float[]):void A[MD:(float, float, int, int, float[]):void (m)] (LINE:538) in method: androidx.constraintlayout.utils.widget.MotionTelltales.onDraw(android.graphics.Canvas):void, file: classes.dex
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:226)
                            	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:226)
                            	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                            	at java.base/java.util.ArrayList.forEach(Unknown Source)
                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                            	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                            	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
                            	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
                            	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
                            	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
                            	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
                            	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                            	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                            	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                            	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                            	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                            	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                            	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
                            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
                            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r19v4 float[]
                            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                            */
                        /*
                            Method dump skipped, instruction units count: 950
                            To view this dump change 'Code comments level' option to 'DEBUG'
                        */
                        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MotionTelltales.onDraw(android.graphics.Canvas):void");
                    }

                    @Override // android.view.View
                    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
                        super.onLayout(z10, i10, i11, i12, i13);
                        postInvalidate();
                    }

                    public void setText(CharSequence charSequence) {
                        this.f3340f = charSequence.toString();
                        requestLayout();
                    }
                }
