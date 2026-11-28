package defpackage;

/* renamed from: ua1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7859ua1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C9109za1 R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7859ua1(C9109za1 c9109za1, String str, CS cs) {
        super(2, cs);
        this.R = c9109za1;
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7859ua1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7859ua1(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        DC1 dc1 = this.R.f;
        if (dc1 != null) {
            return dc1.d(this.S);
        }
        return null;
    }
}
