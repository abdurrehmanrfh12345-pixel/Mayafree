package defpackage;

/* renamed from: aU0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2829aU0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ J92 T;
    public final /* synthetic */ IW1 U;
    public final /* synthetic */ C2663Zp1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2829aU0(InterfaceC1367Nd1 interfaceC1367Nd1, IW1 iw1, C2663Zp1 c2663Zp1, CS cs) {
        super(2, cs);
        this.T = interfaceC1367Nd1;
        this.U = iw1;
        this.V = c2663Zp1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2829aU0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C2829aU0 c2829aU0 = new C2829aU0((InterfaceC1367Nd1) this.T, this.U, this.V, cs);
        c2829aU0.S = obj;
        return c2829aU0;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x005e  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        C2663Zp1 c2663Zp1;
        Throwable th;
        Object rk1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            if (((C8962z0) this.T.getValue()).a != EnumC2202Ve0.N) {
                C2663Zp1 c2663Zp12 = this.V;
                IW1 iw1 = this.U;
                try {
                    this.S = c2663Zp12;
                    this.R = 1;
                    Object B = iw1.B(this);
                    if (B == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c2663Zp1 = c2663Zp12;
                    obj = B;
                } catch (Throwable th2) {
                    c2663Zp1 = c2663Zp12;
                    th = th2;
                    rk1 = new RK1(th);
                    Object num = new Integer(0);
                    if (rk1 instanceof RK1) {
                    }
                    c2663Zp1.i(((Number) rk1).intValue());
                    return C0589Fq2.a;
                }
            }
            return C0589Fq2.a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c2663Zp1 = (C2663Zp1) this.S;
        try {
            LX2.c(obj);
        } catch (Throwable th3) {
            th = th3;
            rk1 = new RK1(th);
            Object num2 = new Integer(0);
            if (rk1 instanceof RK1) {
            }
            c2663Zp1.i(((Number) rk1).intValue());
            return C0589Fq2.a;
        }
        rk1 = new Integer(((VU1) obj).a);
        Object num22 = new Integer(0);
        if (rk1 instanceof RK1) {
            rk1 = num22;
        }
        c2663Zp1.i(((Number) rk1).intValue());
        return C0589Fq2.a;
    }
}
