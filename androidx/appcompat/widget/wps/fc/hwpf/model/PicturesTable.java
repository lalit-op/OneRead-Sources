package androidx.appcompat.widget.wps.fc.hwpf.model;

import androidx.appcompat.widget.wps.fc.ddf.DefaultEscherRecordFactory;
import androidx.appcompat.widget.wps.fc.ddf.EscherBSERecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherBlipRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherRecordFactory;
import androidx.appcompat.widget.wps.fc.hwpf.HWPFDocument;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.CharacterRun;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.InlineWordArt;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Picture;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Range;
import androidx.appcompat.widget.wps.fc.util.Internal;
import androidx.appcompat.widget.wps.fc.util.LittleEndian;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Internal
public final class PicturesTable {
    static final int BLOCK_TYPE_OFFSET = 14;
    static final int MM_MODE_TYPE_OFFSET = 6;
    static final int TYPE_HORIZONTAL_LINE = 14;
    static final int TYPE_IMAGE = 8;
    static final int TYPE_IMAGE_PASTED_FROM_CLIPBOARD = 10;
    static final int TYPE_IMAGE_PASTED_FROM_CLIPBOARD_WORD2000 = 2;
    static final int TYPE_IMAGE_WORD2000 = 0;
    private byte[] _dataStream;

    @Deprecated
    private EscherRecordHolder _dgg;
    private HWPFDocument _document;

    @Deprecated
    private FSPATable _fspa;
    private byte[] _mainStream;

    public PicturesTable(HWPFDocument hWPFDocument, byte[] bArr, byte[] bArr2) {
        this._document = hWPFDocument;
        this._dataStream = bArr;
        this._mainStream = bArr2;
    }

    @Deprecated
    public PicturesTable(HWPFDocument hWPFDocument, byte[] bArr, byte[] bArr2, FSPATable fSPATable, EscherRecordHolder escherRecordHolder) {
        this._document = hWPFDocument;
        this._dataStream = bArr;
        this._mainStream = bArr2;
        this._fspa = fSPATable;
        this._dgg = escherRecordHolder;
    }

    private static short getBlockType(byte[] bArr, int i10) {
        return LittleEndian.getShort(bArr, i10 + 14);
    }

    private static short getMmMode(byte[] bArr, int i10) {
        return LittleEndian.getShort(bArr, i10 + 6);
    }

    private boolean isBlockContainsHorizontalLine(int i10) {
        return getBlockType(this._dataStream, i10) == 14 && getMmMode(this._dataStream, i10) == 100;
    }

    private boolean isBlockContainsImage(int i10) {
        return isPictureRecognized(getBlockType(this._dataStream, i10), getMmMode(this._dataStream, i10));
    }

    private boolean isBlockContainsInlineWordArt(int i10) {
        return isInlineWordArtRecognized(getBlockType(this._dataStream, i10), getMmMode(this._dataStream, i10));
    }

    private boolean isInlineWordArtRecognized(short s10, short s11) {
        return s10 == 6 && s11 == 100;
    }

    private boolean isPictureRecognized(short s10, short s11) {
        return s10 == 8 || s10 == 10 || (s10 == 0 && s11 == 100) || (s10 == 2 && s11 == 100);
    }

    private void searchForPictures(List<EscherRecord> list, List<Picture> list2) {
        Picture picture;
        for (EscherRecord escherRecord : list) {
            if (escherRecord instanceof EscherBSERecord) {
                EscherBSERecord escherBSERecord = (EscherBSERecord) escherRecord;
                EscherBlipRecord blipRecord = escherBSERecord.getBlipRecord();
                if (blipRecord != null) {
                    picture = new Picture(blipRecord.getPicturedata());
                } else if (escherBSERecord.getOffset() > 0) {
                    EscherRecordFactory defaultEscherRecordFactory = new DefaultEscherRecordFactory();
                    EscherRecord escherRecordCreateRecord = defaultEscherRecordFactory.createRecord(this._mainStream, escherBSERecord.getOffset());
                    if (escherRecordCreateRecord instanceof EscherBlipRecord) {
                        escherRecordCreateRecord.fillFields(this._mainStream, escherBSERecord.getOffset(), defaultEscherRecordFactory);
                        picture = new Picture(((EscherBlipRecord) escherRecordCreateRecord).getPicturedata());
                    }
                }
                list2.add(picture);
            }
            searchForPictures(escherRecord.getChildRecords(), list2);
        }
    }

    public InlineWordArt extracInlineWordArt(CharacterRun characterRun) {
        if (hasInlineWordArt(characterRun)) {
            return new InlineWordArt(this._dataStream, characterRun.getPicOffset());
        }
        return null;
    }

    public Picture extractPicture(String str, CharacterRun characterRun, boolean z10) {
        if (hasPicture(characterRun)) {
            try {
                return new Picture(str, characterRun.getPicOffset(), this._dataStream, z10);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public List<Picture> getAllPictures(String str) {
        Picture pictureExtractPicture;
        ArrayList arrayList = new ArrayList();
        Range overallRange = this._document.getOverallRange();
        for (int i10 = 0; i10 < overallRange.numCharacterRuns(); i10++) {
            CharacterRun characterRun = overallRange.getCharacterRun(i10);
            if (characterRun != null && (pictureExtractPicture = extractPicture(str, characterRun, false)) != null) {
                arrayList.add(pictureExtractPicture);
            }
        }
        searchForPictures(this._dgg.getEscherRecords(), arrayList);
        return arrayList;
    }

    public boolean hasEscherPicture(CharacterRun characterRun) {
        return (!characterRun.isSpecialCharacter() || characterRun.isObj() || characterRun.isOle2() || characterRun.isData() || !characterRun.text().startsWith("\b")) ? false : true;
    }

    public boolean hasHorizontalLine(CharacterRun characterRun) {
        if (characterRun.isSpecialCharacter() && "\u0001".equals(characterRun.text())) {
            return isBlockContainsHorizontalLine(characterRun.getPicOffset());
        }
        return false;
    }

    public boolean hasInlineWordArt(CharacterRun characterRun) {
        if (characterRun == null || !characterRun.isSpecialCharacter() || characterRun.isObj() || characterRun.isOle2() || characterRun.isData() || (!"\u0001".equals(characterRun.text()) && !"\u0001\u0015".equals(characterRun.text()))) {
            return false;
        }
        return isBlockContainsInlineWordArt(characterRun.getPicOffset());
    }

    public boolean hasPicture(CharacterRun characterRun) {
        if (characterRun == null || !characterRun.isSpecialCharacter() || characterRun.isObj() || characterRun.isOle2() || characterRun.isData() || (!"\u0001".equals(characterRun.text()) && !"\u0001\u0015".equals(characterRun.text()))) {
            return false;
        }
        return isBlockContainsImage(characterRun.getPicOffset());
    }
}
