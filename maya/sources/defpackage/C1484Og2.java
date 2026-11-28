package defpackage;

import java.util.List;

/* renamed from: Og2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1484Og2 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ boolean O;
    public final /* synthetic */ UJ0 P;
    public final /* synthetic */ List Q;
    public final /* synthetic */ C6655pl2 R;
    public final /* synthetic */ C2663Zp1 S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ C2663Zp1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1484Og2(boolean z, UJ0 uj0, List list, C6655pl2 c6655pl2, C2663Zp1 c2663Zp1, boolean z2, C2663Zp1 c2663Zp12) {
        super(1);
        this.O = z;
        this.P = uj0;
        this.Q = list;
        this.R = c6655pl2;
        this.S = c2663Zp1;
        this.T = z2;
        this.U = c2663Zp12;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        C9024zF0 c9024zF0 = (C9024zF0) obj;
        C2663Zp1 c2663Zp1 = this.S;
        UJ0 uj0 = this.P;
        C6655pl2 c6655pl2 = this.R;
        C9024zF0.o(c9024zF0, "h", new C5802mM(new C8131vg((Object) uj0, (Object) c6655pl2, (Object) c2663Zp1, 22), true, -823294201), 2);
        if (this.O) {
            int i = 0;
            for (Object obj2 : uj0.k) {
                int i2 = i + 1;
                if (i < 0) {
                    TK.s();
                    throw null;
                }
                C9024zF0.o(c9024zF0, AbstractC4244g8.j("e", i), new C5802mM(new C1276Mg2((TJ0) obj2, this.T, 0), true, 1194026172), 2);
                i = i2;
            }
            if (uj0.l > 0) {
                C9024zF0.o(c9024zF0, "cut", new C5802mM(new C1380Ng2(uj0, 0), true, 92358609), 2);
            }
            C2663Zp1 c2663Zp12 = this.U;
            C9024zF0.q(c9024zF0, c2663Zp12.h(), C7002r92.p0, new C5802mM(new C4523hF(3, uj0, c6655pl2), true, -103765213), 4);
            if (c2663Zp12.h() >= this.Q.size()) {
                C9024zF0.o(c9024zF0, "f", new C5802mM(new C1380Ng2(uj0, 1), true, 1160587386), 2);
            }
        }
        return C0589Fq2.a;
    }
}
