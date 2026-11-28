package defpackage;

import java.io.File;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class T03 {
    public static String a(C7571tR c7571tR) {
        StringBuilder sb = new StringBuilder();
        int ordinal = c7571tR.c.ordinal();
        String str = c7571tR.g;
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal == 4 || ordinal == 5) {
                    String str2 = c7571tR.e;
                    if (!AbstractC2396Xa2.p(str2)) {
                        sb.append(AbstractC1564Pa2.s0(str2).toString());
                        sb.append("\n\n");
                    }
                    sb.append(AbstractC1564Pa2.s0(c7571tR.j).toString());
                    sb.append("\n\n");
                } else {
                    sb.append(AbstractC1564Pa2.s0(str).toString());
                    sb.append("\n\n");
                }
            } else if (!AbstractC2396Xa2.p(str)) {
                sb.append(AbstractC1564Pa2.s0(str).toString());
                sb.append("\n\n");
            } else {
                int i = 0;
                for (Object obj : c7571tR.k) {
                    int i2 = i + 1;
                    if (i < 0) {
                        TK.s();
                        throw null;
                    }
                    P02 p02 = (P02) obj;
                    sb.append(i2);
                    sb.append(". ");
                    sb.append(AbstractC1564Pa2.s0(p02.a).toString());
                    String str3 = p02.b;
                    if (!AbstractC2396Xa2.p(str3)) {
                        sb.append(" — ");
                        sb.append(AbstractC1564Pa2.s0(str3).toString());
                    }
                    sb.append('\n');
                    i = i2;
                }
            }
        } else if (!AbstractC2396Xa2.p(str)) {
            sb.append(AbstractC1564Pa2.s0(str).toString());
            sb.append("\n\n");
        } else {
            sb.append(AbstractC1564Pa2.s0(c7571tR.f).toString());
            sb.append("\n\n");
        }
        String str4 = c7571tR.i;
        if ((!AbstractC2396Xa2.p(str4)) && !AbstractC1564Pa2.x(sb, AbstractC1564Pa2.s0(str4).toString(), false)) {
            sb.append(AbstractC1564Pa2.s0(str4).toString());
            sb.append("\n\n");
        }
        if (!c7571tR.h.isEmpty()) {
            sb.append(SK.R(c7571tR.h, " ", null, null, null, 62));
        }
        return AbstractC4244g8.l(sb);
    }

    public static /* synthetic */ void b(WW0 ww0, String str, JSONObject jSONObject, boolean z, String str2, String str3, int i) {
        if ((i & 64) != 0) {
            str3 = null;
        }
        ww0.n(str, jSONObject, z, str2, 0L, false, str3);
    }

    public static C1074Ki c(File file, InterfaceC0543Ff0 interfaceC0543Ff0) {
        String name;
        String str;
        C1074Ki g = AbstractC4084fU2.g(file, interfaceC0543Ff0);
        int C = AbstractC8195vw.C(g.b);
        if (C != 1) {
            if (C == 3) {
                File file2 = W5.a;
                name = file.getName();
                str = ": on-disk copy unreadable and no usable .bak; kept as .corrupt, starting empty";
            }
            return g;
        }
        File file3 = W5.a;
        name = file.getName();
        str = ": primary unreadable, restored from .bak";
        AbstractC8195vw.v("[store] ", name, str);
        return g;
    }

    public static boolean d(C1074Ki c1074Ki) {
        return c1074Ki.b == 4;
    }
}
