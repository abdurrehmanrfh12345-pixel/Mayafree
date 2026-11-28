package defpackage;

/* renamed from: Pe0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1578Pe0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1578Pe0) r((CS) obj2, (EnumC4787iI0) obj)).u(C0589Fq2.a);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [CS, vd2, Pe0] */
    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        ?? abstractC8122vd2 = new AbstractC8122vd2(2, cs);
        abstractC8122vd2.R = obj;
        return abstractC8122vd2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        return Boolean.valueOf(((EnumC4787iI0) this.R) != EnumC4787iI0.N);
    }
}
