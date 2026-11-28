package defpackage;

/* loaded from: classes.dex */
public final class K22 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ String P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ K22(String str, int i) {
        super(1);
        this.O = i;
        this.P = str;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        r1 = true;
        boolean z = true;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        String str = this.P;
        switch (this.O) {
            case 0:
                return C8970z12.a((C8970z12) obj, null, AbstractC1564Pa2.s0(str).toString(), null, null, null, null, false, 0, false, null, null, null, 0L, 32763);
            case 1:
                return C8970z12.a((C8970z12) obj, null, null, AbstractC1564Pa2.s0(str).toString(), null, null, null, false, 0, false, null, null, null, 0L, 32759);
            case 2:
                return Boolean.valueOf(AbstractC2396Xa2.o(((C8970z12) obj).a, str));
            case 3:
                AbstractC9081zT1.e((C6332oT1) obj, str);
                return c0589Fq2;
            case 4:
                AbstractC9081zT1.e((C6332oT1) obj, str);
                return c0589Fq2;
            case 5:
                C2177Uy c2177Uy = (C2177Uy) obj;
                String c = AbstractC5543lJ2.c(str);
                int i = 7;
                if (c.length() != 0) {
                    String c2 = AbstractC5543lJ2.c(c2177Uy.b);
                    String c3 = AbstractC5543lJ2.c(c2177Uy.c);
                    i = c2.equals(c) ? 1 : c3.equals(c) ? 2 : AbstractC2396Xa2.u(c2, c, false) ? 3 : AbstractC2396Xa2.u(c3, c, false) ? 4 : AbstractC1564Pa2.x(c2, c, false) ? 5 : AbstractC1564Pa2.x(c3, c, false) ? 6 : 7;
                }
                return new RO1(c2177Uy, i);
            case 6:
                AbstractC9081zT1.e((C6332oT1) obj, str);
                return c0589Fq2;
            case 7:
                AbstractC9081zT1.e((C6332oT1) obj, str);
                return c0589Fq2;
            case 8:
                AbstractC9081zT1.e((C6332oT1) obj, str);
                return c0589Fq2;
            case 9:
                AbstractC9081zT1.e((C6332oT1) obj, str);
                return c0589Fq2;
            case 10:
                return str;
            case 11:
                return C0767Hj0.H((String) obj, str);
            case 12:
                WA0[] wa0Arr = AbstractC9081zT1.a;
                ((C6332oT1) obj).f(C8581xT1.D, str);
                return c0589Fq2;
            case TYPE_UINT32_VALUE:
                return Boolean.valueOf(TX2.b(((C1727Qp1) obj).N, str));
            case TYPE_ENUM_VALUE:
                return Boolean.valueOf(TX2.b(((C1727Qp1) obj).N, str));
            default:
                C2392Wz2 c2392Wz2 = (C2392Wz2) obj;
                if (!AbstractC1564Pa2.x(AbstractC3579dT2.d(c2392Wz2.c), str, false) && !AbstractC1564Pa2.x(AbstractC3579dT2.d(c2392Wz2.d), str, false)) {
                    z = false;
                }
                return Boolean.valueOf(z);
        }
    }
}
