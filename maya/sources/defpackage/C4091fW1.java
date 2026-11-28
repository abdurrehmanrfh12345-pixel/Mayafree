package defpackage;

/* renamed from: fW1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4091fW1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ boolean S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4091fW1(boolean z, CS cs) {
        super(2, cs);
        this.S = z;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C4091fW1 c4091fW1 = (C4091fW1) r((CS) obj2, (C0224Cd1) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c4091fW1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C4091fW1 c4091fW1 = new C4091fW1(this.S, cs);
        c4091fW1.R = obj;
        return c4091fW1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        ((C0224Cd1) this.R).e(IW1.p0, Boolean.valueOf(this.S));
        return C0589Fq2.a;
    }
}
