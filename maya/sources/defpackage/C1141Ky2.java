package defpackage;

/* renamed from: Ky2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1141Ky2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C2076Ty2 R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1141Ky2(C2076Ty2 c2076Ty2, String str, CS cs) {
        super(2, cs);
        this.R = c2076Ty2;
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1141Ky2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1141Ky2(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        return Boolean.valueOf(this.R.e.d(this.S));
    }
}
