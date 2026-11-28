package defpackage;

/* renamed from: hc0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C4616hc0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ int R;

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4616hc0) r((CS) obj2, Integer.valueOf(((Number) obj).intValue()))).u(C0589Fq2.a);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [CS, hc0, vd2] */
    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        ?? abstractC8122vd2 = new AbstractC8122vd2(2, cs);
        abstractC8122vd2.R = ((Number) obj).intValue();
        return abstractC8122vd2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        return Boolean.valueOf(this.R > 0);
    }
}
