package defpackage;

import java.util.concurrent.CancellationException;

/* renamed from: Vr, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C2253Vr {
    public final C2199Vd1 a;

    public C2253Vr(int i) {
        switch (i) {
            case 1:
                this.a = new C2199Vd1(new C7383sg1[16]);
                return;
            default:
                this.a = new C2199Vd1(new C6572pR[16]);
                return;
        }
    }

    public boolean a(C6553pM0 c6553pM0, GD0 gd0, C4862ib c4862ib, boolean z) {
        C2199Vd1 c2199Vd1 = this.a;
        int i = c2199Vd1.P;
        if (i <= 0) {
            return false;
        }
        Object[] objArr = c2199Vd1.N;
        int i2 = 0;
        boolean z2 = false;
        do {
            z2 = ((C7383sg1) objArr[i2]).a(c6553pM0, gd0, c4862ib, z) || z2;
            i2++;
        } while (i2 < i);
        return z2;
    }

    public void b(CancellationException cancellationException) {
        C2199Vd1 c2199Vd1 = this.a;
        int i = c2199Vd1.P;
        InterfaceC1761Qy[] interfaceC1761QyArr = new InterfaceC1761Qy[i];
        for (int i2 = 0; i2 < i; i2++) {
            interfaceC1761QyArr[i2] = ((C6572pR) c2199Vd1.N[i2]).b;
        }
        for (int i3 = 0; i3 < i; i3++) {
            interfaceC1761QyArr[i3].p(cancellationException);
        }
        if (!c2199Vd1.l()) {
            throw new IllegalStateException("uncancelled requests present".toString());
        }
    }

    public void c(C4862ib c4862ib) {
        C2199Vd1 c2199Vd1 = this.a;
        int i = c2199Vd1.P;
        while (true) {
            i--;
            if (-1 >= i) {
                return;
            }
            if (((C7383sg1) c2199Vd1.N[i]).c.a == 0) {
                c2199Vd1.o(i);
            }
        }
    }

    public void d() {
        int i = 0;
        while (true) {
            C2199Vd1 c2199Vd1 = this.a;
            if (i >= c2199Vd1.P) {
                return;
            }
            C7383sg1 c7383sg1 = (C7383sg1) c2199Vd1.N[i];
            if (c7383sg1.b.Z) {
                i++;
                c7383sg1.d();
            } else {
                c7383sg1.f();
                c2199Vd1.o(i);
            }
        }
    }

    public void e() {
        C2199Vd1 c2199Vd1 = this.a;
        int i = 0;
        int i2 = new C8704xy0(0, c2199Vd1.P - 1, 1).O;
        if (i2 >= 0) {
            while (true) {
                ((C6572pR) c2199Vd1.N[i]).b.k(C0589Fq2.a);
                if (i == i2) {
                    break;
                } else {
                    i++;
                }
            }
        }
        c2199Vd1.h();
    }
}
