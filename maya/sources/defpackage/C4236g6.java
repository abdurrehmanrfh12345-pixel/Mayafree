package defpackage;

/* renamed from: g6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4236g6 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ IW1 P;
    public final /* synthetic */ C3233c6 Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ InterfaceC0439Ef0 S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C4236g6(IW1 iw1, C3233c6 c3233c6, int i, AbstractC5016jD0 abstractC5016jD0, int i2, int i3) {
        super(2);
        this.O = i3;
        this.P = iw1;
        this.Q = c3233c6;
        this.R = i;
        this.S = (InterfaceC0439Ef0) abstractC5016jD0;
        this.T = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.T | 1);
                C3233c6 c3233c6 = this.Q;
                C8758yB0 c8758yB0 = (C8758yB0) this.S;
                AbstractC8824yR2.a(this.P, c3233c6, this.R, c8758yB0, (TO) obj, h);
                return C0589Fq2.a;
            case 1:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.T | 1);
                C3233c6 c3233c62 = this.Q;
                C8758yB0 c8758yB02 = (C8758yB0) this.S;
                AbstractC5579lS2.a(this.P, c3233c62, this.R, c8758yB02, (TO) obj, h2);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h3 = LU2.h(this.T | 1);
                int i = this.R;
                C8758yB0 c8758yB03 = (C8758yB0) this.S;
                FU2.c(this.P, this.Q, i, c8758yB03, (TO) obj, h3);
                return C0589Fq2.a;
        }
    }
}
