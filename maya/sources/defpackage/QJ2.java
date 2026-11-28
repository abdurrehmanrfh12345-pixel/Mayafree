package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class QJ2 {
    public static final Object a = new Object();
    public static volatile C3629dg0 b;

    public static final void a(int i, TO to, String str) {
        int i2;
        to.d0(-339864695);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && to.F()) {
            to.V();
        } else {
            C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            C1589Ph.a.a();
            long j = C1589Ph.c().q;
            C9113zb1 c9113zb1 = C9113zb1.b;
            AbstractC2020Tk2.b(str, a.q(c9113zb1, 0.0f, 0.0f, 0.0f, 6, 7), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, (i2 & 14) | 48, 0, 65528);
            AbstractC8216w03.a(to, d.f(c9113zb1, 2));
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6476p3(str, i, 13);
        }
    }

    public static final void b(int i, TO to) {
        int i2;
        String g;
        boolean z;
        boolean z2;
        to.d0(-2017373353);
        if (i == 0 && to.F()) {
            to.V();
        } else {
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            InterfaceC9036zI0 interfaceC9036zI0 = (InterfaceC9036zI0) to.l(AbstractC7048rL0.a);
            InterfaceC1367Nd1 d = AbstractC6571pQ2.d(C7892ui2.d, to);
            AbstractC6793qJ2.b(interfaceC9036zI0, new C6916qo1(26, interfaceC9036zI0, context), to);
            C6315oP0 r = AbstractC2819aR2.r(new H2(7), new Q7(context, 14), to, 8);
            C9113zb1 c9113zb1 = C9113zb1.b;
            float f = 6;
            InterfaceC0216Cb1 n = a.n(d.d(c9113zb1, 1.0f), 4, f);
            C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
            int i3 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, n);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            boolean z3 = to.a instanceof InterfaceC1693Qh;
            if (!z3) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            C6060nO c6060nO = JO.f;
            YQ2.c(to, c6060nO, a2);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n2);
            C6060nO c6060nO3 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            AbstractC5643li2 abstractC5643li2 = (AbstractC5643li2) d.getValue();
            if (TX2.b(abstractC5643li2, C4892ii2.b)) {
                to.b0(1438526267);
                a(0, to, p13.g(R.string.toolsui_term_get_note, to));
                AbstractC6028nG.c(new XX1(context, 4), null, false, null, null, null, null, null, null, AbstractC4308gO.a, to, 805306368, 510);
                to.r(false);
            } else if (TX2.b(abstractC5643li2, C4892ii2.a)) {
                to.b0(2124624194);
                a(0, to, p13.g(R.string.toolsui_term_get_finding, to));
                to.r(false);
            } else if (abstractC5643li2 instanceof C4391gi2) {
                to.b0(1438962499);
                C4391gi2 c4391gi2 = (C4391gi2) abstractC5643li2;
                long j = 1048576;
                long j2 = c4391gi2.a / j;
                long j3 = c4391gi2.b;
                if (j3 > 0) {
                    g = j2 + " / " + (j3 / j) + " MB";
                } else {
                    g = AbstractC5894mj.g(j2, " MB");
                }
                a(0, to, p13.h(R.string.toolsui_term_get_downloading, new Object[]{g}, to));
                to.b0(2124635385);
                if (j3 > 0) {
                    to.b0(2124638173);
                    boolean g2 = to.g(abstractC5643li2);
                    Object Q = to.Q();
                    if (g2 || Q == OO.a) {
                        Q = new C5776mF1((C4391gi2) abstractC5643li2, 22);
                        to.l0(Q);
                    }
                    to.r(false);
                    z = true;
                    AbstractC6028nG.e((InterfaceC0439Ef0) Q, a.o(d.d(c9113zb1, 1.0f), 0.0f, f, 1), 0L, 0L, to, 48, 12);
                } else {
                    z = true;
                }
                to.r(false);
                z2 = z;
                AbstractC6028nG.g(new XX1(context, 5), null, false, null, null, null, null, null, null, AbstractC4308gO.b, to, 805306368, 510);
                to.r(false);
                to.r(z2);
            } else {
                if (abstractC5643li2 instanceof C5393ki2 ? true : abstractC5643li2 instanceof C5142ji2) {
                    to.b0(1439767538);
                    a(0, to, p13.g(!context.getPackageManager().canRequestPackageInstalls() ? R.string.toolsui_term_get_permission : abstractC5643li2 instanceof C5142ji2 ? R.string.toolsui_term_get_installing : R.string.toolsui_term_get_ready, to));
                    C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
                    int i4 = to.P;
                    InterfaceC3431ct1 n3 = to.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to, c9113zb1);
                    if (!z3) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to.f0();
                    if (to.O) {
                        to.m(c0995Jo0);
                    } else {
                        to.o0();
                    }
                    YQ2.c(to, c6060nO, b2);
                    YQ2.c(to, c6060nO2, n3);
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                        AbstractC4244g8.n(i4, to, i4, c6060nO3);
                    }
                    YQ2.c(to, c6060nO4, h2);
                    AbstractC6028nG.c(new C2363Ws1(context, r), null, false, null, null, null, null, null, null, AbstractC1416Np2.o(-883757124, to, new C6718q1(context, 4)), to, 805306368, 510);
                    AbstractC8216w03.a(to, d.p(c9113zb1, 8));
                    AbstractC6028nG.g(new XX1(context, 6), null, false, null, null, null, null, null, null, AbstractC4308gO.c, to, 805306368, 510);
                    to.r(true);
                    to.r(false);
                } else if (TX2.b(abstractC5643li2, C4892ii2.c)) {
                    to.b0(2124693343);
                    a(0, to, p13.g(R.string.toolsui_term_get_done, to));
                    to.r(false);
                } else if (abstractC5643li2 instanceof C4642hi2) {
                    to.b0(1441084108);
                    switch (AbstractC8195vw.C(((C4642hi2) abstractC5643li2).a)) {
                        case 0:
                            i2 = R.string.toolsui_term_get_failed_offline;
                            break;
                        case 1:
                            i2 = R.string.toolsui_term_get_failed_release;
                            break;
                        case 2:
                            i2 = R.string.toolsui_term_get_failed_download;
                            break;
                        case 3:
                            i2 = R.string.toolsui_term_get_failed_space;
                            break;
                        case 4:
                            i2 = R.string.toolsui_term_get_failed_downloader;
                            break;
                        case 5:
                            i2 = R.string.toolsui_term_get_failed_installer;
                            break;
                        case 6:
                            i2 = R.string.toolsui_term_get_cancelled;
                            break;
                        default:
                            throw new RuntimeException();
                    }
                    a(0, to, p13.g(i2, to));
                    AbstractC6028nG.c(new XX1(context, 7), null, false, null, null, null, null, null, null, AbstractC4308gO.d, to, 805306368, 510);
                    to.r(false);
                } else {
                    to.b0(1441350615);
                    to.r(false);
                }
            }
            z2 = true;
            to.r(z2);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8993z71(i, 18);
        }
    }

    public static String c(String str, String str2) {
        int length;
        int K;
        int K2 = AbstractC1564Pa2.K(str, '>', 0, false, 6);
        if (K2 >= 0) {
            str = str.substring(0, K2);
        }
        String g = AbstractC1815Rl1.g(" ", str2, "=\"");
        int L = AbstractC1564Pa2.L(str, g, 0, false, 6);
        return (L >= 0 && (K = AbstractC1564Pa2.K(str, '\"', (length = g.length() + L), false, 4)) >= 0) ? d(str.substring(length, K)) : "";
    }

    public static String d(String str) {
        String str2;
        String str3;
        Integer k;
        if (!AbstractC1564Pa2.y(str, '&')) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length());
        int i = 0;
        while (i < str.length()) {
            char charAt = str.charAt(i);
            if (charAt != '&') {
                sb.append(charAt);
            } else {
                int K = AbstractC1564Pa2.K(str, ';', i, false, 4);
                if (K < 0 || K - i > 10) {
                    sb.append(charAt);
                } else {
                    i++;
                    String substring = str.substring(i, K);
                    if (substring.equals("amp")) {
                        str3 = "&";
                    } else if (substring.equals("lt")) {
                        str3 = "<";
                    } else if (substring.equals("gt")) {
                        str3 = ">";
                    } else if (substring.equals("quot")) {
                        str3 = "\"";
                    } else if (substring.equals("apos")) {
                        str3 = "'";
                    } else if (AbstractC2396Xa2.u(substring, "#x", false) || AbstractC2396Xa2.u(substring, "#X", false)) {
                        Integer k2 = AbstractC2292Wa2.k(16, substring.substring(2));
                        if (k2 != null) {
                            str2 = new String(Character.toChars(k2.intValue()));
                            str3 = str2;
                        }
                        str3 = null;
                    } else {
                        if (AbstractC2396Xa2.u(substring, "#", false) && (k = AbstractC2292Wa2.k(10, substring.substring(1))) != null) {
                            str2 = new String(Character.toChars(k.intValue()));
                            str3 = str2;
                        }
                        str3 = null;
                    }
                    if (str3 == null) {
                        sb.append(charAt);
                    } else {
                        sb.append(str3);
                        i = K + 1;
                    }
                }
            }
            i++;
        }
        return sb.toString();
    }

    public static ArrayList e(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        String concat = "<".concat(str2);
        String g = AbstractC1815Rl1.g("</", str2, ">");
        int i = 0;
        while (true) {
            int L = AbstractC1564Pa2.L(str, concat, i, false, 4);
            if (L < 0) {
                break;
            }
            int length = concat.length() + L;
            Character H = AbstractC1564Pa2.H(length, str);
            if ((H != null && H.charValue() == ' ') || ((H != null && H.charValue() == '>') || ((H != null && H.charValue() == '/') || ((H != null && H.charValue() == '\n') || ((H != null && H.charValue() == '\t') || (H != null && H.charValue() == '\r')))))) {
                int K = AbstractC1564Pa2.K(str, '>', length, false, 4);
                if (K >= 0) {
                    if (str.charAt(K - 1) != '/') {
                        int L2 = AbstractC1564Pa2.L(str, g, K + 1, false, 4);
                        if (L2 < 0) {
                            break;
                        }
                        arrayList.add(str.substring(L, g.length() + L2));
                        i = g.length() + L2;
                    } else {
                        int i2 = K + 1;
                        arrayList.add(str.substring(L, i2));
                        i = i2;
                    }
                } else {
                    break;
                }
            } else {
                i = length;
            }
        }
        return arrayList;
    }

    public static String f(String str) {
        int O;
        int K = AbstractC1564Pa2.K(str, '>', 0, false, 6);
        return (K < 0 || str.charAt(K + (-1)) == '/' || (O = AbstractC1564Pa2.O(6, str, "</", false)) <= K) ? "" : str.substring(K + 1, O);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0055 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0053 A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int g(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        switch (lowerCase.hashCode()) {
            case 3479:
                return !lowerCase.equals("md") ? 6 : 4;
            case 98822:
                if (!lowerCase.equals("csv")) {
                }
                break;
            case 110834:
                if (lowerCase.equals("pdf")) {
                    return 5;
                }
                break;
            case 115312:
                if (!lowerCase.equals("txt")) {
                }
                break;
            case 3088960:
                if (lowerCase.equals("docx")) {
                    return 1;
                }
                break;
            case 3447940:
                if (lowerCase.equals("pptx")) {
                    return 3;
                }
                break;
            case 3682393:
                if (lowerCase.equals("xlsx")) {
                    return 2;
                }
                break;
        }
    }

    public static C3629dg0 h(Context context) {
        C3629dg0 c3629dg0;
        synchronized (a) {
            try {
                C3629dg0 c3629dg02 = b;
                if (c3629dg02 != null) {
                    return c3629dg02;
                }
                String str = AbstractC4084fU2.g(new File(context.getApplicationContext().getFilesDir(), "faces/gallery_index.json"), C5501l90.o0).a;
                if (str != null) {
                    c3629dg0 = HR2.d(str);
                    if (c3629dg0 == null) {
                    }
                    b = c3629dg0;
                    return c3629dg0;
                }
                c3629dg0 = new C3629dg0("", I30.N);
                b = c3629dg0;
                return c3629dg0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final ArrayList i(Map map, InterfaceC0543Ff0 interfaceC0543Ff0) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            AbstractC8232w42.l(((Map.Entry) it.next()).getValue());
        }
        Set keySet = linkedHashMap.keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : keySet) {
            if (((Boolean) interfaceC0543Ff0.l((String) obj)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static List j(Context context, String str) {
        C3629dg0 h = h(context);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : h.b.entrySet()) {
            if (((C3879eg0) entry.getValue()).c.contains(str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return SK.k0(linkedHashMap.keySet(), C1891Se1.c);
    }

    public static int k(String str) {
        String j0 = AbstractC1564Pa2.j0(str, '/', str);
        StringBuilder sb = new StringBuilder();
        int length = j0.length();
        for (int i = 0; i < length; i++) {
            char charAt = j0.charAt(i);
            if (Character.isDigit(charAt)) {
                sb.append(charAt);
            }
        }
        Integer k = AbstractC2292Wa2.k(10, sb.toString());
        return k != null ? k.intValue() : Reader.READ_DONE;
    }

    public static String l(String str, String str2) {
        return SK.R(e(str, str2), "", null, null, BR.m0, 30);
    }
}
