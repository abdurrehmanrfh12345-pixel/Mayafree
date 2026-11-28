package defpackage;

/* renamed from: zO0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9060zO0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C9060zO0) r((CS) obj2, (C3306cO0) obj)).u(C0589Fq2.a);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [CS, vd2, zO0] */
    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        ?? abstractC8122vd2 = new AbstractC8122vd2(2, cs);
        abstractC8122vd2.R = obj;
        return abstractC8122vd2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C3306cO0 c3306cO0 = (C3306cO0) this.R;
        return Boolean.valueOf(c3306cO0 != null && c3306cO0.c());
    }
}
