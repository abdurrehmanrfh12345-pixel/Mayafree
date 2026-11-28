package defpackage;

/* renamed from: nV1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6090nV1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C6090nV1 c6090nV1 = (C6090nV1) r((CS) obj2, (C0224Cd1) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c6090nV1.u(c0589Fq2);
        return c0589Fq2;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [CS, vd2, nV1] */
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
        C7259sB1 c7259sB1 = IW1.C;
        Boolean bool = Boolean.TRUE;
        c0224Cd1.e(c7259sB1, bool);
        c0224Cd1.e(IW1.H, bool);
        c0224Cd1.e(IW1.F, Boolean.FALSE);
        c0224Cd1.e(IW1.D, bool);
        return C0589Fq2.a;
    }
}
