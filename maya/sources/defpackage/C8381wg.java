package defpackage;

/* renamed from: wg, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8381wg extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O = 0;
    public final /* synthetic */ String P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ InterfaceC0216Cb1 R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ int T;
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8381wg(InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0216Cb1 interfaceC0216Cb1, String str, InterfaceC0439Ef0 interfaceC0439Ef0, boolean z, int i, int i2) {
        super(2);
        this.V = interfaceC0543Ff0;
        this.R = interfaceC0216Cb1;
        this.P = str;
        this.Q = interfaceC0439Ef0;
        this.S = z;
        this.T = i;
        this.U = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.T | 1);
                InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) this.Q;
                boolean z = this.S;
                FT2.a((InterfaceC0543Ff0) this.V, this.R, this.P, interfaceC0439Ef0, z, (TO) obj, h, this.U);
                return C0589Fq2.a;
            case 1:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.T | 1);
                C1854Rv0 c1854Rv0 = (C1854Rv0) this.V;
                boolean z2 = this.S;
                AbstractC5833mT2.q(this.P, (InterfaceC0439Ef0) this.Q, this.R, c1854Rv0, z2, (TO) obj, h2, this.U);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h3 = LU2.h(this.T | 1);
                boolean z3 = this.S;
                C8499x9.d(this.P, (InterfaceC0543Ff0) this.V, (String) this.Q, this.R, z3, (TO) obj, h3, this.U);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8381wg(String str, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, C1854Rv0 c1854Rv0, boolean z, int i, int i2) {
        super(2);
        this.P = str;
        this.Q = interfaceC0439Ef0;
        this.R = interfaceC0216Cb1;
        this.V = c1854Rv0;
        this.S = z;
        this.T = i;
        this.U = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8381wg(String str, InterfaceC0543Ff0 interfaceC0543Ff0, String str2, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z, int i, int i2) {
        super(2);
        this.P = str;
        this.V = interfaceC0543Ff0;
        this.Q = str2;
        this.R = interfaceC0216Cb1;
        this.S = z;
        this.T = i;
        this.U = i2;
    }
}
