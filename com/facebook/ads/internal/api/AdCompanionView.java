package com.facebook.ads.internal.api;

import android.content.Context;
import android.util.AttributeSet;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;

/* JADX INFO: loaded from: classes.dex */
public class AdCompanionView extends AdComponentFrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AdCompanionViewApi f5688a;

    public AdCompanionView(Context context) {
        super(context);
        initializeSelf(context);
    }

    public AdCompanionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initializeSelf(context);
    }

    public AdCompanionView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        initializeSelf(context);
    }

    public AdCompanionViewApi getAdCompanionViewApi() {
        return this.f5688a;
    }

    public final void initializeSelf(Context context) {
        AdCompanionViewApi adCompanionViewApiCreateAdCompanionViewApi = DynamicLoaderFactory.makeLoader(context).createAdCompanionViewApi();
        this.f5688a = adCompanionViewApiCreateAdCompanionViewApi;
        attachAdComponentViewApi(adCompanionViewApiCreateAdCompanionViewApi);
        this.f5688a.initialize(this);
    }
}
