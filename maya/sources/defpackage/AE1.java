package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.foundation.selection.b;
import androidx.compose.material3.MinimumInteractiveModifier;

/* loaded from: classes.dex */
public abstract class AE1 {
    public static final float a;
    public static final float b = 12;
    public static final float c;

    static {
        float f = 2;
        a = f;
        c = f;
    }

    public static final void a(boolean z, C0217Cb2 c0217Cb2, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z2, C9021zE1 c9021zE1, C7121rd1 c7121rd1, TO to, int i) {
        int i2;
        boolean z3;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        C7121rd1 c7121rd12;
        J92 j92;
        Object m;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        boolean z4;
        C7121rd1 c7121rd13;
        to.d0(408580840);
        if ((i & 6) == 0) {
            i2 = (to.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.i(c0217Cb2) ? 32 : 16;
        }
        int i3 = i2 | 3456;
        if ((i & 24576) == 0) {
            i3 |= to.g(c9021zE1) ? 16384 : 8192;
        }
        if (((i3 | 196608) & 74899) == 74898 && to.F()) {
            to.V();
            interfaceC0216Cb13 = interfaceC0216Cb1;
            z4 = z2;
            c7121rd13 = c7121rd1;
        } else {
            to.X();
            int i4 = i & 1;
            C9113zb1 c9113zb1 = C9113zb1.b;
            if (i4 == 0 || to.D()) {
                z3 = true;
                interfaceC0216Cb12 = c9113zb1;
                c7121rd12 = null;
            } else {
                to.V();
                interfaceC0216Cb12 = interfaceC0216Cb1;
                z3 = z2;
                c7121rd12 = c7121rd1;
            }
            to.s();
            J92 a2 = AbstractC1881Sc.a(z ? b / 2 : 0, AbstractC4833iT2.q(100, 0, null, 6), null, to, 48, 12);
            c9021zE1.getClass();
            long j = (z3 && z) ? c9021zE1.a : (!z3 || z) ? (z3 || !z) ? c9021zE1.d : c9021zE1.c : c9021zE1.b;
            if (z3) {
                to.b0(350067971);
                j92 = a2;
                m = AbstractC4605hZ1.a(j, AbstractC4833iT2.q(100, 0, null, 6), null, to, 48, 12);
                to.r(false);
            } else {
                j92 = a2;
                to.b0(350170674);
                m = AbstractC6217o03.m(new ZK(j), to);
                to.r(false);
            }
            Object obj = m;
            to.b0(1327106656);
            InterfaceC0216Cb1 a3 = b.a(c9113zb1, z, c7121rd12, AbstractC9049zL1.b(false, BE1.b / 2, 0L, to, 54, 4), z3, new JL1(3), c0217Cb2);
            to.r(false);
            C3356ca2 c3356ca2 = AbstractC1346My0.a;
            InterfaceC0216Cb1 i5 = d.i(a.m(d.s(interfaceC0216Cb12.k(MinimumInteractiveModifier.b).k(a3), C7363sb1.S), a), BE1.a);
            boolean g = to.g(obj) | to.g(j92);
            Object Q = to.Q();
            if (g || Q == OO.a) {
                Q = new C6916qo1(7, obj, j92);
                to.l0(Q);
            }
            FY2.a(i5, (InterfaceC0543Ff0) Q, to, 0);
            interfaceC0216Cb13 = interfaceC0216Cb12;
            z4 = z3;
            c7121rd13 = c7121rd12;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3762eD(z, c0217Cb2, interfaceC0216Cb13, z4, c9021zE1, c7121rd13, i, 2);
        }
    }
}
