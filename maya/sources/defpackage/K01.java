package defpackage;

import android.media.MediaMetadataRetriever;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.io.FileInputStream;
import java.util.Arrays;
import java.util.Locale;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class K01 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ String S;
    public final /* synthetic */ JSONObject T;
    public final /* synthetic */ MayaForegroundService U;
    public final /* synthetic */ File V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K01(String str, JSONObject jSONObject, MayaForegroundService mayaForegroundService, File file, CS cs) {
        super(2, cs);
        this.S = str;
        this.T = jSONObject;
        this.U = mayaForegroundService;
        this.V = file;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((K01) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        K01 k01 = new K01(this.S, this.T, this.U, this.V, cs);
        k01.R = obj;
        return k01;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Can't wrap try/catch for region: R(4:(3:(1:15)(2:244|(1:246)(3:247|(3:275|(4:277|(5:285|(2:(1:289)(1:290)|286)|291|292|281)(1:279)|280|281)(2:293|(2:300|(1:302)(2:303|(2:312|(1:314)(15:315|(2:317|(1:319)(2:320|(1:322)))|323|(2:325|(4:327|(1:329)(4:335|(1:337)|338|339)|330|(1:332)(9:333|334|(4:18|(1:242)(2:22|(1:241)(3:26|27|(4:33|(2:35|(2:37|(4:41|42|46|(1:48))))(1:160)|159|(0))(1:161)))|31|(0)(0))(1:243)|49|50|51|(1:53)(1:67)|54|55)))|340|(2:342|(9:344|334|(0)(0)|49|50|51|(0)(0)|54|55))(1:355)|345|(1:354)(1:353)|(0)(0)|49|50|51|(0)(0)|54|55))(1:311)))(1:299))|282)(1:253)|254))|54|55)|50|51|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x052d, code lost:
    
        if (r0.equals("audio/ogg") == false) goto L377;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0535, code lost:
    
        if (r0.equals(r12) == false) goto L377;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x058c, code lost:
    
        r8 = new defpackage.C2529Yi(r12, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x053d, code lost:
    
        if (r0.equals("audio/mp3") == false) goto L377;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0547, code lost:
    
        if (r0.equals("audio/m4a") == false) goto L377;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0551, code lost:
    
        if (r0.equals("audio/amr") == false) goto L377;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0559, code lost:
    
        if (r0.equals(r13) == false) goto L377;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0563, code lost:
    
        if (r0.equals("audio/x-vorbis+ogg") == false) goto L377;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x056d, code lost:
    
        if (r0.equals("audio/x-wav") == false) goto L377;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x057e, code lost:
    
        if (r0.equals("audio/x-mp3") == false) goto L377;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0588, code lost:
    
        if (r0.equals("audio/x-m4a") == false) goto L377;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0599, code lost:
    
        if (r0.equals("audio/x-aac") == false) goto L377;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x05aa, code lost:
    
        if (r0.equals("audio/mpeg3") == false) goto L377;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x05b4, code lost:
    
        if (r0.equals("audio/3gpp2") == false) goto L377;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x05be, code lost:
    
        if (r0.equals("audio/vorbis") == false) goto L377;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x05c8, code lost:
    
        if (r0.equals("audio/x-opus") != false) goto L370;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x05d1, code lost:
    
        if (r0.equals("audio/x-mpeg") == false) goto L377;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x05e2, code lost:
    
        if (r0.equals("audio/x-flac") == false) goto L377;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x05f2, code lost:
    
        if (r0.equals("audio/x-aiff") == false) goto L377;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0602, code lost:
    
        if (r0.equals("application/ogg") == false) goto L377;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x060b, code lost:
    
        if (r0.equals("application/x-ogg") == false) goto L377;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x061a, code lost:
    
        if (r0.equals("audio/amr-wb") == false) goto L377;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x02de, code lost:
    
        if (r1.equals("webp") == false) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x02e1, code lost:
    
        r2 = "Ogg";
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0417, code lost:
    
        r16 = r0;
        r1 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x02eb, code lost:
    
        if (r1.equals("wave") == false) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x037c, code lost:
    
        r1 = new defpackage.C2529Yi("audio/wav", r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0310, code lost:
    
        if (r1.equals("jpeg") == false) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x0328, code lost:
    
        if (r1.equals("aiff") == false) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x032b, code lost:
    
        r2 = "Ogg";
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x0439, code lost:
    
        r1 = new defpackage.C2529Yi("audio/aiff", "AIFF");
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x0335, code lost:
    
        if (r1.equals("aifc") == false) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x035e, code lost:
    
        if (r1.equals("zip") == false) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x0378, code lost:
    
        if (r1.equals("wav") == false) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x0389, code lost:
    
        if (r1.equals("txt") == false) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x0393, code lost:
    
        if (r1.equals("png") == false) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x039d, code lost:
    
        if (r1.equals("pdf") == false) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x03a7, code lost:
    
        if (r1.equals("ogg") == false) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x03b5, code lost:
    
        r2 = "Ogg";
        r1 = new defpackage.C2529Yi("audio/ogg", r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x03b1, code lost:
    
        if (r1.equals("oga") == false) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x03cc, code lost:
    
        if (r1.equals("mp4") == false) goto L221;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x03fb, code lost:
    
        r1 = new defpackage.C2529Yi(r12, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x03ed, code lost:
    
        if (r1.equals("m4b") == false) goto L221;
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x03f8, code lost:
    
        if (r1.equals("m4a") == false) goto L221;
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x0409, code lost:
    
        if (r1.equals("jpg") == false) goto L221;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x0414, code lost:
    
        if (r1.equals("gif") == false) goto L221;
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x0436, code lost:
    
        if (r1.equals("aif") == false) goto L221;
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x0448, code lost:
    
        if (r1.equals("aac") == false) goto L221;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x0467, code lost:
    
        if (r1.equals("3gp") == false) goto L259;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x0480, code lost:
    
        if (r1.equals("3ga") == false) goto L259;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x04db, code lost:
    
        if (r0.equals("audio/wave") == false) goto L377;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0571, code lost:
    
        r8 = new defpackage.C2529Yi("audio/wav", r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x06b3, code lost:
    
        r2 = (r0.longValue() + 500) / 1000;
        r6 = 60;
        r10 = java.lang.String.format(java.util.Locale.US, "%d:%02d", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Long.valueOf(r2 / r6), java.lang.Long.valueOf(r2 % r6)}, 2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x04e5, code lost:
    
        if (r0.equals("audio/opus") == false) goto L377;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x060e, code lost:
    
        r8 = new defpackage.C2529Yi("audio/ogg", r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x04ef, code lost:
    
        if (r0.equals("audio/mpeg") == false) goto L377;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x05d4, code lost:
    
        r8 = new defpackage.C2529Yi("audio/mp3", "MP3");
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x04f7, code lost:
    
        if (r0.equals("audio/flac") == false) goto L377;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x05e5, code lost:
    
        r8 = new defpackage.C2529Yi("audio/flac", "FLAC");
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x04ff, code lost:
    
        if (r0.equals("audio/aiff") == false) goto L377;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x05f5, code lost:
    
        r8 = new defpackage.C2529Yi("audio/aiff", "AIFF");
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0509, code lost:
    
        if (r0.equals("audio/aacp") == false) goto L377;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x059d, code lost:
    
        r8 = new defpackage.C2529Yi(r13, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0513, code lost:
    
        if (r0.equals("audio/3gpp") == false) goto L377;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x061d, code lost:
    
        r8 = new defpackage.C2633Zi(r23);
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x051d, code lost:
    
        if (r0.equals("audio/vnd.wave") == false) goto L377;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0525, code lost:
    
        if (r0.equals("audio/wav") == false) goto L377;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:27:0x02cb. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0636  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0639  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0671  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0673  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x049a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x066e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0692 A[Catch: all -> 0x0697, Exception -> 0x06a2, TRY_LEAVE, TryCatch #8 {Exception -> 0x06a2, all -> 0x0697, blocks: (B:51:0x0683, B:53:0x0692), top: B:50:0x0683 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x06a8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0699  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Object rk1;
        String str;
        String str2;
        String str3;
        String str4;
        char c;
        String str5;
        Object obj2;
        String sb;
        int length;
        String str6;
        int i;
        MediaMetadataRetriever mediaMetadataRetriever;
        Long l;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        Object obj3;
        C2425Xi c2425Xi;
        Object obj4;
        String obj5;
        File file = this.V;
        LX2.c(obj);
        byte[] bArr = new byte[64];
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                int read = fileInputStream.read(bArr);
                PZ2.s(fileInputStream, null);
                rk1 = new Integer(read);
            } finally {
            }
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object num = new Integer(0);
        if (rk1 instanceof RK1) {
            rk1 = num;
        }
        int intValue = ((Number) rk1).intValue();
        byte[] copyOf = intValue > 0 ? Arrays.copyOf(bArr, intValue) : new byte[0];
        String optString = this.T.optString("mime");
        int length2 = copyOf.length;
        C2425Xi c2425Xi2 = C2425Xi.a;
        String str12 = "audio/mp4";
        try {
            try {
                if (length2 < 4) {
                    str3 = "3GP";
                    str5 = "WMA";
                    str2 = "M4A";
                    obj2 = null;
                } else if (AbstractC5587lU2.a(0, "%PDF", copyOf)) {
                    str3 = "3GP";
                    obj2 = c2425Xi2;
                    str5 = "WMA";
                    str2 = "M4A";
                } else {
                    int i2 = copyOf[0] & 255;
                    if ((i2 == 255 && (copyOf[1] & 255) == 216 && (copyOf[2] & 255) == 255) || ((i2 == 137 && AbstractC5587lU2.a(1, "PNG", copyOf)) || AbstractC5587lU2.a(0, "GIF8", copyOf) || ((AbstractC5587lU2.a(0, "PK", copyOf) && 1 <= (i = copyOf[2] & 255) && i < 9) || (AbstractC5587lU2.a(0, "RIFF", copyOf) && copyOf.length >= 12 && (AbstractC5587lU2.a(8, "AVI ", copyOf) || AbstractC5587lU2.a(8, "WEBP", copyOf)))))) {
                        str3 = "3GP";
                        obj2 = c2425Xi2;
                    } else {
                        if (AbstractC5587lU2.a(0, "OggS", copyOf)) {
                            if (8 <= copyOf.length && (length = copyOf.length - 8) >= 0) {
                                str = "3GP";
                                for (int i3 = 0; !AbstractC5587lU2.a(i3, "OpusHead", copyOf); i3++) {
                                    if (i3 != length) {
                                    }
                                }
                                str6 = "Opus (Ogg)";
                                obj2 = new C2529Yi("audio/ogg", str6);
                            } else {
                                str = "3GP";
                            }
                            str6 = "Ogg";
                            obj2 = new C2529Yi("audio/ogg", str6);
                        } else {
                            str = "3GP";
                            if (AbstractC5587lU2.a(0, "RIFF", copyOf) && copyOf.length >= 12 && AbstractC5587lU2.a(8, "WAVE", copyOf)) {
                                obj2 = new C2529Yi("audio/wav", "WAV");
                            } else if (AbstractC5587lU2.a(0, "fLaC", copyOf)) {
                                obj2 = new C2529Yi("audio/flac", "FLAC");
                            } else if (AbstractC5587lU2.a(0, "FORM", copyOf) && copyOf.length >= 12 && (AbstractC5587lU2.a(8, "AIFF", copyOf) || AbstractC5587lU2.a(8, "AIFC", copyOf))) {
                                obj2 = new C2529Yi("audio/aiff", "AIFF");
                            } else if (AbstractC5587lU2.a(0, "ID3", copyOf)) {
                                obj2 = new C2529Yi("audio/mp3", "MP3");
                            } else {
                                if ((copyOf[0] & 255) == 255) {
                                    byte b = copyOf[1];
                                    if ((b & 246) == 240) {
                                        obj2 = new C2529Yi("audio/aac", "AAC");
                                    } else if ((b & 224) == 224) {
                                        obj2 = new C2529Yi("audio/mp3", "MP3");
                                    }
                                }
                                if (copyOf.length >= 12) {
                                    if (AbstractC5587lU2.a(4, "ftyp", copyOf)) {
                                        if (12 > copyOf.length) {
                                            sb = "";
                                        } else {
                                            StringBuilder sb2 = new StringBuilder();
                                            int i4 = 0;
                                            for (int i5 = 4; i4 < i5; i5 = 4) {
                                                sb2.append((char) (copyOf[8 + i4] & 255));
                                                i4++;
                                            }
                                            sb = sb2.toString();
                                        }
                                        if (AbstractC2396Xa2.u(sb.toLowerCase(Locale.ROOT), "3g", false)) {
                                            str3 = str;
                                            obj2 = new C2633Zi(str3);
                                        } else {
                                            str3 = str;
                                            str2 = "M4A";
                                            str12 = "audio/mp4";
                                            obj2 = new C2529Yi(str12, str2);
                                            str4 = "WAV";
                                            str5 = "WMA";
                                            if (obj2 != null) {
                                                String str13 = str3;
                                                String str14 = str4;
                                                String str15 = this.S;
                                                if (str15 == null || (obj5 = AbstractC1564Pa2.s0(str15).toString()) == null) {
                                                    str7 = str5;
                                                    str8 = "AAC";
                                                    str9 = "AMR";
                                                    str10 = "audio/aac";
                                                    str11 = "Ogg";
                                                } else {
                                                    String lowerCase = obj5.toLowerCase(Locale.ROOT);
                                                    int P = AbstractC1564Pa2.P(lowerCase, '.', 0, 6);
                                                    if (P < 0 || P == lowerCase.length() - 1) {
                                                        str7 = str5;
                                                        str9 = "AMR";
                                                        str10 = "audio/aac";
                                                        str11 = "Ogg";
                                                        str8 = "AAC";
                                                    } else {
                                                        String substring = lowerCase.substring(P + 1);
                                                        switch (substring.hashCode()) {
                                                            case 52301:
                                                                str7 = str5;
                                                                str10 = "audio/aac";
                                                                str11 = "Ogg";
                                                                str8 = "AAC";
                                                                break;
                                                            case 52316:
                                                                str7 = str5;
                                                                str10 = "audio/aac";
                                                                str11 = "Ogg";
                                                                str8 = "AAC";
                                                                break;
                                                            case 96323:
                                                                str11 = "Ogg";
                                                                break;
                                                            case 96574:
                                                                str11 = "Ogg";
                                                                break;
                                                            case 96710:
                                                                str11 = "Ogg";
                                                                if (substring.equals("amr")) {
                                                                    str7 = str5;
                                                                    str10 = "audio/aac";
                                                                    str8 = "AAC";
                                                                    str9 = "AMR";
                                                                    obj3 = new C2633Zi(str9);
                                                                    break;
                                                                }
                                                                str7 = str5;
                                                                str10 = "audio/aac";
                                                                str8 = "AAC";
                                                                str9 = "AMR";
                                                                break;
                                                            case 102340:
                                                                str11 = "Ogg";
                                                                break;
                                                            case 105441:
                                                                str11 = "Ogg";
                                                                break;
                                                            case 106458:
                                                                str11 = "Ogg";
                                                                break;
                                                            case 106459:
                                                                str11 = "Ogg";
                                                                break;
                                                            case 108272:
                                                                str11 = "Ogg";
                                                                if (substring.equals("mp3")) {
                                                                    obj3 = new C2529Yi("audio/mp3", "MP3");
                                                                    str7 = str5;
                                                                    str9 = "AMR";
                                                                    str10 = "audio/aac";
                                                                    str8 = "AAC";
                                                                    break;
                                                                }
                                                                str7 = str5;
                                                                str10 = "audio/aac";
                                                                str8 = "AAC";
                                                                str9 = "AMR";
                                                                break;
                                                            case 108273:
                                                                str11 = "Ogg";
                                                                break;
                                                            case 109961:
                                                                break;
                                                            case 109967:
                                                                break;
                                                            case 110834:
                                                                break;
                                                            case 111145:
                                                                break;
                                                            case 115312:
                                                                break;
                                                            case 117484:
                                                                break;
                                                            case 117835:
                                                                if (substring.equals("wma")) {
                                                                    obj3 = new C2633Zi(str5);
                                                                    str7 = str5;
                                                                    str9 = "AMR";
                                                                    str10 = "audio/aac";
                                                                    str11 = "Ogg";
                                                                    str8 = "AAC";
                                                                    break;
                                                                }
                                                                str7 = str5;
                                                                str10 = "audio/aac";
                                                                str11 = "Ogg";
                                                                str8 = "AAC";
                                                                str9 = "AMR";
                                                                break;
                                                            case 120609:
                                                                break;
                                                            case 1621908:
                                                                if (substring.equals("3gpp")) {
                                                                    str7 = str5;
                                                                    str10 = "audio/aac";
                                                                    str11 = "Ogg";
                                                                    str8 = "AAC";
                                                                    obj3 = new C2633Zi(str13);
                                                                    str9 = "AMR";
                                                                    break;
                                                                }
                                                                str7 = str5;
                                                                str10 = "audio/aac";
                                                                str11 = "Ogg";
                                                                str8 = "AAC";
                                                                str9 = "AMR";
                                                                break;
                                                            case 2989538:
                                                                if (substring.equals("adts")) {
                                                                    str11 = "Ogg";
                                                                    str10 = "audio/aac";
                                                                    str8 = "AAC";
                                                                    obj3 = new C2529Yi(str10, str8);
                                                                    str7 = str5;
                                                                    str9 = "AMR";
                                                                    break;
                                                                }
                                                                str7 = str5;
                                                                str10 = "audio/aac";
                                                                str11 = "Ogg";
                                                                str8 = "AAC";
                                                                str9 = "AMR";
                                                                break;
                                                            case 2993893:
                                                                break;
                                                            case 2993896:
                                                                break;
                                                            case 3145576:
                                                                if (substring.equals("flac")) {
                                                                    obj3 = new C2529Yi("audio/flac", "FLAC");
                                                                    str7 = str5;
                                                                    str9 = "AMR";
                                                                    str10 = "audio/aac";
                                                                    str11 = "Ogg";
                                                                    str8 = "AAC";
                                                                    break;
                                                                }
                                                                str7 = str5;
                                                                str10 = "audio/aac";
                                                                str11 = "Ogg";
                                                                str8 = "AAC";
                                                                str9 = "AMR";
                                                                break;
                                                            case 3268712:
                                                                break;
                                                            case 3418175:
                                                                if (substring.equals("opus")) {
                                                                    obj3 = new C2529Yi("audio/ogg", "Opus (Ogg)");
                                                                    str7 = str5;
                                                                    str9 = "AMR";
                                                                    str10 = "audio/aac";
                                                                    str11 = "Ogg";
                                                                    str8 = "AAC";
                                                                    break;
                                                                }
                                                                str7 = str5;
                                                                str10 = "audio/aac";
                                                                str11 = "Ogg";
                                                                str8 = "AAC";
                                                                str9 = "AMR";
                                                                break;
                                                            case 3642105:
                                                                break;
                                                            case 3645340:
                                                                break;
                                                            default:
                                                                str7 = str5;
                                                                str10 = "audio/aac";
                                                                str11 = "Ogg";
                                                                str8 = "AAC";
                                                                str9 = "AMR";
                                                                break;
                                                        }
                                                        if (obj3 != null) {
                                                            C2425Xi c2425Xi3 = C2425Xi.b;
                                                            if (optString != null) {
                                                                c2425Xi = c2425Xi3;
                                                                String obj6 = AbstractC1564Pa2.s0(optString).toString();
                                                                if (obj6 != null) {
                                                                    String str16 = str9;
                                                                    String lowerCase2 = obj6.toLowerCase(Locale.ROOT);
                                                                    String obj7 = AbstractC1564Pa2.s0(AbstractC1564Pa2.l0(lowerCase2, ';', lowerCase2)).toString();
                                                                    if (obj7 != null && obj7.length() != 0) {
                                                                        switch (obj7.hashCode()) {
                                                                            case -1930021710:
                                                                                if (obj7.equals("audio/x-ms-wma")) {
                                                                                    obj4 = new C2633Zi(str7);
                                                                                    break;
                                                                                }
                                                                                if (AbstractC2396Xa2.u(obj7, "audio/", false)) {
                                                                                    if (!AbstractC2396Xa2.u(obj7, "image/", false) && !AbstractC2396Xa2.u(obj7, "video/", false) && !AbstractC2396Xa2.u(obj7, "text/", false) && !obj7.equals("application/pdf")) {
                                                                                        obj4 = null;
                                                                                        break;
                                                                                    } else {
                                                                                        obj4 = c2425Xi2;
                                                                                        break;
                                                                                    }
                                                                                } else {
                                                                                    obj4 = c2425Xi;
                                                                                    break;
                                                                                }
                                                                            case -1606874997:
                                                                                break;
                                                                            case -1348225733:
                                                                                break;
                                                                            case -1248335792:
                                                                                break;
                                                                            case -1007959178:
                                                                                break;
                                                                            case -1007807498:
                                                                                break;
                                                                            case -1007594989:
                                                                                break;
                                                                            case -1007534899:
                                                                                break;
                                                                            case -1003765268:
                                                                                break;
                                                                            case -648684635:
                                                                                break;
                                                                            case -594863147:
                                                                                break;
                                                                            case -586704395:
                                                                                break;
                                                                            case -586694260:
                                                                                break;
                                                                            case -586692446:
                                                                                break;
                                                                            case -586683234:
                                                                                break;
                                                                            case -249986139:
                                                                                break;
                                                                            case 187078282:
                                                                                break;
                                                                            case 187078669:
                                                                                break;
                                                                            case 187088417:
                                                                                break;
                                                                            case 187090231:
                                                                                break;
                                                                            case 187090232:
                                                                                break;
                                                                            case 187091926:
                                                                                break;
                                                                            case 187099443:
                                                                                break;
                                                                            case 413287700:
                                                                                break;
                                                                            case 1503095341:
                                                                                break;
                                                                            case 1504459558:
                                                                                break;
                                                                            case 1504467329:
                                                                                break;
                                                                            case 1504619009:
                                                                                break;
                                                                            case 1504831518:
                                                                                break;
                                                                            case 1504891608:
                                                                                break;
                                                                            case 1505115538:
                                                                                break;
                                                                            default:
                                                                                if (AbstractC2396Xa2.u(obj7, "audio/", false)) {
                                                                                }
                                                                                break;
                                                                        }
                                                                        obj2 = obj4;
                                                                        if (obj2 == null) {
                                                                            obj2 = c2425Xi;
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                c2425Xi = c2425Xi3;
                                                            }
                                                            obj2 = null;
                                                            if (obj2 == null) {
                                                            }
                                                        } else {
                                                            obj2 = obj3;
                                                        }
                                                    }
                                                }
                                                obj3 = null;
                                                if (obj3 != null) {
                                                }
                                            }
                                            C3160bo0 c3160bo0 = MayaForegroundService.p5;
                                            this.U.getClass();
                                            mediaMetadataRetriever = new MediaMetadataRetriever();
                                            mediaMetadataRetriever.setDataSource(file.getAbsolutePath());
                                            String extractMetadata = mediaMetadataRetriever.extractMetadata(9);
                                            l = extractMetadata == null ? AbstractC2292Wa2.l(extractMetadata) : null;
                                            mediaMetadataRetriever.release();
                                        }
                                    }
                                }
                                str2 = "M4A";
                                str12 = "audio/mp4";
                                str3 = str;
                                str4 = "WAV";
                                if (copyOf.length >= 5) {
                                    c = 0;
                                    if (AbstractC5587lU2.a(0, "#!AMR", copyOf)) {
                                        obj2 = new C2633Zi("AMR");
                                        str5 = "WMA";
                                        if (obj2 != null) {
                                        }
                                        C3160bo0 c3160bo02 = MayaForegroundService.p5;
                                        this.U.getClass();
                                        mediaMetadataRetriever = new MediaMetadataRetriever();
                                        mediaMetadataRetriever.setDataSource(file.getAbsolutePath());
                                        String extractMetadata2 = mediaMetadataRetriever.extractMetadata(9);
                                        if (extractMetadata2 == null) {
                                        }
                                        mediaMetadataRetriever.release();
                                    }
                                } else {
                                    c = 0;
                                }
                                if ((copyOf[c] & 255) == 48 && (copyOf[1] & 255) == 38 && (copyOf[2] & 255) == 178 && (copyOf[3] & 255) == 117) {
                                    str5 = "WMA";
                                    obj2 = new C2633Zi(str5);
                                } else {
                                    str5 = "WMA";
                                    obj2 = null;
                                }
                                if (obj2 != null) {
                                }
                                C3160bo0 c3160bo022 = MayaForegroundService.p5;
                                this.U.getClass();
                                mediaMetadataRetriever = new MediaMetadataRetriever();
                                mediaMetadataRetriever.setDataSource(file.getAbsolutePath());
                                String extractMetadata22 = mediaMetadataRetriever.extractMetadata(9);
                                if (extractMetadata22 == null) {
                                }
                                mediaMetadataRetriever.release();
                            }
                        }
                        str5 = "WMA";
                        str2 = "M4A";
                        str12 = "audio/mp4";
                        str3 = str;
                    }
                    str5 = "WMA";
                    str2 = "M4A";
                    str12 = "audio/mp4";
                }
                mediaMetadataRetriever.release();
            } catch (Throwable unused) {
                if (l != null) {
                }
                String str17 = "";
                return new C1727Qp1(obj2, str17);
            }
            mediaMetadataRetriever.setDataSource(file.getAbsolutePath());
            String extractMetadata222 = mediaMetadataRetriever.extractMetadata(9);
            if (extractMetadata222 == null) {
            }
        } catch (Exception unused2) {
            mediaMetadataRetriever.release();
            l = null;
            if (l != null) {
            }
            String str172 = "";
            return new C1727Qp1(obj2, str172);
        } catch (Throwable th2) {
            try {
                mediaMetadataRetriever.release();
            } catch (Throwable unused3) {
            }
            throw th2;
        }
        str4 = "WAV";
        if (obj2 != null) {
        }
        C3160bo0 c3160bo0222 = MayaForegroundService.p5;
        this.U.getClass();
        mediaMetadataRetriever = new MediaMetadataRetriever();
    }
}
