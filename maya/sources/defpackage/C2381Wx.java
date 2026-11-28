package defpackage;

/* renamed from: Wx, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2381Wx extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C3699dy S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2381Wx(C3699dy c3699dy, String str, CS cs) {
        super(2, cs);
        this.S = c3699dy;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2381Wx) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2381Wx(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C3699dy c3699dy = this.S;
            this.R = 1;
            obj = C3699dy.a(c3699dy, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        EC1 ec1 = (EC1) obj;
        if (ec1 == null) {
            return Boolean.FALSE;
        }
        C1237Lx c1237Lx = this.S.g;
        if (c1237Lx == null) {
            c1237Lx = new C1237Lx(0);
            c1237Lx.O.g(EnumC6037nI0.R);
        }
        ZB1 zb1 = this.S.i;
        if (zb1 == null) {
            zb1 = new C1322Ms0(2).e();
            this.S.i = zb1;
        }
        C3680dt0 c3680dt0 = this.S.j;
        if (c3680dt0 == null) {
            C1322Ms0 c1322Ms0 = new C1322Ms0(1);
            c1322Ms0.b.p(C3931et0.O, 1);
            c3680dt0 = c1322Ms0.d();
            this.S.j = c3680dt0;
        }
        C0397Du2 c0397Du2 = this.S.k;
        if (c0397Du2 == null) {
            C1961Sw c1961Sw = EF1.f0;
            C4526hF2 a = C7401sl.a();
            WW i2 = WW.i(C0254Cl.d);
            C2645Zl c2645Zl = (C2645Zl) a.O;
            if (c2645Zl == null) {
                throw new IllegalStateException("Property \"videoSpec\" has not been set");
            }
            C1476Oe2 c1476Oe2 = new C1476Oe2(6);
            c1476Oe2.O = c2645Zl.a;
            c1476Oe2.P = c2645Zl.b;
            c1476Oe2.Q = c2645Zl.c;
            c1476Oe2.R = Integer.valueOf(c2645Zl.d);
            c1476Oe2.O = i2;
            a.O = c1476Oe2.j();
            c0397Du2 = C0397Du2.K(new EF1(a.g(), c1961Sw, c1961Sw));
            this.S.k = c0397Du2;
        }
        zb1.E(this.S.o);
        try {
            ec1.e();
            try {
                ec1.a(c1237Lx, C3699dy.b(this.S, this.T), zb1, c3680dt0, c0397Du2);
            } catch (Exception unused) {
                ec1.a(c1237Lx, C3699dy.b(this.S, this.T), zb1, c0397Du2);
            }
            C3699dy c3699dy2 = this.S;
            c3699dy2.h = ec1;
            c3699dy2.g = c1237Lx;
            return Boolean.TRUE;
        } catch (Exception unused2) {
            c1237Lx.c();
            this.S.g = null;
            return Boolean.FALSE;
        }
    }
}
