package com.google.android.gms.internal.ads;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.ContentTypes;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagingURIHelper;

/* JADX INFO: loaded from: classes2.dex */
final class zzafy {
    static final String[] zza = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", "Trailer", "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Afro-Punk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop", "Abstract", "Art Rock", "Baroque", "Bhangra", "Big beat", "Breakbeat", "Chillout", "Downtempo", "Dub", "EBM", "Eclectic", "Electro", "Electroclash", "Emo", "Experimental", "Garage", "Global", "IDM", "Illbient", "Industro-Goth", "Jam Band", "Krautrock", "Leftfield", "Lounge", "Math Rock", "New Romantic", "Nu-Breakz", "Post-Punk", "Post-Rock", "Psytrance", "Shoegaze", "Space Rock", "Trop Rock", "World Music", "Neoclassical", "Audiobook", "Audio theatre", "Neue Deutsche Welle", "Podcast", "Indie-Rock", "G-Funk", "Dubstep", "Garage Rock", "Psybient"};
    public static final /* synthetic */ int zzb = 0;

    public static zzbp zza(zzen zzenVar) {
        String str;
        String str2;
        int iZze = zzenVar.zze() + zzenVar.zzc();
        int iZze2 = zzenVar.zze();
        int i10 = (iZze2 >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC;
        zzbp zzadiVar = null;
        try {
            if (i10 == 169 || i10 == 253) {
                int i11 = iZze2 & 16777215;
                if (i11 == 6516084) {
                    int iZze3 = zzenVar.zze();
                    if (zzenVar.zze() == 1684108385) {
                        zzenVar.zzG(8);
                        String strZzw = zzenVar.zzw(iZze3 - 16);
                        zzadiVar = new zzadi("und", strZzw, strZzw);
                    } else {
                        zzee.zze("MetadataUtil", "Failed to parse comment attribute: ".concat(zzafj.zzf(iZze2)));
                    }
                    zzenVar.zzF(iZze);
                    return zzadiVar;
                }
                if (i11 == 7233901 || i11 == 7631467) {
                    zzadx zzadxVarZze = zze(iZze2, "TIT2", zzenVar);
                    zzenVar.zzF(iZze);
                    return zzadxVarZze;
                }
                if (i11 == 6516589 || i11 == 7828084) {
                    zzadx zzadxVarZze2 = zze(iZze2, "TCOM", zzenVar);
                    zzenVar.zzF(iZze);
                    return zzadxVarZze2;
                }
                if (i11 == 6578553) {
                    zzadx zzadxVarZze3 = zze(iZze2, "TDRC", zzenVar);
                    zzenVar.zzF(iZze);
                    return zzadxVarZze3;
                }
                if (i11 == 4280916) {
                    zzadx zzadxVarZze4 = zze(iZze2, "TPE1", zzenVar);
                    zzenVar.zzF(iZze);
                    return zzadxVarZze4;
                }
                if (i11 == 7630703) {
                    zzadx zzadxVarZze5 = zze(iZze2, "TSSE", zzenVar);
                    zzenVar.zzF(iZze);
                    return zzadxVarZze5;
                }
                if (i11 == 6384738) {
                    zzadx zzadxVarZze6 = zze(iZze2, "TALB", zzenVar);
                    zzenVar.zzF(iZze);
                    return zzadxVarZze6;
                }
                if (i11 == 7108978) {
                    zzadx zzadxVarZze7 = zze(iZze2, "USLT", zzenVar);
                    zzenVar.zzF(iZze);
                    return zzadxVarZze7;
                }
                if (i11 == 6776174) {
                    zzadx zzadxVarZze8 = zze(iZze2, "TCON", zzenVar);
                    zzenVar.zzF(iZze);
                    return zzadxVarZze8;
                }
                if (i11 == 6779504) {
                    zzadx zzadxVarZze9 = zze(iZze2, "TIT1", zzenVar);
                    zzenVar.zzF(iZze);
                    return zzadxVarZze9;
                }
            } else {
                if (iZze2 == 1735291493) {
                    int iZzb = zzb(zzenVar);
                    String str3 = (iZzb <= 0 || iZzb > 192) ? null : zza[iZzb - 1];
                    if (str3 != null) {
                        zzadiVar = new zzadx("TCON", null, zzfqk.zzp(str3));
                    } else {
                        zzee.zze("MetadataUtil", "Failed to parse standard genre code");
                    }
                    zzenVar.zzF(iZze);
                    return zzadiVar;
                }
                if (iZze2 == 1684632427) {
                    zzadx zzadxVarZzd = zzd(1684632427, "TPOS", zzenVar);
                    zzenVar.zzF(iZze);
                    return zzadxVarZzd;
                }
                if (iZze2 == 1953655662) {
                    zzadx zzadxVarZzd2 = zzd(1953655662, "TRCK", zzenVar);
                    zzenVar.zzF(iZze);
                    return zzadxVarZzd2;
                }
                if (iZze2 == 1953329263) {
                    zzadp zzadpVarZzc = zzc(1953329263, "TBPM", zzenVar, true, false);
                    zzenVar.zzF(iZze);
                    return zzadpVarZzc;
                }
                if (iZze2 == 1668311404) {
                    zzadp zzadpVarZzc2 = zzc(1668311404, "TCMP", zzenVar, true, true);
                    zzenVar.zzF(iZze);
                    return zzadpVarZzc2;
                }
                if (iZze2 == 1668249202) {
                    int iZze4 = zzenVar.zze();
                    if (zzenVar.zze() == 1684108385) {
                        int iZze5 = zzenVar.zze() & 16777215;
                        if (iZze5 == 13) {
                            str2 = ContentTypes.IMAGE_JPEG;
                        } else if (iZze5 == 14) {
                            str2 = ContentTypes.IMAGE_PNG;
                            iZze5 = 14;
                        } else {
                            str2 = null;
                        }
                        if (str2 == null) {
                            str = "Unrecognized cover art flags: " + iZze5;
                        } else {
                            zzenVar.zzG(4);
                            int i12 = iZze4 - 16;
                            byte[] bArr = new byte[i12];
                            zzenVar.zzB(bArr, 0, i12);
                            zzadiVar = new zzada(str2, null, 3, bArr);
                        }
                        zzenVar.zzF(iZze);
                        return zzadiVar;
                    }
                    str = "Failed to parse cover art attribute";
                    zzee.zze("MetadataUtil", str);
                    zzenVar.zzF(iZze);
                    return zzadiVar;
                }
                if (iZze2 == 1631670868) {
                    zzadx zzadxVarZze10 = zze(1631670868, "TPE2", zzenVar);
                    zzenVar.zzF(iZze);
                    return zzadxVarZze10;
                }
                if (iZze2 == 1936682605) {
                    zzadx zzadxVarZze11 = zze(1936682605, "TSOT", zzenVar);
                    zzenVar.zzF(iZze);
                    return zzadxVarZze11;
                }
                if (iZze2 == 1936679276) {
                    zzadx zzadxVarZze12 = zze(1936679276, "TSO2", zzenVar);
                    zzenVar.zzF(iZze);
                    return zzadxVarZze12;
                }
                if (iZze2 == 1936679282) {
                    zzadx zzadxVarZze13 = zze(1936679282, "TSOA", zzenVar);
                    zzenVar.zzF(iZze);
                    return zzadxVarZze13;
                }
                if (iZze2 == 1936679265) {
                    zzadx zzadxVarZze14 = zze(1936679265, "TSOP", zzenVar);
                    zzenVar.zzF(iZze);
                    return zzadxVarZze14;
                }
                if (iZze2 == 1936679791) {
                    zzadx zzadxVarZze15 = zze(1936679791, "TSOC", zzenVar);
                    zzenVar.zzF(iZze);
                    return zzadxVarZze15;
                }
                if (iZze2 == 1920233063) {
                    zzadp zzadpVarZzc3 = zzc(1920233063, "ITUNESADVISORY", zzenVar, false, false);
                    zzenVar.zzF(iZze);
                    return zzadpVarZzc3;
                }
                if (iZze2 == 1885823344) {
                    zzadp zzadpVarZzc4 = zzc(1885823344, "ITUNESGAPLESS", zzenVar, false, true);
                    zzenVar.zzF(iZze);
                    return zzadpVarZzc4;
                }
                if (iZze2 == 1936683886) {
                    zzadx zzadxVarZze16 = zze(1936683886, "TVSHOWSORT", zzenVar);
                    zzenVar.zzF(iZze);
                    return zzadxVarZze16;
                }
                if (iZze2 == 1953919848) {
                    zzadx zzadxVarZze17 = zze(1953919848, "TVSHOW", zzenVar);
                    zzenVar.zzF(iZze);
                    return zzadxVarZze17;
                }
                if (iZze2 == 757935405) {
                    String strZzw2 = null;
                    String strZzw3 = null;
                    int i13 = -1;
                    int i14 = -1;
                    while (zzenVar.zzc() < iZze) {
                        int iZzc = zzenVar.zzc();
                        int iZze6 = zzenVar.zze();
                        int iZze7 = zzenVar.zze();
                        zzenVar.zzG(4);
                        if (iZze7 == 1835360622) {
                            strZzw2 = zzenVar.zzw(iZze6 - 12);
                        } else if (iZze7 == 1851878757) {
                            strZzw3 = zzenVar.zzw(iZze6 - 12);
                        } else {
                            if (iZze7 == 1684108385) {
                                i14 = iZze6;
                            }
                            if (iZze7 == 1684108385) {
                                i13 = iZzc;
                            }
                            zzenVar.zzG(iZze6 - 12);
                        }
                    }
                    if (strZzw2 != null && strZzw3 != null && i13 != -1) {
                        zzenVar.zzF(i13);
                        zzenVar.zzG(16);
                        zzadiVar = new zzadr(strZzw2, strZzw3, zzenVar.zzw(i14 - 16));
                    }
                    zzenVar.zzF(iZze);
                    return zzadiVar;
                }
            }
            zzee.zza("MetadataUtil", "Skipped unknown metadata entry: " + zzafj.zzf(iZze2));
            zzenVar.zzF(iZze);
            return null;
        } catch (Throwable th2) {
            zzenVar.zzF(iZze);
            throw th2;
        }
    }

    private static int zzb(zzen zzenVar) {
        zzenVar.zzG(4);
        if (zzenVar.zze() == 1684108385) {
            zzenVar.zzG(8);
            return zzenVar.zzk();
        }
        zzee.zze("MetadataUtil", "Failed to parse uint8 attribute value");
        return -1;
    }

    private static zzadp zzc(int i10, String str, zzen zzenVar, boolean z10, boolean z11) {
        int iZzb = zzb(zzenVar);
        if (z11) {
            iZzb = Math.min(1, iZzb);
        }
        if (iZzb >= 0) {
            return z10 ? new zzadx(str, null, zzfqk.zzp(Integer.toString(iZzb))) : new zzadi("und", str, Integer.toString(iZzb));
        }
        zzee.zze("MetadataUtil", "Failed to parse uint8 attribute: ".concat(zzafj.zzf(i10)));
        return null;
    }

    private static zzadx zzd(int i10, String str, zzen zzenVar) {
        int iZze = zzenVar.zze();
        if (zzenVar.zze() == 1684108385 && iZze >= 22) {
            zzenVar.zzG(10);
            int iZzo = zzenVar.zzo();
            if (iZzo > 0) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(iZzo);
                String string = sb2.toString();
                int iZzo2 = zzenVar.zzo();
                if (iZzo2 > 0) {
                    string = string + PackagingURIHelper.FORWARD_SLASH_STRING + iZzo2;
                }
                return new zzadx(str, null, zzfqk.zzp(string));
            }
        }
        zzee.zze("MetadataUtil", "Failed to parse index/count attribute: ".concat(zzafj.zzf(i10)));
        return null;
    }

    private static zzadx zze(int i10, String str, zzen zzenVar) {
        int iZze = zzenVar.zze();
        if (zzenVar.zze() == 1684108385) {
            zzenVar.zzG(8);
            return new zzadx(str, null, zzfqk.zzp(zzenVar.zzw(iZze - 16)));
        }
        zzee.zze("MetadataUtil", "Failed to parse text attribute: ".concat(zzafj.zzf(i10)));
        return null;
    }
}
