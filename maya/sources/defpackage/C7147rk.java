package defpackage;

import java.text.SimpleDateFormat;
import java.util.Date;

/* renamed from: rk, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7147rk extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ SimpleDateFormat P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7147rk(SimpleDateFormat simpleDateFormat, int i) {
        super(1);
        this.O = i;
        this.P = simpleDateFormat;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                C5898mk c5898mk = (C5898mk) obj;
                String format = this.P.format(new Date(c5898mk.a));
                String str = c5898mk.b;
                String str2 = c5898mk.e;
                return str2 != null ? AbstractC6454oy.g(AbstractC8195vw.o("[", format, "] ", str, " — reply NAHI kiya ("), str2, ")") : AbstractC6454oy.g(AbstractC8195vw.o("[", format, "] ", str, " — \""), c5898mk.d, "\"");
            case 1:
                MC2 mc2 = (MC2) obj;
                String str3 = mc2.a;
                if (mc2.f) {
                    str3 = AbstractC5894mj.s("Maya → ", str3);
                } else if (mc2.e) {
                    str3 = AbstractC5894mj.s("Boss → ", str3);
                }
                StringBuilder o = AbstractC8195vw.o("[", this.P.format(new Date(mc2.c)), "] ", str3, ": ");
                o.append(mc2.b);
                return o.toString();
            case 2:
                C0966Jh c0966Jh = (C0966Jh) obj;
                StringBuilder g = AbstractC8232w42.g("[", this.P.format(new Date(c0966Jh.d)), "] ");
                g.append(c0966Jh.a);
                g.append(" — ");
                g.append(c0966Jh.b);
                g.append(": ");
                g.append(c0966Jh.c);
                return g.toString();
            case 3:
                C5506lA1 c5506lA1 = (C5506lA1) obj;
                String str4 = c5506lA1.b;
                String concat = AbstractC2396Xa2.p(str4) ^ true ? " — ".concat(str4) : "";
                String format2 = this.P.format(new Date(c5506lA1.d));
                StringBuilder sb = new StringBuilder("• ");
                AbstractC3637di0.o(sb, c5506lA1.a, concat, " (", format2);
                sb.append(")");
                return sb.toString();
            default:
                KI1 ki1 = (KI1) obj;
                long j = ki1.c;
                return AbstractC6454oy.g(new StringBuilder("• "), ki1.b, j > 0 ? AbstractC1815Rl1.g(" (", this.P.format(new Date(j)), ")") : "");
        }
    }
}
