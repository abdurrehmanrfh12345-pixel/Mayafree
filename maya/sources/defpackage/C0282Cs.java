package defpackage;

/* renamed from: Cs, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0282Cs extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ JK R;
    public final /* synthetic */ C5105jZ1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0282Cs(JK jk, C5105jZ1 c5105jZ1, CS cs) {
        super(2, cs);
        this.R = jk;
        this.S = c5105jZ1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0282Cs) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0282Cs(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        for (Object obj2 : this.R.k()) {
            if (TX2.b(((FI) obj2).a, this.S.a)) {
                return obj2;
            }
        }
        return null;
    }
}
