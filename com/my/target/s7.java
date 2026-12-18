package com.my.target;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.my.target.common.models.ImageData;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ViewConstructor"})
public abstract class s7 extends ViewGroup implements r7, View.OnClickListener {
    public final int A;
    public final int B;
    public final int C;
    public final int D;
    public final int E;
    public final int F;
    public final int G;
    public final int H;
    public final int I;
    public final int J;
    public View K;
    public int L;
    public int M;
    public int N;
    public int O;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b2 f9819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c8 f9820b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b2 f9821c;
    public final View d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final View f9822e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final r7.a f9823f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final m1 f9824g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Button f9825h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final k8 f9826i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final k8 f9827j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final i f9828k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ProgressBar f9829l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final View f9830m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final View f9831n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final View f9832o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Button f9833p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final TextView f9834q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final TextView f9835r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final TextView f9836s;
    public final j9 t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Bitmap f9837u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Bitmap f9838v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Bitmap f9839w;
    public final Bitmap x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Bitmap f9840y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f9841z;

    public s7(View view, View view2, r7.a aVar, View view3, c8 c8Var, Context context) {
        super(context);
        this.f9823f = aVar;
        this.K = view3;
        this.f9822e = view2;
        this.d = view;
        this.f9820b = c8Var;
        int iA = c8Var.a(c8.f8907i);
        this.D = iA;
        int iA2 = c8Var.a(c8.U);
        this.J = iA2;
        this.G = c8Var.a(c8.S);
        this.H = c8Var.a(c8.G);
        this.I = c8Var.a(c8.V);
        this.E = c8Var.a(c8.X);
        b2 b2Var = new b2(context);
        this.f9821c = b2Var;
        b2Var.setVisibility(8);
        b2Var.setOnClickListener(this);
        b2Var.setPadding(iA);
        m1 m1Var = new m1(context);
        this.f9824g = m1Var;
        m1Var.setVisibility(8);
        m1Var.setOnClickListener(this);
        d9.a(m1Var, -2013265920, -1, -1, c8Var.a(c8.d), c8Var.a(c8.f8903e));
        Button button = new Button(context);
        this.f9825h = button;
        button.setTextColor(-1);
        button.setLines(c8Var.a(c8.f8904f));
        button.setTextSize(1, c8Var.a(c8.f8905g));
        button.setMaxWidth(c8Var.a(c8.f8902c));
        button.setOnClickListener(this);
        button.setBackgroundColor(0);
        button.setIncludeFontPadding(false);
        int iA3 = c8Var.a(c8.f8906h);
        this.f9841z = iA3;
        this.A = c8Var.a(c8.f8910l);
        this.B = c8Var.a(c8.f8911m);
        int iA4 = c8Var.a(c8.f8915q);
        this.C = iA4;
        this.N = c8Var.a(c8.f8912n);
        this.F = c8Var.a(c8.f8913o);
        i iVar = new i(context);
        this.f9828k = iVar;
        iVar.setFixedHeight(iA4);
        this.f9839w = l3.c(context);
        this.x = l3.d(context);
        this.f9840y = l3.b(context);
        this.f9837u = l3.f(context);
        this.f9838v = l3.e(context);
        k8 k8Var = new k8(context);
        this.f9826i = k8Var;
        ProgressBar progressBar = new ProgressBar(context, null, android.R.attr.progressBarStyleLarge);
        this.f9829l = progressBar;
        progressBar.setVisibility(8);
        View view4 = new View(context);
        this.f9830m = view4;
        view4.setBackgroundColor(-1728053248);
        view4.setVisibility(8);
        View view5 = new View(context);
        this.f9832o = view5;
        View view6 = new View(context);
        this.f9831n = view6;
        TextView textView = new TextView(context);
        this.f9834q = textView;
        textView.setTextSize(1, c8Var.a(c8.f8916r));
        textView.setTextColor(-1);
        textView.setMaxLines(c8Var.a(c8.f8917s));
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        TextView textView2 = new TextView(context);
        this.f9835r = textView2;
        textView2.setTextSize(1, c8Var.a(c8.t));
        textView2.setTextColor(-1);
        textView2.setMaxLines(c8Var.a(c8.f8918u));
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        Button button2 = new Button(context);
        this.f9833p = button2;
        button2.setLines(1);
        button2.setTextSize(1, c8Var.a(c8.f8919v));
        button2.setEllipsize(TextUtils.TruncateAt.END);
        button2.setIncludeFontPadding(false);
        button2.setMinimumWidth(iA2);
        button2.setPadding(iA3, 0, iA3, 0);
        TextView textView3 = new TextView(context);
        this.f9836s = textView3;
        textView3.setPadding(c8Var.a(c8.x), 0, 0, 0);
        textView3.setTextColor(-1);
        textView3.setMaxLines(c8Var.a(c8.A));
        textView3.setIncludeFontPadding(false);
        textView3.setTextSize(1, c8Var.a(c8.W));
        j9 j9Var = new j9(context);
        this.t = j9Var;
        b2 b2Var2 = new b2(context);
        this.f9819a = b2Var2;
        b2Var2.setPadding(iA);
        k8 k8Var2 = new k8(context);
        this.f9827j = k8Var2;
        d9.a(this, "ad_view");
        d9.a(textView, "title");
        d9.a(textView2, "description");
        d9.a(k8Var, "image");
        d9.a(button2, "cta");
        d9.a(b2Var, "dismiss");
        d9.a(m1Var, "play");
        d9.a(k8Var2, "ads_logo");
        d9.a(view4, "media_dim");
        d9.a(view6, "top_dim");
        d9.a(view5, "bot_dim");
        d9.a(textView3, "age_bordering");
        d9.a(iVar, "ad_choices");
        d9.b(b2Var2, "sound_button");
        if (view3 != null) {
            addView(view3);
        }
        addView(k8Var);
        addView(view4);
        addView(view5);
        addView(view6);
        addView(view);
        addView(b2Var);
        addView(textView);
        addView(textView2);
        addView(button2);
        addView(textView3);
        addView(k8Var2);
        addView(iVar);
        addView(j9Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [android.view.View$OnClickListener] */
    /* JADX WARN: Type inference failed for: r0v5, types: [android.view.View, android.widget.Button] */
    /* JADX WARN: Type inference failed for: r0v6, types: [android.view.View, android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r0v7, types: [android.view.View, android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r0v8, types: [android.view.View, android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r0v9, types: [android.view.View, com.my.target.k8] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View$OnClickListener] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12, types: [android.view.View$OnClickListener] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View$OnClickListener] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [android.view.View$OnClickListener] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [android.view.View$OnClickListener] */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.view.View, android.view.View$OnClickListener, com.my.target.s7] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void setClickArea(t0 t0Var) {
        if (t0Var.f9861m) {
            setOnClickListener(this);
            this.f9833p.setOnClickListener(this);
            return;
        }
        setOnClickListener(t0Var.f9860l ? this : 0);
        this.f9833p.setEnabled(t0Var.f9855g);
        this.f9833p.setOnClickListener(t0Var.f9855g ? this : 0);
        this.f9834q.setOnClickListener(t0Var.f9850a ? this : 0);
        this.f9836s.setOnClickListener((t0Var.f9856h || t0Var.f9857i) ? this : 0);
        this.f9835r.setOnClickListener(t0Var.f9851b ? this : 0);
        this.f9826i.setOnClickListener(t0Var.d ? this : 0);
    }

    @Override // com.my.target.r7
    public View a() {
        return this;
    }

    @Override // com.my.target.r7
    public void a(int i10, float f10) {
        this.t.setDigit(i10);
        this.t.setProgress(f10);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0028  */
    /* JADX WARN: Code duplicated, block: B:13:0x0031  */
    @Override // com.my.target.r7
    public void a(int i10, String str) {
        m1 m1Var;
        Bitmap bitmap;
        Button button;
        this.f9824g.setVisibility(0);
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 == 2) {
                m1Var = this.f9824g;
                bitmap = this.x;
            } else {
                this.f9824g.setImageBitmap(this.f9839w);
                this.O = 0;
            }
            button = this.f9825h;
            if (str != null) {
                button.setVisibility(8);
            } else {
                button.setVisibility(0);
                this.f9825h.setText(str);
            }
        }
        m1Var = this.f9824g;
        bitmap = this.f9840y;
        m1Var.setImageBitmap(bitmap);
        this.O = i11;
        button = this.f9825h;
        if (str != null) {
            button.setVisibility(8);
        } else {
            button.setVisibility(0);
            this.f9825h.setText(str);
        }
    }

