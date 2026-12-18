package com.my.target.nativeads.views;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.my.target.c9;
import com.my.target.common.models.ImageData;
import com.my.target.d2;
import com.my.target.d9;
import com.my.target.g7;
import com.my.target.k8;
import com.my.target.n0;
import com.my.target.n9;
import com.my.target.nativeads.banners.NativePromoCard;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class PromoCardRecyclerView extends RecyclerView implements g7, PromoCardSnapHelper.CardRecyclerScrollState {
    private static final int DEFAULT_CARD_SPACING = 16;
    private static final float MIN_CARD_VISIBILITY = 50.0f;
    private final CardAdapterListener cardClickListener;
    private int displayedCardNum;
    private final n0 layoutManager;
    private boolean moving;
    private g7.a onPromoCardSliderListener;
    private PromoCardAdapter promoCardAdapter;
    public boolean reachedEnd;
    public boolean reachedStart;
    private final PromoCardSnapHelper snapHelper;

    public interface CardAdapterListener extends View.OnClickListener {
        void onCardRender(int i10);
    }

    public static abstract class PromoCardAdapter extends RecyclerView.g<PromoCardViewHolder> {
        private CardAdapterListener cardAdapterListener;
        private final List<NativePromoCard> nativePromoCards = new ArrayList();

        private void setBannerToView(NativePromoCard nativePromoCard, PromoCardView promoCardView) {
            String discount;
            if (nativePromoCard.getImage() != null) {
                promoCardView.getMediaAdView().setPlaceHolderDimension(nativePromoCard.getImage().getWidth(), nativePromoCard.getImage().getHeight());
                if (nativePromoCard.getImage().getData() != null) {
                    promoCardView.getMediaAdView().getImageView().setImageBitmap(nativePromoCard.getImage().getData());
                } else {
                    d2.b(nativePromoCard.getImage(), promoCardView.getMediaAdView().getImageView());
                }
            }
            promoCardView.getTitleTextView().setText(nativePromoCard.getTitle());
            promoCardView.getDescriptionTextView().setText(nativePromoCard.getDescription());
            String ctaText = nativePromoCard.getCtaText();
            promoCardView.getCtaButtonView().setText(ctaText);
            promoCardView.getCtaButtonView().setContentDescription(ctaText);
            if (!(promoCardView instanceof PromoDiscountCardView) || (discount = nativePromoCard.getDiscount()) == null) {
                return;
            }
            ((PromoDiscountCardView) promoCardView).getDiscountView().setText(discount);
        }

        public void dispose() {
            this.cardAdapterListener = null;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        public int getItemCount() {
            return this.nativePromoCards.size();
        }

        public List<NativePromoCard> getNativePromoCards() {
            return this.nativePromoCards;
        }

        public abstract PromoCardView getPromoCardView();

        @Override // androidx.recyclerview.widget.RecyclerView.g
        public void onBindViewHolder(PromoCardViewHolder promoCardViewHolder, int i10) {
            NativePromoCard nativePromoCard;
            if (i10 < this.nativePromoCards.size() && (nativePromoCard = this.nativePromoCards.get(i10)) != null) {
                setBannerToView(nativePromoCard, promoCardViewHolder.getPromoCardView());
                CardAdapterListener cardAdapterListener = this.cardAdapterListener;
                if (cardAdapterListener != null) {
                    cardAdapterListener.onCardRender(i10);
                }
            }
            promoCardViewHolder.getPromoCardView().getView().setContentDescription("card_" + i10);
            promoCardViewHolder.getPromoCardView().getView().setOnClickListener(this.cardAdapterListener);
            promoCardViewHolder.getPromoCardView().getCtaButtonView().setOnClickListener(this.cardAdapterListener);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        public PromoCardViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
            return new PromoCardViewHolder(getPromoCardView());
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        public void onViewRecycled(PromoCardViewHolder promoCardViewHolder) {
            NativePromoCard nativePromoCard;
            ImageData image;
            int layoutPosition = promoCardViewHolder.getLayoutPosition();
            k8 k8Var = (k8) promoCardViewHolder.getPromoCardView().getMediaAdView().getImageView();
            k8Var.setImageData(null);
            if (layoutPosition > 0 && layoutPosition < this.nativePromoCards.size() && (nativePromoCard = this.nativePromoCards.get(layoutPosition)) != null && (image = nativePromoCard.getImage()) != null) {
                d2.a(image, k8Var);
            }
            promoCardViewHolder.getPromoCardView().getView().setOnClickListener(null);
            promoCardViewHolder.getPromoCardView().getCtaButtonView().setOnClickListener(null);
            super.onViewRecycled(promoCardViewHolder);
        }

        @SuppressLint({"NotifyDataSetChanged"})
        public void setCards(List<NativePromoCard> list) {
            this.nativePromoCards.clear();
            this.nativePromoCards.addAll(list);
            notifyDataSetChanged();
        }

        public void setClickListener(CardAdapterListener cardAdapterListener) {
            this.cardAdapterListener = cardAdapterListener;
        }
    }

    public static final class PromoCardItemDecoration extends RecyclerView.n {
        private final int halfRecyclerCardSpacing;

        public PromoCardItemDecoration(int i10) {
            this.halfRecyclerCardSpacing = i10 / 2;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.a0 a0Var) {
            super.getItemOffsets(rect, view, recyclerView, a0Var);
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            if (a0Var.b() == 1) {
                return;
            }
            if (childAdapterPosition == 0) {
                rect.right = this.halfRecyclerCardSpacing;
            } else {
                if (childAdapterPosition == a0Var.b() - 1) {
                    rect.left = this.halfRecyclerCardSpacing;
                    return;
                }
                int i10 = this.halfRecyclerCardSpacing;
                rect.right = i10;
                rect.left = i10;
            }
        }
    }

    public static class PromoCardViewHolder extends RecyclerView.d0 {
        private final PromoCardView promoCardView;

        public PromoCardViewHolder(PromoCardView promoCardView) {
            super(promoCardView.getView());
            promoCardView.getView().setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
            this.promoCardView = promoCardView;
        }

        public PromoCardView getPromoCardView() {
            return this.promoCardView;
        }
    }

    public PromoCardRecyclerView(Context context) {
        this(context, null);
    }

    public PromoCardRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PromoCardRecyclerView(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, -1.0f, -1);
    }

    public PromoCardRecyclerView(Context context, AttributeSet attributeSet, int i10, float f10, int i11) {
        super(context, attributeSet, i10);
        this.cardClickListener = new CardAdapterListener() { // from class: com.my.target.nativeads.views.PromoCardRecyclerView.1
            @Override // com.my.target.nativeads.views.PromoCardRecyclerView.CardAdapterListener
            public void onCardRender(int i12) {
                PromoCardRecyclerView.this.renderCard(i12);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PromoCardRecyclerView.this.clickOnCard(view);
            }
        };
        this.displayedCardNum = -1;
        this.layoutManager = new n0(f10, getContext());
        setHasFixedSize(true);
        int iA = d9.a(i11 == -1 ? 16 : i11, context);
        PromoCardSnapHelper promoCardSnapHelper = new PromoCardSnapHelper(iA, this);
        this.snapHelper = promoCardSnapHelper;
        promoCardSnapHelper.attachToRecyclerView(this);
        addItemDecoration(new PromoCardItemDecoration(iA));
        addOnScrollListener(new RecyclerView.t() { // from class: com.my.target.nativeads.views.PromoCardRecyclerView.2
            @Override // androidx.recyclerview.widget.RecyclerView.t
            public void onScrollStateChanged(RecyclerView recyclerView, int i12) {
                super.onScrollStateChanged(recyclerView, i12);
                PromoCardRecyclerView promoCardRecyclerView = PromoCardRecyclerView.this;
                promoCardRecyclerView.reachedEnd = !promoCardRecyclerView.canScrollHorizontally(1);
                PromoCardRecyclerView promoCardRecyclerView2 = PromoCardRecyclerView.this;
                promoCardRecyclerView2.reachedStart = true ^ promoCardRecyclerView2.canScrollHorizontally(-1);
            }
        });
    }

    private void checkCardChanged() {
        int iFindFirstCompletelyVisibleItemPosition = this.layoutManager.findFirstCompletelyVisibleItemPosition();
        if (iFindFirstCompletelyVisibleItemPosition >= 0 && this.displayedCardNum != iFindFirstCompletelyVisibleItemPosition) {
            this.displayedCardNum = iFindFirstCompletelyVisibleItemPosition;
            if (this.onPromoCardSliderListener == null || this.layoutManager.findViewByPosition(iFindFirstCompletelyVisibleItemPosition) == null) {
                return;
            }
            this.onPromoCardSliderListener.a(new int[]{this.displayedCardNum}, getContext());
        }
    }

    public void clickOnCard(View view) {
        View viewFindContainingItemView;
        if (this.moving || (viewFindContainingItemView = this.layoutManager.findContainingItemView(view)) == null) {
            return;
        }
        if (!this.layoutManager.a(viewFindContainingItemView)) {
            smoothScrollBy(this.snapHelper.calculateDistanceToFinalSnap(this.layoutManager, viewFindContainingItemView)[0], 0);
            return;
        }
        int position = this.layoutManager.getPosition(viewFindContainingItemView);
        g7.a aVar = this.onPromoCardSliderListener;
        if (aVar == null || position < 0) {
            return;
        }
        aVar.a(viewFindContainingItemView, position);
    }

    @Override // com.my.target.g7
    public void dispose() {
        PromoCardAdapter promoCardAdapter = this.promoCardAdapter;
        if (promoCardAdapter != null) {
            promoCardAdapter.dispose();
        }
    }

    @Override // com.my.target.g7
    public Parcelable getState() {
        return this.layoutManager.onSaveInstanceState();
    }

    @Override // com.my.target.g7
    public int[] getVisibleCardNumbers() {
        int iFindFirstVisibleItemPosition = this.layoutManager.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = this.layoutManager.findLastVisibleItemPosition();
        if (iFindFirstVisibleItemPosition < 0 || iFindLastVisibleItemPosition < 0) {
            return new int[0];
        }
        if (n9.a(this.layoutManager.findViewByPosition(iFindFirstVisibleItemPosition)) < 50.0d) {
            iFindFirstVisibleItemPosition++;
        }
        if (n9.a(this.layoutManager.findViewByPosition(iFindLastVisibleItemPosition)) < 50.0d) {
            iFindLastVisibleItemPosition--;
        }
        if (iFindFirstVisibleItemPosition > iFindLastVisibleItemPosition) {
            return new int[0];
        }
        if (iFindFirstVisibleItemPosition == iFindLastVisibleItemPosition) {
            return new int[]{iFindFirstVisibleItemPosition};
        }
        int i10 = (iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition) + 1;
        int[] iArr = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            iArr[i11] = iFindFirstVisibleItemPosition;
            iFindFirstVisibleItemPosition++;
        }
        return iArr;
    }

    @Override // com.my.target.nativeads.views.PromoCardSnapHelper.CardRecyclerScrollState
    public boolean isReachedEnd() {
        return this.reachedEnd;
    }

    @Override // com.my.target.nativeads.views.PromoCardSnapHelper.CardRecyclerScrollState
    public boolean isReachedStart() {
        return this.reachedStart;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void onScrollStateChanged(int i10) {
        super.onScrollStateChanged(i10);
        boolean z10 = i10 != 0;
        this.moving = z10;
        if (z10) {
            return;
        }
        checkCardChanged();
    }

    public void renderCard(int i10) {
        g7.a aVar = this.onPromoCardSliderListener;
        if (aVar != null) {
            aVar.a(i10, getContext());
        }
    }

    @Override // com.my.target.g7
    public void restoreState(Parcelable parcelable) {
        this.layoutManager.onRestoreInstanceState(parcelable);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(RecyclerView.g gVar) {
        if (gVar instanceof PromoCardAdapter) {
            setPromoCardAdapter((PromoCardAdapter) gVar);
        } else {
            c9.a("PromoCardRecyclerView: You must use setPromoCardAdapter(PromoCardAdapter) method with custom CardRecyclerView");
        }
    }

    public void setPromoCardAdapter(PromoCardAdapter promoCardAdapter) {
        if (promoCardAdapter == null) {
            return;
        }
        this.promoCardAdapter = promoCardAdapter;
        promoCardAdapter.setClickListener(this.cardClickListener);
        setLayoutManager(this.layoutManager);
        super.swapAdapter(this.promoCardAdapter, true);
    }

    @Override // com.my.target.g7
    public void setPromoCardSliderListener(g7.a aVar) {
        this.onPromoCardSliderListener = aVar;
    }
}
