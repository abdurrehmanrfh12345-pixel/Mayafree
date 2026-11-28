package defpackage;

/* renamed from: Sz1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1975Sz1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ AbstractC2825aT0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1975Sz1(AbstractC2825aT0 abstractC2825aT0, CS cs) {
        super(2, cs);
        this.S = abstractC2825aT0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1975Sz1) r((CS) obj2, (AbstractC2825aT0) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C1975Sz1 c1975Sz1 = new C1975Sz1(this.S, cs);
        c1975Sz1.R = obj;
        return c1975Sz1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        AbstractC2825aT0 abstractC2825aT0 = (AbstractC2825aT0) this.R;
        return Boolean.valueOf(abstractC2825aT0 != this.S && ((abstractC2825aT0 instanceof YS0) || (abstractC2825aT0 instanceof XS0) || (abstractC2825aT0 instanceof US0) || (abstractC2825aT0 instanceof ZS0)));
    }
}
