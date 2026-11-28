package defpackage;

/* renamed from: cQ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3313cQ extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ String P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ InterfaceC0439Ef0 R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3313cQ(String str, boolean z, InterfaceC0439Ef0 interfaceC0439Ef0, int i, int i2) {
        super(2);
        this.O = i2;
        this.P = str;
        this.Q = z;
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
                G03.d(this.P, this.Q, this.R, to, h);
                return C0589Fq2.a;
            case 1:
                int h2 = LU2.h(this.S | 1);
                AbstractC4590hV2.f(this.P, this.Q, this.R, to, h2);
                return C0589Fq2.a;
            case 2:
                int h3 = LU2.h(this.S | 1);
                AbstractC4839iV0.g(this.P, this.Q, (ZT0) this.R, to, h3);
                return C0589Fq2.a;
            case 3:
                int h4 = LU2.h(this.S | 1);
                AbstractC4508hB0.g(this.P, this.Q, this.R, to, h4);
                return C0589Fq2.a;
            case 4:
                int h5 = LU2.h(this.S | 1);
                YO2.c(this.P, this.Q, this.R, to, h5);
                return C0589Fq2.a;
            default:
                int h6 = LU2.h(this.S | 1);
                AbstractC1444Nw2.e(this.P, this.Q, this.R, to, h6);
                return C0589Fq2.a;
        }
    }
}
