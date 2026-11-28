package defpackage;

/* loaded from: classes.dex */
public final class JY extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ float P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ int S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JY(float f, InterfaceC0216Cb1 interfaceC0216Cb1, long j, int i, int i2) {
        super(2);
        this.P = f;
        this.Q = interfaceC0216Cb1;
        this.R = j;
        this.S = i;
        this.T = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        int i = this.O;
        TO to = (TO) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                int h = LU2.h(this.S | 1);
                MJ2.a(this.P, h, this.T, this.R, to, (InterfaceC0216Cb1) this.Q);
                return C0589Fq2.a;
            case 1:
                int h2 = LU2.h(this.S | 1);
                InterfaceC0216Cb1 interfaceC0216Cb1 = (InterfaceC0216Cb1) this.Q;
                AbstractC5833mT2.k(this.P, h2, this.T, this.R, to, interfaceC0216Cb1);
                return C0589Fq2.a;
            default:
                int h3 = LU2.h(this.S | 1);
                AbstractC5106jZ2.c((C1854Rv0) this.Q, this.R, this.P, to, h3, this.T);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JY(C1854Rv0 c1854Rv0, long j, float f, int i, int i2) {
        super(2);
        this.Q = c1854Rv0;
        this.R = j;
        this.P = f;
        this.S = i;
        this.T = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JY(InterfaceC0216Cb1 interfaceC0216Cb1, float f, long j, int i, int i2) {
        super(2);
        this.Q = interfaceC0216Cb1;
        this.P = f;
        this.R = j;
        this.S = i;
        this.T = i2;
    }
}
