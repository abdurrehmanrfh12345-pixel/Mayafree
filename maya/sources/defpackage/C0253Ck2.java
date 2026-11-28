package defpackage;

/* renamed from: Ck2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0253Ck2 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C8575xS P;
    public final /* synthetic */ C8900yk2 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0253Ck2(C8575xS c8575xS, C8900yk2 c8900yk2, int i) {
        super(0);
        this.O = i;
        this.P = c8575xS;
        this.Q = c8900yk2;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                this.Q.f();
                X03.a(this.P);
                return C0589Fq2.a;
            case 1:
                this.Q.d(false);
                X03.a(this.P);
                return C0589Fq2.a;
            case 2:
                this.Q.n();
                X03.a(this.P);
                return C0589Fq2.a;
            default:
                this.Q.o();
                X03.a(this.P);
                return C0589Fq2.a;
        }
    }
}
