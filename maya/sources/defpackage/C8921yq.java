package defpackage;

/* renamed from: yq, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8921yq extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C0066Aq R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8921yq(C0066Aq c0066Aq, String str, CS cs) {
        super(2, cs);
        this.R = c0066Aq;
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8921yq) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8921yq(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        byte[] b;
        LX2.c(obj);
        b = this.R.e.b(1024, 1024, 0, this.S);
        if (b == null) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(UG.W(this.R.a, this.S, b, null) != null);
    }
}
