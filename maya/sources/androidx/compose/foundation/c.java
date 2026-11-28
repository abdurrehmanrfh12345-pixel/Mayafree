package androidx.compose.foundation;

import defpackage.AbstractC5016jD0;
import defpackage.AbstractC6454oy;
import defpackage.C7121rd1;
import defpackage.C9113zb1;
import defpackage.InterfaceC0091Aw0;
import defpackage.InterfaceC0216Cb1;
import defpackage.InterfaceC0439Ef0;
import defpackage.InterfaceC1063Kf0;
import defpackage.JL1;
import defpackage.OO;
import defpackage.TO;

/* loaded from: classes.dex */
public final class c extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ InterfaceC0091Aw0 O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ JL1 R;
    public final /* synthetic */ InterfaceC0439Ef0 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ InterfaceC0439Ef0 U;
    public final /* synthetic */ InterfaceC0439Ef0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(InterfaceC0091Aw0 interfaceC0091Aw0, boolean z, String str, JL1 jl1, InterfaceC0439Ef0 interfaceC0439Ef0, String str2, InterfaceC0439Ef0 interfaceC0439Ef02, InterfaceC0439Ef0 interfaceC0439Ef03) {
        super(3);
        this.O = interfaceC0091Aw0;
        this.P = z;
        this.Q = str;
        this.R = jl1;
        this.S = interfaceC0439Ef0;
        this.T = str2;
        this.U = interfaceC0439Ef02;
        this.V = interfaceC0439Ef03;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        TO to = (TO) obj2;
        ((Number) obj3).intValue();
        to.b0(-1525724089);
        Object Q = to.Q();
        if (Q == OO.a) {
            Q = AbstractC6454oy.b(to);
        }
        C7121rd1 c7121rd1 = (C7121rd1) Q;
        InterfaceC0216Cb1 k = e.a(C9113zb1.b, c7121rd1, this.O).k(new CombinedClickableElement(c7121rd1, null, this.P, this.Q, this.R, this.S, this.T, this.U, this.V));
        to.r(false);
        return k;
    }
}
