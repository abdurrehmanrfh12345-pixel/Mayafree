package defpackage;

/* renamed from: ru, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7187ru extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C0082Au R;
    public final /* synthetic */ InterfaceC0439Ef0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7187ru(C0082Au c0082Au, InterfaceC0439Ef0 interfaceC0439Ef0, CS cs) {
        super(2, cs);
        this.R = c0082Au;
        this.S = interfaceC0439Ef0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7187ru) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7187ru(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        boolean d = AbstractC5815mP0.d(this.R.d);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (!d) {
            return c0589Fq2;
        }
        this.S.a();
        return c0589Fq2;
    }
}
