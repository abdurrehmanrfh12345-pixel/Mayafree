package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: qH, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6782qH {
    public static final List a = TK.m(new C4280gH("p01", "6k1/5ppp/8/8/8/8/5PPP/R5K1 w - - 0 1", "a1a8"), new C4280gH("p02", "k7/7R/8/8/8/8/8/K5R1 w - - 0 1", "g1g8"), new C4280gH("p03", "7k/R7/8/8/8/8/8/1R4K1 w - - 0 1", "b1b8"), new C4280gH("p04", "4k3/8/4K3/8/8/8/8/R7 w - - 0 1", "a1a8"), new C4280gH("p05", "7k/8/6K1/8/8/8/8/R7 w - - 0 1", "a1a8"), new C4280gH("p06", "3k4/8/3K4/8/8/8/8/6Q1 w - - 0 1", "g1g8"), new C4280gH("p07", "k7/8/1K6/8/8/8/8/6Q1 w - - 0 1", "g1g8"), new C4280gH("p08", "6k1/5ppp/8/6Q1/8/8/8/6K1 w - - 0 1", "g5d8"), new C4280gH("p09", "k7/pp6/8/8/8/8/8/K5Q1 w - - 0 1", "g1g8"), new C4280gH("p10", "1k6/ppp5/8/8/8/8/8/K3R3 w - - 0 1", "e1e8"), new C4280gH("p11", "6k1/5ppp/8/8/8/8/1Q3PPP/6K1 w - - 0 1", "b2b8"), new C4280gH("p12", "5rk1/5pp1/8/7Q/8/3B4/8/6K1 w - - 0 1", "h5h7"), new C4280gH("p13", "6k1/5p1p/5PpQ/8/8/8/8/6K1 w - - 0 1", "h6g7"), new C4280gH("p14", "7k/R7/5N2/8/8/8/8/6K1 w - - 0 1", "a7h7"), new C4280gH("p15", "6rk/6pp/8/6N1/8/8/8/6K1 w - - 0 1", "g5f7"), new C4280gH("p16", "r1bqkbnr/pppp1ppp/2n5/4p3/2B1P3/5Q2/PPPP1PPP/RNB1K1NR w KQkq - 2 3", "f3f7"), new C4280gH("p17", "k7/2P5/1K6/8/8/8/8/8 w - - 0 1", "c7c8q"), new C4280gH("p18", "rnbqkbnr/pppp1ppp/8/4p3/6P1/5P2/PPPPP2P/RNBQKBNR b KQkq - 0 2", "d8h4"), new C4280gH("p19", "2r3k1/8/8/8/8/8/5PPP/6K1 b - - 0 1", "c8c1"), new C4280gH("p20", "6k1/8/8/8/8/5nq1/7P/7K b - - 0 1", "g3h2"), new C4280gH("p21", "1r4k1/5ppp/8/8/8/8/5PPP/6K1 b - - 0 1", "b8b1"));
    public static final List b;

    static {
        C4029fH c4029fH = new C4029fH("board", "grid", TK.m(new C4531hH("board.1", "4k3/8/8/8/8/8/8/4K3 w - - 0 1", new C5782mH(i("e4"))), new C4531hH("board.2", "rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQkq - 0 1", new C5782mH(i("e1")))));
        C4029fH c4029fH2 = new C4029fH("pawn", "pawn", TK.m(new C4531hH("pawn.1", "4k3/8/8/8/8/8/4P3/4K3 w - - 0 1", new C5282kH(Collections.singleton("e2e4"))), new C4531hH("pawn.2", "4k3/8/8/3p4/4P3/8/8/4K3 w - - 0 1", new C5282kH(Collections.singleton("e4d5")))));
        C4029fH c4029fH3 = new C4029fH("rook", "rook", TK.m(new C4531hH("rook.1", "4k3/8/8/8/3R4/8/8/4K3 w - - 0 1", new C5031jH(i("d4"))), new C4531hH("rook.2", "4k3/8/8/8/8/8/8/R3K3 w - - 0 1", new C5282kH(Collections.singleton("a1a7")))));
        C4029fH c4029fH4 = new C4029fH("bishop", "bishop", Collections.singletonList(new C4531hH("bishop.1", "4k3/8/8/8/3B4/8/8/4K3 w - - 0 1", new C5031jH(i("d4")))));
        C4029fH c4029fH5 = new C4029fH("knight", "knight", TK.m(new C4531hH("knight.1", "4k3/8/8/8/3N4/8/8/4K3 w - - 0 1", new C5031jH(i("d4"))), new C4531hH("knight.2", "4k3/8/8/8/8/8/8/4K1N1 w - - 0 1", new C5282kH(Collections.singleton("g1f3")))));
        C4029fH c4029fH6 = new C4029fH("queen", "queen", Collections.singletonList(new C4531hH("queen.1", "4k3/8/8/8/3Q4/8/8/4K3 w - - 0 1", new C5031jH(i("d4")))));
        C4029fH c4029fH7 = new C4029fH("king", "king", Collections.singletonList(new C4531hH("king.1", "4k3/8/8/8/8/8/8/4K3 w - - 0 1", new C5031jH(i("e1")))));
        C4029fH c4029fH8 = new C4029fH("capture", "capture", Collections.singletonList(new C4531hH("capture.1", "4k3/8/8/3b4/8/8/8/3RK3 w - - 0 1", new C5282kH(Collections.singleton("d1d5")))));
        C4531hH c4531hH = new C4531hH("check.1", "4k3/8/8/8/8/8/8/R3K3 w - - 0 1", C4782iH.c);
        C4782iH c4782iH = C4782iH.d;
        b = TK.m(c4029fH, c4029fH2, c4029fH3, c4029fH4, c4029fH5, c4029fH6, c4029fH7, c4029fH8, new C4029fH("check", "check", TK.m(c4531hH, new C4531hH("check.2", "6k1/5ppp/8/8/8/8/8/R5K1 w - - 0 1", c4782iH), new C4531hH("check.3", "k7/8/1K6/8/8/8/8/2Q5 w - - 0 1", c4782iH))), new C4029fH("special", "castle", TK.m(new C4531hH("special.1", "4k3/8/8/8/8/8/8/4K2R w K - 0 1", new C5282kH(Collections.singleton("e1g1"))), new C4531hH("special.2", "4k3/8/8/3pP3/8/8/8/4K3 w - d6 0 1", new C5282kH(Collections.singleton("e5d6"))), new C4531hH("special.3", "4k3/1P6/8/8/8/8/8/4K3 w - - 0 1", new C5282kH(Collections.singleton("b7b8q"))))), new C4029fH("values", "values", Collections.singletonList(new C4531hH("values.1", "4k3/8/3r1p2/8/4N3/8/8/4K3 w - - 0 1", new C5282kH(Collections.singleton("e4d6"))))), new C4029fH("opening", "opening", TK.m(new C4531hH("opening.1", "rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQkq - 0 1", new C5282kH(AbstractC7835uU1.h("e2e4", "d2d4"))), new C4531hH("opening.2", "rnbqkbnr/pppp1ppp/8/4p3/4P3/8/PPPP1PPP/RNBQKBNR w KQkq - 0 2", new C5282kH(AbstractC7835uU1.h("g1f3", "b1c3"))), new C4531hH("opening.3", "r1bqk2r/pppp1ppp/2n2n2/2b1p3/2B1P3/5N2/PPPP1PPP/RNBQK2R w KQkq - 4 4", new C5282kH(Collections.singleton("e1g1"))))), new C4029fH("tactics", "tactics", TK.m(new C4531hH("tactics.1", "r3k3/7p/8/1N6/8/8/P7/4K3 w - - 0 1", new C5282kH(Collections.singleton("b5c7"))), new C4531hH("tactics.2", "4k3/8/2n5/8/8/8/8/4KB2 w - - 0 1", new C5282kH(Collections.singleton("f1b5"))), new C4531hH("tactics.3", "7k/8/8/3p4/4Q3/8/8/4K3 w - - 0 1", new C5532lH(i("e4"))))), new C4029fH("mates", "mate", TK.m(new C4531hH("mates.1", "1k6/ppp5/8/8/8/8/8/K3R3 w - - 0 1", c4782iH), new C4531hH("mates.2", "3k4/8/3K4/8/8/8/8/6Q1 w - - 0 1", c4782iH), new C4531hH("mates.3", "7k/R7/8/8/8/8/8/1R4K1 w - - 0 1", c4782iH))));
    }

    public static AbstractC6532pH a(C4531hH c4531hH, int i) {
        int[] iArr;
        C4007fB1 g = AbstractC7582tT2.g(c4531hH.b);
        if (g == null) {
            return new C6032nH(1);
        }
        ArrayList g2 = g.g();
        SZ2 sz2 = c4531hH.c;
        boolean z = sz2 instanceof C5782mH;
        if (z) {
            return new C6032nH(9);
        }
        if (!g2.contains(Integer.valueOf(i))) {
            return new C6032nH(1);
        }
        boolean z2 = sz2 instanceof C5282kH;
        C6282oH c6282oH = C6282oH.a;
        if (z2) {
            C5282kH c5282kH = (C5282kH) sz2;
            Set set = c5282kH.c;
            ArrayList arrayList = new ArrayList(UK.t(set, 10));
            Iterator it = set.iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                iArr = g.a;
                if (!hasNext) {
                    break;
                }
                String substring = ((String) it.next()).substring(0, 2);
                int i2 = -1;
                if (substring.length() == 2) {
                    int lowerCase = Character.toLowerCase(substring.charAt(0)) - 'a';
                    int charAt = substring.charAt(1) - '1';
                    if (lowerCase >= 0 && lowerCase < 8 && charAt >= 0 && charAt < 8) {
                        i2 = (charAt * 8) + lowerCase;
                    }
                }
                arrayList.add(Integer.valueOf(iArr[i2]));
            }
            return c5282kH.c.contains(CJ2.d(i)) ? c6282oH : !SK.t0(arrayList).contains(Integer.valueOf(iArr[i & 63])) ? new C6032nH(2) : new C6032nH(3);
        }
        if (sz2 instanceof C5031jH) {
            return (i & 63) == ((C5031jH) sz2).c ? c6282oH : new C6032nH(2);
        }
        if (TX2.b(sz2, C4782iH.c)) {
            g.h(i);
            boolean e = g.e();
            g.m();
            return e ? c6282oH : new C6032nH(4);
        }
        if (TX2.b(sz2, C4782iH.d)) {
            g.h(i);
            boolean isEmpty = g.g().isEmpty();
            boolean e2 = g.e();
            g.m();
            return (isEmpty && e2) ? c6282oH : isEmpty ? new C6032nH(6) : new C6032nH(5);
        }
        if (!(sz2 instanceof C5532lH)) {
            if (z) {
                return new C6032nH(9);
            }
            throw new RuntimeException();
        }
        if ((i & 63) != ((C5532lH) sz2).c) {
            return new C6032nH(2);
        }
        g.h(i);
        boolean a2 = g.a((i >> 6) & 63, g.b);
        g.m();
        return a2 ? new C6032nH(7) : c6282oH;
    }

    public static AbstractC6532pH b(C4531hH c4531hH, int i) {
        SZ2 sz2 = c4531hH.c;
        C5782mH c5782mH = sz2 instanceof C5782mH ? (C5782mH) sz2 : null;
        return c5782mH == null ? new C6032nH(9) : i == c5782mH.c ? C6282oH.a : new C6032nH(8);
    }

    public static C3778eH c(C4007fB1 c4007fB1, int i) {
        int i2;
        int i3 = (i >> 15) & 3;
        int[] iArr = c4007fB1.a;
        int i4 = 1;
        int i5 = i3 == 2 ? 1 : iArr[(i >> 6) & 63] & 7;
        if (i3 != 3) {
            i4 = 0;
        } else if (((i >> 6) & 7) != 6) {
            i2 = 2;
            int i6 = i & 63;
            return new C3778eH(iArr[i6] & 7, i6, (i >> 6) & 63, i5, (i >> 12) & 7, i2, C7363sb1.p(c4007fB1, i, c4007fB1.g()), CJ2.d(i));
        }
        i2 = i4;
        int i62 = i & 63;
        return new C3778eH(iArr[i62] & 7, i62, (i >> 6) & 63, i5, (i >> 12) & 7, i2, C7363sb1.p(c4007fB1, i, c4007fB1.g()), CJ2.d(i));
    }

    public static C4531hH d(Set set) {
        Object obj;
        C8362wb0 c8362wb0 = new C8362wb0(new C8612xb0(new C6390oi(b, 1), EG.Q, ZT1.V));
        while (true) {
            if (!c8362wb0.a()) {
                obj = null;
                break;
            }
            obj = c8362wb0.next();
            if (!set.contains(((C4531hH) obj).a)) {
                break;
            }
        }
        return (C4531hH) obj;
    }

    public static int e(C4007fB1 c4007fB1, C3606da1 c3606da1) {
        Integer num;
        C8429ws c8429ws = C8429ws.f0;
        ArrayList g = c4007fB1.g();
        C4007fB1 b2 = c4007fB1.b();
        Iterator it = g.iterator();
        while (true) {
            if (!it.hasNext()) {
                num = null;
                break;
            }
            int intValue = ((Number) it.next()).intValue();
            b2.h(intValue);
            boolean z = b2.e() && b2.g().isEmpty();
            b2.m();
            if (z) {
                num = Integer.valueOf(intValue);
                break;
            }
        }
        return num != null ? num.intValue() : c3606da1.h(c4007fB1, new C3355ca1(5, 600L, 120000L), c8429ws).a;
    }

    public static C4029fH f(String str) {
        Object obj;
        Iterator it = b.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (TX2.b(((C4029fH) obj).a, str)) {
                break;
            }
        }
        return (C4029fH) obj;
    }

    public static C4029fH g(String str) {
        Object obj;
        Iterator it = b.iterator();
        loop0: while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            List list = ((C4029fH) obj).c;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    if (TX2.b(((C4531hH) it2.next()).a, str)) {
                        break loop0;
                    }
                }
            }
        }
        return (C4029fH) obj;
    }

    public static C4531hH h(String str) {
        int i;
        ArrayList arrayList = new ArrayList();
        Iterator it = b.iterator();
        while (it.hasNext()) {
            YK.w(((C4029fH) it.next()).c, arrayList);
        }
        Iterator it2 = arrayList.iterator();
        int i2 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i2 = -1;
                break;
            }
            if (TX2.b(((C4531hH) it2.next()).a, str)) {
                break;
            }
            i2++;
        }
        if (i2 < 0 || (i = i2 + 1) >= arrayList.size()) {
            return null;
        }
        return (C4531hH) arrayList.get(i);
    }

    public static int i(String str) {
        if (str.length() != 2) {
            return -1;
        }
        int lowerCase = Character.toLowerCase(str.charAt(0)) - 'a';
        int charAt = str.charAt(1) - '1';
        if (lowerCase < 0 || lowerCase >= 8 || charAt < 0 || charAt >= 8) {
            return -1;
        }
        return (charAt * 8) + lowerCase;
    }

    public static C4531hH j(String str) {
        Object obj;
        C8362wb0 c8362wb0 = new C8362wb0(new C8612xb0(new C6390oi(b, 1), EG.R, ZT1.V));
        while (true) {
            if (!c8362wb0.a()) {
                obj = null;
                break;
            }
            obj = c8362wb0.next();
            if (TX2.b(((C4531hH) obj).a, str)) {
                break;
            }
        }
        return (C4531hH) obj;
    }
}
