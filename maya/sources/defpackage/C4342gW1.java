package defpackage;

/* renamed from: gW1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4342gW1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4342gW1(int i, CS cs) {
        super(2, cs);
        this.S = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C4342gW1 c4342gW1 = (C4342gW1) r((CS) obj2, (C0224Cd1) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c4342gW1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C4342gW1 c4342gW1 = new C4342gW1(this.S, cs);
        c4342gW1.R = obj;
        return c4342gW1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        ((C0224Cd1) this.R).e(IW1.l0, new Integer(BU2.l(this.S, 120, 300)));
        return C0589Fq2.a;
    }
}
