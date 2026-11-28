package defpackage;

import java.util.Set;

/* renamed from: Re0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1786Re0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1786Re0) r((CS) obj2, (EnumC2336Wl2) obj)).u(C0589Fq2.a);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [CS, vd2, Re0] */
    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        ?? abstractC8122vd2 = new AbstractC8122vd2(2, cs);
        abstractC8122vd2.R = obj;
        return abstractC8122vd2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        EnumC2336Wl2 enumC2336Wl2 = (EnumC2336Wl2) this.R;
        Set set = AbstractC1508Om2.a;
        return Boolean.valueOf(!AbstractC1508Om2.a(enumC2336Wl2, EnumC8263wC1.P));
    }
}
