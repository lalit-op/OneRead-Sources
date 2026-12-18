package androidx.appcompat.widget.wps.fc.hslf.model;

import androidx.appcompat.widget.wps.fc.ddf.EscherRecord;
import androidx.appcompat.widget.wps.fc.hslf.record.ExHyperlink;
import androidx.appcompat.widget.wps.fc.hslf.record.ExObjList;
import androidx.appcompat.widget.wps.fc.hslf.record.InteractiveInfo;
import androidx.appcompat.widget.wps.fc.hslf.record.InteractiveInfoAtom;
import androidx.appcompat.widget.wps.fc.hslf.record.Record;
import androidx.appcompat.widget.wps.fc.hslf.record.TxInteractiveInfoAtom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class Hyperlink {
    public static final byte LINK_FIRSTSLIDE = 2;
    public static final byte LINK_LASTSLIDE = 3;
    public static final byte LINK_NEXTSLIDE = 0;
    public static final byte LINK_NULL = -1;
    public static final byte LINK_PREVIOUSSLIDE = 1;
    public static final byte LINK_URL = 8;
    private String address;
    private int endIndex;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private int f2514id = -1;
    private int startIndex;
    private String title;
    private int type;

    public static Hyperlink find(Shape shape) {
        ArrayList arrayList = new ArrayList();
        ExObjList exObjList = shape.getSheet().getSlideShow().getDocumentRecord().getExObjList();
        if (exObjList == null) {
            return null;
        }
        Iterator<EscherRecord> childIterator = shape.getSpContainer().getChildIterator();
        while (childIterator.hasNext()) {
            EscherRecord next = childIterator.next();
            if (next.getRecordId() == -4079) {
                byte[] bArrSerialize = next.serialize();
                Record[] recordArrFindChildRecords = Record.findChildRecords(bArrSerialize, 8, bArrSerialize.length - 8);
                if (recordArrFindChildRecords != null) {
                    find(recordArrFindChildRecords, exObjList, arrayList);
                }
            }
        }
        if (arrayList.size() == 1) {
            return (Hyperlink) arrayList.get(0);
        }
        return null;
    }

    private static void find(Record[] recordArr, ExObjList exObjList, List list) {
        int i10 = 0;
        while (i10 < recordArr.length) {
            Record record = recordArr[i10];
            if (record instanceof InteractiveInfo) {
                InteractiveInfoAtom interactiveInfoAtom = ((InteractiveInfo) record).getInteractiveInfoAtom();
                ExHyperlink exHyperlink = exObjList.get(interactiveInfoAtom.getHyperlinkID());
                if (exHyperlink != null) {
                    Hyperlink hyperlink = new Hyperlink();
                    hyperlink.title = exHyperlink.getLinkTitle();
                    hyperlink.address = exHyperlink.getLinkURL();
                    hyperlink.type = interactiveInfoAtom.getAction();
                    i10++;
                    if (i10 < recordArr.length) {
                        Record record2 = recordArr[i10];
                        if (record2 instanceof TxInteractiveInfoAtom) {
                            TxInteractiveInfoAtom txInteractiveInfoAtom = (TxInteractiveInfoAtom) record2;
                            hyperlink.startIndex = txInteractiveInfoAtom.getStartIndex();
                            hyperlink.endIndex = txInteractiveInfoAtom.getEndIndex();
                        }
                    }
                    list.add(hyperlink);
                }
            }
            i10++;
        }
    }

    public static Hyperlink[] find(TextRun textRun) {
        ArrayList arrayList = new ArrayList();
        ExObjList exObjList = textRun.getSheet().getSlideShow().getDocumentRecord().getExObjList();
        if (exObjList == null) {
            return null;
        }
        Record[] recordArr = textRun._records;
        if (recordArr != null) {
            find(recordArr, exObjList, arrayList);
        }
        if (arrayList.size() <= 0) {
            return null;
        }
        Hyperlink[] hyperlinkArr = new Hyperlink[arrayList.size()];
        arrayList.toArray(hyperlinkArr);
        return hyperlinkArr;
    }

    public String getAddress() {
        return this.address;
    }

    public int getEndIndex() {
        return this.endIndex;
    }

    public int getId() {
        return this.f2514id;
    }

    public int getStartIndex() {
        return this.startIndex;
    }

    public String getTitle() {
        return this.title;
    }

    public int getType() {
        return this.type;
    }

    public void setAddress(String str) {
        this.address = str;
    }

    public void setId(int i10) {
        this.f2514id = i10;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setType(int i10) {
        String str;
        this.type = i10;
        if (i10 == 0) {
            this.title = "NEXT";
            str = "1,-1,NEXT";
        } else if (i10 == 1) {
            this.title = "PREV";
            str = "1,-1,PREV";
        } else if (i10 == 2) {
            this.title = "FIRST";
            str = "1,-1,FIRST";
        } else if (i10 != 3) {
            str = "";
            this.title = "";
        } else {
            this.title = "LAST";
            str = "1,-1,LAST";
        }
        this.address = str;
    }
}
