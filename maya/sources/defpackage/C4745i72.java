package defpackage;

/* renamed from: i72, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4745i72 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C3354ca0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4745i72(C3354ca0 c3354ca0, CS cs) {
        super(2, cs);
        this.R = c3354ca0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4745i72) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4745i72(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        return this.R.a();
    }
}
