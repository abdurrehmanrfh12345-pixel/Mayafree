package defpackage;

/* loaded from: classes.dex */
public final class BG extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O = 0;
    public final /* synthetic */ float P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BG(float f, InterfaceC0216Cb1 interfaceC0216Cb1, int i, int i2) {
        super(2);
        this.P = f;
        this.S = interfaceC0216Cb1;
        this.Q = i;
        this.R = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        int i = this.O;
        TO to = (TO) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                FG.g(this.P, (InterfaceC0216Cb1) this.S, to, LU2.h(this.Q | 1), this.R);
                return C0589Fq2.a;
            default:
                int h = LU2.h(this.Q | 1);
                G03.c((YP) this.S, this.P, to, h, this.R);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BG(YP yp, float f, int i, int i2) {
        super(2);
        this.S = yp;
        this.P = f;
        this.Q = i;
        this.R = i2;
    }
}
