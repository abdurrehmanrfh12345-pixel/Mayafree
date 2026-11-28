package defpackage;

import java.util.Locale;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class RR {
    public static final Set a = AbstractC7835uU1.h("KIND", "PLATFORM", "PILLAR", "DAY", "TITLE", "HOOK", "CAPTION", "HASHTAGS", "CTA", "SLIDE", "SCENE", "BODY");

    public static String a(String str) {
        return AbstractC1564Pa2.s0(AbstractC1564Pa2.t0(AbstractC1564Pa2.s0(str).toString(), '\"', 8220, 8221, '*')).toString();
    }

    public static String b(String str, String str2, String str3) {
        return str.length() == 0 ? str2 : AbstractC3830eU.j(str, str3, str2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0067, code lost:
    
        if (r4.equals("HASHTAG") == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x007e, code lost:
    
        r4 = "HASHTAGS";
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0070, code lost:
    
        if (r4.equals("TYPE") == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x007c, code lost:
    
        if (r4.equals("TAGS") != false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0087, code lost:
    
        if (r4.equals("SHOT") == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00ab, code lost:
    
        r4 = "SCENE";
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a8, code lost:
    
        if (r4.equals("SCENES") == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0052, code lost:
    
        if (r4.equals("FORMAT") == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0073, code lost:
    
        r4 = "KIND";
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C1727Qp1 c(String str) {
        String x0 = AbstractC1564Pa2.x0(AbstractC1564Pa2.s0(str).toString(), '-', '*', '#', 8226, ' ');
        int K = AbstractC1564Pa2.K(x0, ':', 0, false, 6);
        if (K <= 0 || K > 24) {
            return null;
        }
        String v0 = AbstractC1564Pa2.v0(AbstractC1564Pa2.t0(x0.substring(0, K), '*', '_', ' ').toUpperCase(Locale.ROOT), '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', ' ', '.', '#');
        switch (v0.hashCode()) {
            case -1854739097:
                break;
            case -1846317854:
                if (v0.equals("SLIDES")) {
                    v0 = "SLIDE";
                    break;
                }
                break;
            case 2090926:
                if (v0.equals("DATE")) {
                    v0 = "DAY";
                    break;
                }
                break;
            case 2544378:
                break;
            case 2567193:
                break;
            case 2590522:
                break;
            case 1415530412:
                break;
            case 1989924921:
                if (v0.equals("CALL TO ACTION")) {
                    v0 = "CTA";
                    break;
                }
                break;
            case 2079517687:
                break;
        }
        if (a.contains(v0)) {
            return new C1727Qp1(v0, AbstractC1564Pa2.s0(AbstractC1564Pa2.t0(AbstractC1564Pa2.s0(x0.substring(K + 1)).toString(), '*')).toString());
        }
        return null;
    }
}
