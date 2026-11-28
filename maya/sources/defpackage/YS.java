package defpackage;

/* loaded from: classes.dex */
public final class YS extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C8900yk2 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ YS(C8900yk2 c8900yk2, int i) {
        super(0);
        this.O = i;
        this.P = c8900yk2;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                this.P.n();
                return Boolean.TRUE;
            case 1:
                this.P.h(true);
                return Boolean.TRUE;
            case 2:
                this.P.d(true);
                return Boolean.TRUE;
            case 3:
                this.P.f();
                return Boolean.TRUE;
            case 4:
                C8900yk2 c8900yk2 = this.P;
                c8900yk2.d(true);
                c8900yk2.m();
                return C0589Fq2.a;
            case 5:
                C8900yk2 c8900yk22 = this.P;
                c8900yk22.f();
                c8900yk22.m();
                return C0589Fq2.a;
            case 6:
                C8900yk2 c8900yk23 = this.P;
                c8900yk23.n();
                c8900yk23.m();
                return C0589Fq2.a;
            default:
                this.P.o();
                return C0589Fq2.a;
        }
    }
}
