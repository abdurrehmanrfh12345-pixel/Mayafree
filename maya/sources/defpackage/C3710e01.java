package defpackage;

/* renamed from: e01, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3710e01 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3710e01) r((CS) obj2, (EnumC5732m41) obj)).u(C0589Fq2.a);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [CS, vd2, e01] */
    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        ?? abstractC8122vd2 = new AbstractC8122vd2(2, cs);
        abstractC8122vd2.R = obj;
        return abstractC8122vd2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        EnumC5732m41 enumC5732m41 = (EnumC5732m41) this.R;
        return Boolean.valueOf(enumC5732m41 == EnumC5732m41.P || enumC5732m41 == EnumC5732m41.Q);
    }
}
