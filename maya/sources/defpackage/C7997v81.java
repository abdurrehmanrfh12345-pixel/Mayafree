package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* renamed from: v81, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7997v81 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ G81 S;
    public final /* synthetic */ List T;
    public final /* synthetic */ InterfaceC1063Kf0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7997v81(G81 g81, List list, InterfaceC1063Kf0 interfaceC1063Kf0, CS cs) {
        super(2, cs);
        this.S = g81;
        this.T = list;
        this.U = interfaceC1063Kf0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7997v81) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7997v81(this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        int i;
        String R;
        Object e;
        GS gs;
        String t0;
        int length;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i2 = this.R;
        Long l = null;
        if (i2 == 0) {
            LX2.c(obj);
            if (!this.S.d()) {
                return new Integer(0);
            }
            C6534pH1 c6534pH1 = IS.a;
            List list = this.T;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                HS hs = (HS) obj2;
                if (!AbstractC2396Xa2.p(hs.b)) {
                    List list2 = LF2.a;
                    if (!LF2.f(hs.b)) {
                        arrayList.add(obj2);
                    }
                }
            }
            if (arrayList.isEmpty()) {
                i = 0;
            } else {
                Iterator it = arrayList.iterator();
                i = 0;
                while (it.hasNext()) {
                    if (((HS) it.next()).a && (i = i + 1) < 0) {
                        TK.r();
                        throw null;
                    }
                }
            }
            if (i < 2) {
                R = null;
            } else {
                R = SK.R(arrayList, "\n", null, null, BR.S, 30);
                if (R.length() > 12000) {
                    String q0 = AbstractC1564Pa2.q0(12000, R);
                    R = AbstractC1564Pa2.h0(q0, '\n', q0);
                }
            }
            if (R == null) {
                return new Integer(0);
            }
            C6909qm2 c6909qm2 = C6909qm2.a;
            String c = C6909qm2.c("memoryExtractSystem", new C1727Qp1[0]);
            if (c == null) {
                return new Integer(0);
            }
            C7747u81 c7747u81 = new C7747u81(this.U, c, R, null);
            this.R = 1;
            e = AbstractC6067nP2.e(30000L, c7747u81, this);
            if (e == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
            e = obj;
        }
        String str = (String) e;
        if (str == null) {
            return new Integer(0);
        }
        C6534pH1 c6534pH12 = IS.a;
        if (AbstractC2396Xa2.p(str)) {
            H30 h30 = H30.N;
            gs = new GS(null, h30, h30);
        } else {
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            String str2 = null;
            for (String str3 : AbstractC1564Pa2.S(str)) {
                C3577dT0 b = C6534pH1.b(IS.a, str3);
                if (b != null && 8 <= (length = (t0 = AbstractC1564Pa2.t0(AbstractC1564Pa2.s0((String) ((C3076bT0) b.a()).get(1)).toString(), '\"')).length()) && length < 401 && arrayList2.size() < 12) {
                    arrayList2.add(t0);
                }
                C3577dT0 b2 = C6534pH1.b(IS.b, str3);
                if (b2 != null) {
                    String lowerCase = ((String) ((C3076bT0) b2.a()).get(1)).toLowerCase(Locale.ROOT);
                    String t02 = AbstractC1564Pa2.t0(AbstractC1564Pa2.s0((String) ((C3076bT0) b2.a()).get(2)).toString(), '\"');
                    if (ZC1.b.contains(lowerCase) && !ZC1.c.contains(lowerCase) && t02.length() > 0 && !t02.equalsIgnoreCase("none")) {
                        arrayList3.add(new C3013bD1(lowerCase, t02));
                    }
                }
                C3577dT0 b3 = C6534pH1.b(IS.c, str3);
                if (b3 != null) {
                    str2 = AbstractC8195vw.h((String) ((C3076bT0) b3.a()).get(1), 300);
                }
            }
            gs = new GS(str2, arrayList2, arrayList3);
        }
        Iterator it2 = gs.a.iterator();
        int i3 = 0;
        while (it2.hasNext()) {
            if (Z71.p(this.S.d, (String) it2.next(), "general", 2, "inferred", 8) instanceof V71) {
                i3++;
            }
        }
        if ((!gs.b.isEmpty()) || gs.c != null) {
            G81 g81 = this.S;
            synchronized (g81.e) {
                try {
                    C5186jt2 h = g81.h();
                    long currentTimeMillis = System.currentTimeMillis();
                    for (C3013bD1 c3013bD1 : gs.b) {
                        List list3 = ZC1.a;
                        long j = currentTimeMillis;
                        PT2 d = ZC1.d(h.a, c3013bD1.a, c3013bD1.b, "inferred", "", currentTimeMillis, false);
                        if (d instanceof YC1) {
                            h = C5186jt2.a(h, ((YC1) d).b, null, null, null, null, 62);
                        }
                        currentTimeMillis = j;
                    }
                    long j2 = currentTimeMillis;
                    String str4 = gs.c;
                    if (str4 != null) {
                        Iterator it3 = h.d.iterator();
                        if (it3.hasNext()) {
                            l = new Long(((C4935it2) it3.next()).a);
                            while (it3.hasNext()) {
                                Long l2 = new Long(((C4935it2) it3.next()).a);
                                if (l.compareTo(l2) < 0) {
                                    l = l2;
                                }
                            }
                        }
                        h = C5186jt2.a(h, null, null, null, SK.m0(400, SK.e0(new C4935it2(Math.max(j2, (l != null ? l.longValue() : 0L) + 1), j2, str4), h.d)), null, 55);
                    }
                    g81.j(h);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.S.k();
        File file = W5.a;
        int size = gs.a.size();
        int size2 = gs.b.size();
        boolean z = gs.c != null;
        StringBuilder p = AbstractC5894mj.p(size, i3, "[memory] extract facts=", " stored=", " card=");
        p.append(size2);
        p.append(" summary=");
        p.append(z);
        W5.c(p.toString());
        return new Integer(i3);
    }
}
