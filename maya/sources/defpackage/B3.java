package defpackage;

/* loaded from: classes.dex */
public final class B3 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ int Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ B3(int i, int i2, boolean z) {
        super(2);
        this.O = i2;
        this.P = z;
        this.Q = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        int i = this.O;
        TO to = (TO) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                AbstractC7074rR2.a(LU2.h(this.Q | 1), to, this.P);
                return C0589Fq2.a;
            case 1:
                FG.e(LU2.h(this.Q | 1), to, this.P);
                return C0589Fq2.a;
            case 2:
                AbstractC5285kH2.c(LU2.h(this.Q | 1), to, this.P);
                return C0589Fq2.a;
            default:
                AbstractC6519pD2.d(LU2.h(this.Q | 1), to, this.P);
                return C0589Fq2.a;
        }
    }
}
