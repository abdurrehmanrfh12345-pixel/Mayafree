package defpackage;

/* renamed from: tV1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7589tV1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C7589tV1 c7589tV1 = (C7589tV1) r((CS) obj2, (C0224Cd1) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c7589tV1.u(c0589Fq2);
        return c0589Fq2;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [CS, vd2, tV1] */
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
        c0224Cd1.e(IW1.v, Boolean.TRUE);
        c0224Cd1.e(IW1.x, new Long(System.currentTimeMillis()));
        c0224Cd1.e(IW1.w, new Integer(1));
        c0224Cd1.e(IW1.u, new Integer(0));
        return C0589Fq2.a;
    }
}
