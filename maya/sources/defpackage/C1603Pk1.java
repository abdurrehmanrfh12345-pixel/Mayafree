package defpackage;

/* renamed from: Pk1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1603Pk1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ C2227Vk1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1603Pk1(C2227Vk1 c2227Vk1, CS cs) {
        super(2, cs);
        this.S = c2227Vk1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1603Pk1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C1603Pk1 c1603Pk1 = new C1603Pk1(this.S, cs);
        c1603Pk1.R = obj;
        return c1603Pk1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        J40 j40;
        LX2.c(obj);
        C2227Vk1 c2227Vk1 = this.S;
        Object a = c2227Vk1.P.a();
        C3665dp1 c3665dp1 = a instanceof C3665dp1 ? (C3665dp1) a : null;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (c3665dp1 != null && (j40 = c3665dp1.a) != null) {
            try {
                ((GA1) c2227Vk1.O).e(j40, c2227Vk1.V);
            } catch (Throwable unused) {
            }
        }
        return c0589Fq2;
    }
}
