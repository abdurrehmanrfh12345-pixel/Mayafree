package defpackage;

import java.util.ArrayList;
import java.util.Locale;
import java.util.Map;

/* renamed from: Xh0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2422Xh0 {
    public static final Map a = CP0.f(new C1727Qp1("flying_kiss", "kiss"), new C1727Qp1("kisses", "kiss"), new C1727Qp1("blow_kiss", "kiss"), new C1727Qp1("mwah", "kiss"), new C1727Qp1("hugs", "hug"), new C1727Qp1("jhappi", "hug"), new C1727Qp1("highfive", "high_five"), new C1727Qp1("hi_five", "high_five"), new C1727Qp1("hi_fi", "high_five"), new C1727Qp1("hifi", "high_five"), new C1727Qp1("high_fi", "high_five"), new C1727Qp1("taali", "high_five"), new C1727Qp1("kaan_pakad", "sorry"), new C1727Qp1("ear_hold", "sorry"), new C1727Qp1("apology", "sorry"), new C1727Qp1("maafi", "sorry"), new C1727Qp1("laughing", "laugh"), new C1727Qp1("haha", "laugh"), new C1727Qp1("giggling", "giggle"), new C1727Qp1("blushing", "blush"), new C1727Qp1("shy", "blush"), new C1727Qp1("sharmana", "blush"), new C1727Qp1("nod", "yes"), new C1727Qp1("haan", "yes"), new C1727Qp1("shake_head", "no"), new C1727Qp1("nahi", "no"), new C1727Qp1("wave", "bye"), new C1727Qp1("hello", "bye"), new C1727Qp1("hi", "bye"), new C1727Qp1("thumbsup", "thumbs_up"), new C1727Qp1("thumb_up", "thumbs_up"), new C1727Qp1("clap", "cheer"), new C1727Qp1("yay", "cheer"), new C1727Qp1("party", "dance"), new C1727Qp1("naach", "dance"), new C1727Qp1("yawn", "sleepy"), new C1727Qp1("sleep", "sleepy"), new C1727Qp1("wow", "surprised"), new C1727Qp1("surprise", "surprised"), new C1727Qp1("please", "pleading"), new C1727Qp1("heart_hands", "heart"), new C1727Qp1("finger_heart", "heart"), new C1727Qp1("peace_sign", "peace"), new C1727Qp1("face_palm", "facepalm"), new C1727Qp1("uff", "facepalm"));

    public static int a(String str, int i, StringBuilder sb, Character ch) {
        if (sb.length() > 0) {
            ch = Character.valueOf(AbstractC1564Pa2.N(sb));
        }
        if (ch == null || AbstractC5857mZ2.c(ch.charValue())) {
            while (i < str.length() && (str.charAt(i) == ' ' || str.charAt(i) == '\t')) {
                i++;
            }
        } else if (i < str.length() && Character.isLetterOrDigit(str.charAt(i))) {
            sb.append(' ');
        }
        return i;
    }

    public static String b(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        String lowerCase = AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT);
        int length = lowerCase.length();
        for (int i = 0; i < length; i++) {
            char charAt = lowerCase.charAt(i);
            if (charAt == ' ' || charAt == '-') {
                charAt = '_';
            }
            if (charAt != '_' || (sb.length() != 0 && AbstractC1564Pa2.N(sb) != '_')) {
                sb.append(charAt);
            }
        }
        while (sb.length() > 0 && AbstractC1564Pa2.N(sb) == '_') {
            sb.setLength(sb.length() - 1);
        }
        String sb2 = sb.toString();
        String str2 = (String) a.get(sb2);
        return str2 == null ? sb2 : str2;
    }

    public static boolean c(char c) {
        return ('a' <= c && c < '{') || ('A' <= c && c < '[') || (('0' <= c && c < ':') || c == '_' || c == '-' || c == ' ');
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0067, code lost:
    
        if (g(defpackage.AbstractC1564Pa2.s0(r11.substring(r6, r7)).toString()) != false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006a, code lost:
    
        r6 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006f, code lost:
    
        if (r6 >= r11.length()) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0075, code lost:
    
        if (r11.charAt(r6) != ']') goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0077, code lost:
    
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007d, code lost:
    
        if ((r6 - r7) >= 2) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0085, code lost:
    
        if (r6 >= r11.length()) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x008b, code lost:
    
        if (r11.charAt(r6) != ' ') goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x008d, code lost:
    
        r6 = r6 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C7700tx0 d(String str) {
        int K = AbstractC1564Pa2.K(str, '[', 0, false, 6);
        H30 h30 = H30.N;
        if (K < 0 && AbstractC1564Pa2.K(str, ']', 0, false, 6) < 0) {
            return new C7700tx0(7, str, h30);
        }
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder(str.length());
        int i = 0;
        while (i < str.length() && str.charAt(i) == ' ') {
            i++;
        }
        int i2 = i;
        while (i2 < str.length() && c(str.charAt(i2)) && i2 - i <= 24) {
            i2++;
        }
        int i3 = 0;
        boolean z = true;
        boolean z2 = i3 > 0;
        while (true) {
            if (i3 >= str.length()) {
                z = z2;
                break;
            }
            char charAt = str.charAt(i3);
            if (charAt == '[') {
                AbstractC8828yS2 e = e(str, i3, true);
                if (!(e instanceof C2110Uh0)) {
                    if (e instanceof C2006Th0) {
                        break;
                    }
                } else {
                    C2110Uh0 c2110Uh0 = (C2110Uh0) e;
                    i3 = a(str, c2110Uh0.a, sb, null);
                    arrayList.add(new C2318Wh0(c2110Uh0.b, sb.length()));
                }
            }
            sb.append(charAt);
            i3++;
        }
        if (!arrayList.isEmpty() || z) {
            return new C7700tx0(7, sb.toString(), arrayList);
        }
        return new C7700tx0(7, str, h30);
    }

    public static AbstractC8828yS2 e(String str, int i, boolean z) {
        int length = str.length();
        int i2 = i;
        while (i2 < length && str.charAt(i2) == '[') {
            i2++;
        }
        int i3 = i2 - i;
        C2214Vh0 c2214Vh0 = C2214Vh0.b;
        C2214Vh0 c2214Vh02 = C2214Vh0.a;
        if (i3 < 2) {
            return (i2 != length || z) ? c2214Vh02 : c2214Vh0;
        }
        if (i3 > 3) {
            return c2214Vh02;
        }
        int i4 = i2;
        while (i4 < length && c(str.charAt(i4)) && i4 - i2 <= 26) {
            i4++;
        }
        String obj = AbstractC1564Pa2.s0(str.substring(i2, i4)).toString();
        if (i4 == length) {
            return !z ? i4 - i2 <= 26 ? c2214Vh0 : c2214Vh02 : (g(obj) || obj.length() == 0) ? new C2006Th0(b(obj)) : c2214Vh02;
        }
        if (!g(obj)) {
            return c2214Vh02;
        }
        int i5 = i4;
        while (i5 < length && str.charAt(i5) == ']') {
            i5++;
        }
        int i6 = i5 - i4;
        return i6 == 0 ? c2214Vh02 : i6 < 2 ? i5 == length ? z ? new C2006Th0(b(obj)) : c2214Vh0 : c2214Vh02 : i6 > 3 ? c2214Vh02 : new C2110Uh0(i5, b(obj));
    }

    public static String f(String str) {
        return (AbstractC1564Pa2.K(str, '[', 0, false, 6) >= 0 || AbstractC1564Pa2.K(str, ']', 0, false, 6) >= 0) ? (String) d(str).O : str;
    }

    public static boolean g(String str) {
        if (str.length() <= 0 || str.length() > 24) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (('a' <= charAt && charAt < '{') || ('A' <= charAt && charAt < '[')) {
                return true;
            }
        }
        return false;
    }
}
