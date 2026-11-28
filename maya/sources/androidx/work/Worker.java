package androidx.work;

import android.content.Context;
import defpackage.BJ0;
import defpackage.C8085vU1;
import defpackage.DJ0;
import defpackage.InterfaceFutureC8790yJ0;
import defpackage.RunnableC2622Zf0;
import defpackage.RunnableC3353ca;

/* loaded from: classes.dex */
public abstract class Worker extends DJ0 {
    public C8085vU1 R;

    public Worker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, yJ0] */
    @Override // defpackage.DJ0
    public final InterfaceFutureC8790yJ0 a() {
        ?? obj = new Object();
        this.O.c.execute(new RunnableC2622Zf0((Object) this, (Object) obj, false, 16));
        return obj;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [vU1, java.lang.Object] */
    @Override // defpackage.DJ0
    public final C8085vU1 d() {
        this.R = new Object();
        this.O.c.execute(new RunnableC3353ca(this, 15));
        return this.R;
    }

    public abstract BJ0 f();
}
