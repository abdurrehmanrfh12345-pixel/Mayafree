package defpackage;

/* renamed from: Xu1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2475Xu1 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C1854Rv0 P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ InterfaceC0439Ef0 R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2475Xu1(C1854Rv0 c1854Rv0, String str, InterfaceC0439Ef0 interfaceC0439Ef0, int i, int i2) {
        super(2);
        this.O = i2;
        this.P = c1854Rv0;
        this.Q = str;
        this.R = interfaceC0439Ef0;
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
                AbstractC3940ev1.a(this.P, this.Q, this.R, to, h);
                return C0589Fq2.a;
            default:
                int h2 = LU2.h(this.S | 1);
                AbstractC1073Kh2.d(this.P, this.Q, this.R, to, h2);
                return C0589Fq2.a;
        }
    }
}
