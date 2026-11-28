package defpackage;

/* renamed from: uV1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7839uV1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C7839uV1 c7839uV1 = (C7839uV1) r((CS) obj2, (C0224Cd1) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c7839uV1.u(c0589Fq2);
        return c0589Fq2;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [CS, uV1, vd2] */
    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        ?? abstractC8122vd2 = new AbstractC8122vd2(2, cs);
        abstractC8122vd2.R = obj;
        return abstractC8122vd2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        ((C0224Cd1) this.R).e(IW1.x, new Long(System.currentTimeMillis()));
        return C0589Fq2.a;
    }
}
