package defpackage;

/* renamed from: dd1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3618dd1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C5372kd1 R;
    public final /* synthetic */ String S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3618dd1(C5372kd1 c5372kd1, String str, String str2, CS cs) {
        super(2, cs);
        this.R = c5372kd1;
        this.S = str;
        this.T = str2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C3618dd1 c3618dd1 = (C3618dd1) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c3618dd1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3618dd1(this.R, this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C3455cz1.f.g(this.R.a).a(this.S, "", this.T);
        return C0589Fq2.a;
    }
}
