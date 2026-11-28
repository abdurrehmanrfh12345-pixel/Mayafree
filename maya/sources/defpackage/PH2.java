package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* loaded from: classes.dex */
public final class PH2 extends AbstractC9034zH2 {
    public final C5885mg2 b;

    public PH2(IJ0 ij0, C5885mg2 c5885mg2) {
        super(4);
        this.b = c5885mg2;
    }

    @Override // defpackage.AbstractC9034zH2
    public final boolean a(C7284sH2 c7284sH2) {
        return false;
    }

    @Override // defpackage.AbstractC9034zH2
    public final C3605da0[] b(C7284sH2 c7284sH2) {
        return null;
    }

    @Override // defpackage.AbstractC9034zH2
    public final void c(Status status) {
        this.b.a(new C5874me(status));
    }

    @Override // defpackage.AbstractC9034zH2
    public final void d(RuntimeException runtimeException) {
        this.b.a(runtimeException);
    }

    @Override // defpackage.AbstractC9034zH2
    public final void e(C7284sH2 c7284sH2) {
        try {
            h(c7284sH2);
        } catch (DeadObjectException e) {
            c(AbstractC9034zH2.g(e));
            throw e;
        } catch (RemoteException e2) {
            c(AbstractC9034zH2.g(e2));
        } catch (RuntimeException e3) {
            this.b.a(e3);
        }
    }

    @Override // defpackage.AbstractC9034zH2
    public final /* bridge */ /* synthetic */ void f(C6510pB1 c6510pB1, boolean z) {
    }

    public final void h(C7284sH2 c7284sH2) {
        this.b.a.j(Boolean.FALSE);
    }
}
