package defpackage;

/* loaded from: classes.dex */
public final class G80 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC0439Ef0 P;
    public final /* synthetic */ InterfaceC0439Ef0 Q;
    public final /* synthetic */ InterfaceC0543Ff0 R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G80(C6585pU0 c6585pU0, GU0 gu0, InterfaceC0439Ef0 interfaceC0439Ef0, int i) {
        super(2);
        this.O = 3;
        this.R = c6585pU0;
        this.P = gu0;
        this.Q = interfaceC0439Ef0;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        int i = this.O;
        TO to = (TO) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                HP2.b((C8584xU0) this.P, (KU0) this.Q, this.R, to, LU2.h(this.S | 1));
                return C0589Fq2.a;
            case 1:
                HP2.b((C8584xU0) this.P, (KU0) this.Q, this.R, to, LU2.h(this.S | 1));
                return C0589Fq2.a;
            case 2:
                HP2.b((C8584xU0) this.P, (KU0) this.Q, this.R, to, LU2.h(this.S | 1));
                return C0589Fq2.a;
            default:
                AbstractC7574tR2.a((C6585pU0) this.R, (GU0) this.P, this.Q, to, LU2.h(this.S | 1));
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ G80(C8584xU0 c8584xU0, KU0 ku0, InterfaceC0543Ff0 interfaceC0543Ff0, int i, int i2) {
        super(2);
        this.O = i2;
        this.P = c8584xU0;
        this.Q = ku0;
        this.R = interfaceC0543Ff0;
        this.S = i;
    }
}
