package defpackage;

import android.os.SystemClock;

/* renamed from: Gx1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0720Gx1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C0204By1 R;
    public final /* synthetic */ AbstractC5952mx1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0720Gx1(C0204By1 c0204By1, AbstractC5952mx1 abstractC5952mx1, CS cs) {
        super(2, cs);
        this.R = c0204By1;
        this.S = abstractC5952mx1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0720Gx1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0720Gx1(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        this.R.U = false;
        boolean z = this.R.C;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (!z) {
            return c0589Fq2;
        }
        AbstractC5952mx1 abstractC5952mx1 = this.S;
        if (abstractC5952mx1 instanceof C5452kx1) {
            C0204By1 c0204By1 = this.R;
            c0204By1.Q = ((C5452kx1) abstractC5952mx1).a;
            c0204By1.R = BU2.f(((C5452kx1) this.S).b - 600000, 60000L) + SystemClock.elapsedRealtime();
            C5756mA1 c5756mA1 = ((C5452kx1) this.S).c;
            if (c5756mA1 != null) {
                C0204By1 c0204By12 = this.R;
                c0204By12.M(C0308Cy1.a((C0308Cy1) c0204By12.d.getValue(), c5756mA1, null, null, null, null, 30), false);
            }
            C0204By1 c0204By13 = this.R;
            if (c0204By13.E == null) {
                c0204By13.B(((C5452kx1) this.S).a);
            }
        } else if (abstractC5952mx1 instanceof C5201jx1) {
            C0204By1 c0204By14 = this.R;
            String str = "session refused " + ((C5201jx1) abstractC5952mx1).a;
            c0204By14.getClass();
            C0204By1.S(str);
            M92 m92 = this.R.b;
            C2379Ww1 c2379Ww1 = new C2379Ww1(9, 2, 0L, ((C5201jx1) this.S).a);
            m92.getClass();
            m92.j(null, c2379Ww1);
        } else if (abstractC5952mx1 instanceof C5702lx1) {
            C0204By1 c0204By15 = this.R;
            String str2 = "session unreachable " + ((C5702lx1) abstractC5952mx1).a;
            c0204By15.getClass();
            C0204By1.S(str2);
            this.R.G();
        }
        return c0589Fq2;
    }
}
