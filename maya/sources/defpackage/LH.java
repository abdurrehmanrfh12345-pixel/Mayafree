package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final class LH extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public int S;
    public final /* synthetic */ OH T;
    public final /* synthetic */ FI U;
    public final /* synthetic */ List V;
    public final /* synthetic */ String W;
    public final /* synthetic */ String X;
    public final /* synthetic */ JK Y;
    public final /* synthetic */ C6536pI Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LH(OH oh, FI fi, List list, String str, String str2, JK jk, C6536pI c6536pI, CS cs) {
        super(2, cs);
        this.T = oh;
        this.U = fi;
        this.V = list;
        this.W = str;
        this.X = str2;
        this.Y = jk;
        this.Z = c6536pI;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((LH) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new LH(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, cs);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r11v5 */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object q;
        int i;
        Object s;
        String str;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i2 = this.S;
        if (i2 == 0) {
            LX2.c(obj);
            List G = SK.G(OH.d.E(this.T.a, this.U.a));
            List list = this.V;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (((EH) obj2).c.length() > 0) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((EH) it.next()).c);
            }
            boolean z = (arrayList2.isEmpty() ^ true) && this.T.b.m();
            C7539tJ c7539tJ = C7539tJ.a;
            ?? r11 = (C7539tJ.d() && TX2.b(C7539tJ.c, this.U.a)) ? 1 : 0;
            FI fi = this.U;
            JK jk = this.Y;
            C6536pI c6536pI = this.Z;
            List list2 = this.V;
            String str2 = this.W;
            StringBuilder sb = new StringBuilder("PROJECT: ");
            sb.append(fi.b);
            sb.append("\nFILES: ");
            String R = SK.R(JK.h(jk, fi.a), ", ", null, null, null, 62);
            if (R.length() == 0) {
                R = "(khaali)";
            }
            sb.append(R);
            if (r11 != 0) {
                C6909qm2 c6909qm2 = C6909qm2.a;
                String c = C6909qm2.c("codeChatBuilding", new C1727Qp1("status", AbstractC1564Pa2.p0(160, c7539tJ.i())));
                if (c == null) {
                    c = "";
                }
                sb.append(c);
            }
            if (c6536pI != null) {
                String a = c6536pI.b().a();
                if (!(!AbstractC2396Xa2.p(a))) {
                    a = null;
                }
                if (a != null) {
                    sb.append("\n\n");
                    sb.append(a);
                }
            }
            if (!G.isEmpty()) {
                sb.append("\n\nAB TAK KI BAAT:\n");
                for (FH fh : SK.m0(12, G)) {
                    sb.append(fh.b ? "USER: " : "TUM: ");
                    sb.append(AbstractC1564Pa2.p0(500, fh.c));
                    sb.append('\n');
                }
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : list2) {
                if (!(((EH) obj3).c.length() > 0)) {
                    arrayList3.add(obj3);
                }
            }
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                EH eh = (EH) it2.next();
                sb.append("\n\n--- ATTACHED FILE: ");
                sb.append(eh.a);
                sb.append(" ---\n```");
                Set set = BI.a;
                sb.append(BI.d(eh.a));
                sb.append('\n');
                sb.append(eh.b);
                sb.append("\n```\n");
            }
            if (!arrayList2.isEmpty()) {
                sb.append("\n\nATTACHED IMAGE(S): ");
                ArrayList arrayList4 = new ArrayList();
                for (Object obj4 : list2) {
                    if (((EH) obj4).c.length() > 0) {
                        arrayList4.add(obj4);
                    }
                }
                sb.append(SK.R(arrayList4, ", ", null, null, EG.U, 30));
                if (!z) {
                    C6909qm2 c6909qm22 = C6909qm2.a;
                    String c2 = C6909qm2.c("codeChatNoVision", new C1727Qp1[0]);
                    sb.append(c2 != null ? c2 : "");
                }
            }
            String g = AbstractC6454oy.g(sb, "\n\nUSER: ", str2);
            File file = W5.a;
            String str3 = this.U.a;
            String p0 = AbstractC1564Pa2.p0(60, this.W);
            int size = this.V.size();
            StringBuilder o = AbstractC8195vw.o("  CODE chat '", str3, "': ", p0, " (");
            o.append(size);
            o.append(" attached, vision=");
            o.append(z);
            o.append(", building=");
            o.append((boolean) r11);
            o.append(")");
            W5.c(o.toString());
            if (z) {
                C9114zb2 c9114zb2 = this.T.b;
                String str4 = this.X;
                List l0 = SK.l0(arrayList2, 3);
                this.R = r11;
                this.S = 1;
                s = c9114zb2.s(str4, g, l0, this);
                if (s == enumC7579tT) {
                    return enumC7579tT;
                }
                i = r11;
                str = (String) s;
            } else {
                C9114zb2 c9114zb22 = this.T.b;
                String str5 = this.X;
                this.R = r11;
                this.S = 2;
                q = C9114zb2.q(c9114zb22, str5, g, this);
                if (q == enumC7579tT) {
                    return enumC7579tT;
                }
                i = r11;
                str = (String) q;
            }
        } else if (i2 == 1) {
            i = this.R;
            LX2.c(obj);
            s = obj;
            str = (String) s;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = this.R;
            LX2.c(obj);
            q = obj;
            str = (String) q;
        }
        if (str == null || AbstractC2396Xa2.p(str)) {
            return new IH("Brain se jawab nahi aaya. Thodi der baad phir bolo, ya Settings > Sub-agents me provider test karo.");
        }
        C3841eW2 c3841eW2 = OH.d;
        boolean z2 = this.T.c != null && i == 0;
        List S = AbstractC1564Pa2.S(AbstractC1564Pa2.s0(str).toString());
        Iterator it3 = S.iterator();
        int i3 = 0;
        while (true) {
            if (!it3.hasNext()) {
                i3 = -1;
                break;
            }
            if (!AbstractC2396Xa2.p((String) it3.next())) {
                break;
            }
            i3++;
        }
        if (i3 < 0) {
            return new IH("Brain se khaali jawab aaya.");
        }
        String obj5 = AbstractC1564Pa2.s0((String) S.get(i3)).toString();
        if (!AbstractC2396Xa2.u(obj5, "BUILD:", true)) {
            return new GH(AbstractC1564Pa2.s0(str).toString());
        }
        String t0 = AbstractC1564Pa2.t0(AbstractC1564Pa2.s0(AbstractC1564Pa2.Y(0, obj5, 6).toString()).toString(), '\"', '*', '`');
        String obj6 = AbstractC1564Pa2.s0(SK.R(SK.F(S, i3 + 1), "\n", null, null, null, 62)).toString();
        if (AbstractC2396Xa2.p(t0)) {
            if (AbstractC2396Xa2.p(obj6)) {
                obj6 = AbstractC1564Pa2.s0(str).toString();
            }
            return new GH(obj6);
        }
        if (z2) {
            return new HH(t0, obj6);
        }
        if (AbstractC2396Xa2.p(obj6)) {
            obj6 = AbstractC1564Pa2.s0(str).toString();
        }
        return new GH(obj6);
    }
}
