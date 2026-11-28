package defpackage;

/* renamed from: pd, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6620pd implements J92 {
    public final C0897Ip2 N;
    public final C3419cq1 O;
    public AbstractC7869ud P;
    public long Q;
    public long R;
    public boolean S;

    public /* synthetic */ C6620pd(C0897Ip2 c0897Ip2, Object obj, AbstractC7869ud abstractC7869ud, int i) {
        this(c0897Ip2, obj, (i & 4) != 0 ? null : abstractC7869ud, Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    @Override // defpackage.J92
    public final Object getValue() {
        return this.O.getValue();
    }

    public final String toString() {
        return "AnimationState(value=" + this.O.getValue() + ", velocity=" + this.N.b.l(this.P) + ", isRunning=" + this.S + ", lastFrameTimeNanos=" + this.Q + ", finishedTimeNanos=" + this.R + ')';
    }

    public C6620pd(C0897Ip2 c0897Ip2, Object obj, AbstractC7869ud abstractC7869ud, long j, long j2, boolean z) {
        AbstractC7869ud abstractC7869ud2;
        this.N = c0897Ip2;
        this.O = AbstractC6217o03.g(obj, C7562tO2.d0);
        if (abstractC7869ud != null) {
            abstractC7869ud2 = AbstractC5833mT2.s(abstractC7869ud);
        } else {
            abstractC7869ud2 = (AbstractC7869ud) c0897Ip2.a.l(obj);
            abstractC7869ud2.d();
        }
        this.P = abstractC7869ud2;
        this.Q = j;
        this.R = j2;
        this.S = z;
    }
}
