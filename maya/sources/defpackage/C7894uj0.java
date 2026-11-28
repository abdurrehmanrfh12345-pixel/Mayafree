package defpackage;

/* renamed from: uj0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7894uj0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC0543Ff0 P;
    public final /* synthetic */ InterfaceC0543Ff0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7894uj0(InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0543Ff0 interfaceC0543Ff02, int i) {
        super(1);
        this.O = i;
        this.P = interfaceC0543Ff0;
        this.Q = interfaceC0543Ff02;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        int i;
        switch (this.O) {
            case 0:
                Z42 z42 = (Z42) obj;
                synchronized (AbstractC2731a52.b) {
                    i = AbstractC2731a52.d;
                    AbstractC2731a52.d = i + 1;
                }
                return new C1263Md1(i, z42, this.P, this.Q);
            case 1:
                this.P.l(obj);
                this.Q.l(obj);
                return C0589Fq2.a;
            default:
                this.P.l(obj);
                this.Q.l(obj);
                return C0589Fq2.a;
        }
    }
}
