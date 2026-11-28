package defpackage;

/* loaded from: classes.dex */
public final class NJ extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C4493h71 R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NJ(C4493h71 c4493h71, String str, CS cs) {
        super(2, cs);
        this.R = c4493h71;
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((NJ) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new NJ(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        for (Object obj2 : this.R.b(this.S, EnumC3991f71.R, 25)) {
            if (AbstractC2396Xa2.m(((C4242g71) obj2).a, ".zip", true)) {
                return obj2;
            }
        }
        return null;
    }
}
