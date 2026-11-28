package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: Wg2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2316Wg2 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C2420Xg2 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2316Wg2(C2420Xg2 c2420Xg2, int i) {
        super(0);
        this.O = i;
        this.P = c2420Xg2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0322 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02af A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d6  */
    @Override // defpackage.InterfaceC0439Ef0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a() {
        Integer num;
        H30 h30;
        C4862ib c4862ib;
        String str;
        String substring;
        int i;
        int i2;
        C4138fi0 c4138fi0;
        Iterator it;
        Object obj;
        String str2;
        String str3;
        int i3;
        int i4;
        C2420Xg2 c2420Xg2 = this.P;
        int i5 = 0;
        int i6 = 1;
        switch (this.O) {
            case 0:
                List d0 = AbstractC1564Pa2.d0(SK.R(AbstractC1564Pa2.d0(AbstractC1564Pa2.u0((String) ((C1727Qp1) c2420Xg2.z.getValue()).N).toString(), new char[]{'\n'}, 0, 6), "\n", null, null, new C6428or1(new Object(), 18), 30), new char[]{'\n'}, 0, 6);
                if (d0.size() <= 12) {
                    return d0;
                }
                return SK.e0("… (+" + (d0.size() - 11) + ")", SK.l0(d0, 11));
            default:
                C5411kn0 c5411kn0 = c2420Xg2.y;
                String str4 = c2420Xg2.d;
                if (c5411kn0 != null) {
                    return new C1727Qp1(str4, Collections.singletonList(new TJ0(c5411kn0.a, SK.R(AbstractC1564Pa2.d0(c5411kn0.b, new char[]{'\n'}, 0, 6), "\n", null, null, new C6428or1(new Object(), 18), 30))));
                }
                H30 h302 = H30.N;
                int i7 = c2420Xg2.B;
                if (i7 != 1 && i7 != 2 && i7 != 3) {
                    return new C1727Qp1(str4, h302);
                }
                Set set = AbstractC5661ln0.a;
                List d02 = AbstractC1564Pa2.d0(str4, new char[]{'\n'}, 0, 6);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                int i8 = 0;
                while (i8 < d02.size()) {
                    String str5 = (String) d02.get(i8);
                    Character ch = null;
                    for (int i9 = i5; i9 < str5.length() - 1; i9 += i6) {
                        char charAt = str5.charAt(i9);
                        if (ch != null) {
                            if (charAt == ch.charValue()) {
                                ch = null;
                            }
                        } else if (charAt == '\'' || charAt == '\"') {
                            ch = Character.valueOf(charAt);
                        } else if (charAt == '<' && str5.charAt(i9 + 1) == '<' && (((i4 = i9 + 2) >= str5.length() || str5.charAt(i4) != '<') && (i9 == 0 || str5.charAt(i9 - 1) != '<'))) {
                            num = Integer.valueOf(i9);
                            if (num != null) {
                                int intValue = num.intValue();
                                int i10 = intValue + 2;
                                boolean z = (i10 >= str5.length() || str5.charAt(i10) != '-') ? 0 : i6;
                                if (z != 0) {
                                    i10 = intValue + 3;
                                }
                                while (i10 < str5.length() && str5.charAt(i10) == ' ') {
                                    i10 += i6;
                                }
                                if (i10 < str5.length()) {
                                    char charAt2 = str5.charAt(i10);
                                    if (charAt2 == '\'' || charAt2 == '\"') {
                                        int i11 = i10 + i6;
                                        int K = AbstractC1564Pa2.K(str5, charAt2, i11, false, 4);
                                        if (K >= 0) {
                                            substring = str5.substring(i11, K);
                                            i = K + i6;
                                        }
                                    } else {
                                        i = i10;
                                        while (i < str5.length() && (Character.isLetterOrDigit(str5.charAt(i)) || str5.charAt(i) == '_')) {
                                            i += i6;
                                        }
                                        substring = str5.substring(i10, i);
                                    }
                                    if (substring.length() != 0) {
                                        for (int i12 = 0; i12 < substring.length(); i12 += i6) {
                                            char charAt3 = substring.charAt(i12);
                                            if (Character.isLetterOrDigit(charAt3) || charAt3 == '_') {
                                            }
                                        }
                                        String j = AbstractC3830eU.j(str5.substring(0, intValue), " ", str5.substring(i));
                                        ArrayList arrayList3 = new ArrayList();
                                        StringBuilder sb = new StringBuilder();
                                        int length = j.length();
                                        int i13 = 0;
                                        Character ch2 = null;
                                        while (i13 < length) {
                                            char charAt4 = j.charAt(i13);
                                            if (ch2 != null) {
                                                sb.append(charAt4);
                                                str3 = j;
                                                if (charAt4 == ch2.charValue()) {
                                                    i3 = 1;
                                                    ch2 = null;
                                                    i13 += i3;
                                                    j = str3;
                                                }
                                            } else {
                                                str3 = j;
                                                if (charAt4 == '\'' || charAt4 == '\"') {
                                                    ch2 = Character.valueOf(charAt4);
                                                    sb.append(charAt4);
                                                } else if (charAt4 != ' ' && charAt4 != '\t') {
                                                    sb.append(charAt4);
                                                } else if (sb.length() > 0) {
                                                    arrayList3.add(sb.toString());
                                                    sb.setLength(0);
                                                }
                                            }
                                            i3 = 1;
                                            i13 += i3;
                                            j = str3;
                                        }
                                        if (sb.length() > 0) {
                                            arrayList3.add(sb.toString());
                                        }
                                        Iterator it2 = arrayList3.iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                String str6 = (String) it2.next();
                                                i2 = (TX2.b(str6, "cat") || TX2.b(str6, "tee")) ? 0 : i2 + 1;
                                            } else {
                                                i2 = -1;
                                            }
                                        }
                                        if (i2 >= 0) {
                                            String str7 = (String) arrayList3.get(i2);
                                            ArrayList arrayList4 = new ArrayList();
                                            Iterator it3 = SK.F(arrayList3, i2 + 1).iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    String str8 = (String) it3.next();
                                                    if (!AbstractC5661ln0.a.contains(str8)) {
                                                        Iterator it4 = it3;
                                                        if (AbstractC2396Xa2.m(str8, ";", false)) {
                                                            arrayList4.add(AbstractC1564Pa2.Z(str8, ";"));
                                                        } else {
                                                            arrayList4.add(str8);
                                                            it3 = it4;
                                                        }
                                                    }
                                                }
                                            }
                                            if (TX2.b(str7, "tee")) {
                                                ArrayList arrayList5 = new ArrayList();
                                                Iterator it5 = arrayList4.iterator();
                                                while (it5.hasNext()) {
                                                    Object next = it5.next();
                                                    if (!AbstractC2396Xa2.u((String) next, ">", false)) {
                                                        arrayList5.add(next);
                                                    } else {
                                                        boolean z2 = !arrayList5.contains("-a") || arrayList5.contains("--append");
                                                        it = arrayList5.iterator();
                                                        while (true) {
                                                            if (it.hasNext()) {
                                                                obj = null;
                                                            } else {
                                                                obj = it.next();
                                                                if (!AbstractC2396Xa2.u((String) obj, "-", false)) {
                                                                }
                                                            }
                                                        }
                                                        str2 = (String) obj;
                                                        if (str2 != null) {
                                                            c4138fi0 = new C4138fi0(AbstractC5661ln0.a(str2), z2);
                                                            h30 = h302;
                                                            i6 = 1;
                                                            c4862ib = new C4862ib(substring, z, c4138fi0);
                                                        }
                                                    }
                                                }
                                                if (arrayList5.contains("-a")) {
                                                }
                                                it = arrayList5.iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                    }
                                                }
                                                str2 = (String) obj;
                                                if (str2 != null) {
                                                }
                                            } else {
                                                int size = arrayList4.size();
                                                for (int i14 = 0; i14 < size; i14++) {
                                                    String str9 = (String) arrayList4.get(i14);
                                                    if (AbstractC2396Xa2.u(str9, ">", false)) {
                                                        h30 = h302;
                                                        boolean u = AbstractC2396Xa2.u(str9, ">>", false);
                                                        String X = AbstractC1564Pa2.X(">", AbstractC1564Pa2.X(">>", str9));
                                                        if ((X.length() > 0 || (X = (String) SK.N(i14 + 1, arrayList4)) != null) && !AbstractC2396Xa2.u(X, "&", false) && !X.equals("/dev/null")) {
                                                            c4138fi0 = new C4138fi0(AbstractC5661ln0.a(X), u);
                                                            i6 = 1;
                                                            c4862ib = new C4862ib(substring, z, c4138fi0);
                                                        }
                                                        i6 = 1;
                                                        c4138fi0 = null;
                                                        c4862ib = new C4862ib(substring, z, c4138fi0);
                                                    }
                                                }
                                            }
                                            if (c4862ib != null) {
                                                arrayList.add(str5);
                                                i8 += i6;
                                            } else {
                                                i8 += i6;
                                                ArrayList arrayList6 = new ArrayList();
                                                int i15 = i8;
                                                while (true) {
                                                    if (i15 < d02.size()) {
                                                        String str10 = (String) d02.get(i15);
                                                        boolean z3 = c4862ib.O;
                                                        if (z3) {
                                                            char[] cArr = new char[i6];
                                                            cArr[0] = '\t';
                                                            str = AbstractC1564Pa2.x0(str10, cArr);
                                                        } else {
                                                            str = str10;
                                                        }
                                                        if (TX2.b(str, (String) c4862ib.P)) {
                                                            C4138fi0 c4138fi02 = (C4138fi0) c4862ib.Q;
                                                            if (c4138fi02 != null) {
                                                                arrayList.add(str5);
                                                                arrayList.add(d02.get(i15));
                                                                arrayList2.add(new C5411kn0(c4138fi02.a, SK.R(arrayList6, "\n", null, null, null, 62), c4138fi02.b));
                                                                i8 = i15 + 1;
                                                                i6 = 1;
                                                            }
                                                        } else {
                                                            if (z3) {
                                                                str10 = AbstractC1564Pa2.x0(str10, '\t');
                                                            }
                                                            arrayList6.add(str10);
                                                            i15++;
                                                            i6 = 1;
                                                        }
                                                    }
                                                }
                                                arrayList.add(str5);
                                                h302 = h30;
                                                i5 = 0;
                                                i6 = 1;
                                            }
                                            h302 = h30;
                                            i5 = 0;
                                        }
                                        h30 = h302;
                                        i6 = 1;
                                        c4138fi0 = null;
                                        c4862ib = new C4862ib(substring, z, c4138fi0);
                                        if (c4862ib != null) {
                                        }
                                        h302 = h30;
                                        i5 = 0;
                                    }
                                }
                            }
                            h30 = h302;
                            c4862ib = null;
                            if (c4862ib != null) {
                            }
                            h302 = h30;
                            i5 = 0;
                        }
                    }
                    num = null;
                    if (num != null) {
                    }
                    h30 = h302;
                    c4862ib = null;
                    if (c4862ib != null) {
                    }
                    h302 = h30;
                    i5 = 0;
                }
                H30 h303 = h302;
                if (arrayList2.isEmpty()) {
                    return new C1727Qp1(str4, h303);
                }
                String R = SK.R(arrayList, "\n", null, null, null, 62);
                ArrayList arrayList7 = new ArrayList(UK.t(arrayList2, 10));
                Iterator it6 = arrayList2.iterator();
                while (it6.hasNext()) {
                    C5411kn0 c5411kn02 = (C5411kn0) it6.next();
                    arrayList7.add(new TJ0(c5411kn02.a, SK.R(AbstractC1564Pa2.d0(c5411kn02.b, new char[]{'\n'}, 0, 6), "\n", null, null, new C6428or1(new Object(), 18), 30)));
                }
                return new C1727Qp1(R, arrayList7);
        }
    }
}
