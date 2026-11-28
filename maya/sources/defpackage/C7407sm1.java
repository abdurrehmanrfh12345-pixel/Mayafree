package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* renamed from: sm1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7407sm1 {
    public static final List a = TK.m("(You)", "(आप)");

    /* JADX WARN: Code restructure failed: missing block: B:189:0x012a, code lost:
    
        if (c(r11, defpackage.SK.l0(r12, r11.size())) != false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01f2, code lost:
    
        if (r11 >= 3) goto L120;
     */
    /* JADX WARN: Removed duplicated region for block: B:163:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0167 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:178:? A[LOOP:10: B:164:0x00db->B:178:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x016a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x016b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int a(String str, List list, String str2, boolean z, List list2) {
        boolean z2;
        boolean z3;
        ArrayList e0;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        int type;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (true ^ AbstractC2396Xa2.p((String) obj)) {
                arrayList.add(obj);
            }
        }
        String obj2 = AbstractC1564Pa2.s0(str).toString();
        Iterator it = a.iterator();
        while (true) {
            z2 = false;
            if (!it.hasNext()) {
                break;
            }
            String str3 = (String) it.next();
            if (obj2.length() > str3.length() && AbstractC2396Xa2.m(obj2, str3, true)) {
                obj2 = AbstractC1564Pa2.u0(obj2.substring(0, obj2.length() - str3.length())).toString();
                break;
            }
        }
        if (AbstractC2396Xa2.m(obj2, "…", false)) {
            obj2 = obj2.substring(0, obj2.length() - 1);
        } else {
            if (!AbstractC2396Xa2.m(obj2, "...", false)) {
                z3 = false;
                int codePointBefore = obj2.length() != 0 ? -1 : obj2.codePointBefore(obj2.length());
                boolean z10 = !z3 && codePointBefore >= 0 && (Character.isLetterOrDigit(codePointBefore) || ((65024 > codePointBefore || codePointBefore >= 65040) && ((type = Character.getType(codePointBefore)) == 6 || type == 8)));
                String obj3 = AbstractC1564Pa2.s0(obj2).toString();
                List p = AbstractC0748He1.p(obj2);
                e0 = SK.e0(str2, arrayList);
                if (!e0.isEmpty()) {
                    Iterator it2 = e0.iterator();
                    while (it2.hasNext()) {
                        String str4 = (String) it2.next();
                        if (!AbstractC2396Xa2.p(str4)) {
                            if (z10 || !AbstractC3849eY2.c(obj3, str4)) {
                                List G = z10 ? SK.G(p) : p;
                                List p2 = AbstractC0748He1.p(str4);
                                if (!G.isEmpty() && !p2.isEmpty()) {
                                    if (!z10) {
                                        if (!AbstractC0748He1.j(G, p2, true) || !d(G, p2)) {
                                            List list3 = G.size() <= p2.size() ? G : p2;
                                            if (G.size() <= p2.size()) {
                                                G = p2;
                                            }
                                            z6 = c(list3, SK.l0(G, list3.size()));
                                            if (z6) {
                                                z4 = true;
                                                if (!z4) {
                                                    z5 = true;
                                                    break;
                                                }
                                            }
                                        }
                                    } else if (p2.size() <= G.size()) {
                                    }
                                }
                                z6 = false;
                                if (z6) {
                                }
                            }
                            z6 = true;
                            if (z6) {
                            }
                        }
                        z4 = false;
                        if (!z4) {
                        }
                    }
                }
                z5 = false;
                if (!z5) {
                    return 1;
                }
                if (!AbstractC2396Xa2.p(str2)) {
                    if (z3 && !p.isEmpty()) {
                        List p3 = AbstractC0748He1.p(str2);
                        if (p3.size() >= p.size()) {
                            List G2 = z10 ? SK.G(p) : p;
                            int size = G2.size();
                            int i = 0;
                            while (true) {
                                if (i >= size) {
                                    Iterator it3 = G2.iterator();
                                    int i2 = 0;
                                    while (it3.hasNext()) {
                                        i2 += ((C0540Fe1) it3.next()).b.length();
                                    }
                                    if (z10) {
                                        String str5 = ((C0540Fe1) SK.S(p)).b;
                                        if (AbstractC2396Xa2.u(((C0540Fe1) p3.get(G2.size())).b, str5, false)) {
                                            i2 += str5.length();
                                        }
                                    }
                                    if (!z) {
                                        if (i2 >= 6 && !arrayList.isEmpty()) {
                                            Iterator it4 = arrayList.iterator();
                                            while (it4.hasNext()) {
                                                if (AbstractC0748He1.j(AbstractC0748He1.p((String) it4.next()), p3, true)) {
                                                    z9 = true;
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    if (!TX2.b(((C0540Fe1) G2.get(i)).b, ((C0540Fe1) p3.get(i)).b)) {
                                        break;
                                    }
                                    i++;
                                }
                            }
                        }
                    }
                    z9 = false;
                    if (z9) {
                        return 1;
                    }
                }
                if (z) {
                    if (!arrayList.isEmpty()) {
                        Iterator it5 = arrayList.iterator();
                        while (it5.hasNext()) {
                            if (b((String) it5.next()).equals(b(str2))) {
                                z8 = true;
                                break;
                            }
                        }
                    }
                    z8 = false;
                    if (z8) {
                        return 2;
                    }
                }
                if (!list2.isEmpty()) {
                    String b = b(str);
                    ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
                    Iterator it6 = arrayList.iterator();
                    while (it6.hasNext()) {
                        arrayList2.add(b((String) it6.next()));
                    }
                    Set t0 = SK.t0(arrayList2);
                    if (b.length() != 0 && !t0.isEmpty()) {
                        HashSet hashSet = new HashSet();
                        HashSet hashSet2 = new HashSet();
                        Iterator it7 = list2.iterator();
                        while (it7.hasNext()) {
                            C7157rm1 c7157rm1 = (C7157rm1) it7.next();
                            String str6 = c7157rm1.b;
                            StringBuilder sb = new StringBuilder();
                            int length = str6.length();
                            for (int i3 = 0; i3 < length; i3++) {
                                char charAt = str6.charAt(i3);
                                if ('0' <= charAt && charAt < ':') {
                                    sb.append(charAt);
                                }
                            }
                            String q0 = AbstractC1564Pa2.q0(10, sb.toString());
                            if (q0.length() >= 7) {
                                String b2 = b(c7157rm1.a);
                                if (b2.equals(b)) {
                                    hashSet.add(q0);
                                }
                                if (t0.contains(b2)) {
                                    hashSet2.add(q0);
                                }
                            }
                        }
                        if (!hashSet.isEmpty()) {
                            Iterator it8 = hashSet.iterator();
                            while (it8.hasNext()) {
                                if (hashSet2.contains((String) it8.next())) {
                                    z7 = true;
                                    break;
                                }
                            }
                        }
                        z7 = false;
                        z2 = z7;
                    }
                }
                return z2 ? 2 : 3;
            }
            obj2 = obj2.substring(0, obj2.length() - 3);
        }
        z3 = true;
        if (obj2.length() != 0) {
        }
        if (z3) {
        }
        String obj32 = AbstractC1564Pa2.s0(obj2).toString();
        List p4 = AbstractC0748He1.p(obj2);
        e0 = SK.e0(str2, arrayList);
        if (!e0.isEmpty()) {
        }
        z5 = false;
        if (!z5) {
        }
    }

    public static String b(String str) {
        List d0 = AbstractC1564Pa2.d0(AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT), new char[]{' ', '\t', '\n'}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : d0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return SK.R(arrayList, " ", null, null, null, 62);
    }

    public static boolean c(List list, List list2) {
        return list.size() == list2.size() && !list.isEmpty() && AbstractC0748He1.h(list, list2) && d(list, list2);
    }

    public static boolean d(List list, List list2) {
        if (list.size() == list2.size()) {
            Iterable k = TK.k(list);
            if (!(k instanceof Collection) || !((Collection) k).isEmpty()) {
                C8954yy0 it = k.iterator();
                while (true) {
                    if (!it.P) {
                        break;
                    }
                    int a2 = it.a();
                    if (((C0540Fe1) list.get(a2)).d != ((C0540Fe1) list2.get(a2)).d) {
                        Iterator it2 = list.iterator();
                        int i = 0;
                        while (it2.hasNext()) {
                            i += ((C0540Fe1) it2.next()).c.length();
                        }
                        if (i >= 3) {
                            break;
                        }
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
