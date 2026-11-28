package defpackage;

import java.util.List;

/* renamed from: z01, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8964z01 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C5251k90 R;
    public final /* synthetic */ List S;
    public final /* synthetic */ String T;
    public final /* synthetic */ C2035To1 U;
    public final /* synthetic */ C8610xa2 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8964z01(C5251k90 c5251k90, List list, String str, C2035To1 c2035To1, C8610xa2 c8610xa2, CS cs) {
        super(2, cs);
        this.R = c5251k90;
        this.S = list;
        this.T = str;
        this.U = c2035To1;
        this.V = c8610xa2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8964z01) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8964z01(this.R, this.S, this.T, this.U, this.V, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        return Boolean.valueOf(this.R.i("front", this.S, this.T, this.U, this.V.a));
    }
}
