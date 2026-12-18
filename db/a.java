package db;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import java.util.List;
import oa.k;
import oa.l;
import oa.m;
import oa.n;
import oa.q;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: db.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0099a {
        public abstract List<b> getImages();

        public abstract CharSequence getText();
    }

    public static abstract class b {
        public abstract Drawable getDrawable();

        public abstract double getScale();

        public abstract Uri getUri();
    }

    public interface c {
        void onNativeAdLoaded(a aVar);
    }

    public interface d {
    }

    public abstract void cancelUnconfirmedClick();

    public abstract void destroy();

    @Deprecated
    public abstract void enableCustomClickGesture();

    public abstract AbstractC0099a getAdChoicesInfo();

    public abstract String getAdvertiser();

    public abstract String getBody();

    public abstract String getCallToAction();

    public abstract Bundle getExtras();

    public abstract String getHeadline();

    public abstract b getIcon();

    public abstract List<b> getImages();

    public abstract k getMediaContent();

    public abstract List<m> getMuteThisAdReasons();

    public abstract String getPrice();

    public abstract q getResponseInfo();

    public abstract Double getStarRating();

    public abstract String getStore();

    @Deprecated
    public abstract boolean isCustomClickGestureEnabled();

    public abstract boolean isCustomMuteThisAdEnabled();

    public abstract void muteThisAd(m mVar);

    public abstract void performClick(Bundle bundle);

    @Deprecated
    public abstract void recordCustomClickGesture();

    public abstract boolean recordImpression(Bundle bundle);

    public abstract void reportTouchEvent(Bundle bundle);

    public abstract void setMuteThisAdListener(l lVar);

    public abstract void setOnPaidEventListener(n nVar);

    public abstract void setUnconfirmedClickListener(d dVar);

    public abstract Object zza();
}
