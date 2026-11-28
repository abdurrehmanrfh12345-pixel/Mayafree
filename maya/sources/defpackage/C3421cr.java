package defpackage;

import androidx.compose.material3.a;

/* renamed from: cr, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3421cr extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ InterfaceC0959Jf0 R;
    public final /* synthetic */ int S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3421cr(C4021fF c4021fF, boolean z, boolean z2, int i, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14) {
        super(2);
        this.R = c4021fF;
        this.P = z;
        this.Q = z2;
        this.S = i;
        this.T = interfaceC1367Nd1;
        this.U = interfaceC1367Nd12;
        this.V = interfaceC1367Nd13;
        this.W = interfaceC1367Nd14;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
                    to.V();
                } else {
                    to.b0(1639506841);
                    InterfaceC0959Jf0 interfaceC0959Jf0 = this.R;
                    boolean g = to.g(interfaceC0959Jf0);
                    boolean z = this.P;
                    boolean h = g | to.h(z);
                    Object Q = to.Q();
                    if (h || Q == OO.a) {
                        Q = new C3171br((C4021fF) interfaceC0959Jf0, this.P, (InterfaceC1367Nd1) this.T, (InterfaceC1367Nd1) this.U, (InterfaceC1367Nd1) this.V);
                        to.l0(Q);
                    }
                    InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) Q;
                    boolean z2 = false;
                    to.r(false);
                    if (!this.Q && this.S == 0 && TX2.b((String) ((InterfaceC1367Nd1) this.W).getValue(), (String) ((InterfaceC1367Nd1) this.U).getValue()) && (z || ((String) ((InterfaceC1367Nd1) this.T).getValue()).length() > 0)) {
                        z2 = true;
                    }
                    RX2.c(interfaceC0439Ef0, null, z2, null, null, null, null, null, null, EM.j, to, 805306368, 506);
                }
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.S | 1);
                InterfaceC0959Jf0 interfaceC0959Jf02 = this.R;
                C7121rd1 c7121rd1 = (C7121rd1) this.V;
                a.b((InterfaceC0216Cb1) this.T, this.P, this.Q, (C0745Hd2) this.U, interfaceC0959Jf02, c7121rd1, (InterfaceC5352kY1) this.W, (TO) obj, h2);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3421cr(InterfaceC0216Cb1 interfaceC0216Cb1, boolean z, boolean z2, C0745Hd2 c0745Hd2, InterfaceC0959Jf0 interfaceC0959Jf0, C7121rd1 c7121rd1, InterfaceC5352kY1 interfaceC5352kY1, int i) {
        super(2);
        this.T = interfaceC0216Cb1;
        this.P = z;
        this.Q = z2;
        this.U = c0745Hd2;
        this.R = interfaceC0959Jf0;
        this.V = c7121rd1;
        this.W = interfaceC5352kY1;
        this.S = i;
    }
}
