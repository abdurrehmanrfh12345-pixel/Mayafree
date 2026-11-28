package defpackage;

/* loaded from: classes.dex */
public final class L40 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ long P;
    public final /* synthetic */ InterfaceC0439Ef0 Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ L40(int i, int i2, long j, InterfaceC0439Ef0 interfaceC0439Ef0) {
        super(2);
        this.O = i2;
        this.P = j;
        this.Q = interfaceC0439Ef0;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        int i = this.O;
        TO to = (TO) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                SO2.a(this.P, (C6819qQ0) this.Q, to, LU2.h(this.R | 1));
                return C0589Fq2.a;
            case 1:
                int h = LU2.h(this.R | 1);
                AbstractC4839iV0.e(this.P, (YT0) this.Q, to, h);
                return C0589Fq2.a;
            case 2:
                FU2.b(this.P, this.Q, to, LU2.h(this.R | 1));
                return C0589Fq2.a;
            case 3:
                FU2.h(this.P, this.Q, to, LU2.h(this.R | 1));
                return C0589Fq2.a;
            case 4:
                FU2.h(this.P, this.Q, to, LU2.h(this.R | 1));
                return C0589Fq2.a;
            default:
                FU2.h(this.P, this.Q, to, LU2.h(this.R | 1));
                return C0589Fq2.a;
        }
    }
}
