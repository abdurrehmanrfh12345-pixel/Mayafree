package androidx.compose.foundation.selection;

import androidx.compose.foundation.e;
import defpackage.AbstractC5016jD0;
import defpackage.AbstractC6454oy;
import defpackage.C7121rd1;
import defpackage.C9113zb1;
import defpackage.EnumC6409om2;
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
    public final /* synthetic */ EnumC6409om2 P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ JL1 R;
    public final /* synthetic */ InterfaceC0439Ef0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(InterfaceC0091Aw0 interfaceC0091Aw0, EnumC6409om2 enumC6409om2, boolean z, JL1 jl1, InterfaceC0439Ef0 interfaceC0439Ef0) {
        super(3);
        this.O = interfaceC0091Aw0;
        this.P = enumC6409om2;
        this.Q = z;
        this.R = jl1;
        this.S = interfaceC0439Ef0;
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
        InterfaceC0216Cb1 k = e.a(C9113zb1.b, c7121rd1, this.O).k(new TriStateToggleableElement(this.P, c7121rd1, null, this.Q, this.R, this.S));
        to.r(false);
        return k;
    }
}
