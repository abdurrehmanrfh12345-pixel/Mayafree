package defpackage;

import android.view.ViewGroup;
import android.view.ViewParent;

/* loaded from: classes.dex */
public final class A extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public SB1 R;
    public int S;
    public final /* synthetic */ H T;
    public final /* synthetic */ long U;
    public final /* synthetic */ C7121rd1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(H h, long j, C7121rd1 c7121rd1, CS cs) {
        super(2, cs);
        this.T = h;
        this.U = j;
        this.V = c7121rd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((A) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new A(this.T, this.U, this.V, cs);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ee  */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r10v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        boolean z;
        boolean z2;
        XO xo;
        boolean z3;
        SB1 sb1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        H h = this.T;
        if (i == 0) {
            LX2.c(obj);
            C3180bt0 c3180bt0 = C4067fQ1.b0;
            AbstractC0112Bb1 abstractC0112Bb1 = h.N;
            if (!abstractC0112Bb1.Z) {
                throw new IllegalStateException("visitAncestors called on an unattached node".toString());
            }
            AbstractC0112Bb1 abstractC0112Bb12 = abstractC0112Bb1.R;
            UD0 g = AbstractC4793iJ2.g(h);
            boolean z4 = false;
            loop0: while (g != null) {
                if ((((AbstractC0112Bb1) g.j0.f).Q & 262144) != 0) {
                    while (abstractC0112Bb12 != null) {
                        if ((abstractC0112Bb12.P & 262144) != 0) {
                            AbstractC9091zW abstractC9091zW = abstractC0112Bb12;
                            ?? r13 = 0;
                            while (abstractC9091zW != 0) {
                                if (abstractC9091zW instanceof InterfaceC2915ap2) {
                                    InterfaceC2915ap2 interfaceC2915ap2 = (InterfaceC2915ap2) abstractC9091zW;
                                    if (c3180bt0.equals(interfaceC2915ap2.q())) {
                                        z4 = z4 || ((C4067fQ1) interfaceC2915ap2).a0;
                                        z3 = !z4;
                                    } else {
                                        z3 = true;
                                    }
                                    if (!z3) {
                                        break loop0;
                                    }
                                } else if ((abstractC9091zW.P & 262144) != 0 && (abstractC9091zW instanceof AbstractC9091zW)) {
                                    AbstractC0112Bb1 abstractC0112Bb13 = abstractC9091zW.b0;
                                    int i2 = 0;
                                    abstractC9091zW = abstractC9091zW;
                                    r13 = r13;
                                    while (abstractC0112Bb13 != null) {
                                        if ((abstractC0112Bb13.P & 262144) != 0) {
                                            i2++;
                                            r13 = r13;
                                            if (i2 == 1) {
                                                abstractC9091zW = abstractC0112Bb13;
                                            } else {
                                                if (r13 == 0) {
                                                    r13 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                                }
                                                if (abstractC9091zW != 0) {
                                                    r13.c(abstractC9091zW);
                                                    abstractC9091zW = 0;
                                                }
                                                r13.c(abstractC0112Bb13);
                                            }
                                        }
                                        abstractC0112Bb13 = abstractC0112Bb13.S;
                                        abstractC9091zW = abstractC9091zW;
                                        r13 = r13;
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                abstractC9091zW = AbstractC4793iJ2.b(r13);
                            }
                        }
                        abstractC0112Bb12 = abstractC0112Bb12.R;
                    }
                }
                g = g.s();
                abstractC0112Bb12 = (g == null || (xo = g.j0) == null) ? null : (C8630xf2) xo.e;
            }
            if (!z4) {
                int i3 = NG.b;
                ViewParent parent = AbstractC5042jJ2.c(h).getParent();
                while (parent != null && (parent instanceof ViewGroup)) {
                    ViewGroup viewGroup = (ViewGroup) parent;
                    if (viewGroup.shouldDelayChildPressedState()) {
                        z2 = true;
                        break;
                    }
                    parent = viewGroup.getParent();
                }
                z2 = false;
                if (!z2) {
                    z = false;
                    if (z) {
                        long j = NG.a;
                        this.S = 1;
                        if (AbstractC4040fJ2.d(j, this) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    }
                }
            }
            z = true;
            if (z) {
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                sb1 = this.R;
                LX2.c(obj);
                h.m0 = sb1;
                return C0589Fq2.a;
            }
            LX2.c(obj);
        }
        sb1 = new SB1(this.U);
        this.R = sb1;
        this.S = 2;
        if (this.V.a(sb1, this) == enumC7579tT) {
            return enumC7579tT;
        }
        h.m0 = sb1;
        return C0589Fq2.a;
    }
}
