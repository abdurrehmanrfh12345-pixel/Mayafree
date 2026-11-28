package defpackage;

/* renamed from: q22, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6725q22 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public C8970z12 R;
    public O12 S;
    public int T;
    public final /* synthetic */ C2723a32 U;
    public final /* synthetic */ String V;
    public final /* synthetic */ String W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6725q22(CS cs, C2723a32 c2723a32, String str, String str2) {
        super(2, cs);
        this.U = c2723a32;
        this.V = str;
        this.W = str2;
    }

    public static final I12 x(C2723a32 c2723a32, String str, C8970z12 c8970z12, String str2, Boolean bool) {
        C3160bo0 c3160bo0 = C2723a32.I;
        c2723a32.P(bool, str, str2);
        C8970z12 e = c2723a32.b.e(str);
        if (e != null) {
            c8970z12 = e;
        }
        return new I12(c8970z12, false);
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6725q22) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6725q22(cs, this.U, this.V, this.W);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c1  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        C8970z12 c8970z12;
        O12 o12;
        InterfaceC1199Ln0 interfaceC1199Ln0;
        String n;
        O12 o122;
        InterfaceC8172vq0 interfaceC8172vq0;
        InterfaceC7417sp interfaceC7417sp;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.T;
        N12 n12 = N12.a;
        String str = this.W;
        String str2 = this.V;
        C2723a32 c2723a32 = this.U;
        if (i == 0) {
            LX2.c(obj);
            C8970z12 e = c2723a32.b.e(str2);
            if (e == null) {
                return M12.a;
            }
            if (str.length() == 0) {
                return n12;
            }
            if (c2723a32.F()) {
                this.R = e;
                this.T = 1;
                Object M = c2723a32.M(e, this);
                if (M == enumC7579tT) {
                    return enumC7579tT;
                }
                c8970z12 = e;
                obj = M;
            } else {
                c8970z12 = e;
                C3160bo0 c3160bo0 = C2723a32.I;
                if (!c2723a32.w()) {
                }
            }
        } else if (i == 1) {
            c8970z12 = this.R;
            LX2.c(obj);
        } else if (i == 2) {
            c8970z12 = this.R;
            LX2.c(obj);
            interfaceC1199Ln0 = (InterfaceC1199Ln0) obj;
            if (!(interfaceC1199Ln0 instanceof C0991Jn0)) {
                C0991Jn0 c0991Jn0 = (C0991Jn0) interfaceC1199Ln0;
                return x(c2723a32, str2, c8970z12, c0991Jn0.a, Boolean.valueOf(c0991Jn0.b));
            }
            if (TX2.b(interfaceC1199Ln0, C1095Kn0.a)) {
                return n12;
            }
            if (interfaceC1199Ln0 instanceof C0887In0) {
                return new G12(((C0887In0) interfaceC1199Ln0).a);
            }
            TX2.b(interfaceC1199Ln0, C0783Hn0.a);
            C3160bo0 c3160bo02 = C2723a32.I;
            if (!c2723a32.w()) {
                o12 = K12.a;
                c2723a32.getClass();
                n = C2723a32.n(c8970z12);
                return n == null ? o12 : o12;
            }
            C6915qo0 u = c2723a32.u();
            String str3 = c8970z12.a;
            this.R = c8970z12;
            this.T = 3;
            obj = KX2.h(AbstractC7349sY.b, new C5164jo0(str3, str, u, null), this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
            interfaceC8172vq0 = (InterfaceC8172vq0) obj;
            if (!(interfaceC8172vq0 instanceof C7172rq0)) {
            }
        } else {
            if (i != 3) {
                if (i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o122 = this.S;
                c8970z12 = this.R;
                LX2.c(obj);
                interfaceC7417sp = (InterfaceC7417sp) obj;
                if (!(interfaceC7417sp instanceof C7167rp)) {
                    C7167rp c7167rp = (C7167rp) interfaceC7417sp;
                    return x(c2723a32, str2, c8970z12, c7167rp.c, Boolean.valueOf(c7167rp.a.c));
                }
                if (interfaceC7417sp instanceof C6918qp) {
                    C6918qp c6918qp = (C6918qp) interfaceC7417sp;
                    int ordinal = c6918qp.a.ordinal();
                    if (ordinal == 5) {
                        return n12;
                    }
                    if (ordinal == 11 || ordinal == 8) {
                        o122 = new D12(c6918qp.a);
                    } else if (ordinal == 9) {
                        return new G12(60);
                    }
                }
                return o122;
            }
            c8970z12 = this.R;
            LX2.c(obj);
            interfaceC8172vq0 = (InterfaceC8172vq0) obj;
            if (!(interfaceC8172vq0 instanceof C7172rq0)) {
                return x(c2723a32, str2, c8970z12, ((C7172rq0) interfaceC8172vq0).b, Boolean.FALSE);
            }
            if (TX2.b(interfaceC8172vq0, C7922uq0.a)) {
                return n12;
            }
            if (interfaceC8172vq0 instanceof C6423oq0) {
                return new G12(((C6423oq0) interfaceC8172vq0).a);
            }
            o12 = C2723a32.d(c2723a32, interfaceC8172vq0);
            c2723a32.getClass();
            n = C2723a32.n(c8970z12);
            if (n == null && c2723a32.t().e(false) == null) {
                C1621Pp t = c2723a32.t();
                C4416gp c4416gp = new C4416gp(str, false);
                this.R = c8970z12;
                this.S = o12;
                this.T = 4;
                Object c = t.c(n, c4416gp, this);
                if (c == enumC7579tT) {
                    return enumC7579tT;
                }
                o122 = o12;
                obj = c;
                interfaceC7417sp = (InterfaceC7417sp) obj;
                if (!(interfaceC7417sp instanceof C7167rp)) {
                }
            }
        }
        String str4 = (String) obj;
        if (str4 != null) {
            C2909ao0 c2909ao0 = c2723a32.c;
            this.R = c8970z12;
            this.T = 2;
            c2909ao0.getClass();
            obj = KX2.h(AbstractC7349sY.b, new C2446Xn0(c2909ao0, str4, str, null), this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
            interfaceC1199Ln0 = (InterfaceC1199Ln0) obj;
            if (!(interfaceC1199Ln0 instanceof C0991Jn0)) {
            }
        }
        C3160bo0 c3160bo022 = C2723a32.I;
        if (!c2723a32.w()) {
        }
    }
}
