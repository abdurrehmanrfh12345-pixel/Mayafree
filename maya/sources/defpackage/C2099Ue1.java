package defpackage;

/* renamed from: Ue1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2099Ue1 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC3053bN1 P;
    public final /* synthetic */ InterfaceC0959Jf0 Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2099Ue1(C3554dN1 c3554dN1, C5802mM c5802mM, int i, int i2) {
        super(2);
        this.O = i2;
        this.P = c3554dN1;
        this.Q = c5802mM;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
                    to.V();
                } else {
                    SJ2.b((C3554dN1) this.P, (C5802mM) this.Q, to, ((this.R >> 3) & 112) | 8);
                }
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h = LU2.h(this.R | 1);
                SJ2.b((C3554dN1) this.P, (C5802mM) this.Q, (TO) obj, h);
                return C0589Fq2.a;
        }
    }
}
