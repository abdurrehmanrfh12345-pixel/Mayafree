package defpackage;

/* renamed from: r71, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6993r71 implements InterfaceC9186zt2 {
    public final String N;
    public final /* synthetic */ C2972b30 O;

    public C6993r71(C2972b30 c2972b30) {
        this.O = c2972b30;
        this.N = c2972b30.P;
    }

    @Override // defpackage.InterfaceC9186zt2
    public final float[] Q(String str) {
        return this.O.Q(str);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // defpackage.InterfaceC9186zt2
    public final String getTag() {
        return this.N;
    }

    @Override // defpackage.InterfaceC9186zt2
    public final float[] n0(String str) {
        return this.O.n0(str);
    }
}
