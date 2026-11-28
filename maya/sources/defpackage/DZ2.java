package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class DZ2 {
    public static C1854Rv0 a;

    public static final void a(int i, int i2) {
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(AbstractC3637di0.k(i, i2, "index: ", ", size: "));
        }
    }

    public static final void b(int i, int i2) {
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(AbstractC3637di0.k(i, i2, "index: ", ", size: "));
        }
    }

    public static final void c(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            StringBuilder p = AbstractC5894mj.p(i, i2, "fromIndex: ", ", toIndex: ", ", size: ");
            p.append(i3);
            throw new IndexOutOfBoundsException(p.toString());
        }
        if (i > i2) {
            throw new IllegalArgumentException(AbstractC3637di0.k(i, i2, "fromIndex: ", " > toIndex: "));
        }
    }

    public static C0740Hc1 d(C6633pg0 c6633pg0, String str) {
        String str2;
        int f = c6633pg0.f();
        switch (AbstractC8195vw.C(f)) {
            case 0:
            case 6:
                str2 = null;
                break;
            case 1:
                str2 = "checkmate";
                break;
            case 2:
                str2 = "stalemate";
                break;
            case 3:
                str2 = "fifty_moves";
                break;
            case 4:
                str2 = "repetition";
                break;
            case 5:
                str2 = "insufficient_material";
                break;
            default:
                throw new RuntimeException();
        }
        if (str2 == null) {
            return null;
        }
        if (f != 2) {
            str = null;
        }
        return new C0740Hc1(str, str2);
    }

    public static int e(C3299cM1 c3299cM1, String str) {
        if (c3299cM1 == null || !TX2.b(c3299cM1.b, "chess")) {
            return 1;
        }
        String j = c3299cM1.j(str);
        if (j == null) {
            return 2;
        }
        if (c3299cM1.h != EnumC3550dM1.P) {
            return 3;
        }
        String str2 = c3299cM1.e;
        return (str2.length() <= 0 || str2.equals(j)) ? 0 : 4;
    }

    public static NE f(List list) {
        C5256kA1 c;
        C6633pg0 c6633pg0 = new C6633pg0();
        ArrayList arrayList = new ArrayList(list.size());
        for (OL1 ol1 : SK.k0(list, new C6108na(19))) {
            String e = HZ2.e(ol1.c);
            if (e != null && (c = c6633pg0.c(e)) != null) {
                arrayList.add(new QL1(c, ol1.a, ol1.b, ol1.e));
            }
            return new NE(c6633pg0, false, arrayList);
        }
        return new NE(c6633pg0, true, arrayList);
    }
}
