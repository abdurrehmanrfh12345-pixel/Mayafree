package defpackage;

/* renamed from: bT, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3075bT extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ C0477Eo2 O;
    public final /* synthetic */ C0669Gk2 P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ C2478Xv0 T;
    public final /* synthetic */ C7032rH0 U;
    public final /* synthetic */ InterfaceC8641xi1 V;
    public final /* synthetic */ C8900yk2 W;
    public final /* synthetic */ C1466Oc0 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3075bT(C0477Eo2 c0477Eo2, C0669Gk2 c0669Gk2, boolean z, boolean z2, boolean z3, C2478Xv0 c2478Xv0, C7032rH0 c7032rH0, InterfaceC8641xi1 interfaceC8641xi1, C8900yk2 c8900yk2, C1466Oc0 c1466Oc0) {
        super(1);
        this.O = c0477Eo2;
        this.P = c0669Gk2;
        this.Q = z;
        this.R = z2;
        this.S = z3;
        this.T = c2478Xv0;
        this.U = c7032rH0;
        this.V = interfaceC8641xi1;
        this.W = c8900yk2;
        this.X = c1466Oc0;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        String str;
        C7032rH0 c7032rH0;
        int i = 2;
        C6332oT1 c6332oT1 = (C6332oT1) obj;
        C9119zd c9119zd = this.O.a;
        WA0[] wa0Arr = AbstractC9081zT1.a;
        AT1 at1 = C8581xT1.x;
        WA0[] wa0Arr2 = AbstractC9081zT1.a;
        WA0 wa0 = wa0Arr2[16];
        at1.a(c6332oT1, c9119zd);
        C0669Gk2 c0669Gk2 = this.P;
        long j = c0669Gk2.b;
        AT1 at12 = C8581xT1.y;
        WA0 wa02 = wa0Arr2[17];
        at12.a(c6332oT1, new C4904il2(j));
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        boolean z = this.Q;
        if (!z) {
            c6332oT1.f(C8581xT1.i, c0589Fq2);
        }
        boolean z2 = this.R;
        if (z2) {
            c6332oT1.f(C8581xT1.C, c0589Fq2);
        }
        boolean z3 = this.S;
        boolean z4 = z && !z3;
        AT1 at13 = C8581xT1.F;
        WA0 wa03 = wa0Arr2[23];
        at13.a(c6332oT1, Boolean.valueOf(z4));
        C7032rH0 c7032rH02 = this.U;
        AbstractC9081zT1.c(c6332oT1, new US(c7032rH02, i));
        if (z4) {
            c6332oT1.f(AbstractC6082nT1.i, new I0(null, new US(c7032rH02, c6332oT1)));
            str = null;
            c7032rH0 = c7032rH02;
            c6332oT1.f(AbstractC6082nT1.m, new I0(null, new ZS(this.S, this.Q, this.U, c6332oT1, this.P)));
        } else {
            str = null;
            c7032rH0 = c7032rH02;
        }
        c6332oT1.f(AbstractC6082nT1.h, new I0(str, new C7075rS(1, this.V, this.P, this.W, this.U, this.Q)));
        C2478Xv0 c2478Xv0 = this.T;
        int i2 = c2478Xv0.e;
        D1 d1 = new D1(24, c7032rH0, c2478Xv0);
        c6332oT1.f(C8581xT1.z, new C2374Wv0(i2));
        c6332oT1.f(AbstractC6082nT1.n, new I0(str, d1));
        c6332oT1.f(AbstractC6082nT1.b, new I0(str, new C2824aT(c7032rH0, this.X, z3, 0)));
        C8900yk2 c8900yk2 = this.W;
        c6332oT1.f(AbstractC6082nT1.c, new I0(str, new YS(c8900yk2, 1)));
        if (!C4904il2.b(c0669Gk2.b) && !z2) {
            c6332oT1.f(AbstractC6082nT1.o, new I0(str, new YS(c8900yk2, 2)));
            if (z && !z3) {
                c6332oT1.f(AbstractC6082nT1.p, new I0(str, new YS(c8900yk2, 3)));
            }
        }
        if (z && !z3) {
            c6332oT1.f(AbstractC6082nT1.q, new I0(str, new YS(c8900yk2, 0)));
        }
        return c0589Fq2;
    }
}
