package defpackage;

/* renamed from: qc0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6867qc0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C7116rc0 P;
    public final /* synthetic */ C7616tc0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6867qc0(C7116rc0 c7116rc0, C7616tc0 c7616tc0, int i) {
        super(1);
        this.O = i;
        this.P = c7116rc0;
        this.Q = c7616tc0;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        int i;
        int i2;
        int i3;
        int i4;
        switch (this.O) {
            case 0:
                AbstractC8693xv1 abstractC8693xv1 = (AbstractC8693xv1) obj;
                if (abstractC8693xv1 != null) {
                    this.Q.getClass();
                    i = abstractC8693xv1.m0();
                    i2 = abstractC8693xv1.l0();
                } else {
                    i = 0;
                    i2 = 0;
                }
                C7454sy0 c7454sy0 = new C7454sy0(C7454sy0.a(i, i2));
                C7116rc0 c7116rc0 = this.P;
                c7116rc0.h = c7454sy0;
                c7116rc0.e = abstractC8693xv1;
                return C0589Fq2.a;
            default:
                AbstractC8693xv1 abstractC8693xv12 = (AbstractC8693xv1) obj;
                if (abstractC8693xv12 != null) {
                    this.Q.getClass();
                    i3 = abstractC8693xv12.m0();
                    i4 = abstractC8693xv12.l0();
                } else {
                    i3 = 0;
                    i4 = 0;
                }
                C7454sy0 c7454sy02 = new C7454sy0(C7454sy0.a(i3, i4));
                C7116rc0 c7116rc02 = this.P;
                c7116rc02.i = c7454sy02;
                c7116rc02.g = abstractC8693xv12;
                return C0589Fq2.a;
        }
    }
}
