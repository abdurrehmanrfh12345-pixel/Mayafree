package defpackage;

import androidx.compose.foundation.layout.d;

/* renamed from: mU0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5835mU0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ InterfaceC7329sT O;
    public final /* synthetic */ String P;
    public final /* synthetic */ C5129jf1 Q;
    public final /* synthetic */ C5218k10 R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ J92 U;
    public final /* synthetic */ J92 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5835mU0(InterfaceC7329sT interfaceC7329sT, String str, C5129jf1 c5129jf1, C5218k10 c5218k10, boolean z, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13) {
        super(2);
        this.O = interfaceC7329sT;
        this.P = str;
        this.Q = c5129jf1;
        this.R = c5218k10;
        this.S = z;
        this.T = interfaceC1367Nd1;
        this.U = interfaceC1367Nd12;
        this.V = interfaceC1367Nd13;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        long j;
        TO to = (TO) obj;
        if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
            to.V();
        } else {
            if (JZ2.i()) {
                int i = AbstractC2772aG.b;
                j = JZ2.j() ? AbstractC6278oG.a : AbstractC7277sG.a;
            } else {
                C1589Ph.a.a();
                j = C1589Ph.c().h;
            }
            AbstractC8629xf1.b(0.0f, 1572870, j, 0L, AbstractC1416Np2.o(2079689955, to, new C8402wl0(this.O, this.P, this.Q, this.R, this.S, this.T, (InterfaceC1367Nd1) this.U, (InterfaceC1367Nd1) this.V)), to, d.p(d.b, 290), null, null);
        }
        return C0589Fq2.a;
    }
}
