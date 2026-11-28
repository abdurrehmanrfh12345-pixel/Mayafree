package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* loaded from: classes.dex */
public final class OH2 extends AbstractC9034zH2 {
    public final C8909yn b;
    public final C5885mg2 c;
    public final C1779Rc1 d;

    public OH2(int i, C8909yn c8909yn, C5885mg2 c5885mg2, C1779Rc1 c1779Rc1) {
        super(i);
        this.c = c5885mg2;
        this.b = c8909yn;
        this.d = c1779Rc1;
        if (i == 2 && c8909yn.O) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override // defpackage.AbstractC9034zH2
    public final boolean a(C7284sH2 c7284sH2) {
        return this.b.O;
    }

    @Override // defpackage.AbstractC9034zH2
    public final C3605da0[] b(C7284sH2 c7284sH2) {
        return (C3605da0[]) this.b.Q;
    }

    @Override // defpackage.AbstractC9034zH2
    public final void c(Status status) {
        this.d.getClass();
        this.c.a(status.P != null ? new C5874me(status) : new C5874me(status));
    }

    @Override // defpackage.AbstractC9034zH2
    public final void d(RuntimeException runtimeException) {
        this.c.a(runtimeException);
    }

    @Override // defpackage.AbstractC9034zH2
    public final void e(C7284sH2 c7284sH2) {
        C5885mg2 c5885mg2 = this.c;
        try {
            C8909yn c8909yn = this.b;
            ((MI1) ((C8909yn) c8909yn.R).Q).g(c7284sH2.b, c5885mg2);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            c(AbstractC9034zH2.g(e2));
        } catch (RuntimeException e3) {
            c5885mg2.a(e3);
        }
    }

    @Override // defpackage.AbstractC9034zH2
    public final void f(C6510pB1 c6510pB1, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        Map map = (Map) c6510pB1.P;
        C5885mg2 c5885mg2 = this.c;
        map.put(c5885mg2, valueOf);
        C2966b13 c2966b13 = c5885mg2.a;
        C7700tx0 c7700tx0 = new C7700tx0(c6510pB1, c5885mg2);
        c2966b13.getClass();
        c2966b13.b.y(new IP2(AbstractC6135ng2.a, c7700tx0));
        c2966b13.l();
    }
}
