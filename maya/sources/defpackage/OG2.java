package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class OG2 {
    public static final List a = TK.m("\"adSlotRenderer\"", "\"promotedVideoRenderer\"", "\"searchPyvRenderer\"", "\"promotedSparklesWebRenderer\"", "\"inFeedAdLayoutRenderer\"");
    public static final List b = TK.m("BADGE_STYLE_TYPE_AD", "\"isAd\":true");

    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r4v2 */
    public static ArrayList a(String str) {
        int L;
        int i;
        int K;
        String str2;
        int i2;
        Integer k;
        ArrayList arrayList = new ArrayList(10);
        int L2 = AbstractC1564Pa2.L(str, "ytInitialData", 0, false, 6);
        if (L2 < 0) {
            L2 = 0;
        }
        int i3 = L2;
        for (?? r4 = 0; arrayList.size() < 10 && (L = AbstractC1564Pa2.L(str, "\"videoRenderer\":{\"videoId\":\"", i3, r4, 4)) >= 0 && (K = AbstractC1564Pa2.K(str, '\"', (i = L + 28), r4, 4)) >= 0; r4 = 0) {
            String substring = str.substring(i, K);
            if (substring.length() == 11) {
                int i4 = r4;
                while (true) {
                    if (i4 < substring.length()) {
                        char charAt = substring.charAt(i4);
                        if ((!Character.isLetterOrDigit(charAt) || charAt >= 128) && charAt != '_' && charAt != '-') {
                            break;
                        }
                        i4++;
                    } else {
                        int L3 = AbstractC1564Pa2.L(str, "\"videoRenderer\":{\"videoId\":\"", K, r4, 4);
                        if (L3 < 0) {
                            L3 = str.length();
                        }
                        String substring2 = str.substring(K, Math.min(L3, K + 12000));
                        String substring3 = str.substring(Math.max(L2, L - 1500), L);
                        List list = a;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                if (AbstractC1564Pa2.x(substring3, (String) it.next(), r4)) {
                                    break;
                                }
                            }
                        }
                        List list2 = b;
                        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                            Iterator it2 = list2.iterator();
                            while (it2.hasNext()) {
                                if (AbstractC1564Pa2.x(substring2, (String) it2.next(), r4)) {
                                    break;
                                }
                            }
                        }
                        int L4 = AbstractC1564Pa2.L(substring2, "\"title\":{\"runs\":[{\"text\":\"", r4, r4, 6);
                        String str3 = null;
                        if (L4 >= 0) {
                            int i5 = L4 + 26;
                            StringBuilder sb = new StringBuilder();
                            while (i5 < substring2.length()) {
                                char charAt2 = substring2.charAt(i5);
                                if (charAt2 == '\"') {
                                    str2 = sb.toString();
                                    break;
                                }
                                if (charAt2 != '\\' || (i2 = i5 + 1) >= substring2.length()) {
                                    sb.append(charAt2);
                                    i5++;
                                } else {
                                    char charAt3 = substring2.charAt(i2);
                                    if (charAt3 == 'n') {
                                        sb.append('\n');
                                    } else if (charAt3 == 't') {
                                        sb.append('\t');
                                    } else if (charAt3 == 'u') {
                                        int i6 = i5 + 6;
                                        if (i6 > substring2.length() || (k = AbstractC2292Wa2.k(16, substring2.substring(i5 + 2, i6))) == null) {
                                            break;
                                        }
                                        sb.append((char) k.intValue());
                                        i5 += 4;
                                    } else {
                                        sb.append(charAt3);
                                    }
                                    i5 += 2;
                                }
                            }
                            str2 = null;
                            if (str2 != null && (!AbstractC2396Xa2.p(str2))) {
                                str3 = str2;
                            }
                        }
                        arrayList.add(new NG2(substring, str3));
                    }
                }
            }
            i3 = K;
        }
        return arrayList;
    }
}
