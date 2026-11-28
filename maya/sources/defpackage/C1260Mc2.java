package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.os.SystemClock;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Mc2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1260Mc2 {
    public static final C1260Mc2 a = new Object();
    public static final AS b = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));

    public static final String d(W7 w7, MC2 mc2, List list, String str, String str2, String str3) {
        C1727Qp1 c1727Qp1 = new C1727Qp1("chat", mc2.a);
        Set set = AbstractC7118rc2.a;
        return w7.a("supportAsk", c1727Qp1, new C1727Qp1("thread", list.isEmpty() ? "-" : SK.R(list, "\n", null, null, new C5621ld0(str, 6, str2), 30)), new C1727Qp1("message", AbstractC1564Pa2.s0(mc2.b).toString()), new C1727Qp1("seen", str3));
    }

    /* JADX WARN: Code restructure failed: missing block: B:117:0x0294, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final AbstractC1675Qc1 e(String str, String str2, String str3, String str4, AbstractC2221Vj abstractC2221Vj) {
        int i;
        Object c5619lc2;
        boolean z;
        Set set = AbstractC7118rc2.a;
        if (abstractC2221Vj.equals(C2013Tj.a)) {
            return new C6369oc2(EnumC5369kc2.OFFLINE);
        }
        if (abstractC2221Vj.equals(C1909Sj.a)) {
            return new C6369oc2(EnumC5369kc2.NO_MODEL);
        }
        if (abstractC2221Vj.equals(C2013Tj.b)) {
            return new C6369oc2(EnumC5369kc2.TIMEOUT);
        }
        if (abstractC2221Vj instanceof C1805Rj) {
            return new C6369oc2(EnumC5369kc2.FAILED);
        }
        if (!(abstractC2221Vj instanceof C2117Uj)) {
            throw new RuntimeException();
        }
        String str5 = ((C2117Uj) abstractC2221Vj).a;
        String obj = str5 != null ? AbstractC1564Pa2.s0(str5).toString() : null;
        if (obj == null) {
            obj = "";
        }
        int length = obj.length();
        C6119nc2 c6119nc2 = C6119nc2.e;
        int i2 = 2;
        if (length == 0) {
            c5619lc2 = null;
        } else {
            String replace = AbstractC2396Xa2.s(obj, "\r\n", "\n", false).replace('\r', '\n');
            if (!AbstractC2396Xa2.p(replace)) {
                List d0 = AbstractC1564Pa2.d0(replace, new char[]{'\n'}, 0, 6);
                int i3 = 0;
                String str6 = "";
                String str7 = null;
                String str8 = null;
                String str9 = null;
                loop8: while (true) {
                    if (i3 < d0.size()) {
                        C0883Im0 c = AbstractC7118rc2.c((String) d0.get(i3));
                        if (c != null) {
                            int C = AbstractC8195vw.C(c.a);
                            String str10 = c.b;
                            if (C == 0) {
                                str7 = AbstractC7118rc2.a(str10);
                            } else if (C == 1) {
                                str9 = AbstractC7118rc2.a(str10);
                            } else if (C == i2) {
                                str6 = AbstractC7118rc2.a(str10);
                            } else if (C != 3) {
                                continue;
                            } else {
                                List subList = d0.subList(i3 + 1, d0.size());
                                if (!(subList instanceof Collection) || !subList.isEmpty()) {
                                    Iterator it = subList.iterator();
                                    while (it.hasNext()) {
                                        C0883Im0 c2 = AbstractC7118rc2.c((String) it.next());
                                        int i4 = c2 != null ? c2.a : 0;
                                        if (i4 != 0 && i4 != 3) {
                                            break loop8;
                                        }
                                    }
                                }
                                ArrayList arrayList = new ArrayList(subList.size() + 1);
                                if (!AbstractC2396Xa2.p(str10)) {
                                    arrayList.add(str10);
                                }
                                arrayList.addAll(subList);
                                while ((!arrayList.isEmpty()) && (AbstractC2396Xa2.p((CharSequence) SK.S(arrayList)) || AbstractC7118rc2.d((String) SK.S(arrayList)))) {
                                    arrayList.remove(arrayList.size() - 1);
                                }
                                while ((!arrayList.isEmpty()) && (AbstractC2396Xa2.p((CharSequence) SK.K(arrayList)) || AbstractC7118rc2.d((String) SK.K(arrayList)))) {
                                    arrayList.remove(0);
                                }
                                str8 = AbstractC1564Pa2.s0(SK.R(arrayList, "\n", null, null, null, 62)).toString();
                                i3 = d0.size();
                            }
                        }
                        i3++;
                        i2 = 2;
                    } else if (str7 != null) {
                        String b2 = AbstractC7118rc2.b(str7);
                        String p0 = AbstractC1564Pa2.p0(200, AbstractC1564Pa2.s0(str6.replace('\n', ' ')).toString());
                        if (b2.equals("personal")) {
                            c5619lc2 = new C5869mc2(p0);
                        } else if (str8 != null) {
                            if (!(!AbstractC2396Xa2.p(str8))) {
                                str8 = null;
                            }
                            if (str8 != null) {
                                if (b2.equals("license")) {
                                    i = 6;
                                } else {
                                    int[] D = AbstractC8195vw.D(8);
                                    int length2 = D.length;
                                    int i5 = 0;
                                    while (true) {
                                        if (i5 >= length2) {
                                            i = 0;
                                            break;
                                        }
                                        i = D[i5];
                                        if (AbstractC8232w42.a(i).equals(b2)) {
                                            break;
                                        }
                                        i5++;
                                    }
                                    if (i == 0) {
                                        i = 8;
                                    }
                                }
                                if (str9 == null) {
                                    str9 = "";
                                }
                                c5619lc2 = new C5619lc2(i, p0, str8, !AbstractC7118rc2.d.contains(AbstractC7118rc2.b(str9)));
                            }
                        }
                    }
                }
            }
            c5619lc2 = c6119nc2;
        }
        EnumC5369kc2 enumC5369kc2 = EnumC5369kc2.EMPTY;
        if (c5619lc2 == null) {
            return new C6369oc2(enumC5369kc2);
        }
        boolean equals = c5619lc2.equals(c6119nc2);
        EnumC5369kc2 enumC5369kc22 = EnumC5369kc2.REFUSED;
        if (equals) {
            if (!AbstractC3393ck.d(obj)) {
                enumC5369kc22 = EnumC5369kc2.UNREADABLE;
            }
            return new C6369oc2(enumC5369kc22);
        }
        if (c5619lc2 instanceof C5869mc2) {
            return new C6869qc2(((C5869mc2) c5619lc2).e);
        }
        if (!(c5619lc2 instanceof C5619lc2)) {
            throw new RuntimeException();
        }
        Set set2 = AbstractC3393ck.a;
        C5619lc2 c5619lc22 = (C5619lc2) c5619lc2;
        String str11 = c5619lc22.h;
        String b3 = AbstractC3393ck.b(str11, 1200, false);
        String g = b3 != null ? AbstractC7118rc2.g(b3, str3, str4) : null;
        String str12 = g != null ? g : "";
        if (AbstractC3393ck.d(str11)) {
            return new C6369oc2(enumC5369kc22);
        }
        if (str12.length() == 0) {
            return new C6369oc2(enumC5369kc2);
        }
        String j = AbstractC3830eU.j(str, "\n", str2);
        C6534pH1 c6534pH1 = C4145fk.a;
        if (!C4145fk.b(AbstractC7118rc2.f(str12), j)) {
            Locale locale = Locale.ROOT;
            String f = AbstractC7118rc2.f(j.toLowerCase(locale));
            String lowerCase = str12.toLowerCase(locale);
            char[] cArr = AbstractC7118rc2.h;
            for (String str13 : AbstractC1564Pa2.d0(lowerCase, Arrays.copyOf(cArr, cArr.length), 0, 6)) {
                int length3 = str13.length() - 1;
                int i6 = 0;
                boolean z2 = false;
                while (i6 <= length3) {
                    boolean contains = AbstractC7118rc2.i.contains(Character.valueOf(str13.charAt(!z2 ? i6 : length3)));
                    if (z2) {
                        if (!contains) {
                            break;
                        }
                        length3--;
                    } else if (contains) {
                        i6++;
                    } else {
                        z2 = true;
                    }
                }
                String obj2 = str13.subSequence(i6, length3 + 1).toString();
                if (obj2.length() != 0) {
                    List list = AbstractC7118rc2.g;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            if (AbstractC2396Xa2.u(obj2, (String) it2.next(), false)) {
                                z = true;
                                break;
                            }
                        }
                    }
                    z = false;
                    String v0 = AbstractC1564Pa2.v0(AbstractC7118rc2.f(obj2), '/');
                    if (v0.length() != 0) {
                        if (!z) {
                            String l0 = AbstractC1564Pa2.l0(v0, '/', v0);
                            String l02 = AbstractC1564Pa2.l0(l0, '?', l0);
                            String l03 = AbstractC1564Pa2.l0(l02, '#', l02);
                            List<String> d02 = AbstractC1564Pa2.d0(AbstractC1564Pa2.l0(l03, ':', l03), new char[]{'.'}, 0, 6);
                            if (d02.size() >= 2) {
                                if (!d02.isEmpty()) {
                                    for (String str14 : d02) {
                                        if (str14.length() == 0) {
                                            break;
                                        }
                                        for (int i7 = 0; i7 < str14.length(); i7++) {
                                            char charAt = str14.charAt(i7);
                                            if (('a' > charAt || charAt >= '{') && (('0' > charAt || charAt >= ':') && charAt != '-')) {
                                                break;
                                            }
                                        }
                                    }
                                }
                                if (AbstractC7118rc2.j.contains(SK.S(d02))) {
                                    CharSequence charSequence = (CharSequence) d02.get(d02.size() - 2);
                                    for (int i8 = 0; i8 < charSequence.length(); i8++) {
                                        char charAt2 = charSequence.charAt(i8);
                                        if ('a' <= charAt2 && charAt2 < '{') {
                                            break;
                                        }
                                    }
                                }
                            }
                            int K = AbstractC1564Pa2.K(v0, '@', 0, false, 6);
                            if (K > 0 && K < v0.length() - 1) {
                                String substring = v0.substring(0, K);
                                int i9 = 0;
                                while (true) {
                                    if (i9 >= substring.length()) {
                                        break;
                                    }
                                    if (Character.isLetterOrDigit(substring.charAt(i9))) {
                                        String substring2 = v0.substring(K + 1);
                                        for (int i10 = 0; i10 < substring2.length(); i10++) {
                                            if (!Character.isLetter(substring2.charAt(i10))) {
                                            }
                                        }
                                    } else {
                                        i9++;
                                    }
                                }
                            }
                        }
                        if (!AbstractC1564Pa2.x(f, v0, false)) {
                        }
                    } else {
                        continue;
                    }
                }
            }
            return new C6619pc2(c5619lc22.e, str12, c5619lc22.g, c5619lc22.f);
        }
        return new C6369oc2(EnumC5369kc2.UNSAFE);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(C6527pF2 c6527pF2, String str, String str2, CS cs) {
        C0429Ec2 c0429Ec2;
        int i;
        C5842mW c5842mW;
        C2494Xz0 c2494Xz0;
        C7897uk c7897uk;
        if (cs instanceof C0429Ec2) {
            c0429Ec2 = (C0429Ec2) cs;
            int i2 = c0429Ec2.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0429Ec2.U = i2 - Integer.MIN_VALUE;
                Object obj = c0429Ec2.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c0429Ec2.U;
                if (i != 0) {
                    LX2.c(obj);
                    C2494Xz0 a2 = AbstractC3599dY2.a();
                    C5842mW b2 = KX2.b(b, null, new C0637Gc2(c6527pF2, str, str2, a2, null), 3);
                    C0533Fc2 c0533Fc2 = new C0533Fc2(b2, null);
                    c0429Ec2.Q = a2;
                    c0429Ec2.R = b2;
                    c0429Ec2.U = 1;
                    Object e = AbstractC6067nP2.e(20000L, c0533Fc2, c0429Ec2);
                    if (e == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c5842mW = b2;
                    c2494Xz0 = a2;
                    obj = e;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c5842mW = c0429Ec2.R;
                    c2494Xz0 = c0429Ec2.Q;
                    LX2.c(obj);
                }
                c7897uk = (C7897uk) obj;
                if (c7897uk == null) {
                    AbstractC7552tM0 abstractC7552tM0 = (AbstractC7552tM0) c7897uk.a;
                    return abstractC7552tM0 == null ? new C6803qM0("exception") : abstractC7552tM0;
                }
                c2494Xz0.g(null);
                c5842mW.g(null);
                return new C6803qM0("deadline");
            }
        }
        c0429Ec2 = new C0429Ec2(this, cs);
        Object obj2 = c0429Ec2.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c0429Ec2.U;
        if (i != 0) {
        }
        c7897uk = (C7897uk) obj2;
        if (c7897uk == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(X7 x7, String str, String str2, String str3, long j, CS cs) {
        C0741Hc2 c0741Hc2;
        int i;
        int i2;
        C5842mW b2;
        C2494Xz0 c2494Xz0;
        C7897uk c7897uk;
        Object c1805Rj;
        if (cs instanceof C0741Hc2) {
            c0741Hc2 = (C0741Hc2) cs;
            int i3 = c0741Hc2.U;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c0741Hc2.U = i3 - Integer.MIN_VALUE;
                Object obj = c0741Hc2.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c0741Hc2.U;
                if (i != 0) {
                    LX2.c(obj);
                    C3233c6 c3233c6 = x7.a;
                    JSONArray put = new JSONArray().put(new JSONObject().put("role", "system").put("content", str)).put(str3 == null ? AbstractC8195vw.A("role", "user", "content", str2) : AbstractC8195vw.q("role", "user").put("content", new JSONArray().put(new JSONObject().put("type", "text").put("text", str2)).put(AbstractC8195vw.q("type", "image_url").put("image_url", new JSONObject().put("url", "data:image/jpeg;base64,".concat(str3))))));
                    C0767Hj0 c0767Hj0 = C0767Hj0.P;
                    String str4 = c3233c6.c;
                    int[] D = AbstractC8195vw.D(2);
                    int length = D.length;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= length) {
                            i2 = 0;
                            break;
                        }
                        i2 = D[i4];
                        if (YK1.a(i2).equals(c3233c6.m)) {
                            break;
                        }
                        i4++;
                    }
                    if (i2 == 0) {
                        i2 = 1;
                    }
                    String str5 = c3233c6.c;
                    O7 K = C0767Hj0.K(c0767Hj0, x7, str4, 4, true, i2, AbstractC2396Xa2.m(str5, ":free", false) || str5.equals("openrouter/free"), 0L, C7002r92.U, 64);
                    C2494Xz0 a2 = AbstractC3599dY2.a();
                    b2 = KX2.b(b, null, new C0949Jc2(K, put, a2, null), 3);
                    C0845Ic2 c0845Ic2 = new C0845Ic2(b2, null);
                    c0741Hc2.Q = a2;
                    c0741Hc2.R = b2;
                    c0741Hc2.U = 1;
                    Object e = AbstractC6067nP2.e(j, c0845Ic2, c0741Hc2);
                    if (e == enumC7579tT) {
                        return enumC7579tT;
                    }
                    obj = e;
                    c2494Xz0 = a2;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    b2 = c0741Hc2.R;
                    c2494Xz0 = c0741Hc2.Q;
                    LX2.c(obj);
                }
                c7897uk = (C7897uk) obj;
                if (c7897uk != null) {
                    c2494Xz0.g(null);
                    b2.g(null);
                    return C2013Tj.b;
                }
                J7 j7 = (J7) c7897uk.a;
                if (j7 == null) {
                    return new C1805Rj("exception");
                }
                if (j7 instanceof I7) {
                    I7 i7 = (I7) j7;
                    if (TX2.b(i7.c, "length")) {
                        return new C1805Rj("cut");
                    }
                    c1805Rj = new C2117Uj(i7.a);
                } else {
                    if (j7 instanceof G7) {
                        return new C1805Rj("aborted");
                    }
                    if (!(j7 instanceof H7)) {
                        throw new RuntimeException();
                    }
                    c1805Rj = new C1805Rj(((H7) j7).a.name());
                }
                return c1805Rj;
            }
        }
        c0741Hc2 = new C0741Hc2(this, cs);
        Object obj2 = c0741Hc2.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c0741Hc2.U;
        if (i != 0) {
        }
        c7897uk = (C7897uk) obj2;
        if (c7897uk != null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:171:0x03b0, code lost:
    
        if (r6 != null) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x03d3, code lost:
    
        if (r2 != null) goto L109;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0032. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0675  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x06a7 A[LOOP:1: B:113:0x06a1->B:115:0x06a7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x06c3  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x06c6  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0709  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0897  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x05c1  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x056b  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x04e1  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0633  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0966  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x098c  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x040d A[LOOP:2: B:184:0x0407->B:186:0x040d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0426  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x04c6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:212:0x04c7  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0475 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:216:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x09dc  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x09df  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0791  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0798  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x07b5  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x07e1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x08e1  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x08f5  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x079b  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0795  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0564  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x05a0  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x05ec  */
    /* JADX WARN: Type inference failed for: r10v16, types: [java.lang.Object, UG1, java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, QG1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Context context, MC2 mc2, CS cs) {
        C1053Kc2 c1053Kc2;
        int i;
        String str;
        long elapsedRealtime;
        C1260Mc2 c1260Mc2;
        Context context2;
        QG1 qg1;
        MC2 mc22;
        AbstractC2983b6 abstractC2983b6;
        Z5 z5;
        X7 x7;
        W7 w7;
        String str2;
        EnumC7647tk enumC7647tk;
        String str3;
        EnumC8868yc2 enumC8868yc2;
        Object rk1;
        String str4;
        MC2 mc23;
        IW1 iw1;
        String str5;
        C1260Mc2 c1260Mc22;
        String str6;
        X7 x72;
        String str7;
        Object i2;
        W7 w72;
        String str8;
        long j;
        Object obj;
        V41 v41;
        String str9;
        String str10;
        String str11;
        Iterator it;
        Iterator it2;
        int size;
        String str12;
        String str13;
        Serializable d;
        EnumC7579tT enumC7579tT;
        String str14;
        String str15;
        UG1 ug1;
        long j2;
        List list;
        EnumC8868yc2 enumC8868yc22;
        IW1 iw12;
        String str16;
        String str17;
        String str18;
        W7 w73;
        Object obj2;
        X7 x73;
        String str19;
        String str20;
        byte[] bArr;
        X7 x74;
        EnumC7579tT enumC7579tT2;
        String str21;
        MC2 mc24;
        String str22;
        String str23;
        List list2;
        W7 w74;
        long j3;
        String str24;
        String str25;
        EnumC8868yc2 enumC8868yc23;
        String str26;
        C1260Mc2 c1260Mc23;
        IW1 iw13;
        String str27;
        EnumC8868yc2 enumC8868yc24;
        UG1 ug12;
        String str28;
        EnumC8868yc2 enumC8868yc25;
        EnumC7579tT enumC7579tT3;
        EnumC8868yc2 enumC8868yc26;
        W7 w75;
        X7 x75;
        MC2 mc25;
        UG1 ug13;
        long elapsedRealtime2;
        Object obj3;
        String str29;
        String str30;
        List list3;
        X7 x76;
        String str31;
        String str32;
        EnumC8868yc2 enumC8868yc27;
        C1260Mc2 c1260Mc24;
        EnumC8868yc2 enumC8868yc28;
        Iterator it3;
        long elapsedRealtime3;
        String str33;
        EnumC8868yc2 enumC8868yc29;
        EnumC7579tT enumC7579tT4;
        EnumC8868yc2 enumC8868yc210;
        List list4;
        String str34;
        W7 w76;
        String str35;
        String str36;
        String str37;
        MC2 mc26;
        String str38;
        String str39;
        long j4;
        String str40;
        IW1 iw14;
        EnumC8868yc2 enumC8868yc211;
        String str41;
        EnumC7647tk enumC7647tk2;
        EnumC5369kc2 enumC5369kc2;
        MC2 mc27;
        String str42;
        String str43;
        long j5;
        String str44;
        Object b2;
        String str45;
        String str46;
        String str47;
        String str48;
        EnumC7647tk enumC7647tk3;
        String str49;
        String str50;
        IW1 iw15;
        List list5;
        boolean z;
        C1260Mc2 c1260Mc25;
        String str51;
        String str52;
        EnumC8868yc2 enumC8868yc212;
        String str53;
        EnumC7647tk enumC7647tk4;
        String str54;
        EnumC5369kc2 enumC5369kc22;
        EnumC8868yc2 enumC8868yc213;
        String str55;
        String str56;
        String str57;
        long j6;
        AbstractC2221Vj abstractC2221Vj;
        AbstractC1675Qc1 e;
        EnumC7647tk enumC7647tk5;
        String str58;
        String str59;
        String str60;
        boolean z2;
        if (cs instanceof C1053Kc2) {
            c1053Kc2 = (C1053Kc2) cs;
            int i3 = c1053Kc2.j0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c1053Kc2.j0 = i3 - Integer.MIN_VALUE;
                Object obj4 = c1053Kc2.h0;
                EnumC7579tT enumC7579tT5 = EnumC7579tT.N;
                i = c1053Kc2.j0;
                EnumC7647tk enumC7647tk6 = EnumC7647tk.AGENTIC;
                EnumC8868yc2 enumC8868yc214 = EnumC8868yc2.BRAIN;
                EnumC8868yc2 enumC8868yc215 = EnumC8868yc2.UNREAD;
                switch (i) {
                    case 0:
                        str = " ms=";
                        LX2.c(obj4);
                        elapsedRealtime = SystemClock.elapsedRealtime();
                        ?? obj5 = new Object();
                        C1157Lc2 c1157Lc2 = new C1157Lc2(context, obj5, null);
                        c1053Kc2.Q = this;
                        c1053Kc2.R = context;
                        c1053Kc2.S = mc2;
                        c1053Kc2.T = obj5;
                        c1053Kc2.f0 = elapsedRealtime;
                        c1053Kc2.j0 = 1;
                        Object e2 = AbstractC6067nP2.e(10000L, c1157Lc2, c1053Kc2);
                        if (e2 == enumC7579tT5) {
                            return enumC7579tT5;
                        }
                        c1260Mc2 = this;
                        context2 = context;
                        qg1 = obj5;
                        obj4 = e2;
                        mc22 = mc2;
                        abstractC2983b6 = (AbstractC2983b6) obj4;
                        z5 = !(abstractC2983b6 instanceof Z5) ? (Z5) abstractC2983b6 : null;
                        if (z5 != null || (x7 = z5.a) == null) {
                            boolean z3 = qg1.N;
                            c1260Mc2.getClass();
                            return new C0325Dc2(new C0013Ac2(!z3 ? "error" : abstractC2983b6 == null ? "timeout" : abstractC2983b6 instanceof Y5 ? "agentic_off" : abstractC2983b6 instanceof X5 ? ((X5) abstractC2983b6).a.name().toLowerCase(Locale.ROOT) : "unknown"), SystemClock.elapsedRealtime() - elapsedRealtime);
                        }
                        w7 = x7.c;
                        if (!w7.e) {
                            return new C0325Dc2(new C0013Ac2("no_support_rules"), SystemClock.elapsedRealtime() - elapsedRealtime);
                        }
                        String obj6 = AbstractC1564Pa2.s0(w7.b("supportSign")).toString();
                        str2 = "personal";
                        String obj7 = AbstractC1564Pa2.s0(w7.b("supportHold")).toString();
                        enumC7647tk = enumC7647tk6;
                        String b3 = w7.b("supportAllowed");
                        Set set = AbstractC7118rc2.a;
                        String str61 = mc22.b;
                        str3 = str;
                        String e3 = AbstractC7118rc2.e(obj6);
                        enumC8868yc2 = enumC8868yc215;
                        if (e3.length() < 4 ? false : AbstractC1564Pa2.x(AbstractC7118rc2.e(str61), e3, false)) {
                            return new C0325Dc2(new C0221Cc2("from_bot", ""), SystemClock.elapsedRealtime() - elapsedRealtime);
                        }
                        try {
                            ConnectivityManager connectivityManager = (ConnectivityManager) context2.getSystemService("connectivity");
                            rk1 = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
                        } catch (Throwable th) {
                            rk1 = new RK1(th);
                        }
                        if (rk1 instanceof RK1) {
                            rk1 = null;
                        }
                        NetworkCapabilities networkCapabilities = (NetworkCapabilities) rk1;
                        if (!(networkCapabilities != null && networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16))) {
                            return new C0325Dc2(new C9118zc2(EnumC5369kc2.OFFLINE, obj7, obj6, null), SystemClock.elapsedRealtime() - elapsedRealtime);
                        }
                        str4 = null;
                        IW1 d2 = IW1.g.d(context2);
                        try {
                            c1053Kc2.Q = c1260Mc2;
                            c1053Kc2.R = mc22;
                            c1053Kc2.S = x7;
                            c1053Kc2.T = w7;
                            c1053Kc2.U = obj6;
                            c1053Kc2.V = obj7;
                            c1053Kc2.W = b3;
                            c1053Kc2.X = d2;
                            c1053Kc2.f0 = elapsedRealtime;
                            c1053Kc2.j0 = 2;
                            i2 = AbstractC7070rQ2.i(d2.f, c1053Kc2);
                            enumC7579tT5 = enumC7579tT5;
                        } catch (Throwable th2) {
                            th = th2;
                            enumC7579tT5 = enumC7579tT5;
                            mc23 = mc22;
                            iw1 = d2;
                            str5 = b3;
                            c1260Mc22 = c1260Mc2;
                            str6 = obj7;
                            x72 = x7;
                            str7 = obj6;
                            Object rk12 = new RK1(th);
                            str8 = str5;
                            j = elapsedRealtime;
                            W7 w77 = w7;
                            obj = rk12;
                            w72 = w77;
                            if (obj instanceof RK1) {
                            }
                            v41 = (V41) obj;
                            if (v41 != null) {
                            }
                            str9 = "the owner";
                            if (v41 != null) {
                            }
                            str10 = "Maya";
                            Set set2 = AbstractC7118rc2.a;
                            C0562Fk c0562Fk = C0562Fk.a;
                            ArrayList a2 = C0562Fk.a(mc23, 18);
                            EnumC7579tT enumC7579tT6 = enumC7579tT5;
                            long j7 = j;
                            List d0 = AbstractC1564Pa2.d0(mc23.b, new char[]{'\n'}, 0, 6);
                            str11 = str9;
                            ArrayList arrayList = new ArrayList(UK.t(d0, 10));
                            it = d0.iterator();
                            while (it.hasNext()) {
                            }
                            ArrayList arrayList2 = new ArrayList();
                            it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                            }
                            Set t0 = SK.t0(arrayList2);
                            size = a2.size();
                            while (true) {
                                str12 = str10;
                                if (size > 0) {
                                }
                                size--;
                                str10 = str12;
                                str11 = str13;
                            }
                            List m0 = SK.m0(10, a2.subList(0, size));
                            EnumC8868yc2 enumC8868yc216 = EnumC8868yc2.NONE;
                            ?? obj8 = new Object();
                            obj8.N = "";
                            C5118jc2 c5118jc2 = C5118jc2.a;
                            c1053Kc2.Q = c1260Mc22;
                            c1053Kc2.R = mc23;
                            c1053Kc2.S = x72;
                            c1053Kc2.T = w72;
                            c1053Kc2.U = str7;
                            c1053Kc2.V = str6;
                            c1053Kc2.W = str8;
                            c1053Kc2.X = iw1;
                            String str62 = str13;
                            c1053Kc2.Y = str62;
                            c1053Kc2.Z = str12;
                            c1053Kc2.a0 = m0;
                            c1053Kc2.b0 = enumC8868yc216;
                            String str63 = str8;
                            c1053Kc2.c0 = "-";
                            c1053Kc2.d0 = obj8;
                            W7 w78 = w72;
                            c1053Kc2.f0 = j7;
                            c1053Kc2.j0 = 3;
                            d = c5118jc2.d(mc23.a, c1053Kc2);
                            enumC7579tT = enumC7579tT6;
                            if (d == enumC7579tT) {
                            }
                        }
                        if (i2 == enumC7579tT5) {
                            return enumC7579tT5;
                        }
                        mc23 = mc22;
                        iw1 = d2;
                        str5 = b3;
                        c1260Mc22 = c1260Mc2;
                        str6 = obj7;
                        x72 = x7;
                        str7 = obj6;
                        w72 = w7;
                        obj4 = i2;
                        try {
                            obj = (V41) obj4;
                            str8 = str5;
                            j = elapsedRealtime;
                        } catch (Throwable th3) {
                            th = th3;
                            w7 = w72;
                            Object rk122 = new RK1(th);
                            str8 = str5;
                            j = elapsedRealtime;
                            W7 w772 = w7;
                            obj = rk122;
                            w72 = w772;
                            if (obj instanceof RK1) {
                            }
                            v41 = (V41) obj;
                            if (v41 != null) {
                            }
                            str9 = "the owner";
                            if (v41 != null) {
                            }
                            str10 = "Maya";
                            Set set22 = AbstractC7118rc2.a;
                            C0562Fk c0562Fk2 = C0562Fk.a;
                            ArrayList a22 = C0562Fk.a(mc23, 18);
                            EnumC7579tT enumC7579tT62 = enumC7579tT5;
                            long j72 = j;
                            List d02 = AbstractC1564Pa2.d0(mc23.b, new char[]{'\n'}, 0, 6);
                            str11 = str9;
                            ArrayList arrayList3 = new ArrayList(UK.t(d02, 10));
                            it = d02.iterator();
                            while (it.hasNext()) {
                            }
                            ArrayList arrayList22 = new ArrayList();
                            it2 = arrayList3.iterator();
                            while (it2.hasNext()) {
                            }
                            Set t02 = SK.t0(arrayList22);
                            size = a22.size();
                            while (true) {
                                str12 = str10;
                                if (size > 0) {
                                }
                                size--;
                                str10 = str12;
                                str11 = str13;
                            }
                            List m02 = SK.m0(10, a22.subList(0, size));
                            EnumC8868yc2 enumC8868yc2162 = EnumC8868yc2.NONE;
                            ?? obj82 = new Object();
                            obj82.N = "";
                            C5118jc2 c5118jc22 = C5118jc2.a;
                            c1053Kc2.Q = c1260Mc22;
                            c1053Kc2.R = mc23;
                            c1053Kc2.S = x72;
                            c1053Kc2.T = w72;
                            c1053Kc2.U = str7;
                            c1053Kc2.V = str6;
                            c1053Kc2.W = str8;
                            c1053Kc2.X = iw1;
                            String str622 = str13;
                            c1053Kc2.Y = str622;
                            c1053Kc2.Z = str12;
                            c1053Kc2.a0 = m02;
                            c1053Kc2.b0 = enumC8868yc2162;
                            String str632 = str8;
                            c1053Kc2.c0 = "-";
                            c1053Kc2.d0 = obj82;
                            W7 w782 = w72;
                            c1053Kc2.f0 = j72;
                            c1053Kc2.j0 = 3;
                            d = c5118jc22.d(mc23.a, c1053Kc2);
                            enumC7579tT = enumC7579tT62;
                            if (d == enumC7579tT) {
                            }
                        }
                        if (obj instanceof RK1) {
                            obj = str4;
                        }
                        v41 = (V41) obj;
                        if (v41 != null && (str20 = v41.h) != null && (str9 = AbstractC1564Pa2.s0(str20).toString()) != null) {
                            if (!(str9.length() <= 0)) {
                                str9 = str4;
                                break;
                            }
                        }
                        str9 = "the owner";
                        if (v41 != null && (str19 = v41.I) != null && (str10 = AbstractC1564Pa2.s0(str19).toString()) != null) {
                            if (!(str10.length() <= 0)) {
                                str10 = str4;
                                break;
                            }
                        }
                        str10 = "Maya";
                        Set set222 = AbstractC7118rc2.a;
                        C0562Fk c0562Fk22 = C0562Fk.a;
                        ArrayList a222 = C0562Fk.a(mc23, 18);
                        EnumC7579tT enumC7579tT622 = enumC7579tT5;
                        long j722 = j;
                        List d022 = AbstractC1564Pa2.d0(mc23.b, new char[]{'\n'}, 0, 6);
                        str11 = str9;
                        ArrayList arrayList32 = new ArrayList(UK.t(d022, 10));
                        it = d022.iterator();
                        while (it.hasNext()) {
                            AbstractC8195vw.w((String) it.next(), arrayList32);
                        }
                        ArrayList arrayList222 = new ArrayList();
                        it2 = arrayList32.iterator();
                        while (it2.hasNext()) {
                            Object next = it2.next();
                            if (((String) next).length() > 0) {
                                arrayList222.add(next);
                            }
                        }
                        Set t022 = SK.t0(arrayList222);
                        size = a222.size();
                        while (true) {
                            str12 = str10;
                            if (size > 0) {
                                int i4 = size - 1;
                                str13 = str11;
                                if (((C3894ek) a222.get(i4)).a == 1 && t022.contains(AbstractC1564Pa2.s0(((C3894ek) a222.get(i4)).b).toString())) {
                                    size--;
                                    str10 = str12;
                                    str11 = str13;
                                }
                            } else {
                                str13 = str11;
                            }
                        }
                        List m022 = SK.m0(10, a222.subList(0, size));
                        EnumC8868yc2 enumC8868yc21622 = EnumC8868yc2.NONE;
                        ?? obj822 = new Object();
                        obj822.N = "";
                        C5118jc2 c5118jc222 = C5118jc2.a;
                        c1053Kc2.Q = c1260Mc22;
                        c1053Kc2.R = mc23;
                        c1053Kc2.S = x72;
                        c1053Kc2.T = w72;
                        c1053Kc2.U = str7;
                        c1053Kc2.V = str6;
                        c1053Kc2.W = str8;
                        c1053Kc2.X = iw1;
                        String str6222 = str13;
                        c1053Kc2.Y = str6222;
                        c1053Kc2.Z = str12;
                        c1053Kc2.a0 = m022;
                        c1053Kc2.b0 = enumC8868yc21622;
                        String str6322 = str8;
                        c1053Kc2.c0 = "-";
                        c1053Kc2.d0 = obj822;
                        W7 w7822 = w72;
                        c1053Kc2.f0 = j722;
                        c1053Kc2.j0 = 3;
                        d = c5118jc222.d(mc23.a, c1053Kc2);
                        enumC7579tT = enumC7579tT622;
                        if (d == enumC7579tT) {
                            return enumC7579tT;
                        }
                        str14 = "-";
                        str15 = "";
                        ug1 = obj822;
                        j2 = j722;
                        list = m022;
                        enumC8868yc22 = enumC8868yc21622;
                        iw12 = iw1;
                        str16 = str12;
                        str17 = str6322;
                        str18 = str6222;
                        w73 = w7822;
                        X7 x77 = x72;
                        obj2 = d;
                        x73 = x77;
                        bArr = (byte[]) obj2;
                        if (bArr == null) {
                            String encodeToString = Base64.getEncoder().encodeToString(bArr);
                            EnumC7579tT enumC7579tT7 = enumC7579tT;
                            C6527pF2 y = C0767Hj0.P.y(x73, C7002r92.W);
                            str28 = "They sent a picture with this message, but it could not be looked at. Do not guess what it shows.";
                            if (y != null) {
                                List list6 = list;
                                elapsedRealtime2 = SystemClock.elapsedRealtime();
                                String str64 = mc23.b;
                                c1053Kc2.Q = c1260Mc22;
                                c1053Kc2.R = mc23;
                                c1053Kc2.S = x73;
                                c1053Kc2.T = w73;
                                c1053Kc2.U = str7;
                                c1053Kc2.V = str6;
                                c1053Kc2.W = str17;
                                c1053Kc2.X = iw12;
                                c1053Kc2.Y = str18;
                                c1053Kc2.Z = str16;
                                X7 x78 = x73;
                                c1053Kc2.a0 = list6;
                                W7 w79 = w73;
                                enumC8868yc25 = enumC8868yc2;
                                c1053Kc2.b0 = enumC8868yc25;
                                c1053Kc2.c0 = "They sent a picture with this message, but it could not be looked at. Do not guess what it shows.";
                                c1053Kc2.d0 = ug1;
                                c1053Kc2.e0 = encodeToString;
                                UG1 ug14 = ug1;
                                String str65 = str17;
                                c1053Kc2.f0 = j2;
                                c1053Kc2.g0 = elapsedRealtime2;
                                c1053Kc2.j0 = 4;
                                Object a3 = c1260Mc22.a(y, encodeToString, str64, c1053Kc2);
                                enumC7579tT3 = enumC7579tT7;
                                if (a3 == enumC7579tT3) {
                                    return enumC7579tT3;
                                }
                                obj3 = a3;
                                str29 = str18;
                                str30 = str7;
                                list3 = list6;
                                w75 = w79;
                                x76 = x78;
                                str31 = str65;
                                str32 = encodeToString;
                                enumC8868yc27 = enumC8868yc25;
                                mc25 = mc23;
                                c1260Mc24 = c1260Mc22;
                                ug13 = ug14;
                                AbstractC7552tM0 abstractC7552tM0 = (AbstractC7552tM0) obj3;
                                File file = W5.a;
                                c1260Mc24.getClass();
                                z = abstractC7552tM0 instanceof C7302sM0;
                                if (z) {
                                    c1260Mc25 = c1260Mc24;
                                    if (abstractC7552tM0 instanceof C7052rM0) {
                                        str51 = "refused";
                                    } else {
                                        if (!(abstractC7552tM0 instanceof C6803qM0)) {
                                            throw new RuntimeException();
                                        }
                                        str51 = "missed";
                                    }
                                } else {
                                    str51 = "seen";
                                    c1260Mc25 = c1260Mc24;
                                }
                                String str66 = str51;
                                long elapsedRealtime4 = SystemClock.elapsedRealtime() - elapsedRealtime2;
                                String str67 = str32;
                                IW1 iw16 = iw12;
                                StringBuilder sb = new StringBuilder("SUPPORT image look=");
                                sb.append(str66);
                                String str68 = str3;
                                sb.append(str68);
                                sb.append(elapsedRealtime4);
                                W5.c(sb.toString());
                                if (z) {
                                    c1260Mc22 = c1260Mc25;
                                    encodeToString = str67;
                                    str3 = str68;
                                    list = list3;
                                    enumC8868yc26 = enumC8868yc27;
                                } else {
                                    EnumC8868yc2 enumC8868yc217 = EnumC8868yc2.EYES;
                                    String str69 = ((C7302sM0) abstractC7552tM0).a;
                                    ug13.N = str69;
                                    str28 = AbstractC5894mj.s("They sent a picture with this message. A model that can see looked at it and described it as: ", str69);
                                    c1260Mc22 = c1260Mc25;
                                    encodeToString = str67;
                                    enumC8868yc26 = enumC8868yc217;
                                    str3 = str68;
                                    list = list3;
                                }
                                str18 = str29;
                                str17 = str31;
                                str7 = str30;
                                x75 = x76;
                                iw12 = iw16;
                                EnumC8868yc2 enumC8868yc218 = enumC8868yc26;
                                if (enumC8868yc26 == enumC8868yc25 || !x75.a.f) {
                                    enumC8868yc23 = enumC8868yc25;
                                    list2 = list;
                                    c1260Mc23 = c1260Mc22;
                                    j3 = j2;
                                    str27 = str18;
                                    enumC8868yc24 = enumC8868yc218;
                                    str24 = null;
                                    MC2 mc28 = mc25;
                                    x74 = x75;
                                    mc24 = mc28;
                                    W7 w710 = w75;
                                    enumC7579tT2 = enumC7579tT3;
                                    str22 = str7;
                                    str26 = str6;
                                    iw13 = iw12;
                                    ug12 = ug13;
                                    str25 = str17;
                                    str21 = str16;
                                    str23 = str28;
                                    w74 = w710;
                                } else {
                                    enumC8868yc23 = enumC8868yc25;
                                    str24 = encodeToString;
                                    c1260Mc23 = c1260Mc22;
                                    w74 = w75;
                                    enumC7579tT2 = enumC7579tT3;
                                    str27 = str18;
                                    str22 = str7;
                                    enumC8868yc24 = enumC8868yc214;
                                    str26 = str6;
                                    iw13 = iw12;
                                    ug12 = ug13;
                                    str25 = str17;
                                    str21 = str16;
                                    str23 = "They sent a picture with this message. It is attached to this request: look at it.";
                                    list2 = list;
                                    j3 = j2;
                                    MC2 mc29 = mc25;
                                    x74 = x75;
                                    mc24 = mc29;
                                }
                                StringBuilder sb2 = new StringBuilder();
                                enumC8868yc28 = enumC8868yc24;
                                sb2.append(mc24.b);
                                ArrayList arrayList4 = new ArrayList();
                                for (Object obj9 : list2) {
                                    IW1 iw17 = iw13;
                                    String str70 = str25;
                                    String str71 = str26;
                                    if (((C3894ek) obj9).a == 1) {
                                        arrayList4.add(obj9);
                                    }
                                    str26 = str71;
                                    iw13 = iw17;
                                    str25 = str70;
                                }
                                String str72 = str25;
                                IW1 iw18 = iw13;
                                String str73 = str26;
                                it3 = arrayList4.iterator();
                                while (it3.hasNext()) {
                                    C3894ek c3894ek = (C3894ek) it3.next();
                                    sb2.append('\n');
                                    sb2.append(c3894ek.b);
                                }
                                if (((CharSequence) ug12.N).length() > 0) {
                                    sb2.append('\n');
                                    sb2.append((String) ug12.N);
                                }
                                String sb3 = sb2.toString();
                                String j8 = AbstractC3830eU.j(w74.a("supportSystem", new C1727Qp1("owner", str27), new C1727Qp1("assistant", str21)), "\n\n", w74.b("supportKb"));
                                elapsedRealtime3 = 75000 - (SystemClock.elapsedRealtime() - j3);
                                if (elapsedRealtime3 < 10000) {
                                    String d3 = d(w74, mc24, list2, str27, str21, str23);
                                    c1053Kc2.Q = mc24;
                                    c1053Kc2.R = w74;
                                    c1053Kc2.S = str22;
                                    c1053Kc2.T = str73;
                                    c1053Kc2.U = str72;
                                    mc27 = mc24;
                                    c1053Kc2.V = iw18;
                                    c1053Kc2.W = str27;
                                    c1053Kc2.X = str21;
                                    c1053Kc2.Y = list2;
                                    c1053Kc2.Z = enumC8868yc28;
                                    c1053Kc2.a0 = str23;
                                    String str74 = str24;
                                    c1053Kc2.b0 = str74;
                                    c1053Kc2.c0 = sb3;
                                    c1053Kc2.d0 = j8;
                                    List list7 = list2;
                                    c1053Kc2.e0 = enumC7647tk;
                                    c1053Kc2.f0 = j3;
                                    c1053Kc2.j0 = 5;
                                    str42 = str73;
                                    String str75 = str23;
                                    str43 = str3;
                                    j5 = j3;
                                    str33 = str2;
                                    String str76 = str22;
                                    enumC8868yc29 = enumC8868yc23;
                                    enumC8868yc210 = enumC8868yc214;
                                    str44 = j8;
                                    b2 = c1260Mc23.b(x74, j8, d3, str74, elapsedRealtime3, c1053Kc2);
                                    enumC7579tT4 = enumC7579tT2;
                                    if (b2 == enumC7579tT4) {
                                        return enumC7579tT4;
                                    }
                                    str45 = str74;
                                    str46 = str21;
                                    str47 = sb3;
                                    str48 = str76;
                                    enumC7647tk3 = enumC7647tk;
                                    str49 = str75;
                                    str50 = str72;
                                    iw15 = iw18;
                                    list5 = list7;
                                    abstractC2221Vj = (AbstractC2221Vj) b2;
                                    C2117Uj c2117Uj = !(abstractC2221Vj instanceof C2117Uj) ? (C2117Uj) abstractC2221Vj : null;
                                    String str77 = c2117Uj == null ? c2117Uj.a : null;
                                    if (str45 != null && str77 != null && AbstractC2272Vv2.a(str77) != null) {
                                        abstractC2221Vj = new C1805Rj("vision_echo");
                                    }
                                    e = e(str47, str50, str48, str46, abstractC2221Vj);
                                    if (!(e instanceof C6619pc2)) {
                                        C6619pc2 c6619pc2 = (C6619pc2) e;
                                        return new C0325Dc2(new C0117Bc2(c6619pc2.b, c6619pc2.c, c6619pc2.d, c6619pc2.e, enumC7647tk, enumC8868yc28, str48), SystemClock.elapsedRealtime() - j5);
                                    }
                                    if (e instanceof C6869qc2) {
                                        return new C0325Dc2(new C0221Cc2(str33, ((C6869qc2) e).b), SystemClock.elapsedRealtime() - j5);
                                    }
                                    if (e instanceof C6369oc2) {
                                        C6369oc2 c6369oc2 = (C6369oc2) e;
                                        C1805Rj c1805Rj = abstractC2221Vj instanceof C1805Rj ? (C1805Rj) abstractC2221Vj : null;
                                        if (c1805Rj == null || (str60 = c1805Rj.a) == null) {
                                            str58 = str46;
                                            str59 = null;
                                        } else {
                                            str58 = str46;
                                            str59 = AbstractC1815Rl1.g(" (", str60, ")");
                                        }
                                        if (str59 == null) {
                                            str59 = str15;
                                        }
                                        File file2 = W5.a;
                                        EnumC5369kc2 enumC5369kc23 = c6369oc2.b;
                                        enumC7647tk5 = enumC7647tk3;
                                        String str78 = str48;
                                        W5.c("SUPPORT agentic gave no reply why=" + enumC5369kc23.N + str59 + str43 + (SystemClock.elapsedRealtime() - j5) + " - trying the helper");
                                        str39 = str49;
                                        w76 = w74;
                                        str35 = str27;
                                        list4 = list5;
                                        str37 = str42;
                                        mc26 = mc27;
                                        iw14 = iw15;
                                        str34 = str58;
                                        str40 = str50;
                                        j4 = j5;
                                        str38 = str78;
                                        str41 = str44;
                                        enumC5369kc2 = enumC5369kc23;
                                        str36 = str47;
                                        enumC8868yc211 = enumC8868yc28;
                                    } else {
                                        enumC7647tk5 = enumC7647tk3;
                                        String str79 = str48;
                                        str39 = str49;
                                        w76 = w74;
                                        str35 = str27;
                                        list4 = list5;
                                        str37 = str42;
                                        mc26 = mc27;
                                        iw14 = iw15;
                                        str34 = str46;
                                        str40 = str50;
                                        j4 = j5;
                                        str38 = str79;
                                        enumC8868yc211 = enumC8868yc28;
                                        str41 = str44;
                                        enumC5369kc2 = null;
                                        str36 = str47;
                                    }
                                    enumC7647tk2 = enumC7647tk5;
                                    if (90000 - (SystemClock.elapsedRealtime() - j4) >= 15000) {
                                        if (enumC5369kc2 == null) {
                                            enumC5369kc2 = EnumC5369kc2.TIMEOUT;
                                        }
                                        return new C0325Dc2(new C9118zc2(enumC5369kc2, str37, str38, enumC7647tk2), SystemClock.elapsedRealtime() - j4);
                                    }
                                    if (enumC8868yc211 == enumC8868yc210) {
                                        EnumC8868yc2 enumC8868yc219 = enumC8868yc29;
                                        str52 = str33;
                                        enumC8868yc212 = enumC8868yc219;
                                    } else {
                                        str52 = str33;
                                        enumC8868yc212 = enumC8868yc211;
                                    }
                                    if (enumC8868yc211 == enumC8868yc210) {
                                        str39 = "They sent a picture with this message, but it could not be looked at. Do not guess what it shows.";
                                    }
                                    String d4 = d(w76, mc26, list4, str35, str34, str39);
                                    C0562Fk c0562Fk3 = C0562Fk.a;
                                    long elapsedRealtime5 = 90000 - (SystemClock.elapsedRealtime() - j4);
                                    c1053Kc2.Q = str38;
                                    c1053Kc2.R = str37;
                                    c1053Kc2.S = str40;
                                    c1053Kc2.T = str34;
                                    c1053Kc2.U = str36;
                                    c1053Kc2.V = enumC7647tk2;
                                    c1053Kc2.W = enumC5369kc2;
                                    c1053Kc2.X = enumC8868yc212;
                                    EnumC8868yc2 enumC8868yc220 = enumC8868yc212;
                                    c1053Kc2.Y = null;
                                    c1053Kc2.Z = null;
                                    c1053Kc2.a0 = null;
                                    c1053Kc2.b0 = null;
                                    c1053Kc2.c0 = null;
                                    c1053Kc2.d0 = null;
                                    c1053Kc2.e0 = null;
                                    c1053Kc2.f0 = j4;
                                    c1053Kc2.j0 = 6;
                                    String str80 = str37;
                                    String str81 = str40;
                                    String str82 = str34;
                                    EnumC7647tk enumC7647tk7 = enumC7647tk2;
                                    Object c = c0562Fk3.c(iw14, str41, d4, elapsedRealtime5, c1053Kc2);
                                    if (c == enumC7579tT4) {
                                        return enumC7579tT4;
                                    }
                                    str53 = str80;
                                    enumC7647tk4 = enumC7647tk7;
                                    obj4 = c;
                                    str54 = str36;
                                    enumC5369kc22 = enumC5369kc2;
                                    enumC8868yc213 = enumC8868yc220;
                                    str55 = str82;
                                    str56 = str81;
                                    str57 = str38;
                                    j6 = j4;
                                    AbstractC2221Vj abstractC2221Vj2 = (AbstractC2221Vj) obj4;
                                    AbstractC1675Qc1 e4 = e(str54, str56, str57, str55, abstractC2221Vj2);
                                    z2 = e4 instanceof C6619pc2;
                                    EnumC7647tk enumC7647tk8 = EnumC7647tk.HELPER;
                                    if (!z2) {
                                        C6619pc2 c6619pc22 = (C6619pc2) e4;
                                        return new C0325Dc2(new C0117Bc2(c6619pc22.b, c6619pc22.c, c6619pc22.d, c6619pc22.e, enumC7647tk8, enumC8868yc213, str57), SystemClock.elapsedRealtime() - j6);
                                    }
                                    if (e4 instanceof C6869qc2) {
                                        return new C0325Dc2(new C0221Cc2(str52, ((C6869qc2) e4).b), SystemClock.elapsedRealtime() - j6);
                                    }
                                    if (!(e4 instanceof C6369oc2)) {
                                        throw new RuntimeException();
                                    }
                                    boolean z4 = abstractC2221Vj2 instanceof C1909Sj;
                                    if (!z4) {
                                        enumC5369kc22 = null;
                                    }
                                    if (enumC5369kc22 == null) {
                                        enumC5369kc22 = ((C6369oc2) e4).b;
                                    }
                                    if (!z4) {
                                        enumC7647tk4 = enumC7647tk8;
                                    }
                                    return new C0325Dc2(new C9118zc2(enumC5369kc22, str53, str57, enumC7647tk4), SystemClock.elapsedRealtime() - j6);
                                }
                                str33 = str2;
                                enumC8868yc29 = enumC8868yc23;
                                enumC7579tT4 = enumC7579tT2;
                                String str83 = str22;
                                enumC8868yc210 = enumC8868yc214;
                                list4 = list2;
                                str34 = str21;
                                w76 = w74;
                                str35 = str27;
                                str36 = sb3;
                                str37 = str73;
                                mc26 = mc24;
                                str38 = str83;
                                str39 = str23;
                                j4 = j3;
                                str40 = str72;
                                iw14 = iw18;
                                enumC8868yc211 = enumC8868yc28;
                                str41 = j8;
                                enumC7647tk2 = null;
                                enumC5369kc2 = null;
                                if (90000 - (SystemClock.elapsedRealtime() - j4) >= 15000) {
                                }
                            } else {
                                W7 w711 = w73;
                                UG1 ug15 = ug1;
                                enumC8868yc25 = enumC8868yc2;
                                enumC7579tT3 = enumC7579tT7;
                                enumC8868yc26 = enumC8868yc25;
                                w75 = w711;
                                x75 = x73;
                                mc25 = mc23;
                                ug13 = ug15;
                                EnumC8868yc2 enumC8868yc2182 = enumC8868yc26;
                                if (enumC8868yc26 == enumC8868yc25) {
                                }
                                enumC8868yc23 = enumC8868yc25;
                                list2 = list;
                                c1260Mc23 = c1260Mc22;
                                j3 = j2;
                                str27 = str18;
                                enumC8868yc24 = enumC8868yc2182;
                                str24 = null;
                                MC2 mc282 = mc25;
                                x74 = x75;
                                mc24 = mc282;
                                W7 w7102 = w75;
                                enumC7579tT2 = enumC7579tT3;
                                str22 = str7;
                                str26 = str6;
                                iw13 = iw12;
                                ug12 = ug13;
                                str25 = str17;
                                str21 = str16;
                                str23 = str28;
                                w74 = w7102;
                                StringBuilder sb22 = new StringBuilder();
                                enumC8868yc28 = enumC8868yc24;
                                sb22.append(mc24.b);
                                ArrayList arrayList42 = new ArrayList();
                                while (r31.hasNext()) {
                                }
                                String str722 = str25;
                                IW1 iw182 = iw13;
                                String str732 = str26;
                                it3 = arrayList42.iterator();
                                while (it3.hasNext()) {
                                }
                                if (((CharSequence) ug12.N).length() > 0) {
                                }
                                String sb32 = sb22.toString();
                                String j82 = AbstractC3830eU.j(w74.a("supportSystem", new C1727Qp1("owner", str27), new C1727Qp1("assistant", str21)), "\n\n", w74.b("supportKb"));
                                elapsedRealtime3 = 75000 - (SystemClock.elapsedRealtime() - j3);
                                if (elapsedRealtime3 < 10000) {
                                }
                            }
                        } else {
                            x74 = x73;
                            UG1 ug16 = ug1;
                            String str84 = str17;
                            enumC7579tT2 = enumC7579tT;
                            str21 = str16;
                            mc24 = mc23;
                            str22 = str7;
                            str23 = str14;
                            list2 = list;
                            w74 = w73;
                            j3 = j2;
                            str24 = null;
                            str25 = str84;
                            enumC8868yc23 = enumC8868yc2;
                            str26 = str6;
                            c1260Mc23 = c1260Mc22;
                            iw13 = iw12;
                            str27 = str18;
                            enumC8868yc24 = enumC8868yc22;
                            ug12 = ug16;
                            StringBuilder sb222 = new StringBuilder();
                            enumC8868yc28 = enumC8868yc24;
                            sb222.append(mc24.b);
                            ArrayList arrayList422 = new ArrayList();
                            while (r31.hasNext()) {
                            }
                            String str7222 = str25;
                            IW1 iw1822 = iw13;
                            String str7322 = str26;
                            it3 = arrayList422.iterator();
                            while (it3.hasNext()) {
                            }
                            if (((CharSequence) ug12.N).length() > 0) {
                            }
                            String sb322 = sb222.toString();
                            String j822 = AbstractC3830eU.j(w74.a("supportSystem", new C1727Qp1("owner", str27), new C1727Qp1("assistant", str21)), "\n\n", w74.b("supportKb"));
                            elapsedRealtime3 = 75000 - (SystemClock.elapsedRealtime() - j3);
                            if (elapsedRealtime3 < 10000) {
                            }
                        }
                        break;
                    case 1:
                        str = " ms=";
                        elapsedRealtime = c1053Kc2.f0;
                        qg1 = (QG1) c1053Kc2.T;
                        mc22 = (MC2) c1053Kc2.S;
                        context2 = (Context) c1053Kc2.R;
                        c1260Mc2 = (C1260Mc2) c1053Kc2.Q;
                        LX2.c(obj4);
                        abstractC2983b6 = (AbstractC2983b6) obj4;
                        if (!(abstractC2983b6 instanceof Z5)) {
                        }
                        if (z5 != null) {
                            break;
                        }
                        boolean z32 = qg1.N;
                        c1260Mc2.getClass();
                        return new C0325Dc2(new C0013Ac2(!z32 ? "error" : abstractC2983b6 == null ? "timeout" : abstractC2983b6 instanceof Y5 ? "agentic_off" : abstractC2983b6 instanceof X5 ? ((X5) abstractC2983b6).a.name().toLowerCase(Locale.ROOT) : "unknown"), SystemClock.elapsedRealtime() - elapsedRealtime);
                    case 2:
                        elapsedRealtime = c1053Kc2.f0;
                        iw1 = (IW1) c1053Kc2.X;
                        str5 = (String) c1053Kc2.W;
                        str6 = (String) c1053Kc2.V;
                        str7 = c1053Kc2.U;
                        W7 w712 = (W7) c1053Kc2.T;
                        X7 x79 = (X7) c1053Kc2.S;
                        MC2 mc210 = (MC2) c1053Kc2.R;
                        C1260Mc2 c1260Mc26 = (C1260Mc2) c1053Kc2.Q;
                        try {
                            LX2.c(obj4);
                            w72 = w712;
                            str2 = "personal";
                            x72 = x79;
                            enumC7647tk = enumC7647tk6;
                            c1260Mc22 = c1260Mc26;
                            enumC8868yc2 = enumC8868yc215;
                            mc23 = mc210;
                            str3 = " ms=";
                            str4 = null;
                            obj = (V41) obj4;
                            str8 = str5;
                            j = elapsedRealtime;
                        } catch (Throwable th4) {
                            th = th4;
                            w7 = w712;
                            str2 = "personal";
                            x72 = x79;
                            enumC7647tk = enumC7647tk6;
                            c1260Mc22 = c1260Mc26;
                            enumC8868yc2 = enumC8868yc215;
                            mc23 = mc210;
                            str3 = " ms=";
                            str4 = null;
                            Object rk1222 = new RK1(th);
                            str8 = str5;
                            j = elapsedRealtime;
                            W7 w7722 = w7;
                            obj = rk1222;
                            w72 = w7722;
                            if (obj instanceof RK1) {
                            }
                            v41 = (V41) obj;
                            if (v41 != null) {
                            }
                            str9 = "the owner";
                            if (v41 != null) {
                            }
                            str10 = "Maya";
                            Set set2222 = AbstractC7118rc2.a;
                            C0562Fk c0562Fk222 = C0562Fk.a;
                            ArrayList a2222 = C0562Fk.a(mc23, 18);
                            EnumC7579tT enumC7579tT6222 = enumC7579tT5;
                            long j7222 = j;
                            List d0222 = AbstractC1564Pa2.d0(mc23.b, new char[]{'\n'}, 0, 6);
                            str11 = str9;
                            ArrayList arrayList322 = new ArrayList(UK.t(d0222, 10));
                            it = d0222.iterator();
                            while (it.hasNext()) {
                            }
                            ArrayList arrayList2222 = new ArrayList();
                            it2 = arrayList322.iterator();
                            while (it2.hasNext()) {
                            }
                            Set t0222 = SK.t0(arrayList2222);
                            size = a2222.size();
                            while (true) {
                                str12 = str10;
                                if (size > 0) {
                                }
                                size--;
                                str10 = str12;
                                str11 = str13;
                            }
                            List m0222 = SK.m0(10, a2222.subList(0, size));
                            EnumC8868yc2 enumC8868yc216222 = EnumC8868yc2.NONE;
                            ?? obj8222 = new Object();
                            obj8222.N = "";
                            C5118jc2 c5118jc2222 = C5118jc2.a;
                            c1053Kc2.Q = c1260Mc22;
                            c1053Kc2.R = mc23;
                            c1053Kc2.S = x72;
                            c1053Kc2.T = w72;
                            c1053Kc2.U = str7;
                            c1053Kc2.V = str6;
                            c1053Kc2.W = str8;
                            c1053Kc2.X = iw1;
                            String str62222 = str13;
                            c1053Kc2.Y = str62222;
                            c1053Kc2.Z = str12;
                            c1053Kc2.a0 = m0222;
                            c1053Kc2.b0 = enumC8868yc216222;
                            String str63222 = str8;
                            c1053Kc2.c0 = "-";
                            c1053Kc2.d0 = obj8222;
                            W7 w78222 = w72;
                            c1053Kc2.f0 = j7222;
                            c1053Kc2.j0 = 3;
                            d = c5118jc2222.d(mc23.a, c1053Kc2);
                            enumC7579tT = enumC7579tT6222;
                            if (d == enumC7579tT) {
                            }
                        }
                        if (obj instanceof RK1) {
                        }
                        v41 = (V41) obj;
                        if (v41 != null) {
                            if (!(str9.length() <= 0)) {
                            }
                            break;
                        }
                        str9 = "the owner";
                        if (v41 != null) {
                            if (!(str10.length() <= 0)) {
                            }
                            break;
                        }
                        str10 = "Maya";
                        Set set22222 = AbstractC7118rc2.a;
                        C0562Fk c0562Fk2222 = C0562Fk.a;
                        ArrayList a22222 = C0562Fk.a(mc23, 18);
                        EnumC7579tT enumC7579tT62222 = enumC7579tT5;
                        long j72222 = j;
                        List d02222 = AbstractC1564Pa2.d0(mc23.b, new char[]{'\n'}, 0, 6);
                        str11 = str9;
                        ArrayList arrayList3222 = new ArrayList(UK.t(d02222, 10));
                        it = d02222.iterator();
                        while (it.hasNext()) {
                        }
                        ArrayList arrayList22222 = new ArrayList();
                        it2 = arrayList3222.iterator();
                        while (it2.hasNext()) {
                        }
                        Set t02222 = SK.t0(arrayList22222);
                        size = a22222.size();
                        while (true) {
                            str12 = str10;
                            if (size > 0) {
                            }
                            size--;
                            str10 = str12;
                            str11 = str13;
                        }
                        List m02222 = SK.m0(10, a22222.subList(0, size));
                        EnumC8868yc2 enumC8868yc2162222 = EnumC8868yc2.NONE;
                        ?? obj82222 = new Object();
                        obj82222.N = "";
                        C5118jc2 c5118jc22222 = C5118jc2.a;
                        c1053Kc2.Q = c1260Mc22;
                        c1053Kc2.R = mc23;
                        c1053Kc2.S = x72;
                        c1053Kc2.T = w72;
                        c1053Kc2.U = str7;
                        c1053Kc2.V = str6;
                        c1053Kc2.W = str8;
                        c1053Kc2.X = iw1;
                        String str622222 = str13;
                        c1053Kc2.Y = str622222;
                        c1053Kc2.Z = str12;
                        c1053Kc2.a0 = m02222;
                        c1053Kc2.b0 = enumC8868yc2162222;
                        String str632222 = str8;
                        c1053Kc2.c0 = "-";
                        c1053Kc2.d0 = obj82222;
                        W7 w782222 = w72;
                        c1053Kc2.f0 = j72222;
                        c1053Kc2.j0 = 3;
                        d = c5118jc22222.d(mc23.a, c1053Kc2);
                        enumC7579tT = enumC7579tT62222;
                        if (d == enumC7579tT) {
                        }
                        break;
                    case 3:
                        long j9 = c1053Kc2.f0;
                        UG1 ug17 = (UG1) c1053Kc2.d0;
                        String str85 = c1053Kc2.c0;
                        EnumC8868yc2 enumC8868yc221 = (EnumC8868yc2) c1053Kc2.b0;
                        List list8 = (List) c1053Kc2.a0;
                        String str86 = (String) c1053Kc2.Z;
                        String str87 = (String) c1053Kc2.Y;
                        IW1 iw19 = (IW1) c1053Kc2.X;
                        String str88 = (String) c1053Kc2.W;
                        String str89 = (String) c1053Kc2.V;
                        String str90 = c1053Kc2.U;
                        W7 w713 = (W7) c1053Kc2.T;
                        X7 x710 = (X7) c1053Kc2.S;
                        MC2 mc211 = (MC2) c1053Kc2.R;
                        C1260Mc2 c1260Mc27 = (C1260Mc2) c1053Kc2.Q;
                        LX2.c(obj4);
                        j2 = j9;
                        enumC7579tT = enumC7579tT5;
                        iw12 = iw19;
                        str18 = str87;
                        str14 = str85;
                        str2 = "personal";
                        str17 = str88;
                        obj2 = obj4;
                        enumC7647tk = enumC7647tk6;
                        w73 = w713;
                        c1260Mc22 = c1260Mc27;
                        str15 = "";
                        x73 = x710;
                        ug1 = ug17;
                        enumC8868yc22 = enumC8868yc221;
                        str16 = str86;
                        str7 = str90;
                        enumC8868yc2 = enumC8868yc215;
                        mc23 = mc211;
                        str3 = " ms=";
                        list = list8;
                        str6 = str89;
                        bArr = (byte[]) obj2;
                        if (bArr == null) {
                        }
                        break;
                    case 4:
                        long j10 = c1053Kc2.g0;
                        long j11 = c1053Kc2.f0;
                        String str91 = (String) c1053Kc2.e0;
                        UG1 ug18 = (UG1) c1053Kc2.d0;
                        String str92 = c1053Kc2.c0;
                        enumC8868yc27 = (EnumC8868yc2) c1053Kc2.b0;
                        List list9 = (List) c1053Kc2.a0;
                        String str93 = (String) c1053Kc2.Z;
                        str29 = (String) c1053Kc2.Y;
                        IW1 iw110 = (IW1) c1053Kc2.X;
                        str31 = (String) c1053Kc2.W;
                        String str94 = (String) c1053Kc2.V;
                        str30 = c1053Kc2.U;
                        w75 = (W7) c1053Kc2.T;
                        x76 = (X7) c1053Kc2.S;
                        mc25 = (MC2) c1053Kc2.R;
                        c1260Mc24 = (C1260Mc2) c1053Kc2.Q;
                        LX2.c(obj4);
                        str32 = str91;
                        j2 = j11;
                        iw12 = iw110;
                        list3 = list9;
                        str3 = " ms=";
                        obj3 = obj4;
                        enumC8868yc25 = enumC8868yc215;
                        ug13 = ug18;
                        str16 = str93;
                        str15 = "";
                        enumC7579tT3 = enumC7579tT5;
                        str28 = str92;
                        str6 = str94;
                        str2 = "personal";
                        enumC7647tk = enumC7647tk6;
                        elapsedRealtime2 = j10;
                        AbstractC7552tM0 abstractC7552tM02 = (AbstractC7552tM0) obj3;
                        File file3 = W5.a;
                        c1260Mc24.getClass();
                        z = abstractC7552tM02 instanceof C7302sM0;
                        if (z) {
                        }
                        String str662 = str51;
                        long elapsedRealtime42 = SystemClock.elapsedRealtime() - elapsedRealtime2;
                        String str672 = str32;
                        IW1 iw162 = iw12;
                        StringBuilder sb4 = new StringBuilder("SUPPORT image look=");
                        sb4.append(str662);
                        String str682 = str3;
                        sb4.append(str682);
                        sb4.append(elapsedRealtime42);
                        W5.c(sb4.toString());
                        if (z) {
                        }
                        str18 = str29;
                        str17 = str31;
                        str7 = str30;
                        x75 = x76;
                        iw12 = iw162;
                        EnumC8868yc2 enumC8868yc21822 = enumC8868yc26;
                        if (enumC8868yc26 == enumC8868yc25) {
                        }
                        enumC8868yc23 = enumC8868yc25;
                        list2 = list;
                        c1260Mc23 = c1260Mc22;
                        j3 = j2;
                        str27 = str18;
                        enumC8868yc24 = enumC8868yc21822;
                        str24 = null;
                        MC2 mc2822 = mc25;
                        x74 = x75;
                        mc24 = mc2822;
                        W7 w71022 = w75;
                        enumC7579tT2 = enumC7579tT3;
                        str22 = str7;
                        str26 = str6;
                        iw13 = iw12;
                        ug12 = ug13;
                        str25 = str17;
                        str21 = str16;
                        str23 = str28;
                        w74 = w71022;
                        StringBuilder sb2222 = new StringBuilder();
                        enumC8868yc28 = enumC8868yc24;
                        sb2222.append(mc24.b);
                        ArrayList arrayList4222 = new ArrayList();
                        while (r31.hasNext()) {
                        }
                        String str72222 = str25;
                        IW1 iw18222 = iw13;
                        String str73222 = str26;
                        it3 = arrayList4222.iterator();
                        while (it3.hasNext()) {
                        }
                        if (((CharSequence) ug12.N).length() > 0) {
                        }
                        String sb3222 = sb2222.toString();
                        String j8222 = AbstractC3830eU.j(w74.a("supportSystem", new C1727Qp1("owner", str27), new C1727Qp1("assistant", str21)), "\n\n", w74.b("supportKb"));
                        elapsedRealtime3 = 75000 - (SystemClock.elapsedRealtime() - j3);
                        if (elapsedRealtime3 < 10000) {
                        }
                        break;
                    case 5:
                        long j12 = c1053Kc2.f0;
                        EnumC7647tk enumC7647tk9 = (EnumC7647tk) c1053Kc2.e0;
                        String str95 = (String) c1053Kc2.d0;
                        str47 = c1053Kc2.c0;
                        String str96 = (String) c1053Kc2.b0;
                        str49 = (String) c1053Kc2.a0;
                        EnumC8868yc2 enumC8868yc222 = (EnumC8868yc2) c1053Kc2.Z;
                        list5 = (List) c1053Kc2.Y;
                        String str97 = (String) c1053Kc2.X;
                        String str98 = (String) c1053Kc2.W;
                        iw15 = (IW1) c1053Kc2.V;
                        String str99 = c1053Kc2.U;
                        String str100 = (String) c1053Kc2.T;
                        String str101 = (String) c1053Kc2.S;
                        W7 w714 = (W7) c1053Kc2.R;
                        MC2 mc212 = (MC2) c1053Kc2.Q;
                        LX2.c(obj4);
                        enumC8868yc28 = enumC8868yc222;
                        str15 = "";
                        str44 = str95;
                        str43 = " ms=";
                        enumC8868yc29 = enumC8868yc215;
                        str45 = str96;
                        enumC7579tT4 = enumC7579tT5;
                        str50 = str99;
                        w74 = w714;
                        enumC8868yc210 = enumC8868yc214;
                        enumC7647tk = enumC7647tk6;
                        str27 = str98;
                        mc27 = mc212;
                        str46 = str97;
                        str42 = str100;
                        enumC7647tk3 = enumC7647tk9;
                        b2 = obj4;
                        str33 = "personal";
                        str48 = str101;
                        j5 = j12;
                        abstractC2221Vj = (AbstractC2221Vj) b2;
                        if (!(abstractC2221Vj instanceof C2117Uj)) {
                        }
                        if (c2117Uj == null) {
                        }
                        if (str45 != null) {
                            abstractC2221Vj = new C1805Rj("vision_echo");
                            break;
                        }
                        e = e(str47, str50, str48, str46, abstractC2221Vj);
                        if (!(e instanceof C6619pc2)) {
                        }
                        break;
                    case 6:
                        j6 = c1053Kc2.f0;
                        EnumC8868yc2 enumC8868yc223 = (EnumC8868yc2) c1053Kc2.X;
                        EnumC5369kc2 enumC5369kc24 = (EnumC5369kc2) c1053Kc2.W;
                        enumC7647tk4 = (EnumC7647tk) c1053Kc2.V;
                        str54 = c1053Kc2.U;
                        str55 = (String) c1053Kc2.T;
                        str56 = (String) c1053Kc2.S;
                        str53 = (String) c1053Kc2.R;
                        str57 = (String) c1053Kc2.Q;
                        LX2.c(obj4);
                        enumC8868yc213 = enumC8868yc223;
                        enumC5369kc22 = enumC5369kc24;
                        str52 = "personal";
                        AbstractC2221Vj abstractC2221Vj22 = (AbstractC2221Vj) obj4;
                        AbstractC1675Qc1 e42 = e(str54, str56, str57, str55, abstractC2221Vj22);
                        z2 = e42 instanceof C6619pc2;
                        EnumC7647tk enumC7647tk82 = EnumC7647tk.HELPER;
                        if (!z2) {
                        }
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c1053Kc2 = new C1053Kc2(this, cs);
        Object obj42 = c1053Kc2.h0;
        EnumC7579tT enumC7579tT52 = EnumC7579tT.N;
        i = c1053Kc2.j0;
        EnumC7647tk enumC7647tk62 = EnumC7647tk.AGENTIC;
        EnumC8868yc2 enumC8868yc2142 = EnumC8868yc2.BRAIN;
        EnumC8868yc2 enumC8868yc2152 = EnumC8868yc2.UNREAD;
        switch (i) {
        }
    }
}
