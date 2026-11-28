package defpackage;

import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class HJ2 {
    public static final q13 a = new Object();
    public static C1854Rv0 b;

    /* JADX WARN: Code restructure failed: missing block: B:307:0x0361, code lost:
    
        r32 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:418:0x0548, code lost:
    
        if (defpackage.AbstractC0229Ce2.b(r9.charAt(r3 - 1)) == false) goto L291;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0a2a, code lost:
    
        if (defpackage.TX2.b(r97.Q(), java.lang.Integer.valueOf(r6)) == false) goto L493;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:120:0x0185. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0791  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x079a  */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r11v68 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r15v5, types: [java.lang.Object, po] */
    /* JADX WARN: Type inference failed for: r5v18, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r5v57, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v61 */
    /* JADX WARN: Type inference failed for: r5v81 */
    /* JADX WARN: Type inference failed for: r5v83, types: [H30] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(TJ0 tj0, boolean z, TO to, int i) {
        Iterator it;
        int i2;
        ArrayList<C0125Be2> arrayList;
        int i3;
        int f;
        int i4;
        char c;
        int i5;
        int i6;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int e;
        char c2;
        ArrayList arrayList4;
        int length;
        int i7;
        int i8;
        int i9;
        int i10;
        int e2;
        int i11;
        int i12;
        List singletonList;
        int i13;
        int i14;
        int i15;
        C9119zd f2;
        C7494t72 c7494t72;
        C6060nO c6060nO;
        TO to2;
        boolean z2;
        boolean z3;
        int i16 = 8;
        int i17 = 6;
        ?? r11 = 0;
        boolean z4 = true;
        to.d0(-1452375820);
        int i18 = (i & 14) == 0 ? (to.g(tj0) ? 4 : 2) | i : i;
        if ((i & 112) == 0) {
            i18 |= to.h(z) ? 32 : 16;
        }
        if ((i18 & 91) == 18 && to.F()) {
            to.V();
        } else {
            C6655pl2 c6655pl2 = z ? AbstractC1280Mh2.z : AbstractC1280Mh2.y;
            to.b0(283356892);
            int i19 = i18 & 14;
            boolean z5 = i19 == 4;
            Object Q = to.Q();
            Object obj = OO.a;
            if (z5 || Q == obj) {
                Q = AbstractC1564Pa2.d0(tj0.b, new char[]{'\n'}, 0, 6);
                to.l0(Q);
            }
            List list = (List) Q;
            to.r(false);
            to.b0(283358826);
            boolean z6 = i19 == 4;
            Object Q2 = to.Q();
            if (z6 || Q2 == obj) {
                List l0 = SK.l0(list, 400);
                Set set = AbstractC0229Ce2.a;
                String str = tj0.a;
                String lowerCase = AbstractC1564Pa2.j0(str, '/', str).toLowerCase(Locale.ROOT);
                int i20 = 9;
                int i21 = (AbstractC2396Xa2.m(lowerCase, ".gradle", false) || AbstractC2396Xa2.m(lowerCase, ".gradle.kts", false)) ? 4 : (AbstractC2396Xa2.m(lowerCase, ".kt", false) || AbstractC2396Xa2.m(lowerCase, ".kts", false)) ? 1 : AbstractC2396Xa2.m(lowerCase, ".java", false) ? 2 : (AbstractC2396Xa2.m(lowerCase, ".xml", false) || AbstractC2396Xa2.m(lowerCase, ".html", false) || AbstractC2396Xa2.m(lowerCase, ".svg", false)) ? 3 : AbstractC2396Xa2.m(lowerCase, ".json", false) ? 5 : (AbstractC2396Xa2.m(lowerCase, ".sh", false) || AbstractC2396Xa2.m(lowerCase, ".bash", false) || AbstractC2396Xa2.m(lowerCase, ".zsh", false) || lowerCase.equals(".bashrc") || lowerCase.equals(".zshrc") || lowerCase.equals(".profile") || lowerCase.equals(".bash_profile")) ? 6 : AbstractC2396Xa2.m(lowerCase, ".py", false) ? 7 : (AbstractC2396Xa2.m(lowerCase, ".md", false) || AbstractC2396Xa2.m(lowerCase, ".markdown", false)) ? 8 : 9;
                ?? obj2 = new Object();
                obj2.N = 1;
                ArrayList arrayList5 = new ArrayList(UK.t(l0, 10));
                Iterator it2 = l0.iterator();
                while (it2.hasNext()) {
                    String str2 = (String) it2.next();
                    Set set2 = AbstractC0229Ce2.a;
                    switch (AbstractC8195vw.C(i21)) {
                        case 0:
                            it = it2;
                            arrayList = AbstractC0229Ce2.a(str2, obj2, AbstractC0229Ce2.a, z4);
                            if (arrayList.isEmpty()) {
                                C8619xd c8619xd = new C8619xd();
                                c8619xd.c(str2);
                                for (C0125Be2 c0125Be2 : arrayList) {
                                    int l = BU2.l(c0125Be2.a, 0, str2.length());
                                    int l2 = BU2.l(c0125Be2.b, l, str2.length());
                                    if (l2 > l) {
                                        switch (AbstractC8195vw.C(c0125Be2.c)) {
                                            case 0:
                                                c7494t72 = new C7494t72(AbstractC1280Mh2.n, 0L, C3370ce0.U, null, null, null, null, 0L, null, null, null, 0L, null, null, 65530);
                                                break;
                                            case 1:
                                                c7494t72 = new C7494t72(AbstractC1280Mh2.o, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            case 2:
                                                c7494t72 = new C7494t72(AbstractC1280Mh2.p, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            case 3:
                                                c7494t72 = new C7494t72(AbstractC1280Mh2.q, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            case 4:
                                                c7494t72 = new C7494t72(AbstractC1280Mh2.l, 0L, null, new C2510Yd0(1), null, null, null, 0L, null, null, null, 0L, null, null, 65526);
                                                break;
                                            case 5:
                                                c7494t72 = new C7494t72(AbstractC1280Mh2.r, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            case 6:
                                                c7494t72 = new C7494t72(AbstractC1280Mh2.s, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            case 7:
                                                c7494t72 = new C7494t72(AbstractC1280Mh2.t, 0L, C3370ce0.U, null, null, null, null, 0L, null, null, null, 0L, null, null, 65530);
                                                break;
                                            case 8:
                                                c7494t72 = new C7494t72(AbstractC1280Mh2.u, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            case 9:
                                                c7494t72 = new C7494t72(AbstractC1280Mh2.e, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            default:
                                                throw new RuntimeException();
                                        }
                                        c8619xd.a(c7494t72, l, l2);
                                    }
                                }
                                f2 = c8619xd.f();
                            } else {
                                f2 = new C9119zd(6, str2, null);
                            }
                            arrayList5.add(f2);
                            it2 = it;
                            i16 = 8;
                            i17 = 6;
                            z4 = true;
                            r11 = 0;
                            i20 = 9;
                        case 1:
                            it = it2;
                            arrayList = AbstractC0229Ce2.a(str2, obj2, AbstractC0229Ce2.b, false);
                            if (arrayList.isEmpty()) {
                            }
                            arrayList5.add(f2);
                            it2 = it;
                            i16 = 8;
                            i17 = 6;
                            z4 = true;
                            r11 = 0;
                            i20 = 9;
                            break;
                        case 2:
                            it = it2;
                            ArrayList arrayList6 = new ArrayList();
                            if (obj2.N == 3) {
                                int L = AbstractC1564Pa2.L(str2, "-->", 0, false, 6);
                                if (L < 0) {
                                    List singletonList2 = Collections.singletonList(new C0125Be2(0, str2.length(), 5));
                                    ArrayList arrayList7 = new ArrayList();
                                    for (Object obj3 : singletonList2) {
                                        C0125Be2 c0125Be22 = (C0125Be2) obj3;
                                        if (c0125Be22.b > c0125Be22.a) {
                                            arrayList7.add(obj3);
                                        }
                                    }
                                    arrayList3 = arrayList7;
                                    arrayList2 = arrayList3;
                                    arrayList = arrayList2;
                                    if (arrayList.isEmpty()) {
                                    }
                                    arrayList5.add(f2);
                                    it2 = it;
                                    i16 = 8;
                                    i17 = 6;
                                    z4 = true;
                                    r11 = 0;
                                    i20 = 9;
                                } else {
                                    i2 = L + 3;
                                    arrayList6.add(new C0125Be2(0, i2, 5));
                                    obj2.N = 1;
                                }
                            } else {
                                i2 = 0;
                            }
                            while (true) {
                                boolean z7 = false;
                                while (i2 < str2.length()) {
                                    char charAt = str2.charAt(i2);
                                    if (!z7 && str2.startsWith("<!--", i2)) {
                                        int L2 = AbstractC1564Pa2.L(str2, "-->", i2 + 4, false, 4);
                                        if (L2 < 0) {
                                            arrayList6.add(new C0125Be2(i2, str2.length(), 5));
                                            obj2.N = 3;
                                            arrayList2 = arrayList6;
                                        } else {
                                            f = L2 + 3;
                                            arrayList6.add(new C0125Be2(i2, f, 5));
                                        }
                                    } else if (z7 || charAt != '<') {
                                        if (z7) {
                                            if (charAt != '>') {
                                                c = (str2.startsWith("/>", i2) || str2.startsWith("?>", i2)) ? '>' : '>';
                                            }
                                            if (charAt == c) {
                                                i5 = i2 + 1;
                                                i6 = 6;
                                            } else {
                                                i5 = i2 + 2;
                                                i6 = 6;
                                            }
                                            AbstractC8232w42.i(i2, i5, i6, arrayList6);
                                            i2 = i5;
                                        }
                                        if (!z7 || (charAt != '\"' && charAt != '\'')) {
                                            if (!z7) {
                                                i3 = 1;
                                            } else if (Character.isLetter(charAt) || charAt == '_') {
                                                f = AbstractC0229Ce2.f(i2, str2);
                                                i4 = 7;
                                                AbstractC8232w42.i(i2, f, i4, arrayList6);
                                            } else {
                                                i3 = 1;
                                            }
                                            i2 += i3;
                                        }
                                        f = AbstractC0229Ce2.e(str2, i2, charAt);
                                        i4 = 3;
                                        AbstractC8232w42.i(i2, f, i4, arrayList6);
                                    } else {
                                        int i22 = i2 + 1;
                                        if (i22 < str2.length() && (str2.charAt(i22) == '/' || str2.charAt(i22) == '?' || str2.charAt(i22) == '!')) {
                                            i22 = i2 + 2;
                                        }
                                        int f3 = AbstractC0229Ce2.f(i22, str2);
                                        AbstractC8232w42.i(i2, f3, 6, arrayList6);
                                        i2 = f3;
                                        z7 = true;
                                    }
                                    i2 = f;
                                }
                                arrayList = arrayList6;
                            }
                            arrayList = arrayList2;
                            if (arrayList.isEmpty()) {
                            }
                            arrayList5.add(f2);
                            it2 = it;
                            i16 = 8;
                            i17 = 6;
                            z4 = true;
                            r11 = 0;
                            i20 = 9;
                            break;
                        case 3:
                            it = it2;
                            arrayList3 = AbstractC0229Ce2.a(str2, obj2, AbstractC0229Ce2.c, true);
                            arrayList2 = arrayList3;
                            arrayList = arrayList2;
                            if (arrayList.isEmpty()) {
                            }
                            arrayList5.add(f2);
                            it2 = it;
                            i16 = 8;
                            i17 = 6;
                            z4 = true;
                            r11 = 0;
                            i20 = 9;
                            break;
                        case 4:
                            it = it2;
                            ArrayList arrayList8 = new ArrayList();
                            int i23 = 0;
                            while (i23 < str2.length()) {
                                char charAt2 = str2.charAt(i23);
                                if (charAt2 == '\"') {
                                    e = AbstractC0229Ce2.e(str2, i23, '\"');
                                    int i24 = e;
                                    while (i24 < str2.length() && str2.charAt(i24) == ' ') {
                                        i24++;
                                    }
                                    arrayList8.add(new C0125Be2(i23, e, (i24 >= str2.length() || str2.charAt(i24) != ':') ? 3 : 7));
                                } else if (charAt2 == '-' || Character.isDigit(charAt2)) {
                                    if (charAt2 == '-') {
                                        int i25 = i23 + 1;
                                        if (i25 >= str2.length() || !Character.isDigit(str2.charAt(i25))) {
                                            i23 = i25;
                                        } else {
                                            c2 = '-';
                                        }
                                    } else {
                                        c2 = '-';
                                    }
                                    e = AbstractC0229Ce2.d((charAt2 == c2 ? 1 : 0) + i23, str2);
                                    AbstractC8232w42.i(i23, e, 4, arrayList8);
                                } else if (AbstractC0229Ce2.c(charAt2)) {
                                    e = AbstractC0229Ce2.g(i23, str2);
                                    if (AbstractC0229Ce2.d.contains(str2.substring(i23, e))) {
                                        AbstractC8232w42.i(i23, e, 1, arrayList8);
                                    }
                                } else {
                                    i23++;
                                }
                                i23 = e;
                            }
                            arrayList3 = arrayList8;
                            arrayList2 = arrayList3;
                            arrayList = arrayList2;
                            if (arrayList.isEmpty()) {
                            }
                            arrayList5.add(f2);
                            it2 = it;
                            i16 = 8;
                            i17 = 6;
                            z4 = true;
                            r11 = 0;
                            i20 = 9;
                            break;
                        case 5:
                            it = it2;
                            arrayList4 = new ArrayList();
                            int i26 = 0;
                            while (i26 < str2.length()) {
                                char charAt3 = str2.charAt(i26);
                                if (charAt3 == '#') {
                                    if (i26 != 0) {
                                        int i27 = i26 - 1;
                                        if (str2.charAt(i27) != ' ') {
                                            if (str2.charAt(i27) != '\t') {
                                                if (str2.charAt(i27) == ';') {
                                                }
                                            }
                                            arrayList4.add(new C0125Be2(i26, str2.length(), 5));
                                            arrayList2 = arrayList4;
                                            arrayList = arrayList2;
                                            if (arrayList.isEmpty()) {
                                            }
                                            arrayList5.add(f2);
                                            it2 = it;
                                            i16 = 8;
                                            i17 = 6;
                                            z4 = true;
                                            r11 = 0;
                                            i20 = 9;
                                        }
                                    }
                                    arrayList4.add(new C0125Be2(i26, str2.length(), 5));
                                    arrayList2 = arrayList4;
                                    arrayList = arrayList2;
                                    if (arrayList.isEmpty()) {
                                    }
                                    arrayList5.add(f2);
                                    it2 = it;
                                    i16 = 8;
                                    i17 = 6;
                                    z4 = true;
                                    r11 = 0;
                                    i20 = 9;
                                }
                                if (charAt3 == '\'') {
                                    int K = AbstractC1564Pa2.K(str2, '\'', i26 + 1, false, 4);
                                    length = K < 0 ? str2.length() : K + 1;
                                    i7 = 3;
                                } else {
                                    i7 = 3;
                                    if (charAt3 == '\"') {
                                        length = AbstractC0229Ce2.e(str2, i26, '\"');
                                    } else {
                                        if (charAt3 == '$' && (i9 = i26 + 1) < str2.length() && (str2.charAt(i9) == '{' || str2.charAt(i9) == '(' || AbstractC0229Ce2.c(str2.charAt(i9)) || Character.isDigit(str2.charAt(i9)))) {
                                            char charAt4 = str2.charAt(i9);
                                            if (charAt4 == '{') {
                                                i8 = 2;
                                                int K2 = AbstractC1564Pa2.K(str2, '}', i26 + 2, false, 4);
                                                length = K2 < 0 ? str2.length() : K2 + 1;
                                            } else {
                                                i8 = 2;
                                                length = charAt4 == '(' ? i26 + 2 : AbstractC0229Ce2.g(i9, str2);
                                            }
                                        } else if (Character.isDigit(charAt3) && (i26 == 0 || !AbstractC0229Ce2.b(str2.charAt(i26 - 1)))) {
                                            length = AbstractC0229Ce2.d(i26, str2);
                                            i8 = 4;
                                        } else if (AbstractC0229Ce2.c(charAt3)) {
                                            length = i26;
                                            while (length < str2.length() && (AbstractC0229Ce2.b(str2.charAt(length)) || str2.charAt(length) == '-')) {
                                                length++;
                                            }
                                            i8 = 1;
                                            if (AbstractC0229Ce2.e.contains(str2.substring(i26, length))) {
                                                if (i26 != 0) {
                                                    break;
                                                }
                                            }
                                            i26 = length;
                                        } else if (charAt3 == '|' || charAt3 == '&' || charAt3 == ';' || charAt3 == '>' || charAt3 == '<') {
                                            int i28 = i26 + 1;
                                            arrayList4.add(new C0125Be2(i26, i28, 10));
                                            i26 = i28;
                                        } else {
                                            i26++;
                                        }
                                        AbstractC8232w42.i(i26, length, i8, arrayList4);
                                        i26 = length;
                                    }
                                }
                                AbstractC8232w42.i(i26, length, i7, arrayList4);
                                i26 = length;
                            }
                            arrayList2 = arrayList4;
                            arrayList = arrayList2;
                            if (arrayList.isEmpty()) {
                            }
                            arrayList5.add(f2);
                            it2 = it;
                            i16 = 8;
                            i17 = 6;
                            z4 = true;
                            r11 = 0;
                            i20 = 9;
                            break;
                        case 6:
                            ArrayList arrayList9 = new ArrayList();
                            int i29 = obj2.N;
                            if (i29 == 4 || i29 == 5) {
                                int L3 = AbstractC1564Pa2.L(str2, i29 == 4 ? "\"\"\"" : "'''", 0, false, 6);
                                if (L3 < 0) {
                                    List singletonList3 = Collections.singletonList(new C0125Be2(0, str2.length(), 3));
                                    arrayList4 = new ArrayList();
                                    for (Object obj4 : singletonList3) {
                                        C0125Be2 c0125Be23 = (C0125Be2) obj4;
                                        if (c0125Be23.b > c0125Be23.a) {
                                            arrayList4.add(obj4);
                                        }
                                    }
                                    it = it2;
                                    arrayList2 = arrayList4;
                                    arrayList = arrayList2;
                                    if (arrayList.isEmpty()) {
                                    }
                                    arrayList5.add(f2);
                                    it2 = it;
                                    i16 = 8;
                                    i17 = 6;
                                    z4 = true;
                                    r11 = 0;
                                    i20 = 9;
                                } else {
                                    i10 = L3 + 3;
                                    arrayList9.add(new C0125Be2(0, i10, 3));
                                    obj2.N = 1;
                                }
                            } else {
                                i10 = 0;
                            }
                            while (true) {
                                if (i10 >= str2.length()) {
                                    break;
                                } else {
                                    char charAt5 = str2.charAt(i10);
                                    if (charAt5 == '#') {
                                        arrayList9.add(new C0125Be2(i10, str2.length(), 5));
                                        break;
                                    } else if (str2.startsWith("\"\"\"", i10) || str2.startsWith("'''", i10)) {
                                        int i30 = i10 + 3;
                                        String substring = str2.substring(i10, i30);
                                        it = it2;
                                        int L4 = AbstractC1564Pa2.L(str2, substring, i30, false, 4);
                                        if (L4 < 0) {
                                            arrayList9.add(new C0125Be2(i10, str2.length(), 3));
                                            obj2.N = substring.charAt(0) == '\"' ? 4 : 5;
                                        } else {
                                            int i31 = L4 + 3;
                                            arrayList9.add(new C0125Be2(i10, i31, 3));
                                            i10 = i31;
                                            it2 = it;
                                        }
                                    } else {
                                        if (charAt5 == '\"' || charAt5 == '\'') {
                                            e2 = AbstractC0229Ce2.e(str2, i10, charAt5);
                                            i11 = 3;
                                        } else if (charAt5 == '@' && (i12 = i10 + 1) < str2.length() && Character.isLetter(str2.charAt(i12))) {
                                            e2 = AbstractC0229Ce2.g(i12, str2);
                                            i11 = 2;
                                        } else if (Character.isDigit(charAt5) && (i10 == 0 || !AbstractC0229Ce2.b(str2.charAt(i10 - 1)))) {
                                            e2 = AbstractC0229Ce2.d(i10, str2);
                                            i11 = 4;
                                        } else if (AbstractC0229Ce2.c(charAt5)) {
                                            e2 = AbstractC0229Ce2.g(i10, str2);
                                            String substring2 = str2.substring(i10, e2);
                                            if (AbstractC0229Ce2.f.contains(substring2)) {
                                                AbstractC8232w42.i(i10, e2, 1, arrayList9);
                                            } else if (Character.isUpperCase(substring2.charAt(0))) {
                                                i11 = 2;
                                            }
                                            i10 = e2;
                                        } else {
                                            i10++;
                                        }
                                        AbstractC8232w42.i(i10, e2, i11, arrayList9);
                                        i10 = e2;
                                    }
                                }
                            }
                            arrayList4 = arrayList9;
                            arrayList2 = arrayList4;
                            arrayList = arrayList2;
                            if (arrayList.isEmpty()) {
                            }
                            arrayList5.add(f2);
                            it2 = it;
                            i16 = 8;
                            i17 = 6;
                            z4 = true;
                            r11 = 0;
                            i20 = 9;
                            break;
                        case 7:
                            String obj5 = AbstractC1564Pa2.w0(str2).toString();
                            if (AbstractC2396Xa2.u(obj5, "```", r11) || AbstractC2396Xa2.u(obj5, "~~~", r11)) {
                                obj2.N = obj2.N == 6 ? 1 : 6;
                                singletonList = Collections.singletonList(new C0125Be2(0, str2.length(), 9));
                            } else {
                                if (obj2.N == i17) {
                                    List singletonList4 = Collections.singletonList(new C0125Be2(r11, str2.length(), i20));
                                    ArrayList arrayList10 = new ArrayList();
                                    for (Object obj6 : singletonList4) {
                                        C0125Be2 c0125Be24 = (C0125Be2) obj6;
                                        if (c0125Be24.b > c0125Be24.a) {
                                            arrayList10.add(obj6);
                                        }
                                    }
                                    arrayList4 = arrayList10;
                                } else if (AbstractC2396Xa2.u(obj5, "#", r11)) {
                                    arrayList4 = Collections.singletonList(new C0125Be2(r11, str2.length(), i16));
                                } else {
                                    ArrayList arrayList11 = new ArrayList();
                                    int length2 = str2.length() - obj5.length();
                                    if (AbstractC2396Xa2.u(obj5, "- ", r11) || AbstractC2396Xa2.u(obj5, "* ", r11) || AbstractC2396Xa2.u(obj5, "> ", r11)) {
                                        i13 = 1;
                                        arrayList11.add(new C0125Be2(length2, length2 + 1, 10));
                                    } else {
                                        int i32 = r11;
                                        while (i32 < obj5.length() && Character.isDigit(obj5.charAt(i32))) {
                                            i32++;
                                        }
                                        if (i32 <= 0 || (i15 = i32 + 1) >= obj5.length()) {
                                            i13 = 1;
                                        } else if (obj5.charAt(i32) == '.' && obj5.charAt(i15) == ' ') {
                                            i13 = 1;
                                            arrayList11.add(new C0125Be2(length2, i32 + length2 + 1, 10));
                                        } else {
                                            i13 = 1;
                                        }
                                    }
                                    int i33 = 0;
                                    while (i33 < str2.length()) {
                                        if (str2.charAt(i33) == '`') {
                                            int K3 = AbstractC1564Pa2.K(str2, '`', i33 + 1, false, 4);
                                            if (K3 >= 0) {
                                                int i34 = K3 + i13;
                                                arrayList11.add(new C0125Be2(i33, i34, 9));
                                                i33 = i34;
                                                i13 = 1;
                                            } else {
                                                singletonList = SK.k0(arrayList11, new Z52(7));
                                            }
                                        } else {
                                            if (str2.startsWith("**", i33)) {
                                                int L5 = AbstractC1564Pa2.L(str2, "**", i33 + 2, false, 4);
                                                if (L5 >= 0) {
                                                    int i35 = L5 + 2;
                                                    i14 = 1;
                                                    arrayList11.add(new C0125Be2(i33, i35, 1));
                                                    i33 = i35;
                                                } else {
                                                    singletonList = SK.k0(arrayList11, new Z52(7));
                                                }
                                            } else {
                                                i14 = 1;
                                                i33++;
                                            }
                                            i13 = i14;
                                        }
                                    }
                                    singletonList = SK.k0(arrayList11, new Z52(7));
                                }
                                it = it2;
                                arrayList2 = arrayList4;
                                arrayList = arrayList2;
                                if (arrayList.isEmpty()) {
                                }
                                arrayList5.add(f2);
                                it2 = it;
                                i16 = 8;
                                i17 = 6;
                                z4 = true;
                                r11 = 0;
                                i20 = 9;
                            }
                            arrayList4 = singletonList;
                            it = it2;
                            arrayList2 = arrayList4;
                            arrayList = arrayList2;
                            if (arrayList.isEmpty()) {
                            }
                            arrayList5.add(f2);
                            it2 = it;
                            i16 = 8;
                            i17 = 6;
                            z4 = true;
                            r11 = 0;
                            i20 = 9;
                            break;
                        case 8:
                            arrayList4 = H30.N;
                            it = it2;
                            arrayList2 = arrayList4;
                            arrayList = arrayList2;
                            if (arrayList.isEmpty()) {
                            }
                            arrayList5.add(f2);
                            it2 = it;
                            i16 = 8;
                            i17 = 6;
                            z4 = true;
                            r11 = 0;
                            i20 = 9;
                            break;
                        default:
                            throw new RuntimeException();
                    }
                }
                to.l0(arrayList5);
                Q2 = arrayList5;
            }
            List list2 = (List) Q2;
            to.r(false);
            int size = list.size();
            if (size > 400) {
                size = 400;
            }
            int length3 = String.valueOf(size).length();
            C9113zb1 c9113zb1 = C9113zb1.b;
            float f4 = 6;
            float f5 = 8;
            InterfaceC0216Cb1 f6 = LZ2.f(d.d(a.o(c9113zb1, 0.0f, f4, 1), 1.0f), AbstractC6304oM1.b(f5));
            long j = AbstractC1280Mh2.w;
            C2366Wt0 c2366Wt0 = PO2.a;
            InterfaceC0216Cb1 c3 = BX2.c(1, AbstractC1280Mh2.c, androidx.compose.foundation.a.b(f6, j, c2366Wt0), AbstractC6304oM1.b(f5));
            C3841eW2 c3841eW2 = AbstractC3385ci.c;
            C2449Xo c2449Xo = C7363sb1.a0;
            C7547tL a2 = AbstractC7047rL.a(c3841eW2, c2449Xo, to, 0);
            int i36 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, c3);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            boolean z8 = to.a instanceof InterfaceC1693Qh;
            if (!z8) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            C6060nO c6060nO2 = JO.f;
            YQ2.c(to, c6060nO2, a2);
            C6060nO c6060nO3 = JO.e;
            YQ2.c(to, c6060nO3, n);
            C6060nO c6060nO4 = JO.g;
            if (to.O) {
                c6060nO = c6060nO3;
            } else {
                c6060nO = c6060nO3;
            }
            AbstractC4244g8.n(i36, to, i36, c6060nO4);
            C6060nO c6060nO5 = JO.d;
            YQ2.c(to, c6060nO5, h);
            String h2 = p13.h(R.string.toolsui_term_file, new Object[]{tj0.a}, to);
            C6655pl2 a3 = C6655pl2.a(c6655pl2, AbstractC1280Mh2.e, 0L, C3370ce0.U, null, null, null, 0L, null, 0, 0L, null, null, 16777210);
            InterfaceC0216Cb1 b2 = androidx.compose.foundation.a.b(d.d(c9113zb1, 1.0f), AbstractC1280Mh2.b, c2366Wt0);
            float f7 = 10;
            C6060nO c6060nO6 = c6060nO;
            float f8 = f7;
            int i37 = length3;
            AbstractC2020Tk2.b(h2, a.n(b2, f7, f4), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, a3, to, 0, 0, 65532);
            TO to3 = to;
            ?? r14 = 0;
            boolean z9 = true;
            C9113zb1 c9113zb12 = c9113zb1;
            InterfaceC0216Cb1 n2 = a.n(FY2.b(c9113zb12, FY2.d(0, to3, 0, 1)), f5, f4);
            C7547tL a4 = AbstractC7047rL.a(c3841eW2, c2449Xo, to3, 0);
            int i38 = to3.P;
            InterfaceC3431ct1 n3 = to.n();
            InterfaceC0216Cb1 h3 = CP0.h(to3, n2);
            if (!z8) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to3.O) {
                to3.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to3, c6060nO2, a4);
            YQ2.c(to3, c6060nO6, n3);
            if (to3.O || !TX2.b(to.Q(), Integer.valueOf(i38))) {
                AbstractC4244g8.n(i38, to3, i38, c6060nO4);
            }
            YQ2.c(to3, c6060nO5, h3);
            to3.b0(987596910);
            int i39 = 0;
            TO to4 = to3;
            for (Object obj7 : list2) {
                int i40 = i39 + 1;
                if (i39 < 0) {
                    TK.s();
                    throw null;
                }
                C9119zd c9119zd = (C9119zd) obj7;
                C8803yM1 b3 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.X, to4, r14);
                int i41 = to4.P;
                InterfaceC3431ct1 n4 = to.n();
                InterfaceC0216Cb1 h4 = CP0.h(to4, c9113zb12);
                KO.f.getClass();
                C0995Jo0 c0995Jo02 = JO.b;
                if (!z8) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                if (to4.O) {
                    to4.m(c0995Jo02);
                } else {
                    to.o0();
                }
                YQ2.c(to4, JO.f, b3);
                YQ2.c(to4, JO.e, n4);
                C6060nO c6060nO7 = JO.g;
                if (to4.O || !TX2.b(to.Q(), Integer.valueOf(i41))) {
                    AbstractC4244g8.n(i41, to4, i41, c6060nO7);
                }
                YQ2.c(to4, JO.d, h4);
                int i42 = i37;
                C9113zb1 c9113zb13 = c9113zb12;
                AbstractC2020Tk2.b(AbstractC1564Pa2.U(String.valueOf(i40), i42, ' '), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6655pl2.a(c6655pl2, AbstractC1280Mh2.v, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214), to, 0, 0, 65534);
                float f9 = f8;
                AbstractC8216w03.a(to, d.p(c9113zb13, f9));
                AbstractC2020Tk2.c(c9119zd, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c6655pl2, to, 0, 384, 126974);
                TO to5 = to;
                z9 = true;
                to5.r(true);
                i37 = i42;
                f8 = f9;
                c9113zb12 = c9113zb13;
                i39 = i40;
                r14 = 0;
                to4 = to5;
            }
            to4.r(r14);
            to4.b0(987609350);
            if (list.size() > 400) {
                AbstractC2020Tk2.b(AbstractC5894mj.i("… (+", list.size() - 400, ")"), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6655pl2.a(c6655pl2, AbstractC1280Mh2.l, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214), to, 0, 0, 65534);
                to2 = to;
                z3 = true;
                z2 = false;
            } else {
                to2 = to;
                z2 = r14;
                z3 = z9;
            }
            AbstractC8232w42.k(to2, z2, z3, z3);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new A4(tj0, z, i, 3);
        }
    }

    public static final void b(C3076bT0 c3076bT0, InterfaceC0543Ff0 interfaceC0543Ff0, TO to, int i) {
        to.d0(2135957687);
        to.b0(170574351);
        if (!c3076bT0.isEmpty()) {
            to.r(false);
            float f = 12;
            float f2 = 8;
            TY2.a(d.c, null, new C9169zp1(f, f2, f, f2), false, null, null, null, false, new C3148bl0(c3076bT0, interfaceC0543Ff0, 3), to, 390, 250);
            C5276kF1 v = to.v();
            if (v != null) {
                v.d = new C0965Jg2(c3076bT0, interfaceC0543Ff0, i, 1);
                return;
            }
            return;
        }
        InterfaceC0216Cb1 m = a.m(d.c, 20);
        C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.e, C7363sb1.a0, to, 6);
        int i2 = to.P;
        InterfaceC3431ct1 n = to.n();
        InterfaceC0216Cb1 h = CP0.h(to, m);
        KO.f.getClass();
        C0995Jo0 c0995Jo0 = JO.b;
        if (!(to.a instanceof InterfaceC1693Qh)) {
            AbstractC7216s03.c();
            throw null;
        }
        to.f0();
        if (to.O) {
            to.m(c0995Jo0);
        } else {
            to.o0();
        }
        YQ2.c(to, JO.f, a2);
        YQ2.c(to, JO.e, n);
        C6060nO c6060nO = JO.g;
        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
            AbstractC4244g8.n(i2, to, i2, c6060nO);
        }
        YQ2.c(to, JO.d, h);
        AbstractC2020Tk2.b(p13.g(R.string.toolsui_term_history_empty, to), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6655pl2.a(AbstractC1280Mh2.E, AbstractC1280Mh2.e, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214), to, 0, 0, 65534);
        C5276kF1 f3 = AbstractC4244g8.f(to, true, false);
        if (f3 != null) {
            f3.d = new C0965Jg2(c3076bT0, interfaceC0543Ff0, i, 0);
        }
    }

    public static final void c(int i, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, TO to, int i2) {
        int i3;
        Object obj;
        boolean z;
        int i4;
        int i5 = i;
        to.d0(-424621582);
        if ((i2 & 14) == 0) {
            i3 = (to.e(i5) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= to.i(interfaceC0543Ff0) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i3 |= to.i(interfaceC0439Ef0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 7168) == 0) {
            i3 |= to.i(interfaceC0439Ef02) ? 2048 : 1024;
        }
        if ((i3 & 5851) == 1170 && to.F()) {
            to.V();
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
            long j = AbstractC1280Mh2.b;
            C2366Wt0 c2366Wt0 = PO2.a;
            InterfaceC0216Cb1 b2 = androidx.compose.foundation.a.b(d, j, c2366Wt0);
            float f = 12;
            float f2 = 6;
            InterfaceC0216Cb1 n = a.n(b2, f, f2);
            C8803yM1 b3 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
            int i6 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, n);
            KO.f.getClass();
            InterfaceC0439Ef0 interfaceC0439Ef03 = JO.b;
            boolean z2 = to.a instanceof InterfaceC1693Qh;
            if (!z2) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(interfaceC0439Ef03);
            } else {
                to.o0();
            }
            YQ2.c(to, JO.f, b3);
            YQ2.c(to, JO.e, n2);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i6))) {
                AbstractC4244g8.n(i6, to, i6, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            AbstractC2020Tk2.b(p13.g(R.string.toolsui_term_replay, to), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6655pl2.a(AbstractC1280Mh2.D, AbstractC1280Mh2.f, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214), to, 0, 0, 65534);
            AbstractC8216w03.a(to, d.p(c9113zb1, f));
            to.b0(262690324);
            Iterator it = WJ0.a.iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                obj = OO.a;
                if (!hasNext) {
                    break;
                }
                int intValue = ((Number) it.next()).intValue();
                boolean z3 = intValue == i5;
                String f3 = AbstractC8195vw.f(intValue, "x");
                C6655pl2 a2 = C6655pl2.a(AbstractC1280Mh2.D, z3 ? AbstractC1280Mh2.a : AbstractC1280Mh2.d, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214);
                boolean z4 = true;
                InterfaceC0216Cb1 c = BX2.c(1, AbstractC1280Mh2.c, androidx.compose.foundation.a.b(LZ2.f(a.q(c9113zb1, 0.0f, 0.0f, f2, 0.0f, 11), AbstractC6304oM1.b(f2)), z3 ? AbstractC1280Mh2.f : ZK.g, c2366Wt0), AbstractC6304oM1.b(f2));
                to.b0(262707129);
                if ((i3 & 112) == 32) {
                    i4 = intValue;
                } else {
                    i4 = intValue;
                    z4 = false;
                }
                boolean e = to.e(i4) | z4;
                Object Q = to.Q();
                if (e || Q == obj) {
                    Q = new C5524lF(i4, 2, interfaceC0543Ff0);
                    to.l0(Q);
                }
                to.r(false);
                AbstractC2020Tk2.b(f3, a.n(androidx.compose.foundation.a.e(c, false, null, null, (InterfaceC0439Ef0) Q, 7), 10, 5), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, a2, to, 0, 0, 65532);
                i5 = i;
            }
            to.r(false);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            AbstractC8216w03.a(to, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true));
            String g = p13.g(R.string.toolsui_term_replay, to);
            InterfaceC0216Cb1 e2 = androidx.compose.foundation.a.e(LZ2.f(d.l(c9113zb1, 36), AbstractC6304oM1.a()), false, null, null, interfaceC0439Ef0, 7);
            to.b0(262719625);
            boolean g2 = to.g(g);
            Object Q2 = to.Q();
            if (g2 || Q2 == obj) {
                Q2 = new K22(g, 6);
                to.l0(Q2);
            }
            to.r(false);
            InterfaceC0216Cb1 b4 = AbstractC6832qT1.b(e2, false, (InterfaceC0543Ff0) Q2);
            I61 e3 = AbstractC5426kr.e(C7363sb1.S, false);
            int i7 = to.P;
            InterfaceC3431ct1 n3 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, b4);
            KO.f.getClass();
            InterfaceC0439Ef0 interfaceC0439Ef04 = JO.b;
            if (!z2) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(interfaceC0439Ef04);
            } else {
                to.o0();
            }
            YQ2.c(to, JO.f, e3);
            YQ2.c(to, JO.e, n3);
            C6060nO c6060nO2 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i7))) {
                AbstractC4244g8.n(i7, to, i7, c6060nO2);
            }
            YQ2.c(to, JO.d, h2);
            AbstractC0699Gs0.a(M03.l0(), null, d.l(c9113zb1, 18), AbstractC1280Mh2.d, to, 432, 0);
            to.r(true);
            to.b0(262726589);
            if (interfaceC0439Ef02 != null) {
                AbstractC8216w03.a(to, d.p(c9113zb1, 4));
                z = false;
                AbstractC1073Kh2.j(p13.g(R.string.toolsui_term_replay_close, to), AbstractC1280Mh2.e, interfaceC0439Ef02, to, (i3 >> 3) & 896);
            } else {
                z = false;
            }
            to.r(z);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C1249Ma(i, interfaceC0543Ff0, interfaceC0439Ef0, interfaceC0439Ef02, i2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x0222, code lost:
    
        if (defpackage.TX2.b(r33.Q(), java.lang.Integer.valueOf(r2)) == false) goto L91;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(UJ0 uj0, int i, boolean z, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i2) {
        int i3;
        C6060nO c6060nO;
        to.d0(-2117202177);
        to.b0(215014317);
        Object Q = to.Q();
        Object obj = OO.a;
        if (Q == obj) {
            Q = AbstractC5717m03.i(0);
            to.l0(Q);
        }
        C2663Zp1 c2663Zp1 = (C2663Zp1) Q;
        to.r(false);
        to.b0(215015941);
        long j = uj0.a;
        boolean f = to.f(j);
        Object Q2 = to.Q();
        if (f || Q2 == obj) {
            Q2 = SK.R(uj0.d, "\n", null, null, null, 62);
            to.l0(Q2);
        }
        String str = (String) Q2;
        to.r(false);
        int h = c2663Zp1.h();
        to.b0(215018344);
        int i4 = (i2 & 112) ^ 48;
        boolean e = to.e(h) | to.f(j) | ((i4 > 32 && to.e(i)) || (i2 & 48) == 32);
        Object Q3 = to.Q();
        if (e || Q3 == obj) {
            Q3 = AbstractC5717m03.i(0);
            to.l0(Q3);
        }
        C2663Zp1 c2663Zp12 = (C2663Zp1) Q3;
        to.r(false);
        int h2 = c2663Zp1.h();
        to.b0(215020840);
        boolean e2 = to.e(h2) | to.f(j) | ((i4 > 32 && to.e(i)) || (i2 & 48) == 32);
        Object Q4 = to.Q();
        if (e2 || Q4 == obj) {
            Q4 = AbstractC5717m03.i(0);
            to.l0(Q4);
        }
        C2663Zp1 c2663Zp13 = (C2663Zp1) Q4;
        to.r(false);
        to.b0(215023423);
        boolean f2 = to.f(j) | ((i4 > 32 && to.e(i)) || (i2 & 48) == 32);
        Object Q5 = to.Q();
        if (f2 || Q5 == obj) {
            List list = WJ0.a;
            List list2 = uj0.j;
            ArrayList arrayList = new ArrayList(UK.t(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(((C0341Dg2) it.next()).c));
            }
            int i5 = i < 1 ? 1 : i;
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            Iterator it2 = arrayList.iterator();
            long j2 = 0;
            long j3 = 0;
            while (it2.hasNext()) {
                long longValue = ((Number) it2.next()).longValue();
                j3 += BU2.m(longValue - j2, 0L, 2000L);
                j2 = Math.max(j2, longValue);
                arrayList2.add(Long.valueOf(j3 / i5));
            }
            to.l0(arrayList2);
            Q5 = arrayList2;
        }
        List list3 = (List) Q5;
        to.r(false);
        AbstractC6793qJ2.g(Long.valueOf(j), Integer.valueOf(i), Integer.valueOf(c2663Zp1.h()), new C1173Lg2(str, list3, c2663Zp12, i, c2663Zp13, null), to);
        C6655pl2 c6655pl2 = z ? AbstractC1280Mh2.B : AbstractC1280Mh2.x;
        boolean z2 = c2663Zp12.h() >= str.length();
        if (z2) {
            i3 = uj0.k.size() + (uj0.l > 0 ? 1 : 0) + c2663Zp13.h();
        } else {
            i3 = 0;
        }
        int i6 = 1 + i3 + ((c2663Zp13.h() < list3.size() || !z2) ? 0 : 1);
        FillElement fillElement = d.c;
        C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
        int i7 = to.P;
        InterfaceC3431ct1 n = to.n();
        InterfaceC0216Cb1 h3 = CP0.h(to, fillElement);
        KO.f.getClass();
        InterfaceC0439Ef0 interfaceC0439Ef02 = JO.b;
        boolean z3 = to.a instanceof InterfaceC1693Qh;
        if (!z3) {
            AbstractC7216s03.c();
            throw null;
        }
        to.f0();
        if (to.O) {
            to.m(interfaceC0439Ef02);
        } else {
            to.o0();
        }
        C6060nO c6060nO2 = JO.f;
        YQ2.c(to, c6060nO2, a2);
        C6060nO c6060nO3 = JO.e;
        YQ2.c(to, c6060nO3, n);
        C6060nO c6060nO4 = JO.g;
        if (to.O) {
            c6060nO = c6060nO3;
        } else {
            c6060nO = c6060nO3;
        }
        AbstractC4244g8.n(i7, to, i7, c6060nO4);
        C6060nO c6060nO5 = JO.d;
        YQ2.c(to, c6060nO5, h3);
        to.b0(614520664);
        Object Q6 = to.Q();
        if (Q6 == obj) {
            Q6 = new C3962f02(3, c2663Zp1);
            to.l0(Q6);
        }
        InterfaceC0439Ef0 interfaceC0439Ef03 = (InterfaceC0439Ef0) Q6;
        to.r(false);
        int i8 = i2 >> 3;
        C6060nO c6060nO6 = c6060nO;
        c(i, interfaceC0543Ff0, interfaceC0439Ef03, interfaceC0439Ef0, to, (i8 & 14) | 384 | ((i2 >> 6) & 112) | (i8 & 7168));
        if (1.0f <= 0.0d) {
            throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
        }
        LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
        I61 e3 = AbstractC5426kr.e(C7363sb1.O, false);
        int i9 = to.P;
        InterfaceC3431ct1 n2 = to.n();
        InterfaceC0216Cb1 h4 = CP0.h(to, layoutWeightElement);
        if (!z3) {
            AbstractC7216s03.c();
            throw null;
        }
        to.f0();
        if (to.O) {
            to.m(interfaceC0439Ef02);
        } else {
            to.o0();
        }
        YQ2.c(to, c6060nO2, e3);
        YQ2.c(to, c6060nO6, n2);
        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i9))) {
            AbstractC4244g8.n(i9, to, i9, c6060nO4);
        }
        YQ2.c(to, c6060nO5, h4);
        AbstractC1073Kh2.c(KF0.a(to), i6, new C1727Qp1(Integer.valueOf(c2663Zp13.h()), Integer.valueOf(c2663Zp12.h())), new C1484Og2(z2, uj0, list3, c6655pl2, c2663Zp12, z, c2663Zp13), to, 0);
        C5276kF1 f3 = AbstractC4244g8.f(to, true, true);
        if (f3 != null) {
            f3.d = new C4992j70(uj0, i, z, interfaceC0543Ff0, interfaceC0439Ef0, i2);
        }
    }

    public static final void e(String str, C6655pl2 c6655pl2, TO to, int i) {
        int i2;
        to.d0(-906770642);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(c6655pl2) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && to.F()) {
            to.V();
        } else {
            AbstractC2020Tk2.b("# Maya: ".concat(str), a.o(C9113zb1.b, 0.0f, 4, 1), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6655pl2.a(c6655pl2, AbstractC1280Mh2.l, 0L, null, new C2510Yd0(1), null, null, 0L, null, 0, 0L, null, null, 16777206), to, 48, 0, 65532);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6126ne1(str, c6655pl2, i, 12);
        }
    }

    public static final int f(int i, int i2, C6828qS1 c6828qS1, long j, VR1 vr1) {
        if (vr1 == null) {
            return ZY2.f(i, i2);
        }
        int compare = c6828qS1.f.compare(Long.valueOf(vr1.c), Long.valueOf(j));
        if (compare < 0) {
            return 1;
        }
        return compare > 0 ? 3 : 2;
    }

    public static final int g(long j, C2332Wk2 c2332Wk2) {
        if (C7891ui1.f(j) <= 0.0f) {
            return 0;
        }
        float f = C7891ui1.f(j);
        C2091Uc1 c2091Uc1 = c2332Wk2.b;
        return f >= c2091Uc1.e ? c2332Wk2.a.a.N.length() : c2091Uc1.e(j);
    }
}
