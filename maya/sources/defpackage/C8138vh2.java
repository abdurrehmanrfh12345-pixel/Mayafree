package defpackage;

/* renamed from: vh2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8138vh2 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C0341Dg2 P;
    public final /* synthetic */ C6655pl2 Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8138vh2(C0341Dg2 c0341Dg2, C6655pl2 c6655pl2, boolean z, int i, int i2) {
        super(2);
        this.O = i2;
        this.P = c0341Dg2;
        this.Q = c6655pl2;
        this.R = z;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        int i = this.O;
        TO to = (TO) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                int h = LU2.h(this.S | 1);
                AbstractC1073Kh2.k(this.P, this.Q, this.R, to, h);
                return C0589Fq2.a;
            default:
                int h2 = LU2.h(this.S | 1);
                AbstractC1073Kh2.k(this.P, this.Q, this.R, to, h2);
                return C0589Fq2.a;
        }
    }
}
