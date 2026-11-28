package defpackage;

/* loaded from: classes.dex */
public final class E4 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ InterfaceC0439Ef0 Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ E4(boolean z, InterfaceC0439Ef0 interfaceC0439Ef0, int i, int i2) {
        super(2);
        this.O = i2;
        this.P = z;
        this.Q = interfaceC0439Ef0;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        int i = this.O;
        TO to = (TO) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                AbstractC7074rR2.g(this.P, this.Q, to, LU2.h(this.R | 1));
                return C0589Fq2.a;
            case 1:
                int h = LU2.h(this.R | 1);
                DT2.a(this.P, (YT0) this.Q, to, h);
                return C0589Fq2.a;
            case 2:
                int h2 = LU2.h(this.R | 1);
                DT2.a(this.P, (YT0) this.Q, to, h2);
                return C0589Fq2.a;
            case 3:
                int h3 = LU2.h(this.R | 1);
                L03.j(this.P, (A31) this.Q, to, h3);
                return C0589Fq2.a;
            default:
                int h4 = LU2.h(this.R | 1);
                AbstractC1073Kh2.g(this.P, (XX1) this.Q, to, h4);
                return C0589Fq2.a;
        }
    }
}
