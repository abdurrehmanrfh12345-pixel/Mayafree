package androidx.work.impl.workers;

import android.content.Context;
import android.os.Build;
import androidx.work.WorkerParameters;
import defpackage.C5777mF2;
import defpackage.C7363sb1;
import defpackage.C8085vU1;
import defpackage.DJ0;
import defpackage.GQ;
import defpackage.InterfaceC6396oj1;
import defpackage.MQ;
import defpackage.NQ;
import defpackage.Q9;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/work/impl/workers/ConstraintTrackingWorker;", "LDJ0;", "Loj1;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "work-runtime_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
public final class ConstraintTrackingWorker extends DJ0 implements InterfaceC6396oj1 {
    public final WorkerParameters R;
    public final Object S;
    public volatile boolean T;
    public final C8085vU1 U;
    public DJ0 V;

    /* JADX WARN: Type inference failed for: r1v2, types: [vU1, java.lang.Object] */
    public ConstraintTrackingWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.R = workerParameters;
        this.S = new Object();
        this.U = new Object();
    }

    @Override // defpackage.InterfaceC6396oj1
    public final void b(C5777mF2 c5777mF2, NQ nq) {
        C7363sb1 m = C7363sb1.m();
        int i = GQ.a;
        c5777mF2.toString();
        m.getClass();
        if (nq instanceof MQ) {
            synchronized (this.S) {
                this.T = true;
            }
        }
    }

    @Override // defpackage.DJ0
    public final void c() {
        DJ0 dj0 = this.V;
        if (dj0 == null || dj0.P != -256) {
            return;
        }
        dj0.e(Build.VERSION.SDK_INT >= 31 ? this.P : 0);
    }

    @Override // defpackage.DJ0
    public final C8085vU1 d() {
        this.O.c.execute(new Q9(this, 16));
        return this.U;
    }
}
