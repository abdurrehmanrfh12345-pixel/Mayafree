package defpackage;

import android.location.Location;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class JL0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ LL0 R;
    public final /* synthetic */ Location S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JL0(LL0 ll0, Location location, CS cs) {
        super(2, cs);
        this.R = ll0;
        this.S = location;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((JL0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new JL0(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        AtomicBoolean atomicBoolean = LL0.c;
        LL0 ll0 = this.R;
        String n = ll0.n(this.S);
        if (n == null) {
            return null;
        }
        ll0.l(n);
        return n;
    }
}
