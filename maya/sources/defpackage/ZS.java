package defpackage;

/* loaded from: classes.dex */
public final class ZS extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZS(boolean z, PW pw, InterfaceC0543Ff0 interfaceC0543Ff0, boolean z2) {
        super(1);
        this.P = z;
        this.R = pw;
        this.S = interfaceC0543Ff0;
        this.Q = z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        Object obj2 = this.S;
        Object obj3 = this.R;
        switch (this.O) {
            case 0:
                C9119zd c9119zd = (C9119zd) obj;
                if (this.P || !this.Q) {
                    return Boolean.FALSE;
                }
                C7032rH0 c7032rH0 = (C7032rH0) obj3;
                C1708Qk2 c1708Qk2 = c7032rH0.e;
                US us = c7032rH0.t;
                C0589Fq2 c0589Fq2 = null;
                if (c1708Qk2 != null) {
                    C0669Gk2 i = c7032rH0.d.i(TK.m(new Object(), new EL(c9119zd, 1)));
                    c1708Qk2.a(null, i);
                    us.l(i);
                    c0589Fq2 = C0589Fq2.a;
                }
                if (c0589Fq2 == null) {
                    C0669Gk2 c0669Gk2 = (C0669Gk2) obj2;
                    String str = c0669Gk2.a.N;
                    int i2 = C4904il2.c;
                    long j = c0669Gk2.b;
                    int i3 = (int) (j >> 32);
                    String obj4 = AbstractC1564Pa2.a0(str, i3, (int) (j & 4294967295L), c9119zd).toString();
                    int length = c9119zd.N.length() + i3;
                    us.l(new C0669Gk2(JO2.a(length, length), 4, obj4));
                }
                return Boolean.TRUE;
            default:
                return new IY1(this.P, (PW) obj3, (JY1) obj, (InterfaceC0543Ff0) obj2, this.Q);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZS(boolean z, boolean z2, C7032rH0 c7032rH0, C6332oT1 c6332oT1, C0669Gk2 c0669Gk2) {
        super(1);
        this.P = z;
        this.Q = z2;
        this.R = c7032rH0;
        this.S = c0669Gk2;
    }
}
