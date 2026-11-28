package defpackage;

/* loaded from: classes.dex */
public final class M00 extends AbstractC8122vd2 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ M00(int i, int i2, CS cs) {
        super(i, cs);
        this.R = i2;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.R) {
            case 0:
                long j = ((C7891ui1) obj2).a;
                M00 m00 = new M00(3, 0, (CS) obj3);
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                m00.u(c0589Fq2);
                return c0589Fq2;
            case 1:
                ((Number) obj2).floatValue();
                M00 m002 = new M00(3, 1, (CS) obj3);
                C0589Fq2 c0589Fq22 = C0589Fq2.a;
                m002.u(c0589Fq22);
                return c0589Fq22;
            case 2:
                ((Number) obj2).longValue();
                new M00(3, 2, (CS) obj3).u(C0589Fq2.a);
                return Boolean.FALSE;
            default:
                long j2 = ((C7891ui1) obj2).a;
                M00 m003 = new M00(3, 3, (CS) obj3);
                C0589Fq2 c0589Fq23 = C0589Fq2.a;
                m003.u(c0589Fq23);
                return c0589Fq23;
        }
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        switch (this.R) {
            case 0:
                LX2.c(obj);
                return C0589Fq2.a;
            case 1:
                LX2.c(obj);
                return C0589Fq2.a;
            case 2:
                LX2.c(obj);
                return Boolean.FALSE;
            default:
                LX2.c(obj);
                return C0589Fq2.a;
        }
    }
}
