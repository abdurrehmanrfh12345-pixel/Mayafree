package defpackage;

import android.content.Context;

/* renamed from: hc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4615hc extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O = 0;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4615hc(InterfaceC0439Ef0 interfaceC0439Ef0, boolean z, C4109fb c4109fb, C1725Qp c1725Qp) {
        super(1);
        this.Q = interfaceC0439Ef0;
        this.P = z;
        this.R = c4109fb;
        this.S = c1725Qp;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                WD0 wd0 = (WD0) obj;
                wd0.b();
                if (((Boolean) ((InterfaceC0439Ef0) this.Q).a()).booleanValue()) {
                    boolean z = this.P;
                    AbstractC3043bL abstractC3043bL = (AbstractC3043bL) this.S;
                    C4109fb c4109fb = (C4109fb) this.R;
                    if (z) {
                        C3954ez c3954ez = wd0.N;
                        long Y = c3954ez.Y();
                        C4526hF2 c4526hF2 = c3954ez.O;
                        long C = c4526hF2.C();
                        c4526hF2.t().o();
                        try {
                            ((CP) c4526hF2.O).C(-1.0f, 1.0f, Y);
                            wd0.E(c4109fb, 0L, 1.0f, C1770Ra0.a, (C1725Qp) abstractC3043bL, 3);
                        } finally {
                            AbstractC5894mj.r(c4526hF2, C);
                        }
                    } else {
                        wd0.E(c4109fb, 0L, 1.0f, C1770Ra0.a, (C1725Qp) abstractC3043bL, 3);
                    }
                }
                return C0589Fq2.a;
            default:
                boolean z2 = this.P;
                C1823Rn1 c1823Rn1 = (C1823Rn1) this.Q;
                if (!z2) {
                    c1823Rn1.a = 0.0f;
                    c1823Rn1.b = 0.0f;
                    return new C1565Pb(4);
                }
                C2903am2 c2903am2 = new C2903am2(((Context) this.R).getApplicationContext(), c1823Rn1);
                C8717y1 c8717y1 = new C8717y1(c2903am2, 2);
                BI0 bi0 = (BI0) this.S;
                bi0.a(c8717y1);
                if (bi0.d.a(EnumC6037nI0.R)) {
                    c2903am2.a();
                }
                return new C2031Tn1(bi0, c8717y1, c2903am2, c1823Rn1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4615hc(boolean z, C1823Rn1 c1823Rn1, Context context, BI0 bi0) {
        super(1);
        this.P = z;
        this.Q = c1823Rn1;
        this.R = context;
        this.S = bi0;
    }
}
