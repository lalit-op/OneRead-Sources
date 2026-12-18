package com.google.android.material.textfield;

import alldocumentreader.office.viewer.filereader.R;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.EditText;
import java.util.LinkedHashSet;
import yc.k;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends k {
    public final C0082a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f8092e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f8093f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d f8094g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AnimatorSet f8095h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ValueAnimator f8096i;

    /* JADX INFO: renamed from: com.google.android.material.textfield.a$a, reason: collision with other inner class name */
    public class C0082a implements TextWatcher {
        public C0082a() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            a aVar = a.this;
            if (aVar.f19271a.getSuffixText() != null) {
                return;
            }
            aVar.d(editable.length() > 0);
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public class b implements View.OnFocusChangeListener {
        public b() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public final void onFocusChange(View view, boolean z10) {
            a.this.d((TextUtils.isEmpty(((EditText) view).getText()) ^ true) && z10);
        }
    }

    public class c implements TextInputLayout.f {
        public c() {
        }

        /* JADX WARN: Code duplicated, block: B:10:0x001c  */
        @Override // com.google.android.material.textfield.TextInputLayout.f
        public final void a(TextInputLayout textInputLayout) {
            boolean z10;
            EditText editText = textInputLayout.getEditText();
            if (editText.hasFocus()) {
                z10 = editText.getText().length() > 0;
            }
            textInputLayout.setEndIconVisible(z10);
            textInputLayout.setEndIconCheckable(false);
            a aVar = a.this;
            editText.setOnFocusChangeListener(aVar.f8092e);
            C0082a c0082a = aVar.d;
            editText.removeTextChangedListener(c0082a);
            editText.addTextChangedListener(c0082a);
        }
    }

    public class d implements TextInputLayout.g {
        public d() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.g
        public final void a(TextInputLayout textInputLayout, int i10) {
            EditText editText = textInputLayout.getEditText();
            if (editText == null || i10 != 2) {
                return;
            }
            a aVar = a.this;
            editText.removeTextChangedListener(aVar.d);
            if (editText.getOnFocusChangeListener() == aVar.f8092e) {
                editText.setOnFocusChangeListener(null);
            }
        }
    }

    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Editable text = a.this.f19271a.getEditText().getText();
            if (text != null) {
                text.clear();
            }
        }
    }

    public a(TextInputLayout textInputLayout) {
        super(textInputLayout);
        this.d = new C0082a();
        this.f8092e = new b();
        this.f8093f = new c();
        this.f8094g = new d();
    }

    @Override // yc.k
    public final void a() {
        Drawable drawableC = s0.a.c(this.f19272b, R.drawable.mtrl_ic_cancel);
        TextInputLayout textInputLayout = this.f19271a;
        textInputLayout.setEndIconDrawable(drawableC);
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(R.string.clear_text_end_icon_content_description));
        textInputLayout.setEndIconOnClickListener(new e());
        LinkedHashSet<TextInputLayout.f> linkedHashSet = textInputLayout.f8057i0;
        c cVar = this.f8093f;
        linkedHashSet.add(cVar);
        if (textInputLayout.f8048e != null) {
            cVar.a(textInputLayout);
        }
        textInputLayout.f8065m0.add(this.f8094g);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(bc.a.d);
        valueAnimatorOfFloat.setDuration(150L);
        valueAnimatorOfFloat.addUpdateListener(new yc.d(this));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        LinearInterpolator linearInterpolator = bc.a.f4759a;
        valueAnimatorOfFloat2.setInterpolator(linearInterpolator);
        valueAnimatorOfFloat2.setDuration(100L);
        valueAnimatorOfFloat2.addUpdateListener(new yc.c(this));
        AnimatorSet animatorSet = new AnimatorSet();
        this.f8095h = animatorSet;
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        this.f8095h.addListener(new yc.a(this));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat3.setInterpolator(linearInterpolator);
        valueAnimatorOfFloat3.setDuration(100L);
        valueAnimatorOfFloat3.addUpdateListener(new yc.c(this));
        this.f8096i = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.addListener(new yc.b(this));
    }

    @Override // yc.k
    public final void c(boolean z10) {
        if (this.f19271a.getSuffixText() == null) {
            return;
        }
        d(z10);
    }

    public final void d(boolean z10) {
        boolean z11 = this.f19271a.g() == z10;
        if (z10) {
            this.f8096i.cancel();
            this.f8095h.start();
            if (z11) {
                this.f8095h.end();
                return;
            }
            return;
        }
        this.f8095h.cancel();
        this.f8096i.start();
        if (z11) {
            this.f8096i.end();
        }
    }
}
