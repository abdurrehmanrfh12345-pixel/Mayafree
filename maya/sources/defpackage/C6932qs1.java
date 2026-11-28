package defpackage;

/* renamed from: qs1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6932qs1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C1631Pr1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6932qs1(C1631Pr1 c1631Pr1, CS cs) {
        super(2, cs);
        this.R = c1631Pr1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C6932qs1 c6932qs1 = (C6932qs1) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c6932qs1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6932qs1(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        this.R.E();
        return C0589Fq2.a;
    }
}
