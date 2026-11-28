package defpackage;

import android.content.Context;
import android.media.AudioAttributes;
import android.os.Bundle;
import android.os.SystemClock;
import android.speech.tts.TextToSpeech;
import android.speech.tts.Voice;
import android.text.Editable;
import android.text.Selection;
import android.view.inputmethod.InputConnection;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: eW2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3841eW2 implements InterfaceC5330kT, InterfaceC8920yp2, InterfaceC1833Rq, InterfaceC8416wo2, HN2, InterfaceC2629Zh, TD1 {
    public static C3841eW2 O;
    public static volatile String S;
    public static volatile long T;
    public static volatile RandomAccessFile Y;
    public static File Z;
    public static long a0;
    public static long b0;
    public static long c0;
    public static volatile long h0;
    public final /* synthetic */ int N;
    public static final C3841eW2 P = new C3841eW2(2);
    public static final C3841eW2 Q = new C3841eW2(4);
    public static final C3841eW2 R = new C3841eW2(5);
    public static final /* synthetic */ C3841eW2 U = new C3841eW2(8);
    public static final C3841eW2 V = new C3841eW2(9);
    public static final C0689Gp2 W = new C0689Gp2();
    public static final C3841eW2 X = new C3841eW2(11);
    public static final C3841eW2 d0 = new C3841eW2(12);
    public static final C3841eW2 e0 = new C3841eW2(13);
    public static final C3841eW2 f0 = new C3841eW2(14);
    public static final C3841eW2 g0 = new C3841eW2(15);
    public static final C3841eW2 i0 = new C3841eW2(16);

    public /* synthetic */ C3841eW2(int i) {
        this.N = i;
    }

    public static boolean A(int i, String str) {
        if (str.length() != i) {
            return false;
        }
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            if (('0' > charAt || charAt >= ':') && ('a' > charAt || charAt >= 'g')) {
                return false;
            }
        }
        return true;
    }

    public static String F(int i, long j) {
        if ((i & 2) != 0) {
            j = System.currentTimeMillis();
        }
        String str = S;
        if (str == null) {
            return null;
        }
        if (j - T > 120000) {
            str = null;
        }
        return str;
    }

    public static String G(InterfaceC2245Vp interfaceC2245Vp) {
        if (interfaceC2245Vp instanceof C2141Up) {
            return AbstractC1815Rl1.g("Ye ", ((C2141Up) interfaceC2245Vp).N.N, " wala field hai (keyboard ne bataya) - ise main nahi bharti. User ko bolo ye field wo khud bhare (value bolne ko mat kaho).");
        }
        if (interfaceC2245Vp.equals(C1779Rc1.P)) {
            return "Ye password / PIN wala field hai (keyboard ne bataya), aur is screen pe field ka naam nahi dikhta - ise main nahi bharti. User ko bolo ye field wo khud bhare (value bolne ko mat kaho).";
        }
        if (interfaceC2245Vp.equals(C7562tO2.P)) {
            return "";
        }
        throw new RuntimeException();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x0042. Please report as an issue. */
    public static EnumC7821uR H(String str) {
        Object obj;
        String replace = AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT).replace('-', '_').replace(' ', '_');
        C2980b50 c2980b50 = EnumC7821uR.X;
        C2957b0 j = AbstractC3637di0.j(c2980b50, c2980b50);
        while (true) {
            if (!j.hasNext()) {
                obj = null;
                break;
            }
            obj = j.next();
            if (TX2.b(((EnumC7821uR) obj).N, replace)) {
                break;
            }
        }
        EnumC7821uR enumC7821uR = (EnumC7821uR) obj;
        if (enumC7821uR != null) {
            return enumC7821uR;
        }
        switch (replace.hashCode()) {
            case -1884266413:
                if (!replace.equals("stories")) {
                    return null;
                }
                return EnumC7821uR.T;
            case -1629692420:
                if (!replace.equals("reel_idea")) {
                    return null;
                }
                return EnumC7821uR.R;
            case -1442887420:
                if (!replace.equals("image_post")) {
                    return null;
                }
                return EnumC7821uR.Q;
            case -903148681:
                if (!replace.equals("shorts")) {
                    return null;
                }
                return EnumC7821uR.R;
            case -899647262:
                if (!replace.equals("slides")) {
                    return null;
                }
                return EnumC7821uR.S;
            case -892481938:
                if (!replace.equals("static")) {
                    return null;
                }
                return EnumC7821uR.Q;
            case -892481550:
                if (!replace.equals("status")) {
                    return null;
                }
                return EnumC7821uR.T;
            case -732377866:
                if (!replace.equals("article")) {
                    return null;
                }
                return EnumC7821uR.U;
            case 3026850:
                if (!replace.equals("blog")) {
                    return null;
                }
                return EnumC7821uR.U;
            case 3343799:
                if (!replace.equals("mail")) {
                    return null;
                }
                return EnumC7821uR.V;
            case 3496474:
                if (!replace.equals("reel")) {
                    return null;
                }
                return EnumC7821uR.R;
            case 90163987:
                if (!replace.equals("carousels")) {
                    return null;
                }
                return EnumC7821uR.S;
            case 94005370:
                if (!replace.equals("brief")) {
                    return null;
                }
                return EnumC7821uR.U;
            case 106642994:
                if (!replace.equals("photo")) {
                    return null;
                }
                return EnumC7821uR.Q;
            case 106855379:
                if (!replace.equals("posts")) {
                    return null;
                }
                return EnumC7821uR.Q;
            case 108390809:
                if (!replace.equals("reels")) {
                    return null;
                }
                return EnumC7821uR.R;
            case 109413500:
                if (!replace.equals("short")) {
                    return null;
                }
                return EnumC7821uR.R;
            case 109526449:
                if (!replace.equals("slide")) {
                    return null;
                }
                return EnumC7821uR.S;
            case 112202875:
                if (!replace.equals("video")) {
                    return null;
                }
                return EnumC7821uR.R;
            case 552573414:
                if (!replace.equals("caption")) {
                    return null;
                }
                return EnumC7821uR.Q;
            case 1102578873:
                if (!replace.equals("newsletter")) {
                    return null;
                }
                return EnumC7821uR.V;
            default:
                return null;
        }
    }

    public static String I(String str) {
        String replace = str.replace('\\', '/');
        String j0 = AbstractC1564Pa2.j0(replace, '/', replace);
        StringBuilder sb = new StringBuilder(j0.length());
        int length = j0.length();
        for (int i = 0; i < length; i++) {
            char charAt = j0.charAt(i);
            if (charAt < ' ' || charAt == 127 || AbstractC1564Pa2.y("\"*/:<>?|", charAt)) {
                charAt = '_';
            }
            sb.append(charAt);
        }
        String obj = AbstractC1564Pa2.s0(AbstractC1564Pa2.t0(AbstractC4244g8.l(sb), '.')).toString();
        if (obj.length() == 0) {
            return "file";
        }
        if (obj.length() <= 120) {
            return obj;
        }
        int P2 = AbstractC1564Pa2.P(obj, '.', 0, 6);
        String substring = (P2 <= 0 || obj.length() - P2 > 12) ? "" : obj.substring(P2);
        return AbstractC5894mj.j(AbstractC1564Pa2.u0(obj.substring(0, 120 - substring.length())).toString(), substring);
    }

    public static void K() {
        RandomAccessFile randomAccessFile = Y;
        if (randomAccessFile == null) {
            return;
        }
        Y = null;
        try {
            long filePointer = randomAccessFile.getFilePointer();
            randomAccessFile.seek(0L);
            randomAccessFile.write(y(a0));
            randomAccessFile.seek(filePointer);
        } catch (Throwable unused) {
        }
        try {
            randomAccessFile.close();
        } catch (Throwable unused2) {
        }
    }

    public static synchronized void M() {
        synchronized (C3841eW2.class) {
            if (O == null) {
                O = new C3841eW2(0);
            }
        }
    }

    public static final long e(int i, int i2, int i3) {
        if (i2 >= 8388608) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        return (i2 << 20) | (i << 43) | i3;
    }

    public static final String f(String str) {
        Object rk1;
        try {
            JSONObject optJSONObject = new JSONObject(str).optJSONObject("error");
            rk1 = optJSONObject != null ? optJSONObject.optString("message") : null;
            if (rk1 == null) {
                rk1 = "";
            }
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        String str2 = (CharSequence) (rk1 instanceof RK1 ? "" : rk1);
        if (AbstractC2396Xa2.p(str2)) {
            str2 = AbstractC1564Pa2.p0(200, str);
        }
        return str2;
    }

    public static final JK1 i(JK1 jk1) {
        if ((jk1 != null ? jk1.T : null) == null) {
            return jk1;
        }
        IK1 d = jk1.d();
        d.g = null;
        return d.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01ec  */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v23, types: [int] */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String j(String str, int i, int i2, String str2, Long l, Long l2, int i3) {
        boolean z;
        String R2;
        int L;
        boolean z2;
        int i4;
        ?? r2;
        String str3;
        boolean z3 = false;
        int i5 = (i3 & 4) != 0 ? 0 : i2;
        String str4 = (i3 & 8) != 0 ? "" : str2;
        Long l3 = (i3 & 16) != 0 ? null : l;
        Long l4 = (i3 & 32) == 0 ? l2 : null;
        long currentTimeMillis = System.currentTimeMillis();
        if (AbstractC2396Xa2.p(str4)) {
            z = false;
            R2 = "";
        } else {
            ArrayList arrayList = new ArrayList(3);
            int i6 = 0;
            for (int i7 = 3; arrayList.size() < i7 && (L = AbstractC1564Pa2.L(str4, "\"message\"", i6, z3, 4)) >= 0; i7 = 3) {
                i6 = L + 9;
                int i8 = i6;
                while (i8 < str4.length() && str4.charAt(i8) != ':') {
                    i8++;
                }
                do {
                    i8++;
                    if (i8 >= str4.length()) {
                        break;
                    }
                } while (AbstractC5857mZ2.c(str4.charAt(i8)));
                if (i8 >= str4.length() || str4.charAt(i8) != '\"') {
                    z2 = z3;
                } else {
                    int i9 = i8 + 1;
                    StringBuilder sb = new StringBuilder();
                    while (i9 < str4.length()) {
                        char charAt = str4.charAt(i9);
                        if (charAt == '\\' && (i4 = i9 + 1) < str4.length()) {
                            char charAt2 = str4.charAt(i4);
                            if (charAt2 == 'n' || charAt2 == 't' || charAt2 == 'r') {
                                sb.append(' ');
                            } else if (charAt2 == 'u') {
                                sb.append(' ');
                            } else {
                                sb.append(charAt2);
                            }
                            i9 += charAt2 == 'u' ? 6 : 2;
                        } else {
                            if (charAt == '\"') {
                                break;
                            }
                            sb.append(charAt);
                            i9++;
                        }
                    }
                    z2 = false;
                    String obj = AbstractC1564Pa2.s0(AbstractC2396Xa2.s(sb.toString(), "  ", " ", false)).toString();
                    if (obj.length() > 0) {
                        if (!arrayList.isEmpty()) {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                if (AbstractC2396Xa2.o((String) it.next(), obj)) {
                                    break;
                                }
                            }
                        }
                        arrayList.add(obj);
                    }
                    i6 = i9 + 1;
                }
                z3 = z2;
            }
            z = z3;
            R2 = SK.R(arrayList, " — ", null, null, null, 62);
            if (R2.length() > 220) {
                R2 = AbstractC1564Pa2.p0(219, R2).concat("…");
            }
        }
        String g = AbstractC2396Xa2.p(R2) ? "" : AbstractC1815Rl1.g(" GitHub bola: ", R2, ".");
        switch (AbstractC8195vw.C(i)) {
            case 0:
                return "GitHub tak pahunch hi nahi payi — internet check kar lo, token bilkul theek hai.";
            case 1:
                return "GitHub token ab kaam nahi kar raha — lagta hai revoke ya expire ho gaya. Settings → Connectors me GitHub ko dobara link karo.";
            case 2:
                return AbstractC1815Rl1.g("Token ke paas iski permission nahi hai.", g, " Fine-grained token me is repo ko Contents ka (aur issue ke liye Issues ka) write access dena padega.");
            case 3:
                if (l4 != null) {
                    long longValue = l4.longValue();
                    if (longValue > 0) {
                        r2 = (int) ((longValue + 59) / 60);
                        return AbstractC5894mj.s("GitHub ne abhi rate limit laga di hai", r2 > 0 ? AbstractC5894mj.i(" — ", r2, " minute baad phir try karti hoon.") : " — thodi der me phir try karna.");
                    }
                }
                if (l3 != null) {
                    long longValue2 = l3.longValue() - (currentTimeMillis / 1000);
                    if (longValue2 > 0) {
                        r2 = (int) ((longValue2 + 59) / 60);
                        return AbstractC5894mj.s("GitHub ne abhi rate limit laga di hai", r2 > 0 ? AbstractC5894mj.i(" — ", r2, " minute baad phir try karti hoon.") : " — thodi der me phir try karna.");
                    }
                }
                r2 = z;
                return AbstractC5894mj.s("GitHub ne abhi rate limit laga di hai", r2 > 0 ? AbstractC5894mj.i(" — ", r2, " minute baad phir try karti hoon.") : " — thodi der me phir try karna.");
            case 4:
                str3 = "' nahi mila. Ya to naam galat hai, ya token ko is repo ka access hi nahi diya gaya — private repo pe GitHub 404 hi bhejta hai, isliye dono cheezein bilkul ek jaisi dikhti hain.";
                break;
            case 5:
                str3 = "' beech me kisi aur ne badal di — mera version purana ho gaya. Dobara padh ke likhna padega.";
                break;
            case 6:
                return AbstractC1564Pa2.s0("GitHub ne ye request hi mana kar di." + g).toString();
            case 7:
                return AbstractC5894mj.i("GitHub ki apni taraf se dikkat hai (error ", i5, ") — thodi der me theek ho jayega.");
            case 8:
                if (i5 == -2) {
                    return AbstractC1815Rl1.g("Ye request main bhej hi nahi sakti — '", str, "' me aisa hissa hai ('..' ya '#' jaisa) jo request ko chupke se kisi doosre GitHub endpoint pe bhej deta hai. Sahi file path / repo naam do. PR merge karna ho to `github_merge_pr` hi use karo.");
                }
                if (i5 == 451) {
                    return "Ye repo legal reason se block hai (451), GitHub isse serve hi nahi karta.";
                }
                return AbstractC1564Pa2.s0("GitHub se error " + i5 + " aaya." + g).toString();
            default:
                throw new RuntimeException();
        }
        return AbstractC1815Rl1.g("'", str, str3);
    }

    public static int k(float f, int i, byte[] bArr) {
        if ((i & 2) != 0) {
            f = -45.0f;
        }
        int min = Math.min(bArr.length / 320, 150);
        double pow = Math.pow(10.0d, f / 10.0d) * 32768.0d * 32768.0d;
        int i2 = 1;
        if (1 > min) {
            return 0;
        }
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int length = bArr.length - (i2 * 320);
            int i5 = length + 320;
            double d = 0.0d;
            while (length < i5) {
                short s = (short) ((bArr[length + 1] << 8) | (bArr[length] & 255));
                d += s * s;
                length += 2;
            }
            if (d / 160 < pow) {
                i3 += 10;
                if (i3 > 250) {
                    break;
                }
            } else {
                i4 = i2 * 10;
                i3 = 0;
            }
            if (i2 == min) {
                break;
            }
            i2++;
        }
        return i4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x002e, code lost:
    
        if (defpackage.AbstractC1564Pa2.x(r3, "abuse detection", false) == false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m(String str, int i, String str2) {
        if (i == 401) {
            return 2;
        }
        if (i != 429) {
            if (i == 403) {
                if (!TX2.b(str2, "0")) {
                    String lowerCase = str.toLowerCase(Locale.ROOT);
                    if (!AbstractC1564Pa2.x(lowerCase, "rate limit", false)) {
                    }
                }
            }
            if (i == 403) {
                return 3;
            }
            if (i == 404) {
                return 5;
            }
            if (i == 409) {
                return 6;
            }
            if (i == 422) {
                return 7;
            }
            return (500 > i || i >= 600) ? 9 : 8;
        }
        return 4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0026, code lost:
    
        if (r2 >= 0) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Long n(String str) {
        Object rk1;
        try {
            JSONObject optJSONObject = new JSONObject(str).optJSONObject("detail");
            if (optJSONObject != null && optJSONObject.has("received")) {
                long optLong = optJSONObject.optLong("received", -1L);
                rk1 = Long.valueOf(optLong);
            }
            rk1 = null;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return (Long) (rk1 instanceof RK1 ? null : rk1);
    }

    public static File o(Context context, String str) {
        File file = new File(context.getExternalFilesDir(null), AbstractC1815Rl1.g("code/", str, "/.maya"));
        file.mkdirs();
        return new File(file, "chat.json");
    }

    public static String p(String str, ZY zy) {
        if (!((Boolean) zy.l(str)).booleanValue()) {
            return str;
        }
        int P2 = AbstractC1564Pa2.P(str, '.', 0, 6);
        String substring = P2 > 0 ? str.substring(0, P2) : str;
        String substring2 = P2 > 0 ? str.substring(P2) : "";
        for (int i = 2; i < 1000; i++) {
            String l = AbstractC3637di0.l(substring, i, " (", ")", substring2);
            if (!((Boolean) zy.l(l)).booleanValue()) {
                return l;
            }
        }
        return substring + " (" + System.nanoTime() + ")" + substring2;
    }

    public static InterfaceC2245Vp s(C2037Tp c2037Tp) {
        List list = C7124re0.a;
        EnumC6875qe0 b = C7124re0.b(new C6625pe0(c2037Tp.c, c2037Tp.d, null, null, null, c2037Tp.e, 476));
        if (b != null) {
            return new C2141Up(b);
        }
        int i = c2037Tp.a;
        int i2 = i & 4080;
        int i3 = i & 15;
        return (i3 == 1 ? i2 == 128 || i2 == 144 || i2 == 224 : i3 == 2 && i2 == 16) ? C1779Rc1.P : C7562tO2.P;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0049, code lost:
    
        if (java.lang.Character.isHighSurrogate(r5) != false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0086, code lost:
    
        if (java.lang.Character.isLowSurrogate(r5) != false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0079, code lost:
    
        if (r11 != false) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean x(InputConnection inputConnection, Editable editable, int i, int i2, boolean z) {
        int min;
        if (editable == null || inputConnection == null || i < 0 || i2 < 0) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (selectionStart == -1 || selectionEnd == -1 || selectionStart != selectionEnd) {
            return false;
        }
        if (z) {
            int max = Math.max(i, 0);
            int length = editable.length();
            if (selectionStart >= 0 && length >= selectionStart && max >= 0) {
                loop0: while (true) {
                    boolean z2 = false;
                    while (true) {
                        if (max == 0) {
                            break loop0;
                        }
                        selectionStart--;
                        if (selectionStart >= 0) {
                            char charAt = editable.charAt(selectionStart);
                            if (z2) {
                                break;
                            }
                            if (!Character.isSurrogate(charAt)) {
                                max--;
                            } else {
                                if (Character.isHighSurrogate(charAt)) {
                                    break loop0;
                                }
                                z2 = true;
                            }
                        } else if (!z2) {
                            selectionStart = 0;
                        }
                    }
                    max--;
                }
            }
            selectionStart = -1;
            int max2 = Math.max(i2, 0);
            min = editable.length();
            if (selectionEnd >= 0 && min >= selectionEnd && max2 >= 0) {
                loop2: while (true) {
                    boolean z3 = false;
                    while (true) {
                        if (max2 == 0) {
                            min = selectionEnd;
                            break loop2;
                        }
                        if (selectionEnd < min) {
                            char charAt2 = editable.charAt(selectionEnd);
                            if (z3) {
                                break;
                            }
                            if (!Character.isSurrogate(charAt2)) {
                                max2--;
                                selectionEnd++;
                            } else {
                                if (Character.isLowSurrogate(charAt2)) {
                                    break loop2;
                                }
                                selectionEnd++;
                                z3 = true;
                            }
                        }
                    }
                    max2--;
                    selectionEnd++;
                }
            }
            min = -1;
            if (selectionStart == -1 || min == -1) {
                return false;
            }
        } else {
            selectionStart = Math.max(selectionStart - i, 0);
            min = Math.min(selectionEnd + i2, editable.length());
        }
        C2248Vp2[] c2248Vp2Arr = (C2248Vp2[]) editable.getSpans(selectionStart, min, C2248Vp2.class);
        if (c2248Vp2Arr == null || c2248Vp2Arr.length <= 0) {
            return false;
        }
        for (C2248Vp2 c2248Vp2 : c2248Vp2Arr) {
            int spanStart = editable.getSpanStart(c2248Vp2);
            int spanEnd = editable.getSpanEnd(c2248Vp2);
            selectionStart = Math.min(spanStart, selectionStart);
            min = Math.max(spanEnd, min);
        }
        int max3 = Math.max(selectionStart, 0);
        int min2 = Math.min(min, editable.length());
        inputConnection.beginBatchEdit();
        editable.delete(max3, min2);
        inputConnection.endBatchEdit();
        return true;
    }

    public static byte[] y(long j) {
        ByteBuffer order = ByteBuffer.allocate(44).order(ByteOrder.LITTLE_ENDIAN);
        Charset charset = GC.a;
        order.put("RIFF".getBytes(charset));
        order.putInt((int) (36 + j));
        order.put("WAVE".getBytes(charset));
        order.put("fmt ".getBytes(charset));
        order.putInt(16);
        order.putShort((short) 1);
        order.putShort((short) 1);
        order.putInt(16000);
        order.putInt(32000);
        order.putShort((short) 2);
        order.putShort((short) 16);
        order.put("data".getBytes(charset));
        order.putInt((int) j);
        return order.array();
    }

    public static boolean z(String str) {
        return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }

    public void B(Context context, String str, String str2) {
        if (AbstractC2396Xa2.p(str2)) {
            return;
        }
        L(context, str, new FH(System.currentTimeMillis(), false, str2, H30.N));
    }

    public void C() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - h0 < 2000) {
            return;
        }
        h0 = elapsedRealtime;
        try {
            Thread thread = new Thread(new RunnableC4695hw(this), "wake-chime");
            thread.setDaemon(true);
            thread.start();
        } catch (Throwable unused) {
        }
    }

    public void D(short[] sArr, int i) {
        if (Y == null) {
            return;
        }
        synchronized (this) {
            RandomAccessFile randomAccessFile = Y;
            if (randomAccessFile == null) {
                return;
            }
            int i2 = i * 2;
            try {
                byte[] bArr = new byte[i2];
                for (int i3 = 0; i3 < i; i3++) {
                    short s = sArr[i3];
                    int i4 = i3 * 2;
                    bArr[i4] = (byte) (s & 255);
                    bArr[i4 + 1] = (byte) ((s >> 8) & 255);
                }
                randomAccessFile.write(bArr);
                long j = a0 + i2;
                a0 = j;
                if (j - b0 >= 320000) {
                    long filePointer = randomAccessFile.getFilePointer();
                    randomAccessFile.seek(0L);
                    randomAccessFile.write(y(a0));
                    randomAccessFile.seek(filePointer);
                    b0 = a0;
                }
                if (a0 >= c0) {
                    File file = Z;
                    if (file != null) {
                        file.getName();
                    }
                    K();
                }
            } catch (Throwable unused) {
                K();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [RK1] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.ArrayList] */
    public synchronized List E(Context context, String str) {
        ?? rk1;
        File o = o(context, str);
        if (!o.exists()) {
            return H30.N;
        }
        try {
            JSONArray jSONArray = new JSONArray(AbstractC1250Ma0.k(o));
            C9204zy0 v = BU2.v(0, jSONArray.length());
            rk1 = new ArrayList();
            C8954yy0 it = v.iterator();
            while (it.P) {
                JSONObject optJSONObject = jSONArray.optJSONObject(it.a());
                FH fh = null;
                if (optJSONObject != null) {
                    String optString = optJSONObject.optString("text");
                    if (!AbstractC2396Xa2.p(optString)) {
                        long optLong = optJSONObject.optLong("at");
                        boolean optBoolean = optJSONObject.optBoolean("user");
                        JSONArray optJSONArray = optJSONObject.optJSONArray("attached");
                        C9204zy0 v2 = BU2.v(0, optJSONArray != null ? optJSONArray.length() : 0);
                        ArrayList arrayList = new ArrayList();
                        C8954yy0 it2 = v2.iterator();
                        while (it2.P) {
                            String optString2 = optJSONArray != null ? optJSONArray.optString(it2.a()) : null;
                            if (optString2 != null) {
                                arrayList.add(optString2);
                            }
                        }
                        fh = new FH(optLong, optBoolean, optString, arrayList);
                    }
                }
                if (fh != null) {
                    rk1.add(fh);
                }
            }
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        H30 h30 = H30.N;
        boolean z = rk1 instanceof RK1;
        H30 h302 = rk1;
        if (z) {
            h302 = h30;
        }
        return h302;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:8:0x0021. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c9 A[Catch: all -> 0x0052, Exception -> 0x010a, TryCatch #0 {all -> 0x0052, blocks: (B:19:0x004d, B:22:0x00e2, B:53:0x010a, B:32:0x005a, B:33:0x00c5, B:35:0x00c9, B:36:0x00cf), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00de A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13, types: [int] */
    /* JADX WARN: Type inference failed for: r10v28 */
    /* JADX WARN: Type inference failed for: r11v0, types: [W82] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v2, types: [UG1] */
    /* JADX WARN: Type inference failed for: r11v28, types: [UG1] */
    /* JADX WARN: Type inference failed for: r11v35 */
    /* JADX WARN: Type inference failed for: r11v36 */
    /* JADX WARN: Type inference failed for: r11v7, types: [UG1] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object, UG1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object J(Context context, W82 w82, CS cs) {
        C1616Pn2 c1616Pn2;
        final String str;
        Object j;
        UG1 ug1;
        int i;
        TextToSpeech textToSpeech;
        try {
            try {
                if (cs instanceof C1616Pn2) {
                    c1616Pn2 = (C1616Pn2) cs;
                    int i2 = c1616Pn2.V;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        c1616Pn2.V = i2 - Integer.MIN_VALUE;
                        Object obj = c1616Pn2.T;
                        EnumC7579tT enumC7579tT = EnumC7579tT.N;
                        switch (c1616Pn2.V) {
                            case 0:
                                LX2.c(obj);
                                str = w82.a;
                                if (AbstractC2396Xa2.p(str)) {
                                    return Boolean.FALSE;
                                }
                                C7752u92 c7752u92 = C7752u92.a;
                                c1616Pn2.Q = context;
                                c1616Pn2.R = str;
                                c1616Pn2.V = 1;
                                j = C7752u92.j(context, w82, 4000L, c1616Pn2);
                                if (j == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                if (!((Boolean) j).booleanValue()) {
                                    return Boolean.TRUE;
                                }
                                final NL a = AbstractC6717q03.a();
                                final ?? obj2 = new Object();
                                try {
                                    obj2.N = new TextToSpeech(context.getApplicationContext(), new TextToSpeech.OnInitListener() { // from class: On2
                                        @Override // android.speech.tts.TextToSpeech.OnInitListener
                                        public final void onInit(int i3) {
                                            Object obj3;
                                            Object rk1;
                                            Object rk12;
                                            TextToSpeech textToSpeech2 = (TextToSpeech) UG1.this.N;
                                            ML ml = a;
                                            if (i3 != 0 || textToSpeech2 == null) {
                                                ((NL) ml).h0(Boolean.FALSE);
                                                return;
                                            }
                                            textToSpeech2.setAudioAttributes(new AudioAttributes.Builder().setUsage(4).setContentType(1).build());
                                            Iterator it = TK.m(new Locale("en", "IN"), Locale.UK, Locale.US).iterator();
                                            while (true) {
                                                if (!it.hasNext()) {
                                                    obj3 = null;
                                                    break;
                                                }
                                                obj3 = it.next();
                                                try {
                                                    rk12 = Integer.valueOf(textToSpeech2.isLanguageAvailable((Locale) obj3));
                                                } catch (Throwable th) {
                                                    rk12 = new RK1(th);
                                                }
                                                if (rk12 instanceof RK1) {
                                                    rk12 = -2;
                                                }
                                                int intValue = ((Number) rk12).intValue();
                                                if (intValue == 0 || intValue == 1 || intValue == 2) {
                                                    break;
                                                }
                                            }
                                            Locale locale = (Locale) obj3;
                                            if (locale != null) {
                                                try {
                                                    textToSpeech2.setLanguage(locale);
                                                } catch (Throwable unused) {
                                                }
                                            }
                                            try {
                                                rk1 = textToSpeech2.getVoices();
                                            } catch (Throwable th2) {
                                                rk1 = new RK1(th2);
                                            }
                                            if (rk1 instanceof RK1) {
                                                rk1 = null;
                                            }
                                            Set<Voice> set = (Set) rk1;
                                            if (set != null) {
                                                ArrayList arrayList = new ArrayList();
                                                for (Object obj4 : set) {
                                                    Voice voice = (Voice) obj4;
                                                    Locale locale2 = voice.getLocale();
                                                    if (TX2.b(locale2 != null ? locale2.getLanguage() : null, "en") && !voice.isNetworkConnectionRequired()) {
                                                        arrayList.add(obj4);
                                                    }
                                                }
                                                Voice voice2 = (Voice) SK.Y(arrayList, AbstractC6467p03.a(C3893ej2.n0, C3893ej2.o0));
                                                if (voice2 != null) {
                                                    try {
                                                        textToSpeech2.setVoice(voice2);
                                                    } catch (Throwable unused2) {
                                                    }
                                                }
                                            }
                                            textToSpeech2.setOnUtteranceProgressListener(new A50((NL) ml, 1));
                                            textToSpeech2.speak(str, 0, new Bundle(), "maya_touch_guard");
                                        }
                                    });
                                    C1824Rn2 c1824Rn2 = new C1824Rn2(a, null);
                                    c1616Pn2.Q = obj2;
                                    c1616Pn2.R = null;
                                    c1616Pn2.V = 2;
                                    obj = AbstractC6067nP2.e(12000L, c1824Rn2, c1616Pn2);
                                    if (obj == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    ug1 = obj2;
                                    Boolean bool = (Boolean) obj;
                                    ?? booleanValue = bool == null ? bool.booleanValue() : 0;
                                    c1616Pn2.Q = ug1;
                                    c1616Pn2.S = booleanValue;
                                    c1616Pn2.V = 3;
                                    i = booleanValue;
                                    w82 = ug1;
                                    if (AbstractC4040fJ2.d(350L, c1616Pn2) == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    Boolean valueOf = Boolean.valueOf(i != 0);
                                    textToSpeech = (TextToSpeech) w82.N;
                                    if (textToSpeech == null) {
                                        return valueOf;
                                    }
                                    InterfaceC5580lT c = AbstractC6588pV.c(C0652Gg1.O, AbstractC7349sY.b);
                                    C1720Qn2 c1720Qn2 = new C1720Qn2(textToSpeech, null);
                                    c1616Pn2.Q = valueOf;
                                    c1616Pn2.V = 4;
                                    return KX2.h(c, c1720Qn2, c1616Pn2) == enumC7579tT ? enumC7579tT : valueOf;
                                } catch (Exception unused) {
                                    w82 = obj2;
                                    Boolean bool2 = Boolean.FALSE;
                                    TextToSpeech textToSpeech2 = (TextToSpeech) w82.N;
                                    if (textToSpeech2 == null) {
                                        return bool2;
                                    }
                                    InterfaceC5580lT c2 = AbstractC6588pV.c(C0652Gg1.O, AbstractC7349sY.b);
                                    C1720Qn2 c1720Qn22 = new C1720Qn2(textToSpeech2, null);
                                    c1616Pn2.Q = bool2;
                                    c1616Pn2.R = null;
                                    c1616Pn2.V = 5;
                                    return KX2.h(c2, c1720Qn22, c1616Pn2) == enumC7579tT ? enumC7579tT : bool2;
                                } catch (Throwable th) {
                                    th = th;
                                    w82 = obj2;
                                    TextToSpeech textToSpeech3 = (TextToSpeech) w82.N;
                                    if (textToSpeech3 == null) {
                                        throw th;
                                    }
                                    InterfaceC5580lT c3 = AbstractC6588pV.c(C0652Gg1.O, AbstractC7349sY.b);
                                    C1720Qn2 c1720Qn23 = new C1720Qn2(textToSpeech3, null);
                                    c1616Pn2.Q = th;
                                    c1616Pn2.R = null;
                                    c1616Pn2.V = 6;
                                    if (KX2.h(c3, c1720Qn23, c1616Pn2) == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    throw th;
                                }
                            case 1:
                                String str2 = c1616Pn2.R;
                                Context context2 = (Context) c1616Pn2.Q;
                                LX2.c(obj);
                                str = str2;
                                context = context2;
                                j = obj;
                                if (!((Boolean) j).booleanValue()) {
                                }
                                break;
                            case 2:
                                UG1 ug12 = (UG1) c1616Pn2.Q;
                                LX2.c(obj);
                                ug1 = ug12;
                                Boolean bool3 = (Boolean) obj;
                                if (bool3 == null) {
                                }
                                c1616Pn2.Q = ug1;
                                c1616Pn2.S = booleanValue;
                                c1616Pn2.V = 3;
                                i = booleanValue;
                                w82 = ug1;
                                if (AbstractC4040fJ2.d(350L, c1616Pn2) == enumC7579tT) {
                                }
                                Boolean valueOf2 = Boolean.valueOf(i != 0);
                                textToSpeech = (TextToSpeech) w82.N;
                                if (textToSpeech == null) {
                                }
                                break;
                            case 3:
                                int i3 = c1616Pn2.S;
                                UG1 ug13 = (UG1) c1616Pn2.Q;
                                LX2.c(obj);
                                i = i3;
                                w82 = ug13;
                                Boolean valueOf22 = Boolean.valueOf(i != 0);
                                textToSpeech = (TextToSpeech) w82.N;
                                if (textToSpeech == null) {
                                }
                                break;
                            case 4:
                                Boolean bool4 = (Boolean) c1616Pn2.Q;
                                LX2.c(obj);
                                return bool4;
                            case 5:
                                Boolean bool5 = (Boolean) c1616Pn2.Q;
                                LX2.c(obj);
                                return bool5;
                            case 6:
                                Throwable th2 = (Throwable) c1616Pn2.Q;
                                LX2.c(obj);
                                throw th2;
                            default:
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    }
                }
                switch (c1616Pn2.V) {
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception unused2) {
        }
        c1616Pn2 = new C1616Pn2(this, cs);
        Object obj3 = c1616Pn2.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
    }

    public synchronized void L(Context context, String str, FH fh) {
        List<FH> m0 = SK.m0(60, SK.e0(fh, E(context, str)));
        try {
            File o = o(context, str);
            JSONArray jSONArray = new JSONArray();
            for (FH fh2 : m0) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("at", fh2.a);
                jSONObject.put("user", fh2.b);
                jSONObject.put("text", fh2.c);
                jSONObject.put("attached", new JSONArray((Collection) fh2.d));
                jSONArray.put(jSONObject);
            }
            AbstractC1250Ma0.o(o, jSONArray.toString());
        } catch (Throwable unused) {
        }
        OH.f++;
    }

    @Override // defpackage.InterfaceC8920yp2
    public boolean a() {
        return false;
    }

    @Override // defpackage.InterfaceC8920yp2
    public C0689Gp2 c() {
        return W;
    }

    @Override // defpackage.InterfaceC2629Zh
    public void d(PW pw, int i, int[] iArr, int[] iArr2) {
        AbstractC3385ci.b(iArr, iArr2, false);
    }

    @Override // defpackage.HN2
    public C4813iO2 g(Class cls) {
        if (!IM2.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (C4813iO2) IM2.e(cls.asSubclass(IM2.class)).m(3, null);
        } catch (Exception e) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e);
        }
    }

    @Override // defpackage.TD1
    public Object get() {
        return C4651hl.f;
    }

    @Override // defpackage.InterfaceC1833Rq
    public long h(SR1 sr1, int i) {
        String str = sr1.f.a.a.N;
        return JO2.a(W03.c(i, str), W03.b(i, str));
    }

    @Override // defpackage.InterfaceC8920yp2
    public void l(List list, String str, InterfaceC0959Jf0 interfaceC0959Jf0) {
    }

    @Override // defpackage.HN2
    public boolean q(Class cls) {
        return IM2.class.isAssignableFrom(cls);
    }

    @Override // defpackage.InterfaceC8416wo2
    public String r(short[] sArr) {
        return null;
    }

    public C4971j2 t(Context context) {
        C4971j2 c4971j2 = C4971j2.i;
        if (c4971j2 == null) {
            synchronized (this) {
                c4971j2 = C4971j2.i;
                if (c4971j2 == null) {
                    c4971j2 = new C4971j2(context.getApplicationContext());
                    C4971j2.i = c4971j2;
                }
            }
        }
        return c4971j2;
    }

    public String toString() {
        switch (this.N) {
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return "Arrangement#Top";
            default:
                return super.toString();
        }
    }

    public C1621Pp u(Context context) {
        C1621Pp c1621Pp = C1621Pp.h;
        if (c1621Pp == null) {
            synchronized (this) {
                c1621Pp = C1621Pp.h;
                if (c1621Pp == null) {
                    c1621Pp = new C1621Pp(context.getApplicationContext());
                    C1621Pp.h = c1621Pp;
                }
            }
        }
        return c1621Pp;
    }

    public OC v(Context context) {
        OC oc = OC.l;
        if (oc == null) {
            synchronized (this) {
                oc = OC.l;
                if (oc == null) {
                    oc = new OC(context.getApplicationContext());
                    OC.l = oc;
                }
            }
        }
        return oc;
    }

    @Override // defpackage.InterfaceC8416wo2
    public boolean w() {
        return false;
    }
}
