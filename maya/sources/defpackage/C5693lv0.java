package defpackage;

/* renamed from: lv0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5693lv0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ HB1 R;
    public final /* synthetic */ String S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5693lv0(HB1 hb1, String str, String str2, CS cs) {
        super(2, cs);
        this.R = hb1;
        this.S = str;
        this.T = str2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5693lv0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5693lv0(this.R, this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C5744m71 c5744m71 = C2586Yw0.a;
        return C2586Yw0.f(this.R.a, this.S, this.T, true);
    }
}
