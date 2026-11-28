package defpackage;

import androidx.compose.foundation.layout.d;
import androidx.compose.foundation.relocation.a;

/* loaded from: classes.dex */
public final class RS extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C7032rH0 O;
    public final /* synthetic */ C6655pl2 P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ C8400wk2 S;
    public final /* synthetic */ C0669Gk2 T;
    public final /* synthetic */ InterfaceC2376Wv2 U;
    public final /* synthetic */ InterfaceC0216Cb1 V;
    public final /* synthetic */ InterfaceC0216Cb1 W;
    public final /* synthetic */ InterfaceC0216Cb1 X;
    public final /* synthetic */ InterfaceC0216Cb1 Y;
    public final /* synthetic */ C2461Xr Z;
    public final /* synthetic */ C8900yk2 a0;
    public final /* synthetic */ boolean b0;
    public final /* synthetic */ boolean c0;
    public final /* synthetic */ InterfaceC0543Ff0 d0;
    public final /* synthetic */ InterfaceC8641xi1 e0;
    public final /* synthetic */ PW f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RS(C7032rH0 c7032rH0, C6655pl2 c6655pl2, int i, int i2, C8400wk2 c8400wk2, C0669Gk2 c0669Gk2, InterfaceC2376Wv2 interfaceC2376Wv2, InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0216Cb1 interfaceC0216Cb12, InterfaceC0216Cb1 interfaceC0216Cb13, InterfaceC0216Cb1 interfaceC0216Cb14, C2461Xr c2461Xr, C8900yk2 c8900yk2, boolean z, boolean z2, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC8641xi1 interfaceC8641xi1, PW pw) {
        super(2);
        this.O = c7032rH0;
        this.P = c6655pl2;
        this.Q = i;
        this.R = i2;
        this.S = c8400wk2;
        this.T = c0669Gk2;
        this.U = interfaceC2376Wv2;
        this.V = interfaceC0216Cb1;
        this.W = interfaceC0216Cb12;
        this.X = interfaceC0216Cb13;
        this.Y = interfaceC0216Cb14;
        this.Z = c2461Xr;
        this.a0 = c8900yk2;
        this.b0 = z;
        this.c0 = z2;
        this.d0 = interfaceC0543Ff0;
        this.e0 = interfaceC8641xi1;
        this.f0 = pw;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        InterfaceC0216Cb1 c5941mu2;
        TO to = (TO) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && to.F()) {
            to.V();
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            C7032rH0 c7032rH0 = this.O;
            InterfaceC0216Cb1 h = d.h(c9113zb1, ((LZ) c7032rH0.g.getValue()).N, 0.0f, 2);
            int i = this.Q;
            int i2 = this.R;
            C6655pl2 c6655pl2 = this.P;
            InterfaceC0216Cb1 a = CP0.a(h, new C4774iF(i, i2, c6655pl2));
            boolean i3 = to.i(c7032rH0);
            Object Q = to.Q();
            if (i3 || Q == OO.a) {
                Q = new C8461x(c7032rH0, 19);
                to.l0(Q);
            }
            InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) Q;
            C8400wk2 c8400wk2 = this.S;
            EnumC2135Un1 enumC2135Un1 = (EnumC2135Un1) c8400wk2.e.getValue();
            C0669Gk2 c0669Gk2 = this.T;
            long j = c0669Gk2.b;
            int i4 = C4904il2.c;
            int i5 = (int) (j >> 32);
            long j2 = c8400wk2.d;
            if (i5 == ((int) (j2 >> 32)) && (i5 = (int) (j & 4294967295L)) == ((int) (4294967295L & j2))) {
                i5 = C4904il2.e(j);
            }
            c8400wk2.d = c0669Gk2.b;
            C0477Eo2 a2 = AbstractC5937mt2.a(this.U, c0669Gk2.a);
            int ordinal = enumC2135Un1.ordinal();
            if (ordinal == 0) {
                c5941mu2 = new C5941mu2(c8400wk2, i5, a2, interfaceC0439Ef0);
            } else {
                if (ordinal != 1) {
                    throw new RuntimeException();
                }
                c5941mu2 = new C0891Io0(c8400wk2, i5, a2, interfaceC0439Ef0);
            }
            HZ2.b(a.a(CP0.a(LZ2.g(a).k(c5941mu2).k(this.V).k(this.W), new C8888yh2(c6655pl2, 1)).k(this.X).k(this.Y), this.Z), AbstractC1416Np2.o(-363167407, to, new QS(this.a0, this.O, this.b0, this.c0, this.d0, this.T, this.e0, this.f0, this.R)), to, 48);
        }
        return C0589Fq2.a;
    }
}
