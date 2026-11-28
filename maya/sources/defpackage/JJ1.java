package defpackage;

/* loaded from: classes.dex */
public final class JJ1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ MJ1 R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JJ1(MJ1 mj1, String str, CS cs) {
        super(2, cs);
        this.R = mj1;
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((JJ1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new JJ1(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        return Boolean.valueOf(this.R.a.d(this.S));
    }
}
