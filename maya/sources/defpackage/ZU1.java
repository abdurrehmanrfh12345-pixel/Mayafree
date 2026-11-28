package defpackage;

/* loaded from: classes.dex */
public final class ZU1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ZU1 zu1 = (ZU1) r((CS) obj2, (C0224Cd1) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        zu1.u(c0589Fq2);
        return c0589Fq2;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [CS, vd2, ZU1] */
    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        ?? abstractC8122vd2 = new AbstractC8122vd2(2, cs);
        abstractC8122vd2.R = obj;
        return abstractC8122vd2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C0224Cd1 c0224Cd1 = (C0224Cd1) this.R;
        c0224Cd1.e(IW1.u, new Integer(0));
        C7259sB1 c7259sB1 = IW1.v;
        Boolean bool = Boolean.FALSE;
        c0224Cd1.e(c7259sB1, bool);
        c0224Cd1.e(IW1.w, new Integer(0));
        c0224Cd1.e(IW1.x, new Long(0L));
        c0224Cd1.e(IW1.y, bool);
        c0224Cd1.e(IW1.z, bool);
        return C0589Fq2.a;
    }
}
