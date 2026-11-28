package defpackage;

import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

/* renamed from: Fw1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0612Fw1 implements InterfaceC0091Aw0 {
    public final boolean a;
    public final float b;
    public final J92 c;

    public C0612Fw1(boolean z, float f, InterfaceC1367Nd1 interfaceC1367Nd1) {
        this.a = z;
        this.b = f;
        this.c = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0091Aw0
    public final InterfaceC0195Bw0 a(C7121rd1 c7121rd1, TO to) {
        long b;
        to.b0(988743187);
        EL1 el1 = (EL1) to.l(GL1.a);
        J92 j92 = this.c;
        if (((ZK) j92.getValue()).a != 16) {
            to.b0(-303571590);
            to.r(false);
            b = ((ZK) j92.getValue()).a;
        } else {
            to.b0(-303521246);
            b = el1.b(to);
            to.r(false);
        }
        InterfaceC1367Nd1 m = AbstractC6217o03.m(new ZK(b), to);
        InterfaceC1367Nd1 m2 = AbstractC6217o03.m(el1.a(to), to);
        to.b0(331259447);
        ViewGroup b2 = HL1.b((View) to.l(AndroidCompositionLocals_androidKt.f));
        boolean g = to.g(c7121rd1) | to.g(this) | to.g(b2);
        Object Q = to.Q();
        Object obj = OO.a;
        if (g || Q == obj) {
            Q = new C2605Zb(this.a, this.b, m, m2, b2);
            to.l0(Q);
        }
        C2605Zb c2605Zb = (C2605Zb) Q;
        to.r(false);
        boolean g2 = to.g(c7121rd1) | to.i(c2605Zb);
        Object Q2 = to.Q();
        if (g2 || Q2 == obj) {
            Q2 = new C5049jL1(c7121rd1, c2605Zb, null);
            to.l0(Q2);
        }
        AbstractC6793qJ2.f(c2605Zb, c7121rd1, (InterfaceC0959Jf0) Q2, to);
        to.r(false);
        return c2605Zb;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0612Fw1)) {
            return false;
        }
        C0612Fw1 c0612Fw1 = (C0612Fw1) obj;
        return this.a == c0612Fw1.a && LZ.a(this.b, c0612Fw1.b) && TX2.b(this.c, c0612Fw1.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC3830eU.g(this.b, Boolean.hashCode(this.a) * 31, 31);
    }
}
