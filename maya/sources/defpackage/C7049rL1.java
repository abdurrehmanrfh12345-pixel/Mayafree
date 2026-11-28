package defpackage;

/* renamed from: rL1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7049rL1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ C7299sL1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7049rL1(C7299sL1 c7299sL1, CS cs) {
        super(2, cs);
        this.S = c7299sL1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7049rL1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C7049rL1 c7049rL1 = new C7049rL1(this.S, cs);
        c7049rL1.R = obj;
        return c7049rL1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        return KX2.d((InterfaceC7329sT) this.R, null, 0, new C6800qL1(this.S, null), 3);
    }
}
