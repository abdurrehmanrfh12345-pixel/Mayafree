package defpackage;

/* renamed from: eW1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3840eW1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3840eW1(int i, CS cs) {
        super(2, cs);
        this.S = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C3840eW1 c3840eW1 = (C3840eW1) r((CS) obj2, (C0224Cd1) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c3840eW1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C3840eW1 c3840eW1 = new C3840eW1(this.S, cs);
        c3840eW1.R = obj;
        return c3840eW1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        ((C0224Cd1) this.R).e(IW1.o0, new Integer(BU2.l(this.S, 50, 150)));
        return C0589Fq2.a;
    }
}
