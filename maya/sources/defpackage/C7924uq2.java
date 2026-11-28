package defpackage;

/* renamed from: uq2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7924uq2 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C3233c6 P;
    public final /* synthetic */ InterfaceC0439Ef0 Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7924uq2(C3233c6 c3233c6, C8758yB0 c8758yB0, int i, int i2) {
        super(2);
        this.O = i2;
        this.P = c3233c6;
        this.Q = c8758yB0;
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
                AbstractC9070zQ2.a(this.P, (C8758yB0) this.Q, to, h);
                return C0589Fq2.a;
            default:
                int h2 = LU2.h(this.R | 1);
                AbstractC9070zQ2.a(this.P, (C8758yB0) this.Q, to, h2);
                return C0589Fq2.a;
        }
    }
}
