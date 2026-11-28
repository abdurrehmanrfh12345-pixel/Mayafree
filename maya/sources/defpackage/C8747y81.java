package defpackage;

/* renamed from: y81, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8747y81 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ G81 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8747y81(G81 g81, CS cs) {
        super(2, cs);
        this.R = g81;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8747y81) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8747y81(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C3494d81 c3494d81 = C3494d81.a;
        G81 g81 = this.R;
        return C3494d81.b(G81.b(this.R).size(), g81.a, ((Boolean) g81.j.a()).booleanValue(), true);
    }
}
