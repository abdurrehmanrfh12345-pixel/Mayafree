package defpackage;

/* renamed from: oc0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6367oc0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C2199Vd1 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6367oc0(int i, C2199Vd1 c2199Vd1) {
        super(1);
        this.O = i;
        this.P = c2199Vd1;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                C2199Vd1 c2199Vd1 = this.P;
                int i = c2199Vd1.P;
                if (i > 0) {
                    Object[] objArr = c2199Vd1.N;
                    int i2 = 0;
                    do {
                        ((J61) objArr[i2]).d();
                        i2++;
                    } while (i2 < i);
                }
                return C0589Fq2.a;
            default:
                this.P.c((InterfaceC0008Ab1) obj);
                return Boolean.TRUE;
        }
    }
}
