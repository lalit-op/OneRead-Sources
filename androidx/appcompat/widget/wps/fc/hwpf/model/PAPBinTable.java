package androidx.appcompat.widget.wps.fc.hwpf.model;

import androidx.appcompat.widget.wps.fc.hwpf.model.io.HWPFFileSystem;
import androidx.appcompat.widget.wps.fc.hwpf.model.io.HWPFOutputStream;
import androidx.appcompat.widget.wps.fc.hwpf.sprm.SprmBuffer;
import androidx.appcompat.widget.wps.fc.hwpf.sprm.SprmIterator;
import androidx.appcompat.widget.wps.fc.util.Internal;
import androidx.appcompat.widget.wps.fc.util.LittleEndian;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes.dex */
@Internal
public class PAPBinTable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    protected ArrayList<PAPX> _paragraphs;

    public PAPBinTable() {
        this._paragraphs = new ArrayList<>();
    }

    public PAPBinTable(byte[] bArr, byte[] bArr2, byte[] bArr3, int i10, int i11, int i12, TextPieceTable textPieceTable) {
        this(bArr, bArr2, bArr3, i10, i11, textPieceTable);
    }

    public PAPBinTable(byte[] bArr, byte[] bArr2, byte[] bArr3, int i10, int i11, CharIndexTranslator charIndexTranslator) {
        this._paragraphs = new ArrayList<>();
        System.currentTimeMillis();
        PlexOfCps plexOfCps = new PlexOfCps(bArr2, i10, i11, 4);
        int length = plexOfCps.length();
        for (int i12 = 0; i12 < length; i12++) {
            PAPFormattedDiskPage pAPFormattedDiskPage = new PAPFormattedDiskPage(bArr, bArr3, LittleEndian.getInt(plexOfCps.getProperty(i12).getBytes()) * 512, charIndexTranslator);
            int size = pAPFormattedDiskPage.size();
            for (int i13 = 0; i13 < size; i13++) {
                PAPX papx = pAPFormattedDiskPage.getPAPX(i13);
                if (papx != null) {
                    this._paragraphs.add(papx);
                }
            }
        }
    }

    public void adjustForDelete(int i10, int i11, int i12) {
        int size = this._paragraphs.size();
        int i13 = i11 + i12;
        PAPX papx = this._paragraphs.get(i10);
        int i14 = i10;
        while (papx.getEnd() < i13) {
            i14++;
            papx = this._paragraphs.get(i14);
        }
        if (i10 != i14) {
            this._paragraphs.get(i10).setEnd(i11);
            while (true) {
                i10++;
                if (i10 >= i14) {
                    break;
                }
                PAPX papx2 = this._paragraphs.get(i10);
                papx2.setStart(i11);
                papx2.setEnd(i11);
            }
        }
        PAPX papx3 = this._paragraphs.get(i14);
        papx3.setEnd((papx3.getEnd() - i13) + i11);
        while (true) {
            i14++;
            if (i14 >= size) {
                return;
            }
            PAPX papx4 = this._paragraphs.get(i14);
            papx4.setStart(papx4.getStart() - i12);
            papx4.setEnd(papx4.getEnd() - i12);
        }
    }

    public void adjustForInsert(int i10, int i11) {
        int size = this._paragraphs.size();
        PAPX papx = this._paragraphs.get(i10);
        while (true) {
            papx.setEnd(papx.getEnd() + i11);
            i10++;
            if (i10 >= size) {
                return;
            }
            papx = this._paragraphs.get(i10);
            papx.setStart(papx.getStart() + i11);
        }
    }

    public ArrayList<PAPX> getParagraphs() {
        return this._paragraphs;
    }

    public void insert(int i10, int i11, SprmBuffer sprmBuffer) {
        SprmBuffer sprmBuffer2;
        PAPX papx = new PAPX(0, 0, sprmBuffer);
        papx.setStart(i11);
        papx.setEnd(i11);
        if (i10 == this._paragraphs.size()) {
            this._paragraphs.add(papx);
            return;
        }
        PAPX papx2 = this._paragraphs.get(i10);
        if (papx2 == null || papx2.getStart() >= i11) {
            this._paragraphs.add(i10, papx);
            return;
        }
        try {
            sprmBuffer2 = (SprmBuffer) papx2.getSprmBuf().clone();
        } catch (CloneNotSupportedException e4) {
            e4.printStackTrace();
            sprmBuffer2 = null;
        }
        PAPX papx3 = new PAPX(0, 0, sprmBuffer2);
        papx3.setStart(i11);
        papx3.setEnd(papx2.getEnd());
        papx2.setEnd(i11);
        this._paragraphs.add(i10 + 1, papx);
        this._paragraphs.add(i10 + 2, papx3);
    }

    public void rebuild(StringBuilder sb2, ComplexFileTable complexFileTable) {
        boolean z10;
        PAPX papx;
        short igrpprl;
        boolean z11;
        System.currentTimeMillis();
        if (complexFileTable != null) {
            SprmBuffer[] grpprls = complexFileTable.getGrpprls();
            for (TextPiece textPiece : complexFileTable.getTextPieceTable().getTextPieces()) {
                PropertyModifier prm = textPiece.getPieceDescriptor().getPrm();
                if (prm.isComplex() && (igrpprl = prm.getIgrpprl()) >= 0 && igrpprl < grpprls.length) {
                    SprmBuffer sprmBuffer = grpprls[igrpprl];
                    SprmIterator it = sprmBuffer.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (it.next().getType() == 1) {
                                z11 = true;
                                break;
                            }
                        } else {
                            z11 = false;
                            break;
                        }
                    }
                    if (z11) {
                        SprmBuffer sprmBuffer2 = new SprmBuffer(2);
                        sprmBuffer2.append(sprmBuffer.toByteArray());
                        this._paragraphs.add(new PAPX(textPiece.getStart(), textPiece.getEnd(), sprmBuffer2));
                    }
                }
            }
        }
        ArrayList arrayList = new ArrayList(this._paragraphs);
        Collections.sort(arrayList, PropertyNode.EndComparator.instance);
        System.currentTimeMillis();
        final IdentityHashMap identityHashMap = new IdentityHashMap();
        Iterator<PAPX> it2 = this._paragraphs.iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            identityHashMap.put(it2.next(), Integer.valueOf(i10));
            i10++;
        }
        Comparator<PAPX> comparator = new Comparator<PAPX>() { // from class: androidx.appcompat.widget.wps.fc.hwpf.model.PAPBinTable.1
            @Override // java.util.Comparator
            public int compare(PAPX papx2, PAPX papx3) {
                return ((Integer) identityHashMap.get(papx2)).compareTo((Integer) identityHashMap.get(papx3));
            }
        };
        System.currentTimeMillis();
        LinkedList linkedList = new LinkedList();
        int i11 = 0;
        int size = 0;
        for (int i12 = 0; i12 < sb2.length(); i12++) {
            char cCharAt = sb2.charAt(i12);
            if (cCharAt == '\r' || cCharAt == 7 || cCharAt == '\f') {
                int i13 = i12 + 1;
                LinkedList<PAPX> linkedList2 = new LinkedList();
                int i14 = size;
                while (true) {
                    if (i14 >= arrayList.size()) {
                        z10 = false;
                        break;
                    }
                    PAPX papx2 = (PAPX) arrayList.get(i14);
                    if (papx2.getEnd() - 1 > i12) {
                        size = i14;
                        z10 = true;
                        break;
                    } else {
                        linkedList2.add(papx2);
                        i14++;
                    }
                }
                if (!z10) {
                    size = arrayList.size() - 1;
                }
                if (linkedList2.size() == 0) {
                    papx = new PAPX(i11, i13, new SprmBuffer(2));
                } else {
                    if (linkedList2.size() == 1) {
                        PAPX papx3 = (PAPX) linkedList2.get(0);
                        if (papx3.getStart() == i11 && papx3.getEnd() == i13) {
                            linkedList.add(papx3);
                        }
                        i11 = i13;
                    }
                    Collections.sort(linkedList2, comparator);
                    SprmBuffer sprmBuffer3 = null;
                    for (PAPX papx4 : linkedList2) {
                        if (sprmBuffer3 == null) {
                            try {
                                sprmBuffer3 = (SprmBuffer) papx4.getSprmBuf().clone();
                            } catch (CloneNotSupportedException e4) {
                                throw new Error(e4);
                            }
                        } else {
                            sprmBuffer3.append(papx4.getGrpprl(), 2);
                        }
                    }
                    papx = new PAPX(i11, i13, sprmBuffer3);
                }
                linkedList.add(papx);
                i11 = i13;
            }
        }
        this._paragraphs = new ArrayList<>(linkedList);
        System.currentTimeMillis();
    }

    @Deprecated
    public void writeTo(HWPFFileSystem hWPFFileSystem, CharIndexTranslator charIndexTranslator) throws IOException {
        writeTo(hWPFFileSystem.getStream("WordDocument"), hWPFFileSystem.getStream("1Table"), charIndexTranslator);
    }

    public void writeTo(HWPFOutputStream hWPFOutputStream, HWPFOutputStream hWPFOutputStream2, CharIndexTranslator charIndexTranslator) throws IOException {
        PlexOfCps plexOfCps = new PlexOfCps(4);
        int offset = hWPFOutputStream.getOffset() % 512;
        if (offset != 0) {
            hWPFOutputStream.write(new byte[512 - offset]);
        }
        int offset2 = hWPFOutputStream.getOffset() / 512;
        ArrayList<PAPX> arrayList = this._paragraphs;
        int byteIndex = charIndexTranslator.getByteIndex(arrayList.get(arrayList.size() - 1).getEnd());
        ArrayList<PAPX> overflow = this._paragraphs;
        while (true) {
            int byteIndex2 = charIndexTranslator.getByteIndex(overflow.get(0).getStart());
            PAPFormattedDiskPage pAPFormattedDiskPage = new PAPFormattedDiskPage();
            pAPFormattedDiskPage.fill(overflow);
            hWPFOutputStream.write(pAPFormattedDiskPage.toByteArray(hWPFOutputStream2, charIndexTranslator));
            overflow = pAPFormattedDiskPage.getOverflow();
            int byteIndex3 = overflow != null ? charIndexTranslator.getByteIndex(overflow.get(0).getStart()) : byteIndex;
            byte[] bArr = new byte[4];
            int i10 = offset2 + 1;
            LittleEndian.putInt(bArr, offset2);
            plexOfCps.addProperty(new GenericPropertyNode(byteIndex2, byteIndex3, bArr));
            if (overflow == null) {
                hWPFOutputStream2.write(plexOfCps.toByteArray());
                return;
            }
            offset2 = i10;
        }
    }
}
