package com.google.android.gms.internal.ads;

import android.util.JsonReader;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import org.json.JSONObject;
import wa.g4;
import ya.i0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeyc {
    public final String zzA;
    public final zzbvy zzB;
    public final String zzC;
    public final JSONObject zzD;
    public final JSONObject zzE;
    public final String zzF;
    public final String zzG;
    public final String zzH;
    public final String zzI;
    public final String zzJ;
    public final boolean zzK;
    public final boolean zzL;
    public final boolean zzM;
    public final boolean zzN;
    public final boolean zzO;
    public final boolean zzP;
    public final boolean zzQ;
    public final int zzR;
    public final int zzS;
    public final boolean zzT;
    public final boolean zzU;
    public final String zzV;
    public final zzeza zzW;
    public final boolean zzX;
    public final boolean zzY;
    public final int zzZ;
    public final List zza;
    public final String zzaa;
    public final int zzab;
    public final String zzac;
    public final boolean zzad;
    public final zzbri zzae;
    public final g4 zzaf;
    public final String zzag;
    public final boolean zzah;
    public final JSONObject zzai;
    public final boolean zzaj;
    public final JSONObject zzak;
    public final boolean zzal;
    public final String zzam;
    public final boolean zzan;
    public final String zzao;
    public final String zzap;
    public final int zzb;
    public final List zzc;
    public final List zzd;
    public final List zze;
    public final int zzf;
    public final List zzg;
    public final List zzh;
    public final List zzi;
    public final List zzj;
    public final String zzk;
    public final String zzl;
    public final zzbup zzm;
    public final List zzn;
    public final List zzo;
    public final List zzp;
    public final List zzq;
    public final int zzr;
    public final List zzs;
    public final zzeyh zzt;
    public final List zzu;
    public final List zzv;
    public final JSONObject zzw;
    public final String zzx;
    public final String zzy;
    public final String zzz;

    /* JADX WARN: Code duplicated, block: B:219:0x05c5 A[PHI: r23 r74
  0x05c5: PHI (r23v77 java.util.List) = 
  (r23v5 java.util.List)
  (r23v6 java.util.List)
  (r23v7 java.util.List)
  (r23v8 java.util.List)
  (r23v9 java.util.List)
  (r23v10 java.util.List)
  (r23v11 java.util.List)
  (r23v12 java.util.List)
  (r23v13 java.util.List)
  (r23v14 java.util.List)
  (r23v15 java.util.List)
  (r23v16 java.util.List)
  (r23v17 java.util.List)
  (r23v18 java.util.List)
  (r23v19 java.util.List)
  (r23v20 java.util.List)
  (r23v21 java.util.List)
  (r23v22 java.util.List)
  (r23v23 java.util.List)
  (r23v24 java.util.List)
  (r23v25 java.util.List)
  (r23v26 java.util.List)
  (r23v27 java.util.List)
  (r23v28 java.util.List)
  (r23v29 java.util.List)
  (r23v30 java.util.List)
  (r23v31 java.util.List)
  (r23v32 java.util.List)
  (r23v33 java.util.List)
  (r23v34 java.util.List)
  (r23v35 java.util.List)
  (r23v36 java.util.List)
  (r23v37 java.util.List)
  (r23v38 java.util.List)
  (r23v39 java.util.List)
  (r23v40 java.util.List)
  (r23v41 java.util.List)
  (r23v42 java.util.List)
  (r23v43 java.util.List)
  (r23v44 java.util.List)
  (r23v45 java.util.List)
  (r23v46 java.util.List)
  (r23v47 java.util.List)
  (r23v48 java.util.List)
  (r23v49 java.util.List)
  (r23v50 java.util.List)
  (r23v51 java.util.List)
  (r23v52 java.util.List)
  (r23v53 java.util.List)
  (r23v54 java.util.List)
  (r23v55 java.util.List)
  (r23v56 java.util.List)
  (r23v57 java.util.List)
  (r23v58 java.util.List)
  (r23v59 java.util.List)
  (r23v60 java.util.List)
  (r23v61 java.util.List)
  (r23v62 java.util.List)
  (r23v63 java.util.List)
  (r23v64 java.util.List)
  (r23v65 java.util.List)
  (r23v66 java.util.List)
  (r23v67 java.util.List)
  (r23v68 java.util.List)
  (r23v69 java.util.List)
  (r23v70 java.util.List)
  (r23v71 java.util.List)
  (r23v72 java.util.List)
  (r23v73 java.util.List)
  (r23v78 java.util.List)
 binds: [B:217:0x05c0, B:214:0x05af, B:211:0x059e, B:208:0x058d, B:205:0x057c, B:202:0x056b, B:199:0x0559, B:196:0x0547, B:193:0x0535, B:190:0x0523, B:187:0x0511, B:184:0x04ff, B:181:0x04ed, B:178:0x04db, B:175:0x04c9, B:172:0x04b7, B:169:0x04a5, B:166:0x0493, B:163:0x0481, B:160:0x046f, B:157:0x045d, B:154:0x044b, B:151:0x043a, B:148:0x0428, B:145:0x0416, B:142:0x0404, B:139:0x03f2, B:136:0x03e0, B:133:0x03ce, B:130:0x03bc, B:127:0x03ab, B:124:0x0399, B:121:0x0388, B:118:0x0376, B:115:0x0364, B:112:0x0352, B:109:0x0340, B:106:0x032e, B:103:0x031c, B:100:0x030a, B:97:0x02f8, B:94:0x02e6, B:91:0x02d4, B:88:0x02c2, B:85:0x02b0, B:82:0x029e, B:79:0x028c, B:76:0x027a, B:73:0x0268, B:70:0x0257, B:67:0x0245, B:64:0x0233, B:61:0x0221, B:58:0x020f, B:55:0x01fe, B:52:0x01ec, B:49:0x01da, B:46:0x01c8, B:43:0x01b6, B:40:0x01a4, B:37:0x0192, B:34:0x0181, B:31:0x016f, B:28:0x015e, B:25:0x014c, B:22:0x013b, B:19:0x0129, B:16:0x0117, B:13:0x0105, B:11:0x00f3] A[DONT_GENERATE, DONT_INLINE]
  0x05c5: PHI (r74v71 java.util.List) = 
  (r74v1 java.util.List)
  (r74v2 java.util.List)
  (r74v3 java.util.List)
  (r74v4 java.util.List)
  (r74v5 java.util.List)
  (r74v6 java.util.List)
  (r74v7 java.util.List)
  (r74v8 java.util.List)
  (r74v9 java.util.List)
  (r74v10 java.util.List)
  (r74v11 java.util.List)
  (r74v12 java.util.List)
  (r74v13 java.util.List)
  (r74v14 java.util.List)
  (r74v15 java.util.List)
  (r74v16 java.util.List)
  (r74v17 java.util.List)
  (r74v18 java.util.List)
  (r74v19 java.util.List)
  (r74v20 java.util.List)
  (r74v21 java.util.List)
  (r74v22 java.util.List)
  (r74v23 java.util.List)
  (r74v24 java.util.List)
  (r74v25 java.util.List)
  (r74v26 java.util.List)
  (r74v27 java.util.List)
  (r74v28 java.util.List)
  (r74v29 java.util.List)
  (r74v30 java.util.List)
  (r74v31 java.util.List)
  (r74v32 java.util.List)
  (r74v33 java.util.List)
  (r74v34 java.util.List)
  (r74v35 java.util.List)
  (r74v36 java.util.List)
  (r74v37 java.util.List)
  (r74v38 java.util.List)
  (r74v39 java.util.List)
  (r74v40 java.util.List)
  (r74v41 java.util.List)
  (r74v42 java.util.List)
  (r74v43 java.util.List)
  (r74v44 java.util.List)
  (r74v45 java.util.List)
  (r74v46 java.util.List)
  (r74v47 java.util.List)
  (r74v48 java.util.List)
  (r74v49 java.util.List)
  (r74v50 java.util.List)
  (r74v51 java.util.List)
  (r74v52 java.util.List)
  (r74v53 java.util.List)
  (r74v54 java.util.List)
  (r74v55 java.util.List)
  (r74v56 java.util.List)
  (r74v57 java.util.List)
  (r74v58 java.util.List)
  (r74v59 java.util.List)
  (r74v60 java.util.List)
  (r74v61 java.util.List)
  (r74v62 java.util.List)
  (r74v63 java.util.List)
  (r74v64 java.util.List)
  (r74v65 java.util.List)
  (r74v66 java.util.List)
  (r74v67 java.util.List)
  (r74v68 java.util.List)
  (r74v69 java.util.List)
  (r74v72 java.util.List)
 binds: [B:217:0x05c0, B:214:0x05af, B:211:0x059e, B:208:0x058d, B:205:0x057c, B:202:0x056b, B:199:0x0559, B:196:0x0547, B:193:0x0535, B:190:0x0523, B:187:0x0511, B:184:0x04ff, B:181:0x04ed, B:178:0x04db, B:175:0x04c9, B:172:0x04b7, B:169:0x04a5, B:166:0x0493, B:163:0x0481, B:160:0x046f, B:157:0x045d, B:154:0x044b, B:151:0x043a, B:148:0x0428, B:145:0x0416, B:142:0x0404, B:139:0x03f2, B:136:0x03e0, B:133:0x03ce, B:130:0x03bc, B:127:0x03ab, B:124:0x0399, B:121:0x0388, B:118:0x0376, B:115:0x0364, B:112:0x0352, B:109:0x0340, B:106:0x032e, B:103:0x031c, B:100:0x030a, B:97:0x02f8, B:94:0x02e6, B:91:0x02d4, B:88:0x02c2, B:85:0x02b0, B:82:0x029e, B:79:0x028c, B:76:0x027a, B:73:0x0268, B:70:0x0257, B:67:0x0245, B:64:0x0233, B:61:0x0221, B:58:0x020f, B:55:0x01fe, B:52:0x01ec, B:49:0x01da, B:46:0x01c8, B:43:0x01b6, B:40:0x01a4, B:37:0x0192, B:34:0x0181, B:31:0x016f, B:28:0x015e, B:25:0x014c, B:22:0x013b, B:19:0x0129, B:16:0x0117, B:13:0x0105, B:11:0x00f3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:243:0x067e  */
    public zzeyc(JsonReader jsonReader) throws IOException {
        List list;
        List listC;
        byte b10;
        List listEmptyList = Collections.emptyList();
        List listEmptyList2 = Collections.emptyList();
        List listEmptyList3 = Collections.emptyList();
        List listEmptyList4 = Collections.emptyList();
        List listEmptyList5 = Collections.emptyList();
        List listEmptyList6 = Collections.emptyList();
        List listEmptyList7 = Collections.emptyList();
        List listEmptyList8 = Collections.emptyList();
        List listEmptyList9 = Collections.emptyList();
        List listEmptyList10 = Collections.emptyList();
        List listEmptyList11 = Collections.emptyList();
        List listEmptyList12 = Collections.emptyList();
        List listEmptyList13 = Collections.emptyList();
        List listEmptyList14 = Collections.emptyList();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        JSONObject jSONObject5 = new JSONObject();
        JSONObject jSONObject6 = new JSONObject();
        zzfqk zzfqkVarZzo = zzfqk.zzo();
        jsonReader.beginObject();
        JSONObject jSONObjectF = jSONObject2;
        JSONObject jSONObjectF2 = jSONObject3;
        JSONObject jSONObjectF3 = jSONObject4;
        JSONObject jSONObjectF4 = jSONObject5;
        JSONObject jSONObjectF5 = jSONObject6;
        List listC2 = zzfqkVarZzo;
        String strNextString = "";
        String strNextString2 = strNextString;
        String strNextString3 = strNextString2;
        String string = strNextString3;
        String strNextString4 = string;
        String strNextString5 = strNextString4;
        String strNextString6 = strNextString5;
        String strNextString7 = strNextString6;
        String strNextString8 = strNextString7;
        String strNextString9 = strNextString8;
        String strNextString10 = strNextString9;
        String strNextString11 = strNextString10;
        String strNextString12 = strNextString11;
        String strNextString13 = strNextString12;
        String strNextString14 = strNextString13;
        String strNextString15 = strNextString14;
        zzeyh zzeyhVar = null;
        zzbvy zzbvyVarZza = null;
        zzbri zzbriVarZza = null;
        g4 g4Var = null;
        String strNextString16 = null;
        int iNextInt = 0;
        boolean zNextBoolean = false;
        boolean zNextBoolean2 = false;
        boolean zNextBoolean3 = false;
        boolean zNextBoolean4 = false;
        boolean zNextBoolean5 = false;
        boolean zNextBoolean6 = false;
        boolean zNextBoolean7 = false;
        int iZzd = -1;
        int iNextInt2 = 0;
        boolean zNextBoolean8 = false;
        boolean zNextBoolean9 = false;
        boolean zNextBoolean10 = false;
        int iNextInt3 = 0;
        int iNextInt4 = -1;
        boolean zNextBoolean11 = false;
        boolean zNextBoolean12 = false;
        boolean zNextBoolean13 = false;
        boolean zNextBoolean14 = false;
        boolean zNextBoolean15 = false;
        boolean zNextBoolean16 = false;
        List listC3 = listEmptyList11;
        List listZza = listEmptyList12;
        List listC4 = listEmptyList13;
        List listZza2 = listEmptyList14;
        JSONObject jSONObjectF6 = jSONObject;
        String strNextString17 = strNextString15;
        String strNextString18 = strNextString17;
        zzbup zzbupVarZza = null;
        int iZzb = 0;
        int iZzc = 0;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            String str = strNextName == null ? "" : strNextName;
            switch (str.hashCode()) {
                case -2138196627:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("ad_source_instance_name")) {
                        b10 = -1;
                    } else {
                        b10 = 58;
                    }
                    break;
                case -1980587809:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("debug_signals")) {
                        b10 = -1;
                    } else {
                        b10 = Field.NUMCHARS;
                    }
                    break;
                case -1965512151:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("omid_settings")) {
                        b10 = -1;
                    } else {
                        b10 = 41;
                    }
                    break;
                case -1871425831:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("recursive_server_response_data")) {
                        b10 = -1;
                    } else {
                        b10 = Field.INCLUDETEXT;
                    }
                    break;
                case -1812055556:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("play_prewarm_options")) {
                        b10 = -1;
                    } else {
                        b10 = Field.EQ;
                    }
                    break;
                case -1776946669:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("ad_source_name")) {
                        b10 = -1;
                    } else {
                        b10 = 56;
                    }
                    break;
                case -1662989631:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("is_interscroller")) {
                        b10 = -1;
                    } else {
                        b10 = Field.AUTONUMLGL;
                    }
                    break;
                case -1620470467:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("backend_query_id")) {
                        b10 = -1;
                    } else {
                        b10 = Field.GLOSSARY;
                    }
                    break;
                case -1550155393:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("nofill_urls")) {
                        b10 = -1;
                    } else {
                        b10 = 13;
                    }
                    break;
                case -1440104884:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("is_custom_close_blocked")) {
                        b10 = -1;
                    } else {
                        b10 = Field.QUOTE;
                    }
                    break;
                case -1439500848:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("orientation")) {
                        b10 = -1;
                    } else {
                        b10 = Field.PAGEREF;
                    }
                    break;
                case -1428969291:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("enable_omid")) {
                        b10 = -1;
                    } else {
                        b10 = Field.FILLIN;
                    }
                    break;
                case -1406227629:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("buffer_click_url_as_ready_to_ping")) {
                        b10 = -1;
                    } else {
                        b10 = Field.SECTIONPAGES;
                    }
                    break;
                case -1403779768:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("showable_impression_type")) {
                        b10 = -1;
                    } else {
                        b10 = 44;
                    }
                    break;
                case -1375413093:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("ad_cover")) {
                        b10 = -1;
                    } else {
                        b10 = Field.AUTONUM;
                    }
                    break;
                case -1360811658:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("ad_sizes")) {
                        b10 = -1;
                    } else {
                        b10 = 19;
                    }
                    break;
                case -1306015996:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("adapters")) {
                        b10 = -1;
                    } else {
                        b10 = 20;
                    }
                    break;
                case -1303332046:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("test_mode_enabled")) {
                        b10 = -1;
                    } else {
                        b10 = 34;
                    }
                    break;
                case -1289032093:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("extras")) {
                        b10 = -1;
                    } else {
                        b10 = 29;
                    }
                    break;
                case -1240082064:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("ad_event_value")) {
                        b10 = -1;
                    } else {
                        b10 = Field.MACROBUTTON;
                    }
                    break;
                case -1234181075:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("allow_pub_rendered_attribution")) {
                        b10 = -1;
                    } else {
                        b10 = 30;
                    }
                    break;
                case -1168140544:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("presentation_error_urls")) {
                        b10 = -1;
                    } else {
                        b10 = 14;
                    }
                    break;
                case -1152230954:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("ad_type")) {
                        b10 = -1;
                    } else {
                        b10 = 1;
                    }
                    break;
                case -1146534047:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("is_scroll_aware")) {
                        b10 = -1;
                    } else {
                        b10 = 43;
                    }
                    break;
                case -1115838944:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("fill_urls")) {
                        b10 = -1;
                    } else {
                        b10 = 12;
                    }
                    break;
                case -1081936678:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("allocation_id")) {
                        b10 = -1;
                    } else {
                        b10 = 21;
                    }
                    break;
                case -1078050970:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("video_complete_urls")) {
                        b10 = -1;
                    } else {
                        b10 = 8;
                    }
                    break;
                case -1051269058:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("active_view")) {
                        b10 = -1;
                    } else {
                        b10 = 25;
                    }
                    break;
                case -982608540:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("valid_from_timestamp")) {
                        b10 = -1;
                    } else {
                        b10 = 10;
                    }
                    break;
                case -972056451:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("ad_source_instance_id")) {
                        b10 = -1;
                    } else {
                        b10 = 59;
                    }
                    break;
                case -776859333:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("click_urls")) {
                        b10 = -1;
                    } else {
                        b10 = 2;
                    }
                    break;
                case -544216775:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("safe_browsing")) {
                        b10 = -1;
                    } else {
                        b10 = 26;
                    }
                    break;
                case -437057161:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("imp_urls")) {
                        b10 = -1;
                    } else {
                        b10 = 3;
                    }
                    break;
                case -404433734:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("rtb_native_required_assets")) {
                        b10 = -1;
                    } else {
                        b10 = 61;
                    }
                    break;
                case -404326515:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("render_timeout_ms")) {
                        b10 = -1;
                    } else {
                        b10 = Field.ASK;
                    }
                    break;
                case -397704715:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("ad_close_time_ms")) {
                        b10 = -1;
                    } else {
                        b10 = Field.DDE;
                    }
                    break;
                case -388807511:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("content_url")) {
                        b10 = -1;
                    } else {
                        b10 = Field.BARCODE;
                    }
                    break;
                case -369773488:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("is_close_button_enabled")) {
                        b10 = -1;
                    } else {
                        b10 = Field.GOTOBUTTON;
                    }
                    break;
                case -213449460:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("force_disable_hardware_acceleration")) {
                        b10 = -1;
                    } else {
                        b10 = 64;
                    }
                    break;
                case -213424028:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("watermark")) {
                        b10 = -1;
                    } else {
                        b10 = Field.DDEAUTO;
                    }
                    break;
                case -180214626:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("native_required_asset_viewability")) {
                        b10 = -1;
                    } else {
                        b10 = Field.USERADDRESS;
                    }
                    break;
                case -154616268:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("is_offline_ad")) {
                        b10 = -1;
                    } else {
                        b10 = 60;
                    }
                    break;
                case -29338502:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("allow_custom_click_gesture")) {
                        b10 = -1;
                    } else {
                        b10 = 32;
                    }
                    break;
                case 3107:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("ad")) {
                        b10 = -1;
                    } else {
                        b10 = 18;
                    }
                    break;
                case 3355:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals(FacebookMediationAdapter.KEY_ID)) {
                        b10 = -1;
                    } else {
                        b10 = 23;
                    }
                    break;
                case 3076010:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("data")) {
                        b10 = -1;
                    } else {
                        b10 = 22;
                    }
                    break;
                case 37109963:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("request_id")) {
                        b10 = -1;
                    } else {
                        b10 = Field.INCLUDEPICTURE;
                    }
                    break;
                case 63195984:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("render_test_label")) {
                        b10 = -1;
                    } else {
                        b10 = 33;
                    }
                    break;
                case 107433883:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("qdata")) {
                        b10 = -1;
                    } else {
                        b10 = 24;
                    }
                    break;
                case 230323073:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("ad_load_urls")) {
                        b10 = -1;
                    } else {
                        b10 = 4;
                    }
                    break;
                case 418392395:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("is_closable_area_disabled")) {
                        b10 = -1;
                    } else {
                        b10 = 36;
                    }
                    break;
                case 549176928:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("presentation_error_timeout_ms")) {
                        b10 = -1;
                    } else {
                        b10 = 16;
                    }
                    break;
                case 597473788:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("debug_dialog_string")) {
                        b10 = -1;
                    } else {
                        b10 = Field.NUMWORDS;
                    }
                    break;
                case 754887508:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("container_sizes")) {
                        b10 = -1;
                    } else {
                        b10 = 17;
                    }
                    break;
                case 791122864:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("impression_type")) {
                        b10 = -1;
                    } else {
                        b10 = 5;
                    }
                    break;
                case 1010584092:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("transaction_id")) {
                        b10 = -1;
                    } else {
                        b10 = 9;
                    }
                    break;
                case 1100650276:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("rewards")) {
                        b10 = -1;
                    } else {
                        b10 = 11;
                    }
                    break;
                case 1186014765:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("cache_hit_urls")) {
                        b10 = -1;
                    } else {
                        b10 = Field.SECTION;
                    }
                    break;
                case 1321720943:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("allow_pub_owned_ad_view")) {
                        b10 = -1;
                    } else {
                        b10 = 31;
                    }
                    break;
                case 1437255331:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("ad_source_id")) {
                        b10 = -1;
                    } else {
                        b10 = Field.SYMBOL;
                    }
                    break;
                case 1637553475:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("bid_response")) {
                        b10 = -1;
                    } else {
                        b10 = Field.DATA;
                    }
                    break;
                case 1638957285:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("video_start_urls")) {
                        b10 = -1;
                    } else {
                        b10 = 6;
                    }
                    break;
                case 1686319423:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("ad_network_class_name")) {
                        b10 = -1;
                    } else {
                        b10 = Field.IMPORT;
                    }
                    break;
                case 1688341040:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("video_reward_urls")) {
                        b10 = -1;
                    } else {
                        b10 = 7;
                    }
                    break;
                case 1799285870:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("use_third_party_container_height")) {
                        b10 = -1;
                    } else {
                        b10 = 48;
                    }
                    break;
                case 1839650832:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("renderers")) {
                        b10 = -1;
                    } else {
                        b10 = 0;
                    }
                    break;
                case 1875425491:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("is_analytics_logging_enabled")) {
                        b10 = -1;
                    } else {
                        b10 = 42;
                    }
                    break;
                case 2068142375:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    if (!str.equals("rule_line_external_id")) {
                        b10 = -1;
                    } else {
                        b10 = Field.AUTONUMOUT;
                    }
                    break;
                case 2072888499:
                    listC = listEmptyList10;
                    list = listEmptyList9;
                    if (!str.equals("manual_tracking_urls")) {
                        b10 = -1;
                    } else {
                        b10 = 15;
                    }
                    break;
                default:
                    list = listEmptyList9;
                    listC = listEmptyList10;
                    b10 = -1;
                    break;
            }
            switch (b10) {
                case 0:
                    listEmptyList = i0.c(jsonReader);
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 1:
                    iZzb = zzb(jsonReader.nextString());
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 2:
                    listEmptyList2 = i0.c(jsonReader);
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 3:
                    listEmptyList3 = i0.c(jsonReader);
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 4:
                    listEmptyList4 = i0.c(jsonReader);
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 5:
                    iZzc = zzc(jsonReader.nextInt());
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 6:
                    listEmptyList5 = i0.c(jsonReader);
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 7:
                    listEmptyList6 = i0.c(jsonReader);
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 8:
                    listEmptyList7 = i0.c(jsonReader);
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 9:
                    strNextString18 = jsonReader.nextString();
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 10:
                    strNextString17 = jsonReader.nextString();
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 11:
                    zzbupVarZza = zzbup.zza(i0.d(jsonReader));
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 12:
                    listEmptyList8 = i0.c(jsonReader);
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 13:
                    listEmptyList9 = i0.c(jsonReader);
                    listEmptyList10 = listC;
                    break;
                case 14:
                    listC = i0.c(jsonReader);
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 15:
                    listC3 = i0.c(jsonReader);
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 16:
                    iNextInt = jsonReader.nextInt();
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 17:
                    listZza = zzeyd.zza(jsonReader);
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 18:
                    zzeyhVar = new zzeyh(jsonReader);
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 19:
                    listZza2 = zzeyd.zza(jsonReader);
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 20:
                    listC4 = i0.c(jsonReader);
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 21:
                    strNextString = jsonReader.nextString();
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 22:
                    jSONObjectF6 = i0.f(jsonReader);
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 23:
                    strNextString2 = jsonReader.nextString();
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 24:
                    strNextString3 = jsonReader.nextString();
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 25:
                    string = i0.f(jsonReader).toString();
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 26:
                    zzbvyVarZza = zzbvy.zza(i0.f(jsonReader));
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 27:
                    strNextString4 = jsonReader.nextString();
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 28:
                    jSONObjectF = i0.f(jsonReader);
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 29:
                    jSONObjectF2 = i0.f(jsonReader);
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 30:
                    zNextBoolean = jsonReader.nextBoolean();
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 31:
                    zNextBoolean2 = jsonReader.nextBoolean();
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 32:
                    zNextBoolean3 = jsonReader.nextBoolean();
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 33:
                    zNextBoolean4 = jsonReader.nextBoolean();
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 34:
                    zNextBoolean5 = jsonReader.nextBoolean();
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 35:
                    zNextBoolean6 = jsonReader.nextBoolean();
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 36:
                    zNextBoolean7 = jsonReader.nextBoolean();
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 37:
                    iZzd = zzd(jsonReader.nextString());
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 38:
                    iNextInt2 = jsonReader.nextInt();
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 39:
                    zNextBoolean8 = jsonReader.nextBoolean();
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 40:
                    strNextString5 = jsonReader.nextString();
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 41:
                    jSONObjectF3 = i0.f(jsonReader);
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 42:
                    zNextBoolean9 = jsonReader.nextBoolean();
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 43:
                    zNextBoolean10 = jsonReader.nextBoolean();
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 44:
                    iNextInt3 = jsonReader.nextInt();
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 45:
                    iNextInt4 = jsonReader.nextInt();
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 46:
                    strNextString6 = jsonReader.nextString();
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 47:
                    strNextString7 = jsonReader.nextString();
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 48:
                    zNextBoolean11 = jsonReader.nextBoolean();
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 49:
                    zzbriVarZza = zzbri.zza(i0.f(jsonReader));
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 50:
                    jsonReader.nextBoolean();
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 51:
                    JSONObject jSONObjectF7 = i0.f(jsonReader);
                    g4Var = new g4(jSONObjectF7.getInt("type_num"), jSONObjectF7.getInt("precision_num"), jSONObjectF7.getLong("value"), jSONObjectF7.getString("currency"));
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 52:
                    strNextString8 = jsonReader.nextString();
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 53:
                    zNextBoolean12 = jsonReader.nextBoolean();
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 54:
                    jSONObjectF4 = i0.f(jsonReader);
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 55:
                    strNextString9 = jsonReader.nextString();
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 56:
                    if (((Boolean) zzbar.zzgq.zzl()).booleanValue()) {
                        strNextString10 = jsonReader.nextString();
                    } else {
                        jsonReader.skipValue();
                    }
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 57:
                    if (((Boolean) zzbar.zzgq.zzl()).booleanValue()) {
                        strNextString11 = jsonReader.nextString();
                    } else {
                        jsonReader.skipValue();
                    }
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 58:
                    if (((Boolean) zzbar.zzgq.zzl()).booleanValue()) {
                        strNextString12 = jsonReader.nextString();
                    } else {
                        jsonReader.skipValue();
                    }
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 59:
                    if (((Boolean) zzbar.zzgq.zzl()).booleanValue()) {
                        strNextString13 = jsonReader.nextString();
                    } else {
                        jsonReader.skipValue();
                    }
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 60:
                    zNextBoolean13 = jsonReader.nextBoolean();
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 61:
                    jSONObjectF5 = i0.f(jsonReader);
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 62:
                    zNextBoolean14 = jsonReader.nextBoolean();
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 63:
                    strNextString16 = jsonReader.nextString();
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 64:
                    zNextBoolean15 = jsonReader.nextBoolean();
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 65:
                    listC2 = i0.c(jsonReader);
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 66:
                    zNextBoolean16 = jsonReader.nextBoolean();
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 67:
                    strNextString14 = jsonReader.nextString();
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                case 68:
                    strNextString15 = jsonReader.nextString();
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
                default:
                    jsonReader.skipValue();
                    listEmptyList10 = listC;
                    listEmptyList9 = list;
                    break;
            }
        }
        jsonReader.endObject();
        this.zza = listEmptyList;
        this.zzb = iZzb;
        this.zzc = listEmptyList2;
        this.zzd = listEmptyList3;
        this.zzg = listEmptyList4;
        this.zzf = iZzc;
        this.zzh = listEmptyList5;
        this.zzi = listEmptyList6;
        this.zzj = listEmptyList7;
        this.zzk = strNextString18;
        this.zzl = strNextString17;
        this.zzm = zzbupVarZza;
        this.zzn = listEmptyList8;
        this.zzo = listEmptyList9;
        this.zzp = listEmptyList10;
        this.zzq = listC3;
        this.zzr = iNextInt;
        this.zzs = listZza;
        this.zzt = zzeyhVar;
        this.zzu = listC4;
        this.zzv = listZza2;
        this.zzx = strNextString;
        this.zzw = jSONObjectF6;
        this.zzy = strNextString2;
        this.zzz = strNextString3;
        this.zzA = string;
        this.zzB = zzbvyVarZza;
        this.zzC = strNextString4;
        this.zzD = jSONObjectF;
        this.zzE = jSONObjectF2;
        this.zzK = zNextBoolean;
        this.zzL = zNextBoolean2;
        this.zzM = zNextBoolean3;
        this.zzN = zNextBoolean4;
        this.zzO = zNextBoolean5;
        this.zzP = zNextBoolean6;
        this.zzQ = zNextBoolean7;
        this.zzR = iZzd;
        this.zzS = iNextInt2;
        this.zzU = zNextBoolean8;
        this.zzV = strNextString5;
        this.zzW = new zzeza(jSONObjectF3);
        this.zzX = zNextBoolean9;
        this.zzY = zNextBoolean10;
        this.zzZ = iNextInt3;
        this.zzaa = strNextString6;
        this.zzab = iNextInt4;
        this.zzac = strNextString7;
        this.zzad = zNextBoolean11;
        this.zzae = zzbriVarZza;
        this.zzaf = g4Var;
        this.zzag = strNextString8;
        this.zzah = zNextBoolean12;
        this.zzai = jSONObjectF4;
        this.zzF = strNextString9;
        this.zzG = strNextString10;
        this.zzH = strNextString11;
        this.zzI = strNextString12;
        this.zzJ = strNextString13;
        this.zzaj = zNextBoolean13;
        this.zzak = jSONObjectF5;
        this.zzal = zNextBoolean14;
        this.zzam = strNextString16;
        this.zzan = zNextBoolean15;
        this.zze = listC2;
        this.zzT = zNextBoolean16;
        this.zzao = strNextString14;
        this.zzap = strNextString15;
    }

    public static String zza(int i10) {
        switch (i10) {
            case 1:
                return "BANNER";
            case 2:
                return "INTERSTITIAL";
            case 3:
                return "NATIVE_EXPRESS";
            case 4:
                return "NATIVE";
            case 5:
                return "REWARDED";
            case 6:
                return "APP_OPEN_AD";
            case 7:
                return "REWARDED_INTERSTITIAL";
            default:
                return "UNKNOWN";
        }
    }

    private static int zzb(String str) {
        if ("banner".equals(str)) {
            return 1;
        }
        if ("interstitial".equals(str)) {
            return 2;
        }
        if ("native_express".equals(str)) {
            return 3;
        }
        if ("native".equals(str)) {
            return 4;
        }
        if ("rewarded".equals(str)) {
            return 5;
        }
        if ("app_open_ad".equals(str)) {
            return 6;
        }
        return "rewarded_interstitial".equals(str) ? 7 : 0;
    }

    private static int zzc(int i10) {
        if (i10 == 0 || i10 == 1) {
            return i10;
        }
        return 0;
    }

    private static final int zzd(String str) {
        if ("landscape".equalsIgnoreCase(str)) {
            return 6;
        }
        return "portrait".equalsIgnoreCase(str) ? 7 : -1;
    }
}
