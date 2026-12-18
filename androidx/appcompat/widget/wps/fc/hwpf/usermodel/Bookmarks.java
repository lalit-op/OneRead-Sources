package androidx.appcompat.widget.wps.fc.hwpf.usermodel;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface Bookmarks {
    POIBookmark getBookmark(int i10);

    int getBookmarksCount();

    Map<Integer, List<POIBookmark>> getBookmarksStartedBetween(int i10, int i11);
}
