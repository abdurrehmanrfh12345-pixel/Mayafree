package defpackage;

/* renamed from: wG, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8277wG extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ InterfaceC0216Cb1 P;
    public final /* synthetic */ C1854Rv0 Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ InterfaceC0439Ef0 T;
    public final /* synthetic */ int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8277wG(InterfaceC0216Cb1 interfaceC0216Cb1, C1854Rv0 c1854Rv0, String str, boolean z, InterfaceC0439Ef0 interfaceC0439Ef0, int i) {
        super(2);
        this.P = interfaceC0216Cb1;
        this.Q = c1854Rv0;
        this.R = str;
        this.S = z;
        this.T = interfaceC0439Ef0;
        this.U = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.U | 1);
                C1854Rv0 c1854Rv0 = this.Q;
                boolean z = this.S;
                String str = this.R;
                FG.b(h, (TO) obj, this.T, c1854Rv0, this.P, str, z);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.U | 1);
                boolean z2 = this.S;
                J03.c(h2, (TO) obj, this.T, this.Q, this.P, this.R, z2);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8277wG(String str, C1854Rv0 c1854Rv0, boolean z, InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0439Ef0 interfaceC0439Ef0, int i) {
        super(2);
        this.R = str;
        this.Q = c1854Rv0;
        this.S = z;
        this.P = interfaceC0216Cb1;
        this.T = interfaceC0439Ef0;
        this.U = i;
    }
}
