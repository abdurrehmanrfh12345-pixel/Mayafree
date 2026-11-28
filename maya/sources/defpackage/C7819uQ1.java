package defpackage;

import android.view.KeyEvent;
import androidx.compose.foundation.gestures.a;
import java.util.List;

/* renamed from: uQ1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7819uQ1 extends G00 implements InterfaceC4390gi1, InterfaceC1258Mc0, DB0, InterfaceC7081rT1 {
    public InterfaceC1307Mo1 k0;
    public GV l0;
    public final C1583Pf1 m0;
    public final C4067fQ1 n0;
    public final GV o0;
    public final FQ1 p0;
    public final C5570lQ1 q0;
    public final C7321sR r0;
    public RM1 s0;
    public C7569tQ1 t0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [Bb1, wW, fQ1] */
    /* JADX WARN: Type inference failed for: r1v9, types: [Bb1, cs, wW] */
    public C7819uQ1(InterfaceC4428gs interfaceC4428gs, GV gv, C7121rd1 c7121rd1, EnumC2135Un1 enumC2135Un1, InterfaceC1307Mo1 interfaceC1307Mo1, InterfaceC8069vQ1 interfaceC8069vQ1, boolean z, boolean z2) {
        super(C3315cQ1.Q, z, c7121rd1, enumC2135Un1);
        C4318gQ1 c4318gQ1 = a.a;
        this.k0 = interfaceC1307Mo1;
        this.l0 = gv;
        C1583Pf1 c1583Pf1 = new C1583Pf1();
        this.m0 = c1583Pf1;
        ?? abstractC0112Bb1 = new AbstractC0112Bb1();
        abstractC0112Bb1.a0 = z;
        Q0(abstractC0112Bb1);
        this.n0 = abstractC0112Bb1;
        GV gv2 = new GV(new C7087rV(new C0123Be0(a.c)));
        this.o0 = gv2;
        InterfaceC1307Mo1 interfaceC1307Mo12 = this.k0;
        GV gv3 = this.l0;
        FQ1 fq1 = new FQ1(interfaceC8069vQ1, interfaceC1307Mo12, gv3 == null ? gv2 : gv3, enumC2135Un1, z2, c1583Pf1);
        this.p0 = fq1;
        C5570lQ1 c5570lQ1 = new C5570lQ1(fq1, z);
        this.q0 = c5570lQ1;
        C7321sR c7321sR = new C7321sR(enumC2135Un1, fq1, z2, interfaceC4428gs);
        Q0(c7321sR);
        this.r0 = c7321sR;
        Q0(new C1895Sf1(c5570lQ1, c1583Pf1));
        Q0(new AbstractC0112Bb1());
        ?? abstractC0112Bb12 = new AbstractC0112Bb1();
        abstractC0112Bb12.a0 = c7321sR;
        Q0(abstractC0112Bb12);
        Q0(new C3366cd0(new C6428or1(this, 16)));
    }

    @Override // defpackage.AbstractC0112Bb1
    public final boolean F0() {
        return false;
    }

    @Override // defpackage.AbstractC0112Bb1
    public final void I0() {
        BO2.a(this, new C5776mF1(this, 5));
    }

    @Override // defpackage.G00, defpackage.RA1
    public final void K(HA1 ha1, IA1 ia1, long j) {
        long j2;
        List list = ha1.a;
        int size = list.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            if (((Boolean) this.d0.l((OA1) list.get(i))).booleanValue()) {
                super.K(ha1, ia1, j);
                break;
            }
            i++;
        }
        if (ia1 == IA1.O && AbstractC3579dT2.c(ha1.d, 6)) {
            List list2 = ha1.a;
            int size2 = list2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                if (!(!((OA1) list2.get(i2)).b())) {
                    return;
                }
            }
            PW pw = AbstractC4793iJ2.g(this).e0;
            C7891ui1 c7891ui1 = new C7891ui1(0L);
            int size3 = list2.size();
            int i3 = 0;
            while (true) {
                j2 = c7891ui1.a;
                if (i3 >= size3) {
                    break;
                }
                c7891ui1 = new C7891ui1(C7891ui1.i(j2, ((OA1) list2.get(i3)).j));
                i3++;
            }
            KX2.d(E0(), null, 0, new C7069rQ1(this, C7891ui1.j(-pw.B(64), j2), null), 3);
            int size4 = list2.size();
            for (int i4 = 0; i4 < size4; i4++) {
                ((OA1) list2.get(i4)).a();
            }
        }
    }

    @Override // defpackage.InterfaceC4390gi1
    public final void M() {
        BO2.a(this, new C5776mF1(this, 5));
    }

    @Override // defpackage.InterfaceC7081rT1
    public final void N(C6332oT1 c6332oT1) {
        if (this.e0 && (this.s0 == null || this.t0 == null)) {
            this.s0 = new RM1(this, 1);
            this.t0 = new C7569tQ1(this, null);
        }
        RM1 rm1 = this.s0;
        if (rm1 != null) {
            WA0[] wa0Arr = AbstractC9081zT1.a;
            c6332oT1.f(AbstractC6082nT1.d, new I0(null, rm1));
        }
        C7569tQ1 c7569tQ1 = this.t0;
        if (c7569tQ1 != null) {
            WA0[] wa0Arr2 = AbstractC9081zT1.a;
            c6332oT1.f(AbstractC6082nT1.e, c7569tQ1);
        }
    }

    @Override // defpackage.InterfaceC1258Mc0
    public final void V(InterfaceC0947Jc0 interfaceC0947Jc0) {
        interfaceC0947Jc0.b(false);
    }

    @Override // defpackage.DB0
    public final boolean W(KeyEvent keyEvent) {
        long a;
        if (!this.e0) {
            return false;
        }
        if ((!ZA0.a(AbstractC4508hB0.k(keyEvent), ZA0.l) && !ZA0.a(AbstractC7102rY2.a(keyEvent.getKeyCode()), ZA0.k)) || !AbstractC6103nY2.a(AbstractC4508hB0.l(keyEvent), 2) || keyEvent.isCtrlPressed()) {
            return false;
        }
        boolean z = this.p0.d == EnumC2135Un1.N;
        C7321sR c7321sR = this.r0;
        if (z) {
            int i = (int) (c7321sR.i0 & 4294967295L);
            a = HO2.a(0.0f, ZA0.a(AbstractC7102rY2.a(keyEvent.getKeyCode()), ZA0.k) ? i : -i);
        } else {
            int i2 = (int) (c7321sR.i0 >> 32);
            a = HO2.a(ZA0.a(AbstractC7102rY2.a(keyEvent.getKeyCode()), ZA0.k) ? i2 : -i2, 0.0f);
        }
        KX2.d(E0(), null, 0, new C6570pQ1(this, a, null), 3);
        return true;
    }

    @Override // defpackage.G00
    public final Object X0(E00 e00, CS cs) {
        EnumC2407Xd1 enumC2407Xd1 = EnumC2407Xd1.O;
        FQ1 fq1 = this.p0;
        Object e = fq1.e(enumC2407Xd1, new C5820mQ1(e00, fq1, null), cs);
        return e == EnumC7579tT.N ? e : C0589Fq2.a;
    }

    @Override // defpackage.G00
    public final void Y0(long j) {
    }

    @Override // defpackage.G00
    public final void Z0(long j) {
        KX2.d(this.m0.c(), null, 0, new C6070nQ1(this, j, null), 3);
    }

    @Override // defpackage.G00
    public final boolean a1() {
        FQ1 fq1 = this.p0;
        if (!fq1.a.b()) {
            InterfaceC1307Mo1 interfaceC1307Mo1 = fq1.b;
            if (!(interfaceC1307Mo1 != null ? interfaceC1307Mo1.a() : false)) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.DB0
    public final boolean m(KeyEvent keyEvent) {
        return false;
    }
}
