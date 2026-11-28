package defpackage;

import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: a61, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2734a61 {
    public static final C0639Gd0 a;
    public static final C0639Gd0 b;

    static {
        List m = TK.m(400, 500, 600, 700, 800, 900);
        ArrayList arrayList = new ArrayList(UK.t(m, 10));
        Iterator it = m.iterator();
        while (it.hasNext()) {
            int intValue = ((Number) it.next()).intValue();
            C3370ce0 c3370ce0 = new C3370ce0(intValue);
            if (1 > intValue || intValue >= 1001) {
                throw new IllegalArgumentException(AbstractC4244g8.j("'wght' value must be in [1, 1000]. Actual: ", intValue).toString());
            }
            arrayList.add(new C7045rK1(R.font.nunito, c3370ce0, 0, new C3120be0(new C2869ae0(intValue)), 0));
        }
        a = new C0639Gd0(arrayList);
        b = new C0639Gd0(Arrays.asList(YQ2.a(R.font.inter_regular, C3370ce0.R), YQ2.a(R.font.inter_medium, C3370ce0.S), YQ2.a(R.font.inter_semibold, C3370ce0.T), YQ2.a(R.font.inter_bold, C3370ce0.U)));
    }

    public static final void a(C5802mM c5802mM, TO to, int i) {
        int i2;
        C4547hL c4547hL;
        to.d0(-1332948971);
        if ((i & 14) == 0) {
            i2 = (to.i(c5802mM) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && to.F()) {
            to.V();
        } else {
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            O31 c = C1589Ph.c();
            long j = ZK.d;
            if (c.t) {
                c4547hL = AbstractC4798iL.e();
            } else {
                C3356ca2 c3356ca2 = AbstractC4798iL.a;
                long j2 = AbstractC2792aL.t;
                c4547hL = new C4547hL(j2, AbstractC2792aL.j, AbstractC2792aL.u, AbstractC2792aL.k, AbstractC2792aL.e, AbstractC2792aL.w, AbstractC2792aL.l, AbstractC2792aL.x, AbstractC2792aL.m, AbstractC2792aL.H, AbstractC2792aL.p, AbstractC2792aL.I, AbstractC2792aL.q, AbstractC2792aL.a, AbstractC2792aL.g, AbstractC2792aL.y, AbstractC2792aL.n, AbstractC2792aL.G, AbstractC2792aL.o, j2, AbstractC2792aL.f, AbstractC2792aL.d, AbstractC2792aL.b, AbstractC2792aL.h, AbstractC2792aL.c, AbstractC2792aL.i, AbstractC2792aL.r, AbstractC2792aL.s, AbstractC2792aL.v, AbstractC2792aL.z, AbstractC2792aL.F, AbstractC2792aL.A, AbstractC2792aL.B, AbstractC2792aL.C, AbstractC2792aL.D, AbstractC2792aL.E);
            }
            long j3 = c.k;
            long b2 = ZK.b(0.16f, j3);
            long j4 = c.t ? j : ZK.b;
            long j5 = c.m;
            long b3 = ZK.b(0.16f, j5);
            int i3 = i2;
            long j6 = c.j;
            long b4 = ZK.b(0.6f, j6);
            long b5 = ZK.b(0.6f, ZK.b);
            long j7 = c.o;
            long b6 = ZK.b(0.16f, j7);
            long j8 = c.o;
            long j9 = c4547hL.D;
            long j10 = c.l;
            long j11 = c.k;
            long j12 = c.i;
            long j13 = c.p;
            long j14 = c.m;
            long j15 = c.f;
            long j16 = c.h;
            C4547hL c4547hL2 = new C4547hL(j3, j, b2, j10, j11, j10, j, j12, j13, j5, j4, b3, j14, j15, j13, j16, j13, j12, c.q, j11, j13, j15, j7, j, b6, j8, j6, b4, b5, j9, c4547hL.E, j16, j12, j12, c.g, j15);
            to.b0(-1126410835);
            C6054nM1 b7 = AbstractC6304oM1.b(X51.b);
            c1589Ph.a();
            C6054nM1 b8 = AbstractC6304oM1.b(C1589Ph.b().O * 14);
            c1589Ph.a();
            C6054nM1 b9 = AbstractC6304oM1.b(C1589Ph.b().O * 18);
            c1589Ph.a();
            C6102nY1 c6102nY1 = new C6102nY1(b7, b8, b9, AbstractC6304oM1.b(C1589Ph.b().O * 24), AbstractC6304oM1.b(X51.g));
            to.r(false);
            to.b0(-1364671760);
            C4172fq2 c4172fq2 = new C4172fq2(C1779Rc1.A(), C1779Rc1.A(), C1779Rc1.C(), C1779Rc1.A(), C1779Rc1.C(), C1779Rc1.E(), C1779Rc1.E(), C1779Rc1.z(), C1779Rc1.x(), C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f), C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f), C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), C1779Rc1.x(), C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), C1779Rc1.D());
            to.r(false);
            AbstractC3827eT0.a(c4547hL2, c6102nY1, c4172fq2, c5802mM, to, (i3 << 9) & 7168);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new G8(c5802mM, i, 1);
        }
    }
}
