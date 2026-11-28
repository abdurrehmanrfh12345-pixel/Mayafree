package defpackage;

/* loaded from: classes.dex */
public final class MT1 extends N {
    public static final C2366Wt0 X = new C2366Wt0(13);
    public final String O;
    public final String P;
    public final long Q;
    public long R;
    public long S;
    public boolean T;
    public long U;
    public Boolean V;
    public volatile boolean W;

    public MT1(String str, String str2, long j) {
        super(X);
        this.O = str;
        this.P = str2;
        this.Q = j;
    }

    public final synchronized boolean s0() {
        return this.U > 0;
    }

    public final synchronized int t0() {
        return this.T ? 3 : this.R > 0 ? 4 : this.S > 0 ? 2 : 1;
    }
}
