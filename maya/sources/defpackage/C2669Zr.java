package defpackage;

import java.util.concurrent.CancellationException;

/* renamed from: Zr, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2669Zr extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C3425cs S;
    public final /* synthetic */ GD0 T;
    public final /* synthetic */ InterfaceC0439Ef0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2669Zr(C3425cs c3425cs, GD0 gd0, InterfaceC0439Ef0 interfaceC0439Ef0, CS cs) {
        super(2, cs);
        this.S = c3425cs;
        this.T = gd0;
        this.U = interfaceC0439Ef0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2669Zr) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2669Zr(this.S, this.T, this.U, cs);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x00cd, code lost:
    
        if (r13 == r0) goto L40;
     */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Object obj2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (i == 0) {
            LX2.c(obj);
            C3425cs c3425cs = this.S;
            C7321sR c7321sR = c3425cs.a0;
            HS0 hs0 = new HS0(c3425cs, this.T, this.U);
            this.R = 1;
            c7321sR.getClass();
            WF1 wf1 = (WF1) hs0.a();
            if (wf1 != null && !c7321sR.S0(wf1, c7321sR.i0)) {
                C1865Ry c1865Ry = new C1865Ry(1, UX2.b(this));
                c1865Ry.w();
                C6572pR c6572pR = new C6572pR(hs0, c1865Ry);
                C2253Vr c2253Vr = c7321sR.e0;
                c2253Vr.getClass();
                WF1 wf12 = (WF1) hs0.a();
                if (wf12 == null) {
                    c1865Ry.k(c0589Fq2);
                } else {
                    c1865Ry.y(new C1(18, c2253Vr, c6572pR));
                    C2199Vd1 c2199Vd1 = c2253Vr.a;
                    int i2 = new C8704xy0(0, c2199Vd1.P - 1, 1).O;
                    if (i2 >= 0) {
                        while (true) {
                            WF1 wf13 = (WF1) ((C6572pR) c2199Vd1.N[i2]).a.a();
                            if (wf13 != null) {
                                WF1 h = wf12.h(wf13);
                                if (h.equals(wf12)) {
                                    c2199Vd1.a(i2 + 1, c6572pR);
                                    break;
                                }
                                if (!h.equals(wf13)) {
                                    CancellationException cancellationException = new CancellationException("bringIntoView call interrupted by a newer, non-overlapping call");
                                    int i3 = c2199Vd1.P - 1;
                                    if (i3 <= i2) {
                                        while (true) {
                                            ((C6572pR) c2199Vd1.N[i2]).b.p(cancellationException);
                                            if (i3 == i2) {
                                                break;
                                            }
                                            i3++;
                                        }
                                    }
                                }
                            }
                            if (i2 == 0) {
                                break;
                            }
                            i2--;
                        }
                    }
                    c2199Vd1.a(0, c6572pR);
                    if (!c7321sR.j0) {
                        c7321sR.T0();
                    }
                }
                obj2 = c1865Ry.u();
            }
            obj2 = c0589Fq2;
            if (obj2 == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return c0589Fq2;
    }
}
