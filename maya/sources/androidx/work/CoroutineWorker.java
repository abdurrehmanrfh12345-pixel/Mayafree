package androidx.work;

import android.content.Context;
import defpackage.AS;
import defpackage.AbstractC3599dY2;
import defpackage.AbstractC5815mP0;
import defpackage.AbstractC6588pV;
import defpackage.AbstractC7349sY;
import defpackage.C2494Xz0;
import defpackage.C2702Zz0;
import defpackage.C8079vT;
import defpackage.C8085vU1;
import defpackage.C8329wT;
import defpackage.CS;
import defpackage.DJ0;
import defpackage.InterfaceFutureC8790yJ0;
import defpackage.KX2;
import defpackage.Q9;
import defpackage.RV;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/work/CoroutineWorker;", "LDJ0;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "work-runtime_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
public abstract class CoroutineWorker extends DJ0 {
    public final C2494Xz0 R;
    public final C8085vU1 S;
    public final RV T;

    /* JADX WARN: Type inference failed for: r3v2, types: [vU1, java.lang.Object, Z] */
    public CoroutineWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.R = AbstractC3599dY2.a();
        ?? obj = new Object();
        this.S = obj;
        obj.a(new Q9(this, 18), workerParameters.d.a);
        this.T = AbstractC7349sY.a;
    }

    @Override // defpackage.DJ0
    public final InterfaceFutureC8790yJ0 a() {
        C2494Xz0 a = AbstractC3599dY2.a();
        RV rv = this.T;
        rv.getClass();
        AS a2 = AbstractC5815mP0.a(AbstractC6588pV.c(rv, a));
        C2702Zz0 c2702Zz0 = new C2702Zz0(a);
        KX2.d(a2, null, 0, new C8079vT(c2702Zz0, this, null), 3);
        return c2702Zz0;
    }

    @Override // defpackage.DJ0
    public final void c() {
        this.S.cancel(false);
    }

    @Override // defpackage.DJ0
    public final C8085vU1 d() {
        C2494Xz0 c2494Xz0 = this.R;
        RV rv = this.T;
        rv.getClass();
        KX2.d(AbstractC5815mP0.a(AbstractC6588pV.c(rv, c2494Xz0)), null, 0, new C8329wT(this, null), 3);
        return this.S;
    }

    public abstract Object f(CS cs);
}
