package defpackage;

/* renamed from: o3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6226o3 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC0439Ef0 P;
    public final /* synthetic */ InterfaceC0543Ff0 Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C6226o3(InterfaceC0439Ef0 interfaceC0439Ef0, AbstractC5016jD0 abstractC5016jD0, int i, int i2) {
        super(2);
        this.O = i2;
        this.P = interfaceC0439Ef0;
        this.Q = (InterfaceC0543Ff0) abstractC5016jD0;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        int i = this.O;
        TO to = (TO) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                int h = LU2.h(this.R | 1);
                AbstractC5325kR2.b(this.P, (CR1) this.Q, to, h);
                return C0589Fq2.a;
            case 1:
                int h2 = LU2.h(this.R | 1);
                AbstractC8848yX2.a(this.P, (SC) this.Q, to, h2);
                return C0589Fq2.a;
            case 2:
                int h3 = LU2.h(this.R | 1);
                SG0.a(this.P, (P2) this.Q, to, h3);
                return C0589Fq2.a;
            default:
                int h4 = LU2.h(this.R | 1);
                WR0.e(this.P, (P2) this.Q, to, h4);
                return C0589Fq2.a;
        }
    }
}
