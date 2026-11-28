package defpackage;

/* renamed from: Mz1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1351Mz1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1351Mz1) r((CS) obj2, (C3299cM1) obj)).u(C0589Fq2.a);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [CS, vd2, Mz1] */
    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        ?? abstractC8122vd2 = new AbstractC8122vd2(2, cs);
        abstractC8122vd2.R = obj;
        return abstractC8122vd2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        boolean z;
        LX2.c(obj);
        C3299cM1 c3299cM1 = (C3299cM1) this.R;
        if (c3299cM1 != null) {
            EnumC3550dM1 enumC3550dM1 = EnumC3550dM1.S;
            EnumC3550dM1 enumC3550dM12 = c3299cM1.h;
            if (enumC3550dM12 == enumC3550dM1 || enumC3550dM12 == EnumC3550dM1.P) {
                z = true;
                return Boolean.valueOf(z);
            }
        }
        z = false;
        return Boolean.valueOf(z);
    }
}
