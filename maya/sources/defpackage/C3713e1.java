package defpackage;

/* renamed from: e1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3713e1 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC0439Ef0 P;
    public final /* synthetic */ InterfaceC0216Cb1 Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3713e1(InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, int i, int i2) {
        super(2);
        this.O = i2;
        this.P = interfaceC0439Ef0;
        this.Q = interfaceC0216Cb1;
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
                KQ2.a((YT0) this.P, this.Q, to, h);
                return C0589Fq2.a;
            case 1:
                int h2 = LU2.h(this.R | 1);
                C6035nH2.a((GU0) this.P, this.Q, to, h2);
                return C0589Fq2.a;
            default:
                AbstractC0151Bl0.f(this.P, this.Q, to, LU2.h(this.R | 1));
                return C0589Fq2.a;
        }
    }
}
