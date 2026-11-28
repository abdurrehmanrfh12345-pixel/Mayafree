package defpackage;

/* renamed from: j70, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4992j70 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O = 0;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ InterfaceC0751Hf0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4992j70(int i, boolean z, InterfaceC9036zI0 interfaceC9036zI0, C1 c1, I i2, int i3) {
        super(2);
        this.Q = i;
        this.P = z;
        this.S = interfaceC9036zI0;
        this.T = c1;
        this.U = i2;
        this.R = i3;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.R | 1);
                C1 c1 = (C1) ((InterfaceC0543Ff0) this.T);
                I i = (I) ((InterfaceC0543Ff0) this.U);
                AbstractC8992z70.a(this.Q, this.P, (InterfaceC9036zI0) this.S, c1, i, (TO) obj, h);
                return C0589Fq2.a;
            case 1:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.Q | 1);
                int i2 = this.R;
                C5802mM c5802mM = (C5802mM) ((InterfaceC1063Kf0) this.U);
                AbstractC8082vT2.e((InterfaceC0216Cb1) this.S, this.P, (InterfaceC2629Zh) this.T, c5802mM, (TO) obj, h2, i2);
                return C0589Fq2.a;
            case 2:
                ((Number) obj2).intValue();
                int h3 = LU2.h(this.Q | 1);
                InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) this.S;
                InterfaceC0959Jf0 interfaceC0959Jf0 = (InterfaceC0959Jf0) this.U;
                AbstractC3940ev1.f(this.P, (InterfaceC0543Ff0) this.T, interfaceC0439Ef0, interfaceC0959Jf0, (TO) obj, h3, this.R);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h4 = LU2.h(this.R | 1);
                InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) this.T;
                InterfaceC0439Ef0 interfaceC0439Ef02 = (InterfaceC0439Ef0) this.U;
                HJ2.d((UJ0) this.S, this.Q, this.P, interfaceC0543Ff0, interfaceC0439Ef02, (TO) obj, h4);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4992j70(UJ0 uj0, int i, boolean z, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0439Ef0 interfaceC0439Ef0, int i2) {
        super(2);
        this.S = uj0;
        this.Q = i;
        this.P = z;
        this.T = interfaceC0543Ff0;
        this.U = interfaceC0439Ef0;
        this.R = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4992j70(InterfaceC0216Cb1 interfaceC0216Cb1, boolean z, InterfaceC2629Zh interfaceC2629Zh, C5802mM c5802mM, int i, int i2) {
        super(2);
        this.S = interfaceC0216Cb1;
        this.P = z;
        this.T = interfaceC2629Zh;
        this.U = c5802mM;
        this.Q = i;
        this.R = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4992j70(boolean z, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0959Jf0 interfaceC0959Jf0, int i, int i2) {
        super(2);
        this.P = z;
        this.T = interfaceC0543Ff0;
        this.S = interfaceC0439Ef0;
        this.U = interfaceC0959Jf0;
        this.Q = i;
        this.R = i2;
    }
}
