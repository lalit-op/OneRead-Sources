package com.my.target;

import android.content.Context;
import android.view.View;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class r3 implements w3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w3.a f9740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s3 f9741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f f9742c;

    public class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ c f9743a;

        public a(c cVar) {
            this.f9743a = cVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            r3.this.a(view.getContext(), this.f9743a);
        }
    }

    public class b implements d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.my.target.b f9745a;

        public b(com.my.target.b bVar) {
            this.f9745a = bVar;
        }

        @Override // com.my.target.d.a
        public void a(Context context) {
            r3.this.f9740a.a(this.f9745a, context);
        }
    }

    public r3(s3 s3Var, w3.a aVar) {
        this.f9741b = s3Var;
        this.f9740a = aVar;
    }

    public static r3 a(Context context, w3.a aVar) {
        return new r3(new s3(context), aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        this.f9740a.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(g3 g3Var, View view) {
        this.f9740a.a(g3Var, null, view.getContext());
    }

    @Override // com.my.target.w3
    public void a() {
    }

    public void a(Context context, c cVar) {
        f fVar = this.f9742c;
        if (fVar == null || !fVar.b()) {
            f fVar2 = this.f9742c;
            if (fVar2 == null) {
                y2.a(cVar.b(), context);
            } else {
                fVar2.a(context);
            }
        }
    }

    public final void a(com.my.target.b bVar) {
        c adChoices = bVar.getAdChoices();
        if (adChoices == null) {
            return;
        }
        this.f9741b.a(adChoices, new a(adChoices));
        List<c.a> listA = adChoices.a();
        if (listA == null) {
            return;
        }
        f fVarA = f.a(listA, new b1());
        this.f9742c = fVarA;
        fVarA.a(new b(bVar));
    }

    public void a(g3 g3Var) {
        this.f9741b.a(g3Var.getOptimalLandscapeImage(), g3Var.getOptimalPortraitImage(), g3Var.getCloseIcon());
        this.f9741b.setAgeRestrictions(g3Var.getAgeRestrictions());
        this.f9741b.getImageView().setOnClickListener(new alldocumentreader.office.viewer.filereader.pages.dialog.j(2, this, g3Var));
        this.f9741b.getCloseButton().setOnClickListener(new alldocumentreader.office.viewer.filereader.main.l(this, 18));
        a((com.my.target.b) g3Var);
        this.f9740a.a(g3Var, this.f9741b);
    }

    @Override // com.my.target.w3
    public void b() {
    }

    @Override // com.my.target.w3
    public void destroy() {
    }

    @Override // com.my.target.w3
    public void e() {
    }

    @Override // com.my.target.w3
    public View getCloseButton() {
        return this.f9741b.getCloseButton();
    }

    @Override // com.my.target.w3
    public View j() {
        return this.f9741b;
    }
}
