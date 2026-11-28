package defpackage;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* renamed from: zH2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC9034zH2 {
    public final int a;

    public AbstractC9034zH2(int i) {
        this.a = i;
    }

    public static Status g(RemoteException remoteException) {
        return new Status(19, remoteException.getClass().getSimpleName() + ": " + remoteException.getLocalizedMessage(), null, null);
    }

    public abstract boolean a(C7284sH2 c7284sH2);

    public abstract C3605da0[] b(C7284sH2 c7284sH2);

    public abstract void c(Status status);

    public abstract void d(RuntimeException runtimeException);

    public abstract void e(C7284sH2 c7284sH2);

    public abstract void f(C6510pB1 c6510pB1, boolean z);
}
