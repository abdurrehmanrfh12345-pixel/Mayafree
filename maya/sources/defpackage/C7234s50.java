package defpackage;

/* renamed from: s50, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C7234s50 extends AbstractRunnableC7484t50 {
    public final Runnable P;

    public C7234s50(long j, Runnable runnable) {
        super(j);
        this.P = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.P.run();
    }

    @Override // defpackage.AbstractRunnableC7484t50
    public final String toString() {
        return super.toString() + this.P;
    }
}
