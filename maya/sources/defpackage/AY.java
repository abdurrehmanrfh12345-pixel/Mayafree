package defpackage;

import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;

/* loaded from: classes2.dex */
public final class AY implements BY {
    public final Future N;

    public AY(ScheduledFuture scheduledFuture) {
        this.N = scheduledFuture;
    }

    @Override // defpackage.BY
    public final void a() {
        this.N.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.N + ']';
    }
}
