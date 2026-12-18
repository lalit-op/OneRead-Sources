package androidx.appcompat.widget.wps.fc.hslf.record;

import androidx.appcompat.widget.wps.fc.hpsf.Variant;
import androidx.appcompat.widget.wps.fc.hslf.model.textproperties.AlignmentTextProp;
import androidx.appcompat.widget.wps.fc.hslf.model.textproperties.CharFlagsTextProp;
import androidx.appcompat.widget.wps.fc.hslf.model.textproperties.ParagraphFlagsTextProp;
import androidx.appcompat.widget.wps.fc.hslf.model.textproperties.TextProp;
import androidx.appcompat.widget.wps.fc.hslf.model.textproperties.TextPropCollection;
import androidx.appcompat.widget.wps.fc.util.HexDump;
import androidx.appcompat.widget.wps.fc.util.LittleEndian;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class StyleTextPropAtom extends RecordAtom {
    private static long _type = 4001;
    private byte[] _header;
    private LinkedList<TextPropCollection> charStyles;
    private boolean initialised;
    private Map<Integer, Integer> paraAutoNumberIndexs;
    private LinkedList<TextPropCollection> paragraphStyles;
    private byte[] rawContents;
    private byte[] reserved;
    public static TextProp[] paragraphTextPropTypes = {new TextProp(0, 1, "hasBullet"), new TextProp(0, 2, "hasBulletFont"), new TextProp(0, 4, "hasBulletColor"), new TextProp(0, 8, "hasBulletSize"), new ParagraphFlagsTextProp(), new TextProp(2, 128, "bullet.char"), new TextProp(2, 16, "bullet.font"), new TextProp(2, 64, "bullet.size"), new TextProp(4, 32, "bullet.color"), new AlignmentTextProp(), new TextProp(2, 256, "text.offset"), new TextProp(2, 1024, "bullet.offset"), new TextProp(2, 4096, "linespacing"), new TextProp(2, 8192, "spacebefore"), new TextProp(2, 16384, "spaceafter"), new TextProp(2, Variant.VT_RESERVED, "defaultTabSize"), new TextProp(2, 1048576, "tabStops"), new TextProp(2, 65536, "fontAlign"), new TextProp(2, 917504, "wrapFlags"), new TextProp(2, 2097152, "textDirection"), new TextProp(2, 16777216, "buletScheme"), new TextProp(2, 33554432, "bulletHasScheme")};
    public static TextProp[] characterTextPropTypes = {new TextProp(0, 1, "bold"), new TextProp(0, 2, "italic"), new TextProp(0, 4, "underline"), new TextProp(0, 8, "unused1"), new TextProp(0, 16, "shadow"), new TextProp(0, 32, "fehint"), new TextProp(0, 64, "unused2"), new TextProp(0, 128, "kumi"), new TextProp(0, 256, "unused3"), new TextProp(0, 512, "emboss"), new TextProp(0, 1024, "nibble1"), new TextProp(0, 2048, "nibble2"), new TextProp(0, 4096, "nibble3"), new TextProp(0, 8192, "nibble4"), new TextProp(0, 16384, "unused4"), new TextProp(0, Variant.VT_RESERVED, "unused5"), new CharFlagsTextProp(), new TextProp(2, 65536, "font.index"), new TextProp(0, 1048576, "pp10ext"), new TextProp(2, 2097152, "asian.font.index"), new TextProp(2, 4194304, "ansi.font.index"), new TextProp(2, 8388608, "symbol.font.index"), new TextProp(2, 131072, "font.size"), new TextProp(4, 262144, "font.color"), new TextProp(2, 524288, "superscript")};

    public StyleTextPropAtom(int i10) {
        this.initialised = false;
        this.paraAutoNumberIndexs = new HashMap();
        byte[] bArr = new byte[8];
        this._header = bArr;
        this.rawContents = new byte[0];
        this.reserved = new byte[0];
        LittleEndian.putInt(bArr, 2, (short) _type);
        LittleEndian.putInt(this._header, 4, 10);
        this.paragraphStyles = new LinkedList<>();
        this.charStyles = new LinkedList<>();
        this.paragraphStyles.add(new TextPropCollection(i10, (short) 0));
        this.charStyles.add(new TextPropCollection(i10));
        this.initialised = true;
    }

    public StyleTextPropAtom(byte[] bArr, int i10, int i11) {
        this.initialised = false;
        this.paraAutoNumberIndexs = new HashMap();
        if (i11 < 18) {
            if (bArr.length - i10 < 18) {
                throw new RuntimeException("Not enough data to form a StyleTextPropAtom (min size 18 bytes long) - found " + (bArr.length - i10));
            }
            i11 = 18;
        }
        byte[] bArr2 = new byte[8];
        this._header = bArr2;
        System.arraycopy(bArr, i10, bArr2, 0, 8);
        byte[] bArr3 = new byte[i11 - 8];
        this.rawContents = bArr3;
        System.arraycopy(bArr, i10 + 8, bArr3, 0, bArr3.length);
        this.reserved = new byte[0];
        this.paragraphStyles = new LinkedList<>();
        this.charStyles = new LinkedList<>();
    }

    private int getCharactersCovered(LinkedList<TextPropCollection> linkedList) {
        Iterator<TextPropCollection> it = linkedList.iterator();
        int charactersCovered = 0;
        while (it.hasNext()) {
            charactersCovered += it.next().getCharactersCovered();
        }
        return charactersCovered;
    }

    private void updateRawContents() {
        if (this.initialised) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            for (int i10 = 0; i10 < this.paragraphStyles.size(); i10++) {
                this.paragraphStyles.get(i10);
            }
            for (int i11 = 0; i11 < this.charStyles.size(); i11++) {
                this.charStyles.get(i11);
            }
            this.rawContents = byteArrayOutputStream.toByteArray();
        }
    }

    public TextPropCollection addCharacterTextPropCollection(int i10) {
        TextPropCollection textPropCollection = new TextPropCollection(i10);
        this.charStyles.add(textPropCollection);
        return textPropCollection;
    }

    public TextPropCollection addParagraphTextPropCollection(int i10) {
        TextPropCollection textPropCollection = new TextPropCollection(i10, (short) 0);
        this.paragraphStyles.add(textPropCollection);
        return textPropCollection;
    }

    @Override // androidx.appcompat.widget.wps.fc.hslf.record.Record
    public void dispose() {
        this._header = null;
        this.reserved = null;
        this.rawContents = null;
        Map<Integer, Integer> map = this.paraAutoNumberIndexs;
        if (map != null) {
            map.clear();
            this.paraAutoNumberIndexs = null;
        }
    }

    public int getAutoNumberIndex(int i10) {
        Integer num;
        int i11 = 0;
        if (this.paragraphStyles != null) {
            int i12 = 0;
            for (int i13 = 0; i13 < this.paragraphStyles.size(); i13++) {
                int charactersCovered = (this.paragraphStyles.get(i13).getCharactersCovered() + i12) - 1;
                if (i10 >= i12 && i10 <= charactersCovered) {
                    i11 = i13;
                    break;
                }
                i12 = charactersCovered + 1;
            }
        }
        if (i11 < 0 || i11 >= this.paraAutoNumberIndexs.size() || (num = this.paraAutoNumberIndexs.get(Integer.valueOf(i11))) == null) {
            return -1;
        }
        return num.intValue();
    }

    public LinkedList<TextPropCollection> getCharacterStyles() {
        return this.charStyles;
    }

    public int getCharacterTextLengthCovered() {
        return getCharactersCovered(this.charStyles);
    }

    public LinkedList<TextPropCollection> getParagraphStyles() {
        return this.paragraphStyles;
    }

    public int getParagraphTextLengthCovered() {
        return getCharactersCovered(this.paragraphStyles);
    }

    @Override // androidx.appcompat.widget.wps.fc.hslf.record.Record
    public long getRecordType() {
        return _type;
    }

    public void setCharacterStyles(LinkedList<TextPropCollection> linkedList) {
        this.charStyles = linkedList;
    }

    public void setParagraphStyles(LinkedList<TextPropCollection> linkedList) {
        this.paragraphStyles = linkedList;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x008b  */
    public void setParentTextSize(int i10) {
        byte[] bArr;
        TextProp textPropFindByName;
        this.paraAutoNumberIndexs.clear();
        int i11 = i10;
        int iBuildTextPropList = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        while (true) {
            byte[] bArr2 = this.rawContents;
            if (iBuildTextPropList >= bArr2.length || i12 >= i11) {
                break;
            }
            int i15 = LittleEndian.getInt(bArr2, iBuildTextPropList);
            i12 += i15;
            int i16 = iBuildTextPropList + 4;
            short s10 = LittleEndian.getShort(this.rawContents, i16);
            int i17 = i16 + 2;
            int i18 = LittleEndian.getInt(this.rawContents, i17);
            int i19 = i17 + 4;
            TextPropCollection textPropCollection = new TextPropCollection(i15, s10);
            iBuildTextPropList = i19 + textPropCollection.buildTextPropList(i18, paragraphTextPropTypes, this.rawContents, i19);
            this.paragraphStyles.add(textPropCollection);
            if (iBuildTextPropList < this.rawContents.length && i12 == i10) {
                i11++;
            }
            if (i13 > 0) {
                TextProp textPropFindByName2 = textPropCollection.findByName("paragraph_flags");
                int value = textPropFindByName2 != null ? textPropFindByName2.getValue() : 0;
                if (value == 1) {
                    i14++;
                } else {
                    TextProp textPropFindByName3 = textPropCollection.findByName("bullet.char");
                    int value2 = textPropFindByName3 != null ? textPropFindByName3.getValue() : 0;
                    if (value != 2) {
                        if (value2 == 8226 || value2 == 8211) {
                            i14++;
                        } else {
                            TextPropCollection textPropCollection2 = this.paragraphStyles.get(i13 - 1);
                            if (textPropCollection2 != null && (textPropFindByName = textPropCollection2.findByName("bullet.char")) != null) {
                                value2 = textPropFindByName.getValue();
                            }
                            if (value2 == 8226 || value2 == 8211) {
                                i14++;
                            }
                        }
                    }
                }
            }
            this.paraAutoNumberIndexs.put(Integer.valueOf(i13), Integer.valueOf(i14));
            i13++;
        }
        int i20 = i10;
        int i21 = 0;
        while (true) {
            bArr = this.rawContents;
            if (iBuildTextPropList >= bArr.length || i21 >= i20) {
                break;
            }
            int i22 = LittleEndian.getInt(bArr, iBuildTextPropList);
            i21 += i22;
            int i23 = iBuildTextPropList + 4;
            int i24 = LittleEndian.getInt(this.rawContents, i23);
            int i25 = i23 + 4;
            TextPropCollection textPropCollection3 = new TextPropCollection(i22, (short) -1);
            iBuildTextPropList = i25 + textPropCollection3.buildTextPropList(i24, characterTextPropTypes, this.rawContents, i25);
            this.charStyles.add(textPropCollection3);
            if (iBuildTextPropList < this.rawContents.length && i21 == i10) {
                i20++;
            }
        }
        if (iBuildTextPropList < bArr.length) {
            byte[] bArr3 = new byte[bArr.length - iBuildTextPropList];
            this.reserved = bArr3;
            System.arraycopy(bArr, iBuildTextPropList, bArr3, 0, bArr3.length);
        }
        this.initialised = true;
    }

    public void setRawContents(byte[] bArr) {
        this.rawContents = bArr;
        this.reserved = new byte[0];
        this.initialised = false;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("StyleTextPropAtom:\n");
        if (this.initialised) {
            stringBuffer.append("Paragraph properties\n");
            for (TextPropCollection textPropCollection : getParagraphStyles()) {
                stringBuffer.append("  chars covered: " + textPropCollection.getCharactersCovered());
                stringBuffer.append("  special mask flags: 0x" + HexDump.toHex(textPropCollection.getSpecialMask()) + "\n");
                for (TextProp textProp : textPropCollection.getTextPropList()) {
                    stringBuffer.append("    " + textProp.getName() + " = " + textProp.getValue());
                    StringBuilder sb2 = new StringBuilder(" (0x");
                    sb2.append(HexDump.toHex(textProp.getValue()));
                    sb2.append(")\n");
                    stringBuffer.append(sb2.toString());
                }
                stringBuffer.append("  para bytes that would be written: \n");
                try {
                    stringBuffer.append(HexDump.dump(new ByteArrayOutputStream().toByteArray(), 0L, 0));
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
            }
            stringBuffer.append("Character properties\n");
            for (TextPropCollection textPropCollection2 : getCharacterStyles()) {
                stringBuffer.append("  chars covered: " + textPropCollection2.getCharactersCovered());
                stringBuffer.append("  special mask flags: 0x" + HexDump.toHex(textPropCollection2.getSpecialMask()) + "\n");
                for (TextProp textProp2 : textPropCollection2.getTextPropList()) {
                    stringBuffer.append("    " + textProp2.getName() + " = " + textProp2.getValue());
                    StringBuilder sb3 = new StringBuilder(" (0x");
                    sb3.append(HexDump.toHex(textProp2.getValue()));
                    sb3.append(")\n");
                    stringBuffer.append(sb3.toString());
                }
                stringBuffer.append("  char bytes that would be written: \n");
                try {
                    stringBuffer.append(HexDump.dump(new ByteArrayOutputStream().toByteArray(), 0L, 0));
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
        } else {
            stringBuffer.append("Uninitialised, dumping Raw Style Data\n");
        }
        stringBuffer.append("  original byte stream \n");
        stringBuffer.append(HexDump.dump(this.rawContents, 0L, 0));
        return stringBuffer.toString();
    }

    public void writeOut(OutputStream outputStream) throws IOException {
        updateRawContents();
        LittleEndian.putInt(this._header, 4, this.rawContents.length + this.reserved.length);
        outputStream.write(this._header);
        outputStream.write(this.rawContents);
        outputStream.write(this.reserved);
    }
}
