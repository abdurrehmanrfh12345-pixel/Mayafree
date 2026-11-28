package defpackage;

/* renamed from: pL1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6550pL1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ C7299sL1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6550pL1(C7299sL1 c7299sL1, CS cs) {
        super(2, cs);
        this.S = c7299sL1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6550pL1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C6550pL1 c6550pL1 = new C6550pL1(this.S, cs);
        c6550pL1.R = obj;
        return c6550pL1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.R;
        C7299sL1 c7299sL1 = this.S;
        KX2.d(interfaceC7329sT, null, 0, new C5800mL1(c7299sL1, null), 3);
        KX2.d(interfaceC7329sT, null, 0, new C6050nL1(c7299sL1, null), 3);
        return KX2.d(interfaceC7329sT, null, 0, new C6300oL1(c7299sL1, null), 3);
    }
}
