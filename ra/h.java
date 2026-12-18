package ra;

import android.os.Bundle;
import java.util.List;
import oa.l;
import oa.m;
import oa.n;
import oa.q;
import oa.s;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class h {

    @Deprecated
    public interface a {
        void onUnifiedNativeAdLoaded(h hVar);
    }

    @Deprecated
    public interface b {
    }

    public abstract void cancelUnconfirmedClick();

    public abstract void destroy();

    public abstract void enableCustomClickGesture();

    public abstract ra.b getAdChoicesInfo();

    public abstract String getAdvertiser();

    public abstract String getBody();

    public abstract String getCallToAction();

    public abstract Bundle getExtras();

    public abstract String getHeadline();

    public abstract c getIcon();

    public abstract List<c> getImages();

    public abstract oa.k getMediaContent();

    @Deprecated
    public abstract String getMediationAdapterClassName();

    public abstract List<m> getMuteThisAdReasons();

    public abstract String getPrice();

    public abstract q getResponseInfo();

    public abstract Double getStarRating();

    public abstract String getStore();

    @Deprecated
    public abstract s getVideoController();

    public abstract boolean isCustomClickGestureEnabled();

    public abstract boolean isCustomMuteThisAdEnabled();

    public abstract void muteThisAd(m mVar);

    public abstract void performClick(Bundle bundle);

    public abstract void recordCustomClickGesture();

    public abstract boolean recordImpression(Bundle bundle);

    public abstract void reportTouchEvent(Bundle bundle);

    public abstract void setMuteThisAdListener(l lVar);

    public abstract void setOnPaidEventListener(n nVar);

    public abstract void setUnconfirmedClickListener(b bVar);

    public abstract Object zza();
}
