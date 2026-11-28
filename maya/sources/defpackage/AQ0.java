package defpackage;

/* loaded from: classes.dex */
public final class AQ0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ Object Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AQ0(InterfaceC0543Ff0 interfaceC0543Ff0, boolean z) {
        super(1);
        this.O = 0;
        this.Q = interfaceC0543Ff0;
        this.P = z;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        String c;
        Object obj2 = this.Q;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        boolean z = this.P;
        switch (this.O) {
            case 0:
                String str = (String) obj;
                if (z) {
                    StringBuilder sb = new StringBuilder();
                    int length = str.length();
                    for (int i = 0; i < length; i++) {
                        char charAt = str.charAt(i);
                        if (Character.isDigit(charAt) || charAt == '.') {
                            sb.append(charAt);
                        }
                    }
                    str = sb.toString();
                }
                ((InterfaceC0543Ff0) obj2).l(str);
                return c0589Fq2;
            case 1:
                C1548Ow2 c1548Ow2 = (C1548Ow2) obj;
                if (z && (c = AbstractC8828yS2.c(4, c1548Ow2)) != null) {
                    ((InterfaceC0543Ff0) obj2).l(c);
                }
                return c0589Fq2;
            default:
                C6332oT1 c6332oT1 = (C6332oT1) obj;
                if (!z) {
                    WA0[] wa0Arr = AbstractC9081zT1.a;
                    c6332oT1.f(C8581xT1.i, c0589Fq2);
                }
                Z02 z02 = new Z02((C3967f12) obj2, 1);
                WA0[] wa0Arr2 = AbstractC9081zT1.a;
                c6332oT1.f(AbstractC6082nT1.g, new I0(null, z02));
                return c0589Fq2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AQ0(boolean z, Object obj, int i) {
        super(1);
        this.O = i;
        this.P = z;
        this.Q = obj;
    }
}
