package defpackage;

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final class QE2 implements Runnable {
    public final /* synthetic */ int N = 0;
    public final /* synthetic */ Object O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    public /* synthetic */ QE2(C7836uU2 c7836uU2, C9126ze2 c9126ze2, C4804iM1 c4804iM1, Callable callable, C5885mg2 c5885mg2) {
        this.O = c7836uU2;
        this.P = c9126ze2;
        this.Q = c4804iM1;
        this.R = callable;
        this.S = c5885mg2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.N) {
            case 0:
                try {
                    if (!(((C8085vU1) this.O).N instanceof Q)) {
                        String uuid = ((UUID) this.P).toString();
                        C5777mF2 o = ((RE2) this.S).c.o(uuid);
                        if (o == null || AbstractC8452wx2.a(o.b)) {
                            throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                        }
                        ((PC1) ((RE2) this.S).b).g(uuid, (C5124je0) this.Q);
                        ((Context) this.R).startService(C0853Ie2.a((Context) this.R, AbstractC9086zU2.d(o), (C5124je0) this.Q));
                    }
                    ((C8085vU1) this.O).j(null);
                    return;
                } catch (Throwable th) {
                    ((C8085vU1) this.O).k(th);
                    return;
                }
            default:
                C7836uU2 c7836uU2 = (C7836uU2) this.O;
                C9126ze2 c9126ze2 = (C9126ze2) this.P;
                C4804iM1 c4804iM1 = (C4804iM1) this.Q;
                Callable callable = (Callable) this.R;
                C5885mg2 c5885mg2 = (C5885mg2) this.S;
                c7836uU2.getClass();
                try {
                    if (((C2966b13) c9126ze2.O).e()) {
                        c4804iM1.v();
                        return;
                    }
                    try {
                        if (!c7836uU2.c.get()) {
                            synchronized (c7836uU2) {
                                c7836uU2.i = c7836uU2.e.c();
                            }
                            c7836uU2.c.set(true);
                        }
                        if (((C2966b13) c9126ze2.O).e()) {
                            c4804iM1.v();
                            return;
                        }
                        Object call = callable.call();
                        if (((C2966b13) c9126ze2.O).e()) {
                            c4804iM1.v();
                            return;
                        } else {
                            c5885mg2.a.h(call);
                            return;
                        }
                    } catch (RuntimeException e) {
                        throw new C0836Ia1("Internal error has occurred when executing ML Kit tasks", e);
                    }
                } catch (Exception e2) {
                    if (((C2966b13) c9126ze2.O).e()) {
                        c4804iM1.v();
                        return;
                    } else {
                        c5885mg2.a.g(e2);
                        return;
                    }
                }
        }
    }

    public QE2(RE2 re2, C8085vU1 c8085vU1, UUID uuid, C5124je0 c5124je0, Context context) {
        this.S = re2;
        this.O = c8085vU1;
        this.P = uuid;
        this.Q = c5124je0;
        this.R = context;
    }
}
