package com.my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.my.target.common.models.ImageData;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class b7 extends RecyclerView.g<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f8819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<p5> f8820b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f8821c;

    public static class a extends FrameLayout {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f8822a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f8823b;

        public a(Context context) {
            super(context);
        }

        @Override // android.widget.FrameLayout, android.view.View
        public void onMeasure(int i10, int i11) {
            int size = View.MeasureSpec.getSize(i10);
            int size2 = View.MeasureSpec.getSize(i11);
            int mode = View.MeasureSpec.getMode(i10);
            int mode2 = View.MeasureSpec.getMode(i11);
            if (size == 0) {
                size = this.f8822a;
            }
            if (size2 == 0) {
                size2 = this.f8823b;
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, mode), View.MeasureSpec.makeMeasureSpec(size2, mode2));
        }
    }

    public static class b extends RecyclerView.d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final k8 f8824a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final FrameLayout f8825b;

        public b(FrameLayout frameLayout, k8 k8Var, FrameLayout frameLayout2) {
            super(frameLayout);
            this.f8824a = k8Var;
            this.f8825b = frameLayout2;
        }
    }

    public interface c extends View.OnClickListener {
        void onCardRender(int i10);
    }

    public b7(Context context) {
        this.f8819a = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i10) {
        a aVar = new a(this.f8819a);
        aVar.setLayoutParams(new RelativeLayout.LayoutParams(-2, -1));
        k8 k8Var = new k8(this.f8819a);
        d9.b(k8Var, "card_media_view");
        aVar.addView(k8Var, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout frameLayout = new FrameLayout(this.f8819a);
        if (viewGroup.isClickable()) {
            d9.a(frameLayout, 0, 1153821432);
        }
        aVar.addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        return new b(aVar, k8Var, frameLayout);
    }

    public void a() {
        this.f8820b.clear();
        notifyDataSetChanged();
        this.f8821c = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onViewRecycled(b bVar) {
        int adapterPosition = bVar.getAdapterPosition();
        p5 p5Var = (adapterPosition <= 0 || adapterPosition >= this.f8820b.size()) ? null : this.f8820b.get(adapterPosition);
        bVar.f8824a.setImageData(null);
        ImageData image = p5Var != null ? p5Var.getImage() : null;
        if (image != null) {
            d2.a(image, bVar.f8824a);
        }
        bVar.f8825b.setOnClickListener(null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, int i10) {
        c cVar = this.f8821c;
        if (cVar != null) {
            cVar.onCardRender(i10);
        }
        p5 p5Var = i10 < this.f8820b.size() ? this.f8820b.get(i10) : null;
        ImageData image = p5Var != null ? p5Var.getImage() : null;
        if (image != null) {
            bVar.f8824a.setPlaceholderDimensions(image.getWidth(), image.getHeight());
            Bitmap bitmap = image.getBitmap();
            if (bitmap != null) {
                bVar.f8824a.setImageBitmap(bitmap);
            } else {
                d2.b(image, bVar.f8824a);
            }
        }
        bVar.f8824a.setContentDescription("card_" + i10);
        bVar.f8825b.setOnClickListener(this.f8821c);
    }

    public void a(c cVar) {
        this.f8821c = cVar;
    }

    public void a(List<p5> list) {
        this.f8820b.addAll(list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int getItemCount() {
        return this.f8820b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int getItemViewType(int i10) {
        if (i10 == 0) {
            return 1;
        }
        return i10 == this.f8820b.size() - 1 ? 2 : 0;
    }
}
