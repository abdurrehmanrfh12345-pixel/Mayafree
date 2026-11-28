package defpackage;

/* renamed from: bx0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3196bx0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ float R;

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3196bx0) r((CS) obj2, Float.valueOf(((Number) obj).floatValue()))).u(C0589Fq2.a);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [CS, vd2, bx0] */
    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        ?? abstractC8122vd2 = new AbstractC8122vd2(2, cs);
        abstractC8122vd2.R = ((Number) obj).floatValue();
        return abstractC8122vd2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        return Boolean.valueOf(this.R > 0.0f);
    }
}
