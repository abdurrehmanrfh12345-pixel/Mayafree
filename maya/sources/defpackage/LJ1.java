package defpackage;

/* loaded from: classes.dex */
public final class LJ1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ MJ1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LJ1(MJ1 mj1, CS cs) {
        super(2, cs);
        this.R = mj1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((LJ1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new LJ1(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        return this.R.a.h();
    }
}
