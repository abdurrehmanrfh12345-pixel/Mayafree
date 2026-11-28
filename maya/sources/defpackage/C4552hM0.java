package defpackage;

/* renamed from: hM0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4552hM0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ C0329Dd2 S;
    public final /* synthetic */ InterfaceC2640Zj2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4552hM0(C0329Dd2 c0329Dd2, InterfaceC2640Zj2 interfaceC2640Zj2, CS cs) {
        super(2, cs);
        this.S = c0329Dd2;
        this.T = interfaceC2640Zj2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4552hM0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C4552hM0 c4552hM0 = new C4552hM0(this.S, this.T, cs);
        c4552hM0.R = obj;
        return c4552hM0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.R;
        C0329Dd2 c0329Dd2 = this.S;
        InterfaceC2640Zj2 interfaceC2640Zj2 = this.T;
        KX2.d(interfaceC7329sT, null, 4, new C4050fM0(c0329Dd2, interfaceC2640Zj2, null), 1);
        return KX2.d(interfaceC7329sT, null, 4, new C4301gM0(c0329Dd2, interfaceC2640Zj2, null), 1);
    }
}
