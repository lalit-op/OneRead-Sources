package f9;

import android.util.Log;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.ContentTypes;
import ka.q;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f11173a = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", "Trailer", "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Afro-Punk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop", "Abstract", "Art Rock", "Baroque", "Bhangra", "Big beat", "Breakbeat", "Chillout", "Downtempo", "Dub", "EBM", "Eclectic", "Electro", "Electroclash", "Emo", "Experimental", "Garage", "Global", "IDM", "Illbient", "Industro-Goth", "Jam Band", "Krautrock", "Leftfield", "Lounge", "Math Rock", "New Romantic", "Nu-Breakz", "Post-Punk", "Post-Rock", "Psytrance", "Shoegaze", "Space Rock", "Trop Rock", "World Music", "Neoclassical", "Audiobook", "Audio theatre", "Neue Deutsche Welle", "Podcast", "Indie-Rock", "G-Funk", "Dubstep", "Garage Rock", "Psybient"};

    public static p9.e a(int i10, q qVar) {
        int iC = qVar.c();
        if (qVar.c() == 1684108385) {
            qVar.C(8);
            String strM = qVar.m(iC - 16);
            return new p9.e("und", strM, strM);
        }
        String strValueOf = String.valueOf(a.a(i10));
        Log.w("MetadataUtil", strValueOf.length() != 0 ? "Failed to parse comment attribute: ".concat(strValueOf) : new String("Failed to parse comment attribute: "));
        return null;
    }

    public static p9.a b(q qVar) {
        String strA;
        String str;
        int iC = qVar.c();
        if (qVar.c() == 1684108385) {
            int iC2 = qVar.c() & 16777215;
            if (iC2 == 13) {
                str = ContentTypes.IMAGE_JPEG;
            } else {
                str = iC2 == 14 ? ContentTypes.IMAGE_PNG : null;
            }
            if (str != null) {
                qVar.C(4);
                int i10 = iC - 16;
                byte[] bArr = new byte[i10];
                qVar.b(0, i10, bArr);
                return new p9.a(str, null, 3, bArr);
            }
            strA = alldocumentreader.office.viewer.filereader.utils.d.a(41, "Unrecognized cover art flags: ", iC2);
        } else {
            strA = "Failed to parse cover art attribute";
        }
        Log.w("MetadataUtil", strA);
        return null;
    }

    public static p9.l c(int i10, q qVar, String str) {
        int iC = qVar.c();
        if (qVar.c() == 1684108385) {
            qVar.C(8);
            return new p9.l(str, null, qVar.m(iC - 16));
        }
        String strValueOf = String.valueOf(a.a(i10));
        Log.w("MetadataUtil", strValueOf.length() != 0 ? "Failed to parse text attribute: ".concat(strValueOf) : new String("Failed to parse text attribute: "));
        return null;
    }

    public static p9.h d(int i10, String str, q qVar, boolean z10, boolean z11) {
        int iE = e(qVar);
        if (z11) {
            iE = Math.min(1, iE);
        }
        if (iE >= 0) {
            return z10 ? new p9.l(str, null, Integer.toString(iE)) : new p9.e("und", str, Integer.toString(iE));
        }
        String strValueOf = String.valueOf(a.a(i10));
        Log.w("MetadataUtil", strValueOf.length() != 0 ? "Failed to parse uint8 attribute: ".concat(strValueOf) : new String("Failed to parse uint8 attribute: "));
        return null;
    }

    public static int e(q qVar) {
        qVar.C(4);
        if (qVar.c() == 1684108385) {
            qVar.C(8);
            return qVar.r();
        }
        Log.w("MetadataUtil", "Failed to parse uint8 attribute value");
        return -1;
    }
}
