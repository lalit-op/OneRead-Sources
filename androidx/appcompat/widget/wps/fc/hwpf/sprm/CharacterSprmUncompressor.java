package androidx.appcompat.widget.wps.fc.hwpf.sprm;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.hwpf.model.Colorref;
import androidx.appcompat.widget.wps.fc.hwpf.model.Hyphenation;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.BorderCode;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.CharacterProperties;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.DateAndTime;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.ShadingDescriptor;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import androidx.appcompat.widget.wps.fc.util.Internal;
import androidx.appcompat.widget.wps.fc.util.LittleEndian;

/* JADX INFO: loaded from: classes.dex */
@Internal
public final class CharacterSprmUncompressor extends SprmUncompressor {
    private static boolean getCHPFlag(byte b10, boolean z10) {
        if (b10 == 0) {
            return false;
        }
        if (b10 == 1) {
            return true;
        }
        int i10 = b10 & 129;
        if (i10 == 128) {
            return z10;
        }
        if (i10 == 129) {
            return !z10;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:68:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:94:0x0273  */
    /* JADX WARN: Switch 'out' block B:68:0x01fb for B:21:0x002d already processed. Defaulting to fallback option. */
    /* JADX WARN: Switch 'out' block B:68:0x01fb for B:22:0x0030 already processed. Defaulting to fallback option. */
    /* JADX WARN: Switch 'out' block B:68:0x01fb for B:23:0x0033 already processed. Defaulting to fallback option. */
    public static void unCompressCHPOperation(CharacterProperties characterProperties, CharacterProperties characterProperties2, SprmOperation sprmOperation) {
        int operand;
        int operand2;
        int operation = sprmOperation.getOperation();
        if (operation == 12) {
            characterProperties2.setIcoHighlight((byte) sprmOperation.getOperand());
            characterProperties2.setFHighlight(SprmUncompressor.getFlag(sprmOperation.getOperand()));
        }
        if (operation == 14) {
            characterProperties2.setFcObj(sprmOperation.getOperand());
            return;
        }
        if (operation == 48) {
            characterProperties2.setIstd(sprmOperation.getOperand());
            return;
        }
        if (operation == 119) {
            characterProperties2.setUnderlineColor(new Colorref(sprmOperation.getOperand()));
            return;
        }
        if (operation == 50) {
            characterProperties2.setFBold(false);
            characterProperties2.setFItalic(false);
            characterProperties2.setFOutline(false);
            characterProperties2.setFStrike(false);
            characterProperties2.setFShadow(false);
            characterProperties2.setFSmallCaps(false);
            characterProperties2.setFCaps(false);
            characterProperties2.setFVanish(false);
            characterProperties2.setKul((byte) 0);
            characterProperties2.setIco((byte) 0);
            return;
        }
        if (operation == 51) {
            try {
                ((CharacterProperties) characterProperties.clone()).setFSpec(characterProperties2.isFSpec());
                return;
            } catch (CloneNotSupportedException unused) {
                return;
            }
        }
        switch (operation) {
            case 0:
                characterProperties2.setFRMarkDel(SprmUncompressor.getFlag(sprmOperation.getOperand()));
                break;
            case 1:
                characterProperties2.setFRMark(SprmUncompressor.getFlag(sprmOperation.getOperand()));
                break;
            case 2:
                characterProperties2.setFFldVanish(SprmUncompressor.getFlag(sprmOperation.getOperand()));
                break;
            case 3:
                characterProperties2.setFcPic(sprmOperation.getOperand());
                characterProperties2.setFSpec(true);
                break;
            case 4:
                characterProperties2.setIbstRMark((short) sprmOperation.getOperand());
                break;
            case 5:
                characterProperties2.setDttmRMark(new DateAndTime(sprmOperation.getGrpprl(), sprmOperation.getGrpprlOffset()));
                break;
            case 6:
                characterProperties2.setFData(SprmUncompressor.getFlag(sprmOperation.getOperand()));
                break;
            default:
                switch (operation) {
                    case 8:
                        int operand3 = sprmOperation.getOperand();
                        characterProperties2.setFChsDiff(SprmUncompressor.getFlag((short) (operand3 & FunctionEval.FunctionID.EXTERNAL_FUNC)));
                        characterProperties2.setChse((short) (operand3 & 16776960));
                        break;
                    case 9:
                        characterProperties2.setFSpec(true);
                        characterProperties2.setFtcSym(LittleEndian.getShort(sprmOperation.getGrpprl(), sprmOperation.getGrpprlOffset()));
                        characterProperties2.setXchSym(LittleEndian.getShort(sprmOperation.getGrpprl(), sprmOperation.getGrpprlOffset() + 2));
                        break;
                    case 10:
                        characterProperties2.setFOle2(SprmUncompressor.getFlag(sprmOperation.getOperand()));
                        break;
                    default:
                        switch (operation) {
                            case 53:
                                characterProperties2.setFBold(getCHPFlag((byte) sprmOperation.getOperand(), characterProperties.isFBold()));
                                break;
                            case 54:
                                characterProperties2.setFItalic(getCHPFlag((byte) sprmOperation.getOperand(), characterProperties.isFItalic()));
                                break;
                            case 55:
                                characterProperties2.setFStrike(getCHPFlag((byte) sprmOperation.getOperand(), characterProperties.isFStrike()));
                                break;
                            case 56:
                                characterProperties2.setFOutline(getCHPFlag((byte) sprmOperation.getOperand(), characterProperties.isFOutline()));
                                break;
                            case 57:
                                characterProperties2.setFShadow(getCHPFlag((byte) sprmOperation.getOperand(), characterProperties.isFShadow()));
                                break;
                            case 58:
                                characterProperties2.setFSmallCaps(getCHPFlag((byte) sprmOperation.getOperand(), characterProperties.isFSmallCaps()));
                                break;
                            case 59:
                                characterProperties2.setFCaps(getCHPFlag((byte) sprmOperation.getOperand(), characterProperties.isFCaps()));
                                break;
                            case 60:
                                characterProperties2.setFVanish(getCHPFlag((byte) sprmOperation.getOperand(), characterProperties.isFVanish()));
                                break;
                            case 61:
                                characterProperties2.setFtcAscii((short) sprmOperation.getOperand());
                                break;
                            case 62:
                                characterProperties2.setKul((byte) sprmOperation.getOperand());
                                break;
                            case 63:
                                int operand4 = sprmOperation.getOperand();
                                int i10 = operand4 & FunctionEval.FunctionID.EXTERNAL_FUNC;
                                if (i10 != 0) {
                                    characterProperties2.setHps(i10);
                                }
                                byte b10 = (byte) (((byte) ((65280 & operand4) >>> 8)) >>> 1);
                                if (b10 != 0) {
                                    characterProperties2.setHps(Math.max((b10 * 2) + characterProperties2.getHps(), 2));
                                }
                                byte b11 = (byte) ((16711680 & operand4) >>> 16);
                                if (b11 != 128) {
                                    characterProperties2.setHpsPos(b11);
                                }
                                boolean z10 = (operand4 & 256) > 0;
                                if (z10 && b11 != 128 && b11 != 0 && characterProperties.getHpsPos() == 0) {
                                    characterProperties2.setHps(Math.max(characterProperties2.getHps() - 2, 2));
                                }
                                if (!z10 || b11 != 0 || characterProperties.getHpsPos() == 0) {
                                }
                                operand2 = characterProperties2.getHps() + 2;
                                operand = Math.max(operand2, 2);
                                characterProperties2.setHps(operand);
                                break;
                            case 64:
                                characterProperties2.setDxaSpace(sprmOperation.getOperand());
                                break;
                            case 65:
                                characterProperties2.setLidDefault((short) sprmOperation.getOperand());
                                break;
                            case 66:
                                characterProperties2.setIco((byte) sprmOperation.getOperand());
                                break;
                            case 67:
                                operand = sprmOperation.getOperand();
                                characterProperties2.setHps(operand);
                                break;
                            case 68:
                                operand2 = (((byte) sprmOperation.getOperand()) * 2) + characterProperties2.getHps();
                                operand = Math.max(operand2, 2);
                                characterProperties2.setHps(operand);
                                break;
                            case 69:
                                characterProperties2.setHpsPos((short) sprmOperation.getOperand());
                                break;
                            case 70:
                                int operand5 = sprmOperation.getOperand();
                                short hpsPos = characterProperties.getHpsPos();
                                if (operand5 == 0) {
                                    if (hpsPos == 0) {
                                    }
                                    operand2 = characterProperties2.getHps() + 2;
                                } else if (hpsPos == 0) {
                                    operand2 = characterProperties2.getHps() - 2;
                                }
                                operand = Math.max(operand2, 2);
                                characterProperties2.setHps(operand);
                                break;
                            default:
                                switch (operation) {
                                    case 72:
                                        characterProperties2.setIss((byte) sprmOperation.getOperand());
                                        break;
                                    case 73:
                                        operand = LittleEndian.getShort(sprmOperation.getGrpprl(), sprmOperation.getGrpprlOffset());
                                        characterProperties2.setHps(operand);
                                        break;
                                    case 74:
                                        operand = Math.max(characterProperties2.getHps() + LittleEndian.getShort(sprmOperation.getGrpprl(), sprmOperation.getGrpprlOffset()), 8);
                                        characterProperties2.setHps(operand);
                                        break;
                                    case 75:
                                        characterProperties2.setHpsKern(sprmOperation.getOperand());
                                        break;
                                    default:
                                        switch (operation) {
                                            case 77:
                                                characterProperties2.setHps(characterProperties2.getHps() + ((int) ((sprmOperation.getOperand() / 100.0f) * characterProperties2.getHps())));
                                                break;
                                            case 78:
                                                characterProperties2.setHresi(new Hyphenation((short) sprmOperation.getOperand()));
                                                break;
                                            case 79:
                                                characterProperties2.setFtcAscii((short) sprmOperation.getOperand());
                                                break;
                                            case 80:
                                                characterProperties2.setFtcFE((short) sprmOperation.getOperand());
                                                break;
                                            case 81:
                                                characterProperties2.setFtcOther((short) sprmOperation.getOperand());
                                                break;
                                            default:
                                                switch (operation) {
                                                    case 83:
                                                        characterProperties2.setFDStrike(SprmUncompressor.getFlag(sprmOperation.getOperand()));
                                                        break;
                                                    case 84:
                                                        characterProperties2.setFImprint(SprmUncompressor.getFlag(sprmOperation.getOperand()));
                                                        break;
                                                    case 85:
                                                        characterProperties2.setFSpec(SprmUncompressor.getFlag(sprmOperation.getOperand()));
                                                        break;
                                                    case 86:
                                                        characterProperties2.setFObj(SprmUncompressor.getFlag(sprmOperation.getOperand()));
                                                        break;
                                                    case 87:
                                                        byte[] grpprl = sprmOperation.getGrpprl();
                                                        int grpprlOffset = sprmOperation.getGrpprlOffset();
                                                        characterProperties2.setFPropRMark(grpprl[grpprlOffset] != 0);
                                                        characterProperties2.setIbstPropRMark(LittleEndian.getShort(grpprl, grpprlOffset + 1));
                                                        characterProperties2.setDttmPropRMark(new DateAndTime(grpprl, grpprlOffset + 3));
                                                        break;
                                                    case 88:
                                                        characterProperties2.setFEmboss(SprmUncompressor.getFlag(sprmOperation.getOperand()));
                                                        break;
                                                    case 89:
                                                        characterProperties2.setSfxtText((byte) sprmOperation.getOperand());
                                                        break;
                                                    default:
                                                        switch (operation) {
                                                            case ShapeTypes.BENT_CONNECTOR_3 /* 98 */:
                                                                byte[] bArr = new byte[32];
                                                                byte[] grpprl2 = sprmOperation.getGrpprl();
                                                                int grpprlOffset2 = sprmOperation.getGrpprlOffset();
                                                                characterProperties2.setFDispFldRMark(grpprl2[grpprlOffset2] != 0);
                                                                characterProperties2.setIbstDispFldRMark(LittleEndian.getShort(grpprl2, grpprlOffset2 + 1));
                                                                characterProperties2.setDttmDispFldRMark(new DateAndTime(grpprl2, grpprlOffset2 + 3));
                                                                System.arraycopy(grpprl2, grpprlOffset2 + 7, bArr, 0, 32);
                                                                characterProperties2.setXstDispFldRMark(bArr);
                                                                break;
                                                            case ShapeTypes.BENT_CONNECTOR_4 /* 99 */:
                                                                characterProperties2.setIbstRMarkDel((short) sprmOperation.getOperand());
                                                                break;
                                                            case 100:
                                                                characterProperties2.setDttmRMarkDel(new DateAndTime(sprmOperation.getGrpprl(), sprmOperation.getGrpprlOffset()));
                                                                break;
                                                            case 101:
                                                                characterProperties2.setBrc(new BorderCode(sprmOperation.getGrpprl(), sprmOperation.getGrpprlOffset()));
                                                                break;
                                                            case 102:
                                                                characterProperties2.setShd(new ShadingDescriptor(sprmOperation.getGrpprl(), sprmOperation.getGrpprlOffset()));
                                                                break;
                                                            default:
                                                                switch (operation) {
                                                                    case 109:
                                                                        characterProperties2.setLidDefault((short) sprmOperation.getOperand());
                                                                        break;
                                                                    case 110:
                                                                        characterProperties2.setLidFE((short) sprmOperation.getOperand());
                                                                        break;
                                                                    case 111:
                                                                        characterProperties2.setIdctHint((byte) sprmOperation.getOperand());
                                                                        break;
                                                                    case ShapeTypes.BORDER_CALLOUT_2 /* 112 */:
                                                                        characterProperties2.setCv(new Colorref(sprmOperation.getOperand()));
                                                                        break;
                                                                }
                                                                break;
                                                        }
                                                        break;
                                                }
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                        break;
                }
                break;
        }
    }

    public static CharacterProperties uncompressCHP(CharacterProperties characterProperties, byte[] bArr, int i10) {
        try {
            CharacterProperties characterProperties2 = (CharacterProperties) characterProperties.clone();
            SprmIterator sprmIterator = new SprmIterator(bArr, i10);
            while (sprmIterator.hasNext()) {
                SprmOperation next = sprmIterator.next();
                if (next.getType() == 2) {
                    unCompressCHPOperation(characterProperties, characterProperties2, next);
                }
            }
            return characterProperties2;
        } catch (CloneNotSupportedException unused) {
            throw new RuntimeException("There is no way this exception should happen!!");
        }
    }
}
