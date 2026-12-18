package androidx.appcompat.widget.wps.fc.hwpf.usermodel;

import androidx.appcompat.widget.wps.fc.hwpf.model.BookmarksTables;
import androidx.appcompat.widget.wps.fc.hwpf.model.GenericPropertyNode;
import androidx.appcompat.widget.wps.fc.hwpf.model.PropertyNode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class BookmarksImpl implements Bookmarks {
    private final BookmarksTables bookmarksTables;
    private Map<Integer, List<GenericPropertyNode>> sortedDescriptors = null;
    private int[] sortedStartPositions = null;

    public final class BookmarkImpl implements POIBookmark {
        private final GenericPropertyNode first;

        private BookmarkImpl(GenericPropertyNode genericPropertyNode) {
            this.first = genericPropertyNode;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || BookmarkImpl.class != obj.getClass()) {
                return false;
            }
            GenericPropertyNode genericPropertyNode = this.first;
            GenericPropertyNode genericPropertyNode2 = ((BookmarkImpl) obj).first;
            if (genericPropertyNode == null) {
                if (genericPropertyNode2 != null) {
                    return false;
                }
            } else if (!genericPropertyNode.equals(genericPropertyNode2)) {
                return false;
            }
            return true;
        }

        @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.POIBookmark
        public int getEnd() {
            try {
                return BookmarksImpl.this.bookmarksTables.getDescriptorLim(BookmarksImpl.this.bookmarksTables.getDescriptorFirstIndex(this.first)).getStart();
            } catch (IndexOutOfBoundsException unused) {
                return this.first.getEnd();
            }
        }

        @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.POIBookmark
        public String getName() {
            try {
                return BookmarksImpl.this.bookmarksTables.getName(BookmarksImpl.this.bookmarksTables.getDescriptorFirstIndex(this.first));
            } catch (ArrayIndexOutOfBoundsException unused) {
                return "";
            }
        }

        @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.POIBookmark
        public int getStart() {
            return this.first.getStart();
        }

        public int hashCode() {
            GenericPropertyNode genericPropertyNode = this.first;
            return (genericPropertyNode == null ? 0 : genericPropertyNode.hashCode()) + 31;
        }

        @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.POIBookmark
        public void setName(String str) {
            BookmarksImpl.this.bookmarksTables.setName(BookmarksImpl.this.bookmarksTables.getDescriptorFirstIndex(this.first), str);
        }

        public String toString() {
            return "Bookmark [" + getStart() + "; " + getEnd() + "): name: " + getName();
        }
    }

    public BookmarksImpl(BookmarksTables bookmarksTables) {
        this.bookmarksTables = bookmarksTables;
    }

    private POIBookmark getBookmark(GenericPropertyNode genericPropertyNode) {
        return new BookmarkImpl(genericPropertyNode);
    }

    private void updateSortedDescriptors() {
        if (this.sortedDescriptors != null) {
            return;
        }
        HashMap map = new HashMap();
        int i10 = 0;
        for (int i11 = 0; i11 < this.bookmarksTables.getDescriptorsFirstCount(); i11++) {
            GenericPropertyNode descriptorFirst = this.bookmarksTables.getDescriptorFirst(i11);
            Integer numValueOf = Integer.valueOf(descriptorFirst.getStart());
            List linkedList = (List) map.get(numValueOf);
            if (linkedList == null) {
                linkedList = new LinkedList();
                map.put(numValueOf, linkedList);
            }
            linkedList.add(descriptorFirst);
        }
        int[] iArr = new int[map.size()];
        for (Map.Entry entry : map.entrySet()) {
            int i12 = i10 + 1;
            iArr[i10] = ((Integer) entry.getKey()).intValue();
            ArrayList arrayList = new ArrayList((Collection) entry.getValue());
            Collections.sort(arrayList, PropertyNode.EndComparator.instance);
            entry.setValue(arrayList);
            i10 = i12;
        }
        Arrays.sort(iArr);
        this.sortedDescriptors = map;
        this.sortedStartPositions = iArr;
    }

    @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.Bookmarks
    public POIBookmark getBookmark(int i10) {
        return getBookmark(this.bookmarksTables.getDescriptorFirst(i10));
    }

    public List<POIBookmark> getBookmarksAt(int i10) {
        updateSortedDescriptors();
        List<GenericPropertyNode> list = this.sortedDescriptors.get(Integer.valueOf(i10));
        if (list == null || list.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<GenericPropertyNode> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(getBookmark(it.next()));
        }
        return Collections.unmodifiableList(arrayList);
    }

    @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.Bookmarks
    public int getBookmarksCount() {
        return this.bookmarksTables.getDescriptorsFirstCount();
    }

    @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.Bookmarks
    public Map<Integer, List<POIBookmark>> getBookmarksStartedBetween(int i10, int i11) {
        updateSortedDescriptors();
        int iBinarySearch = Arrays.binarySearch(this.sortedStartPositions, i10);
        if (iBinarySearch < 0) {
            iBinarySearch = -(iBinarySearch + 1);
        }
        int iBinarySearch2 = Arrays.binarySearch(this.sortedStartPositions, i11);
        if (iBinarySearch2 < 0) {
            iBinarySearch2 = -(iBinarySearch2 + 1);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        while (iBinarySearch < iBinarySearch2) {
            int i12 = this.sortedStartPositions[iBinarySearch];
            if (i12 >= i10) {
                if (i12 >= i11) {
                    break;
                }
                List<POIBookmark> bookmarksAt = getBookmarksAt(i12);
                if (bookmarksAt != null) {
                    linkedHashMap.put(Integer.valueOf(i12), bookmarksAt);
                }
            }
            iBinarySearch++;
        }
        return Collections.unmodifiableMap(linkedHashMap);
    }
}
