package com.my.target;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.my.target.common.NavigationType;
import com.my.target.common.models.ImageData;
import com.my.target.common.views.StarsRatingView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class r0 extends RecyclerView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View.OnClickListener f9723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q0 f9724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View.OnClickListener f9725c;
    public final androidx.recyclerview.widget.p d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List<b3> f9726e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public s0.b f9727f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f9728g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f9729h;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            View viewFindContainingItemView;
            if (r0.this.f9728g || (viewFindContainingItemView = r0.this.getCardLayoutManager().findContainingItemView(view)) == null) {
                return;
            }
            if (!r0.this.getCardLayoutManager().a(viewFindContainingItemView) && !r0.this.f9729h) {
                r0.this.a(viewFindContainingItemView);
            } else {
                if (!view.isClickable() || r0.this.f9727f == null || r0.this.f9726e == null) {
                    return;
                }
                r0.this.f9727f.a((b3) r0.this.f9726e.get(r0.this.getCardLayoutManager().getPosition(viewFindContainingItemView)));
            }
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ViewParent parent = view.getParent();
            while (parent != 0 && !(parent instanceof k0)) {
                parent = parent.getParent();
            }
            if (r0.this.f9727f == null || r0.this.f9726e == null || parent == 0) {
                return;
            }
            r0.this.f9727f.a((b3) r0.this.f9726e.get(r0.this.getCardLayoutManager().getPosition((View) parent)));
        }
    }

    public static class c extends RecyclerView.g<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f9732a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List<b3> f9733b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List<b3> f9734c = new ArrayList();
        public final boolean d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public View.OnClickListener f9735e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public View.OnClickListener f9736f;

        public c(List<b3> list, Context context) {
            this.f9733b = list;
            this.f9732a = context;
            this.d = (context.getResources().getConfiguration().screenLayout & 15) >= 3;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d onCreateViewHolder(ViewGroup viewGroup, int i10) {
            return new d(new k0(this.d, this.f9732a));
        }

        public List<b3> a() {
            return this.f9733b;
        }

        public void a(View.OnClickListener onClickListener) {
            this.f9736f = onClickListener;
        }

        public final void a(b3 b3Var, k0 k0Var) {
            ImageData image = b3Var.getImage();
            if (image != null) {
                k8 smartImageView = k0Var.getSmartImageView();
                smartImageView.setPlaceholderDimensions(image.getWidth(), image.getHeight());
                d2.b(image, smartImageView);
            }
            k0Var.getTitleTextView().setText(b3Var.getTitle());
            k0Var.getDescriptionTextView().setText(b3Var.getDescription());
            k0Var.getCtaButtonView().setText(b3Var.getCtaText());
            TextView domainTextView = k0Var.getDomainTextView();
            String domain = b3Var.getDomain();
            StarsRatingView ratingView = k0Var.getRatingView();
            if (NavigationType.WEB.equals(b3Var.getNavigationType())) {
                ratingView.setVisibility(8);
                domainTextView.setVisibility(0);
                domainTextView.setText(domain);
                return;
            }
            domainTextView.setVisibility(8);
            float rating = b3Var.getRating();
            if (rating <= 0.0f) {
                ratingView.setVisibility(8);
            } else {
                ratingView.setVisibility(0);
                ratingView.setRating(rating);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onViewRecycled(d dVar) {
            k0 k0VarA = dVar.a();
            k0VarA.a(null, null);
            k0VarA.getCtaButtonView().setOnClickListener(null);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(d dVar, int i10) {
            k0 k0VarA = dVar.a();
            b3 b3Var = a().get(i10);
            if (!this.f9734c.contains(b3Var)) {
                this.f9734c.add(b3Var);
                y8.a(b3Var.getStatHolder().b("render"), dVar.itemView.getContext());
            }
            a(b3Var, k0VarA);
            k0VarA.a(this.f9735e, b3Var.getClickArea());
            k0VarA.getCtaButtonView().setOnClickListener(this.f9736f);
        }

        public void b(View.OnClickListener onClickListener) {
            this.f9735e = onClickListener;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        public int getItemCount() {
            return a().size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        public int getItemViewType(int i10) {
            if (i10 == 0) {
                return 1;
            }
            return i10 == getItemCount() - 1 ? 2 : 0;
        }
    }

    public static class d extends RecyclerView.d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final k0 f9737a;

        public d(k0 k0Var) {
            super(k0Var);
            this.f9737a = k0Var;
        }

        public k0 a() {
            return this.f9737a;
        }
    }

    public r0(Context context) {
        this(context, null);
    }

    public r0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public r0(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f9723a = new a();
        this.f9725c = new b();
        setOverScrollMode(2);
        this.f9724b = new q0(context);
        androidx.recyclerview.widget.p pVar = new androidx.recyclerview.widget.p();
        this.d = pVar;
        pVar.attachToRecyclerView(this);
    }

    private List<b3> getVisibleCards() {
        int iFindFirstCompletelyVisibleItemPosition;
        int iFindLastCompletelyVisibleItemPosition;
        ArrayList arrayList = new ArrayList();
        if (this.f9726e != null && (iFindFirstCompletelyVisibleItemPosition = getCardLayoutManager().findFirstCompletelyVisibleItemPosition()) <= (iFindLastCompletelyVisibleItemPosition = getCardLayoutManager().findLastCompletelyVisibleItemPosition()) && iFindFirstCompletelyVisibleItemPosition >= 0 && iFindLastCompletelyVisibleItemPosition < this.f9726e.size()) {
            while (iFindFirstCompletelyVisibleItemPosition <= iFindLastCompletelyVisibleItemPosition) {
                arrayList.add(this.f9726e.get(iFindFirstCompletelyVisibleItemPosition));
                iFindFirstCompletelyVisibleItemPosition++;
            }
        }
        return arrayList;
    }

    private void setCardLayoutManager(q0 q0Var) {
        q0Var.a(new alldocumentreader.office.viewer.filereader.pages.d(this, 12));
        super.setLayoutManager(q0Var);
    }

    public final void a() {
        s0.b bVar = this.f9727f;
        if (bVar != null) {
            bVar.a(getVisibleCards());
        }
    }

    public void a(View view) {
        int[] iArrCalculateDistanceToFinalSnap = this.d.calculateDistanceToFinalSnap(getCardLayoutManager(), view);
        if (iArrCalculateDistanceToFinalSnap != null) {
            smoothScrollBy(iArrCalculateDistanceToFinalSnap[0], 0);
        }
    }

    public void a(List<b3> list) {
        c cVar = new c(list, getContext());
        this.f9726e = list;
        cVar.b(this.f9723a);
        cVar.a(this.f9725c);
        setCardLayoutManager(this.f9724b);
        setAdapter(cVar);
    }

    public void a(boolean z10) {
        if (z10) {
            this.d.attachToRecyclerView(this);
        } else {
            this.d.attachToRecyclerView(null);
        }
    }

    public q0 getCardLayoutManager() {
        return this.f9724b;
    }

    public androidx.recyclerview.widget.p getSnapHelper() {
        return this.d;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        if (i12 > i13) {
            this.f9729h = true;
        }
        super.onLayout(z10, i10, i11, i12, i13);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void onScrollStateChanged(int i10) {
        super.onScrollStateChanged(i10);
        boolean z10 = i10 != 0;
        this.f9728g = z10;
        if (z10) {
            return;
        }
        a();
    }

    public void setCarouselListener(s0.b bVar) {
        this.f9727f = bVar;
    }

    public void setSideSlidesMargins(int i10) {
        getCardLayoutManager().a(i10);
    }
}
