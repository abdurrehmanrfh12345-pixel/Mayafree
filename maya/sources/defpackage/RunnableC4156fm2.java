package defpackage;

/* renamed from: fm2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class RunnableC4156fm2 extends PO1 implements Runnable {
    public final long R;

    public RunnableC4156fm2(long j, C4407gm2 c4407gm2) {
        super(c4407gm2, c4407gm2.O);
        this.R = j;
    }

    @Override // defpackage.C5004jA0
    public final String j0() {
        return super.j0() + "(timeMillis=" + this.R + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC4040fJ2.e(this.P);
        A(new C3905em2("Timed out waiting for " + this.R + " ms", this));
    }
}
