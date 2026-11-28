package defpackage;

/* renamed from: pE0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6521pE0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ C2258Vs0 O;
    public final /* synthetic */ int P;
    public final /* synthetic */ float Q;
    public final /* synthetic */ RG1 R;
    public final /* synthetic */ ZP1 S;
    public final /* synthetic */ QG1 T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ float V;
    public final /* synthetic */ SG1 W;
    public final /* synthetic */ int X = 100;
    public final /* synthetic */ int Y;
    public final /* synthetic */ UG1 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6521pE0(C2258Vs0 c2258Vs0, int i, float f, RG1 rg1, ZP1 zp1, QG1 qg1, boolean z, float f2, SG1 sg1, int i2, UG1 ug1) {
        super(1);
        this.O = c2258Vs0;
        this.P = i;
        this.Q = f;
        this.R = rg1;
        this.S = zp1;
        this.T = qg1;
        this.U = z;
        this.V = f2;
        this.W = sg1;
        this.Y = i2;
        this.Z = ug1;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        C6120nd c6120nd = (C6120nd) obj;
        C2258Vs0 c2258Vs0 = this.O;
        int i = this.P;
        boolean a = AbstractC7020rE0.a(c2258Vs0, i);
        QG1 qg1 = this.T;
        int i2 = this.Y;
        boolean z = this.U;
        if (!a) {
            float f = this.Q;
            float h = f > 0.0f ? BU2.h(((Number) c6120nd.e.getValue()).floatValue(), f) : BU2.e(((Number) c6120nd.e.getValue()).floatValue(), f);
            RG1 rg1 = this.R;
            float f2 = h - rg1.N;
            float a2 = this.S.a(f2);
            if (!AbstractC7020rE0.a(c2258Vs0, i) && !C6771qE0.x(z, c2258Vs0, i, i2)) {
                if (f2 != a2) {
                    c6120nd.a();
                    qg1.N = false;
                    return C0589Fq2.a;
                }
                rg1.N += f2;
                float f3 = this.V;
                if (z) {
                    if (((Number) c6120nd.e.getValue()).floatValue() > f3) {
                        c6120nd.a();
                    }
                } else if (((Number) c6120nd.e.getValue()).floatValue() < (-f3)) {
                    c6120nd.a();
                }
                int i3 = this.X;
                SG1 sg1 = this.W;
                if (z) {
                    if (sg1.N >= 2) {
                        EF0 ef0 = (EF0) SK.T(((JF0) c2258Vs0.O).h().j);
                        if (i - (ef0 != null ? ef0.a : 0) > i3) {
                            ((JF0) c2258Vs0.O).k(i - i3, 0);
                        }
                    }
                } else if (sg1.N >= 2 && c2258Vs0.t() - i > i3) {
                    ((JF0) c2258Vs0.O).k(i3 + i, 0);
                }
            }
        }
        if (C6771qE0.x(z, c2258Vs0, i, i2)) {
            ((JF0) c2258Vs0.O).k(i, i2);
            qg1.N = false;
            c6120nd.a();
        } else if (AbstractC7020rE0.a(c2258Vs0, i)) {
            throw new C1246Lz0(AbstractC4078fT0.e(c2258Vs0.p(i)), (C6620pd) this.Z.N);
        }
        return C0589Fq2.a;
    }
}
