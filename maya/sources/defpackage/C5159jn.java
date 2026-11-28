package defpackage;

import com.getmaya.android.R;
import java.util.Iterator;

/* renamed from: jn, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5159jn extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O = 0;
    public final /* synthetic */ C2663Zp1 P;
    public final /* synthetic */ InterfaceC7329sT Q;
    public final /* synthetic */ IW1 R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5159jn(InterfaceC1367Nd1 interfaceC1367Nd1, AS as, IW1 iw1, C2663Zp1 c2663Zp1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16) {
        super(3);
        this.S = interfaceC1367Nd1;
        this.Q = as;
        this.R = iw1;
        this.P = c2663Zp1;
        this.T = interfaceC1367Nd12;
        this.U = interfaceC1367Nd13;
        this.V = interfaceC1367Nd14;
        this.W = interfaceC1367Nd15;
        this.X = interfaceC1367Nd16;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        InterfaceC7329sT interfaceC7329sT = this.Q;
        boolean z = false;
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    for (C1727Qp1 c1727Qp1 : TK.m(new C1727Qp1(ST1.ALERT, p13.g(R.string.settings_voice_awareness_alert, to)), new C1727Qp1(ST1.BALANCED, p13.g(R.string.settings_voice_awareness_balanced, to)), new C1727Qp1(ST1.RESERVED, p13.g(R.string.settings_voice_awareness_reserved, to)))) {
                        ST1 st1 = (ST1) c1727Qp1.N;
                        String str = (String) c1727Qp1.O;
                        InterfaceC1367Nd1 interfaceC1367Nd1 = this.S;
                        boolean b = TX2.b((String) interfaceC1367Nd1.getValue(), st1.name());
                        InterfaceC7329sT interfaceC7329sT2 = interfaceC7329sT;
                        C4659hn c4659hn = new C4659hn(st1, (AS) interfaceC7329sT, interfaceC1367Nd1, this.R, this.P, this.T, this.U, this.V, this.W, this.X);
                        C5802mM o = AbstractC1416Np2.o(-519575967, to, new C4909in(str, 0));
                        float f = AbstractC2186Va0.a;
                        C1589Ph c1589Ph = C1589Ph.a;
                        c1589Ph.a();
                        long b2 = ZK.b(0.25f, C1589Ph.c().k);
                        c1589Ph.a();
                        AbstractC6028nG.d(b, c4659hn, o, null, false, null, null, null, AbstractC2186Va0.a(0L, 0L, b2, C1589Ph.c().p, to, 3455), null, null, null, to, 384, 0, 3832);
                        interfaceC7329sT = interfaceC7329sT2;
                    }
                }
                return c0589Fq2;
            default:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    Iterator it = TK.m(0, 10, 20, 30).iterator();
                    while (it.hasNext()) {
                        int intValue = ((Number) it.next()).intValue();
                        C2663Zp1 c2663Zp1 = this.P;
                        boolean z2 = c2663Zp1.h() == intValue ? true : z;
                        C5660ln c5660ln = new C5660ln(intValue, (AS) interfaceC7329sT, this.S, this.T, this.U, this.V, this.W, this.X, c2663Zp1, this.R);
                        C5802mM o2 = AbstractC1416Np2.o(-769231147, to2, new C7211s(intValue, 10));
                        float f2 = AbstractC2186Va0.a;
                        C1589Ph c1589Ph2 = C1589Ph.a;
                        c1589Ph2.a();
                        long b3 = ZK.b(0.25f, C1589Ph.c().k);
                        c1589Ph2.a();
                        AbstractC6028nG.d(z2, c5660ln, o2, null, false, null, null, null, AbstractC2186Va0.a(0L, 0L, b3, C1589Ph.c().p, to2, 3455), null, null, null, to2, 384, 0, 3832);
                        z = false;
                    }
                }
                return c0589Fq2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5159jn(C2663Zp1 c2663Zp1, AS as, IW1 iw1, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16) {
        super(3);
        this.P = c2663Zp1;
        this.Q = as;
        this.R = iw1;
        this.S = interfaceC1367Nd1;
        this.T = interfaceC1367Nd12;
        this.U = interfaceC1367Nd13;
        this.V = interfaceC1367Nd14;
        this.W = interfaceC1367Nd15;
        this.X = interfaceC1367Nd16;
    }
}
