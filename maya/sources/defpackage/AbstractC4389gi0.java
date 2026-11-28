package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* renamed from: gi0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4389gi0 {
    public static final Set a = AbstractC7835uU1.h(KM1.N, KM1.O, KM1.Q, KM1.R);
    public static final C2885ai0 b = new C2885ai0();

    /* JADX WARN: Code restructure failed: missing block: B:292:0x0242, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x007e A[EDGE_INSN: B:324:0x007e->B:24:0x007e BREAK  A[LOOP:6: B:317:0x0069->B:323:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0179  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C3136bi0 a(C3887ei0 c3887ei0, C3386ci0 c3386ci0) {
        C3136bi0 c3136bi0;
        int i;
        boolean z;
        ArrayList e;
        EnumSet noneOf;
        List list;
        boolean z2;
        Iterator it;
        String str;
        boolean z3;
        boolean z4;
        boolean z5;
        KM1 km1;
        C3136bi0 c3136bi02;
        boolean z6;
        boolean z7;
        int i2;
        boolean z8;
        int i3;
        int i4;
        int i5 = 1;
        c3887ei0.g++;
        int i6 = c3386ci0.e;
        if (i6 == 0 || !c3386ci0.d) {
            c3887ei0.b();
            i = 1;
            c3136bi0 = new C3136bi0(1, EnumC2630Zh0.NORMAL, 1, i6 == 0 ? "off" : "not_allowed", false, 0, 48);
        } else {
            int i7 = 0;
            C0025Af2 c0025Af2 = c3386ci0.f;
            if (c0025Af2 != null) {
                long j = c0025Af2.a;
                if (j > 0 && j != c3887ei0.i && c0025Af2.c <= 90000) {
                    z = true;
                    if (c0025Af2 != null) {
                        long j2 = c0025Af2.a;
                        if (j2 > 0 && j2 != c3887ei0.i) {
                            c3887ei0.i = j2;
                            c3887ei0.b();
                        }
                    }
                    List list2 = AbstractC5859ma0.a;
                    List list3 = MM1.a;
                    String str2 = c3386ci0.a;
                    e = MM1.e(str2);
                    noneOf = EnumSet.noneOf(EnumC5359ka0.class);
                    list = AbstractC5859ma0.b;
                    z2 = list instanceof Collection;
                    EnumC5359ka0 enumC5359ka0 = EnumC5359ka0.V;
                    if (z2 || !list.isEmpty()) {
                        it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            if (AbstractC1564Pa2.x(str2, (String) it.next(), false)) {
                                noneOf.add(enumC5359ka0);
                                break;
                            }
                        }
                    }
                    if (!e.isEmpty()) {
                        for (C5609la0 c5609la0 : AbstractC5859ma0.a) {
                            if (!noneOf.contains(c5609la0.a)) {
                                int i8 = i7;
                                while (true) {
                                    List list4 = c5609la0.b;
                                    if (list4.size() + i8 > e.size()) {
                                        break;
                                    }
                                    Iterable k = TK.k(list4);
                                    if (!(k instanceof Collection) || !((Collection) k).isEmpty()) {
                                        C8954yy0 it2 = k.iterator();
                                        while (it2.P) {
                                            int a2 = it2.a();
                                            if (!((Set) list4.get(a2)).contains(e.get(a2 + i8))) {
                                                break;
                                            }
                                            i5 = 1;
                                        }
                                        break;
                                    }
                                    break;
                                    i5 = 1;
                                    i8++;
                                }
                                noneOf.add(c5609la0.a);
                                i7 = 0;
                            }
                        }
                        if (!noneOf.contains(enumC5359ka0)) {
                            int i9 = 0;
                            ArrayList u0 = SK.u0(e, 2, i5, false);
                            if (!u0.isEmpty()) {
                                Iterator it3 = u0.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        break;
                                    }
                                    List list5 = (List) it3.next();
                                    String str3 = (String) list5.get(i9);
                                    String str4 = (String) list5.get(1);
                                    if (TX2.b(str3, "ha") && TX2.b(str4, "ha")) {
                                        noneOf.add(enumC5359ka0);
                                        break;
                                    }
                                    i9 = 0;
                                }
                            }
                        }
                    }
                    KM1 a3 = MM1.a(str2);
                    str = c3386ci0.b;
                    if (str == null) {
                        InterfaceC0543Ff0 interfaceC0543Ff0 = AbstractC2442Xm0.a;
                        z3 = false;
                        if (AbstractC1564Pa2.x(str, "[user hansa", false)) {
                            z4 = true;
                            if (str != null) {
                                InterfaceC0543Ff0 interfaceC0543Ff02 = AbstractC2442Xm0.a;
                                if (AbstractC1564Pa2.x(str, "[user ro raha", z3)) {
                                    z5 = true;
                                    boolean z9 = c3887ei0.a;
                                    if (!noneOf.contains(EnumC5359ka0.U)) {
                                        c3887ei0.b();
                                        c3136bi0 = new C3136bi0(9, EnumC2630Zh0.NARAM, 1, "crisis", false, 0, 48);
                                    } else if (z5 || (a3 != null && a.contains(a3))) {
                                        c3887ei0.b();
                                        String concat = z5 ? "cry" : "sad:".concat(a3.name().toLowerCase(Locale.ROOT));
                                        c3136bi0 = z9 ? new C3136bi0(8, EnumC2630Zh0.NARAM, 1, concat, false, 0, 48) : (a3 == KM1.N && c3887ei0.a(true)) ? new C3136bi0(1, EnumC2630Zh0.RONA, 5, concat, false, 0, 48) : new C3136bi0(1, EnumC2630Zh0.NORMAL, 1, concat, false, 0, 48);
                                    } else {
                                        boolean contains = noneOf.contains(EnumC5359ka0.N);
                                        boolean contains2 = noneOf.contains(EnumC5359ka0.O);
                                        boolean contains3 = noneOf.contains(EnumC5359ka0.P);
                                        boolean z10 = z4 || noneOf.contains(enumC5359ka0);
                                        boolean z11 = c3887ei0.a;
                                        EnumC5359ka0 enumC5359ka02 = EnumC5359ka0.T;
                                        KM1 km12 = KM1.P;
                                        if (!z11 || contains || contains2 || contains3) {
                                            km1 = a3;
                                        } else if (a3 == km12) {
                                            c3887ei0.b();
                                            c3136bi0 = new C3136bi0(5, EnumC2630Zh0.PYAAR, 1, "his_hurt", false, 0, 48);
                                        } else {
                                            EnumC5359ka0 enumC5359ka03 = EnumC5359ka0.Q;
                                            boolean contains4 = noneOf.contains(enumC5359ka03);
                                            km1 = a3;
                                            boolean z12 = noneOf.contains(EnumC5359ka0.R) || noneOf.contains(enumC5359ka02);
                                            if (contains4 || z12) {
                                                List list6 = AbstractC5859ma0.a;
                                                ArrayList e2 = MM1.e(str2);
                                                List<C5609la0> list7 = AbstractC5859ma0.a;
                                                if ((list7 instanceof Collection) && list7.isEmpty()) {
                                                    i4 = 2;
                                                    i3 = 0;
                                                } else {
                                                    i3 = 0;
                                                    for (C5609la0 c5609la02 : list7) {
                                                        if (c5609la02.a == enumC5359ka03 && !e2.isEmpty()) {
                                                            Iterator it4 = e2.iterator();
                                                            while (true) {
                                                                if (it4.hasNext()) {
                                                                    if (((Set) c5609la02.b.get(0)).contains((String) it4.next())) {
                                                                        i3++;
                                                                        if (i3 < 0) {
                                                                            TK.r();
                                                                            throw null;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    i4 = 2;
                                                }
                                                boolean z13 = i3 >= i4 || (contains4 && z12) || c3887ei0.f;
                                                if (i6 == 2 || z13) {
                                                    int i10 = ((c3887ei0.d >= 3 || c3887ei0.e >= 2) && c3887ei0.a(true)) ? 3 : 1;
                                                    c3887ei0.b();
                                                    c3136bi02 = new C3136bi0(5, i10 == 3 ? EnumC2630Zh0.KHUSHI_KE_AANSU : EnumC2630Zh0.PYAAR, i10, contains4 ? "sorry" : "sweet", false, 0, 48);
                                                    c3136bi0 = c3136bi02;
                                                } else {
                                                    c3887ei0.f = true;
                                                    c3887ei0.d++;
                                                    c3136bi0 = new C3136bi0(4, EnumC2630Zh0.NARAZ, 1, contains4 ? "bare_sorry" : "sweet_word", false, 0, 48);
                                                }
                                            } else if (noneOf.contains(EnumC5359ka0.S)) {
                                                if (i6 == 2) {
                                                    c3887ei0.b();
                                                    c3136bi0 = new C3136bi0(7, EnumC2630Zh0.NORMAL, 1, "stop", false, 0, 48);
                                                } else {
                                                    c3887ei0.b = false;
                                                    c3887ei0.d++;
                                                    c3136bi0 = new C3136bi0(7, EnumC2630Zh0.NARAZ, 1, "stop", false, 0, 48);
                                                }
                                            }
                                        }
                                        long j3 = c3386ci0.c;
                                        if (contains || contains2 || contains3) {
                                            boolean z14 = c3887ei0.a;
                                            String str5 = "tease";
                                            if (z14 || (!z10 && (!contains3 || contains || contains2))) {
                                                boolean z15 = !z14;
                                                if (z15) {
                                                    c3887ei0.a = true;
                                                    c3887ei0.c = j3;
                                                    z6 = false;
                                                    c3887ei0.d = 0;
                                                    c3887ei0.e = 0;
                                                } else {
                                                    z6 = false;
                                                }
                                                c3887ei0.b = true;
                                                c3887ei0.f = z6;
                                                c3887ei0.d++;
                                                if (contains) {
                                                    c3887ei0.e++;
                                                }
                                                if (contains) {
                                                    i2 = 2;
                                                    if (c3887ei0.e >= 2) {
                                                        z7 = false;
                                                        if (c3887ei0.a(false)) {
                                                            z8 = true;
                                                            EnumC2630Zh0 enumC2630Zh0 = !z8 ? EnumC2630Zh0.RONA : (contains || !contains2) ? (i6 == 1 && z15) ? EnumC2630Zh0.DAANTNA : i6 == 1 ? EnumC2630Zh0.JHAGDA : EnumC2630Zh0.GUSSA : EnumC2630Zh0.NARAZ;
                                                            if (!contains) {
                                                                str5 = "scold";
                                                            } else if (contains2) {
                                                                str5 = "dismiss";
                                                            }
                                                            c3136bi02 = new C3136bi0(2, enumC2630Zh0, !z8 ? i2 : 1, (!z15 ? "start:" : "again:").concat(str5), km1 != km12 ? true : z7, 0, 32);
                                                            c3136bi0 = c3136bi02;
                                                        }
                                                    } else {
                                                        z7 = false;
                                                    }
                                                } else {
                                                    z7 = false;
                                                    i2 = 2;
                                                }
                                                z8 = z7;
                                                EnumC2630Zh0 enumC2630Zh02 = !z8 ? EnumC2630Zh0.RONA : (contains || !contains2) ? (i6 == 1 && z15) ? EnumC2630Zh0.DAANTNA : i6 == 1 ? EnumC2630Zh0.JHAGDA : EnumC2630Zh0.GUSSA : EnumC2630Zh0.NARAZ;
                                                if (!contains) {
                                                }
                                                c3136bi02 = new C3136bi0(2, enumC2630Zh02, !z8 ? i2 : 1, (!z15 ? "start:" : "again:").concat(str5), km1 != km12 ? true : z7, 0, 32);
                                                c3136bi0 = c3136bi02;
                                            } else {
                                                c3136bi0 = new C3136bi0(10, z10 ? EnumC2630Zh0.MASTI : EnumC2630Zh0.CUTE, 1, z10 ? "playful" : "tease", false, 0, 48);
                                            }
                                        } else if (c3887ei0.a) {
                                            int i11 = c3887ei0.d + 1;
                                            c3887ei0.d = i11;
                                            if (i11 <= (i6 == 1 ? 10 : 4)) {
                                                if (j3 - c3887ei0.c <= (i6 == 1 ? 1200000L : 480000L)) {
                                                    c3136bi0 = new C3136bi0(3, EnumC2630Zh0.NARAZ, 1, "hold", false, 0, 48);
                                                }
                                            }
                                            c3887ei0.b();
                                            c3136bi0 = new C3136bi0(6, EnumC2630Zh0.PYAAR, 1, "fade", false, 0, 48);
                                        } else if (noneOf.contains(enumC5359ka02) && c3887ei0.a(true)) {
                                            c3136bi0 = new C3136bi0(1, EnumC2630Zh0.KHUSHI_KE_AANSU, 4, "love", false, 0, 48);
                                        } else {
                                            if (z) {
                                                long j4 = i6 == 1 ? 172800000L : 259200000L;
                                                long j5 = c0025Af2.b;
                                                if (j5 >= j4) {
                                                    int i12 = (j5 < 345600000 || !c3887ei0.a(false)) ? 1 : 6;
                                                    c3136bi0 = new C3136bi0(11, i12 == 6 ? EnumC2630Zh0.RONA : EnumC2630Zh0.NARAZ, i12, "gap", false, (int) (j5 / 86400000), 16);
                                                }
                                            }
                                            c3136bi0 = new C3136bi0(1, EnumC2630Zh0.NORMAL, 1, "-", false, 0, 48);
                                        }
                                    }
                                    i = 1;
                                }
                            }
                            z5 = false;
                            boolean z92 = c3887ei0.a;
                            if (!noneOf.contains(EnumC5359ka0.U)) {
                            }
                            i = 1;
                        }
                    } else {
                        z3 = false;
                    }
                    z4 = z3;
                    if (str != null) {
                    }
                    z5 = false;
                    boolean z922 = c3887ei0.a;
                    if (!noneOf.contains(EnumC5359ka0.U)) {
                    }
                    i = 1;
                }
            }
            z = false;
            if (c0025Af2 != null) {
            }
            List list22 = AbstractC5859ma0.a;
            List list32 = MM1.a;
            String str22 = c3386ci0.a;
            e = MM1.e(str22);
            noneOf = EnumSet.noneOf(EnumC5359ka0.class);
            list = AbstractC5859ma0.b;
            z2 = list instanceof Collection;
            EnumC5359ka0 enumC5359ka04 = EnumC5359ka0.V;
            if (z2) {
            }
            it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                }
            }
            if (!e.isEmpty()) {
            }
            KM1 a32 = MM1.a(str22);
            str = c3386ci0.b;
            if (str == null) {
            }
            z4 = z3;
            if (str != null) {
            }
            z5 = false;
            boolean z9222 = c3887ei0.a;
            if (!noneOf.contains(EnumC5359ka0.U)) {
            }
            i = 1;
        }
        if (c3136bi0.b != i) {
            c3887ei0.h = c3887ei0.g;
        }
        return c3136bi0;
    }
}
