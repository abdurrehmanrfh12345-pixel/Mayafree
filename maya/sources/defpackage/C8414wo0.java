package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;

/* renamed from: wo0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8414wo0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ J92 O;
    public final /* synthetic */ J92 P;
    public final /* synthetic */ EnumC0392Dt1 Q;
    public final /* synthetic */ EnumC5732m41 R;
    public final /* synthetic */ EnumC1463Ob1 S;
    public final /* synthetic */ float T;
    public final /* synthetic */ long U;
    public final /* synthetic */ EnumC0576Fn1 V;
    public final /* synthetic */ EnumC1719Qn1 W;
    public final /* synthetic */ C0795Hq0 X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ InterfaceC0439Ef0 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8414wo0(J92 j92, J92 j922, EnumC0392Dt1 enumC0392Dt1, EnumC5732m41 enumC5732m41, EnumC1463Ob1 enumC1463Ob1, float f, long j, EnumC0576Fn1 enumC0576Fn1, EnumC1719Qn1 enumC1719Qn1, C0795Hq0 c0795Hq0, boolean z, boolean z2, InterfaceC0439Ef0 interfaceC0439Ef0) {
        super(2);
        this.O = j92;
        this.P = j922;
        this.Q = enumC0392Dt1;
        this.R = enumC5732m41;
        this.S = enumC1463Ob1;
        this.T = f;
        this.U = j;
        this.V = enumC0576Fn1;
        this.W = enumC1719Qn1;
        this.X = c0795Hq0;
        this.Y = z;
        this.Z = z2;
        this.a0 = interfaceC0439Ef0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        TO to = (TO) obj;
        if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
            to.V();
        } else {
            InterfaceC0216Cb1 q = a.q(d.c, 0.0f, ((LZ) this.O.getValue()).N, 0.0f, ((LZ) this.P.getValue()).N, 5);
            I61 e = AbstractC5426kr.e(C7363sb1.S, false);
            int i = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, q);
            KO.f.getClass();
            InterfaceC0439Ef0 interfaceC0439Ef0 = JO.b;
            if (!(to.a instanceof InterfaceC1693Qh)) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(interfaceC0439Ef0);
            } else {
                to.o0();
            }
            YQ2.c(to, JO.f, e);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i))) {
                AbstractC4244g8.n(i, to, i, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            boolean z = this.Y;
            boolean z2 = this.Z;
            boolean z3 = z && z2;
            to.b0(1925709310);
            boolean h2 = to.h(z2);
            InterfaceC0439Ef0 interfaceC0439Ef02 = this.a0;
            boolean g = h2 | to.g(interfaceC0439Ef02);
            Object Q = to.Q();
            if (g || Q == OO.a) {
                Q = new C2145Uq(5, interfaceC0439Ef02, z2);
                to.l0(Q);
            }
            to.r(false);
            AbstractC8824yR2.c(this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, z3, (InterfaceC0439Ef0) Q, to, 0);
            to.r(true);
        }
        return C0589Fq2.a;
    }
}