    @Override // com.my.target.r7
    public void a(boolean z10) {
        this.f9826i.setVisibility(z10 ? 0 : 4);
    }

    public boolean a(int i10) {
        int[] iArr = new int[2];
        View view = this.K;
        iArr[0] = view != null ? view.getMeasuredWidth() : 0;
        iArr[1] = this.f9826i.getMeasuredWidth();
        return ((double) d9.a(iArr)) * 1.6d <= ((double) i10);
    }

    @Override // com.my.target.r7
    public void b(boolean z10) {
        this.f9829l.setVisibility(z10 ? 0 : 8);
    }

    @Override // com.my.target.r7
    public void c() {
        this.f9821c.setVisibility(0);
        this.t.setVisibility(8);
    }

    @Override // com.my.target.r7
    public void c(boolean z10) {
        this.f9830m.setVisibility(z10 ? 0 : 8);
    }

    @Override // com.my.target.r7
    public void d() {
        this.f9819a.setVisibility(8);
    }

    @Override // com.my.target.r7
    public void e() {
        this.t.setVisibility(8);
    }

    @Override // com.my.target.r7
    public void g() {
        this.f9824g.setVisibility(8);
        this.f9825h.setVisibility(8);
    }

    @Override // com.my.target.r7
    public View getCloseButton() {
        return this.f9821c;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.f9821c) {
            this.f9823f.m();
            return;
        }
        if (view == this.f9819a) {
            this.f9823f.h();
            return;
        }
        if (view == this.f9824g || view == this.f9825h) {
            this.f9823f.b(this.O);
            return;
        }
        if (view == this.K) {
            this.f9823f.o();
            return;
        }
        if (view == this.f9830m) {
            this.f9823f.p();
            return;
        }
        if (view == this.f9827j) {
            this.f9823f.n();
        } else if (view == this.f9828k) {
            this.f9823f.d();
        } else {
            this.f9823f.a((b) null);
        }
    }

    @Override // com.my.target.r7
    public void setBackgroundImage(ImageData imageData) {
        this.f9826i.setImageData(imageData);
    }

    @Override // com.my.target.r7
    public void setBanner(j3 j3Var) {
        q7 promoStyleSettings = j3Var.getPromoStyleSettings();
        setBackgroundColor(promoStyleSettings.a());
        int iJ = promoStyleSettings.j();
        this.f9834q.setTextColor(promoStyleSettings.k());
        this.f9835r.setTextColor(iJ);
        if (TextUtils.isEmpty(j3Var.getAgeRestrictions()) && TextUtils.isEmpty(j3Var.getAdvertisingLabel())) {
            this.f9836s.setVisibility(8);
        } else {
            String advertisingLabel = j3Var.getAdvertisingLabel();
            if (!TextUtils.isEmpty(j3Var.getAgeRestrictions()) && !TextUtils.isEmpty(j3Var.getAdvertisingLabel())) {
                advertisingLabel = androidx.appcompat.widget.wps.fc.codec.a.h(advertisingLabel, " ");
            }
            StringBuilder sbH = a.a.h(advertisingLabel);
            sbH.append(j3Var.getAgeRestrictions());
            String string = sbH.toString();
            this.f9836s.setVisibility(0);
            this.f9836s.setText(string);
        }
        ImageData closeIcon = j3Var.getCloseIcon();
        if (closeIcon == null || closeIcon.getData() == null) {
            Bitmap bitmapA = c0.a(this.f9820b.a(c8.f8915q));
            if (bitmapA != null) {
                this.f9821c.a(bitmapA, false);
            }
        } else {
            this.f9821c.a(closeIcon.getData(), true);
        }
        d9.b(this.f9833p, promoStyleSettings.d(), promoStyleSettings.f(), this.N);
        this.f9833p.setTextColor(promoStyleSettings.j());
        this.f9833p.setText(j3Var.getCtaText());
        this.f9834q.setText(j3Var.getTitle());
        this.f9835r.setText(j3Var.getDescription());
        ImageData adIcon = j3Var.getAdIcon();
        if (adIcon != null && adIcon.getBitmap() != null) {
            this.f9827j.setImageData(adIcon);
            this.f9827j.setOnClickListener(this);
        }
        c adChoices = j3Var.getAdChoices();
        if (adChoices != null) {
            this.f9828k.setImageBitmap(adChoices.c().getBitmap());
            this.f9828k.setOnClickListener(this);
        } else {
            this.f9828k.setVisibility(8);
        }
        setClickArea(j3Var.getClickArea());
    }

    @Override // com.my.target.r7
    public void setPanelColor(int i10) {
        this.f9832o.setBackgroundColor(i10);
        this.f9831n.setBackgroundColor(i10);
    }

    @Override // com.my.target.r7
    public void setSoundState(boolean z10) {
        b2 b2Var;
        String str;
        if (z10) {
            this.f9819a.a(this.f9837u, false);
            b2Var = this.f9819a;
            str = "sound_on";
        } else {
            this.f9819a.a(this.f9838v, false);
            b2Var = this.f9819a;
            str = "sound_off";
        }
        b2Var.setContentDescription(str);
    }
}
