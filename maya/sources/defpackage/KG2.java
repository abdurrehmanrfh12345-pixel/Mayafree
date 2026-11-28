package defpackage;

/* loaded from: classes.dex */
public final class KG2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KG2(String str, CS cs) {
        super(2, cs);
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((KG2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        KG2 kg2 = new KG2(this.S, cs);
        kg2.R = obj;
        return kg2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        try {
            rk1 = LG2.a(this.S);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return rk1 instanceof RK1 ? H30.N : rk1;
    }
}
