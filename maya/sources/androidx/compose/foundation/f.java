package androidx.compose.foundation;

import defpackage.AbstractC5016jD0;
import defpackage.C3816eQ1;
import defpackage.EnumC2135Un1;
import defpackage.GV;
import defpackage.HY2;
import defpackage.InterfaceC0216Cb1;
import defpackage.InterfaceC1063Kf0;
import defpackage.TO;

/* loaded from: classes.dex */
public final class f extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ C3816eQ1 O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ GV Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ boolean S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(C3816eQ1 c3816eQ1, boolean z, GV gv, boolean z2, boolean z3) {
        super(3);
        this.O = c3816eQ1;
        this.P = z;
        this.Q = gv;
        this.R = z2;
        this.S = z3;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        TO to = (TO) obj2;
        ((Number) obj3).intValue();
        to.b0(1478351300);
        C3816eQ1 c3816eQ1 = this.O;
        boolean z = this.P;
        GV gv = this.Q;
        boolean z2 = this.R;
        boolean z3 = this.S;
        InterfaceC0216Cb1 k = HY2.c(new ScrollSemanticsElement(c3816eQ1, z, gv, z2, z3), c3816eQ1, z3 ? EnumC2135Un1.N : EnumC2135Un1.O, z2, z, gv, c3816eQ1.c, to).k(new ScrollingLayoutElement(this.O, this.P, this.S));
        to.r(false);
        return k;
    }
}
