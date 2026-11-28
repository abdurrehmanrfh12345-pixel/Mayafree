package defpackage;

/* renamed from: r50, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C6984r50 extends AbstractRunnableC7484t50 {
    public final InterfaceC1761Qy P;
    public final /* synthetic */ AbstractC7984v50 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6984r50(AbstractC7984v50 abstractC7984v50, long j, C1865Ry c1865Ry) {
        super(j);
        this.Q = abstractC7984v50;
        this.P = c1865Ry;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.P.f(this.Q);
    }

    @Override // defpackage.AbstractRunnableC7484t50
    public final String toString() {
        return super.toString() + this.P;
    }
}
