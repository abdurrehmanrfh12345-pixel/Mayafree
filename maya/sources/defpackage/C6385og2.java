package defpackage;

/* renamed from: og2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C6385og2 extends AbstractRunnableC5635lg2 {
    public final Runnable P;

    public C6385og2(Runnable runnable, long j, C6664po c6664po) {
        super(j, c6664po);
        this.P = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.P.run();
        } finally {
            this.O.getClass();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.P;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(AbstractC6588pV.b(runnable));
        sb.append(", ");
        sb.append(this.N);
        sb.append(", ");
        sb.append(this.O);
        sb.append(']');
        return sb.toString();
    }
}
