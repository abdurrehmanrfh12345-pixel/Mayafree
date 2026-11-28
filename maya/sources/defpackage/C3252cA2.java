package defpackage;

/* renamed from: cA2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3252cA2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C4506hA2 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3252cA2(C4506hA2 c4506hA2, CS cs) {
        super(2, cs);
        this.R = c4506hA2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3252cA2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3252cA2(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        return this.R.d.a(System.currentTimeMillis());
    }
}
