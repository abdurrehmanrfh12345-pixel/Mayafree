package defpackage;

/* loaded from: classes2.dex */
public abstract class HO1 extends V50 {
    public final ExecutorC7079rT O;

    public HO1(int i, int i2, long j, String str) {
        this.O = new ExecutorC7079rT(i, i2, j, str);
    }

    @Override // defpackage.AbstractC5830mT
    public final void s0(InterfaceC5580lT interfaceC5580lT, Runnable runnable) {
        ExecutorC7079rT.g(this.O, runnable, false, 6);
    }

    @Override // defpackage.AbstractC5830mT
    public final void t0(InterfaceC5580lT interfaceC5580lT, Runnable runnable) {
        ExecutorC7079rT.g(this.O, runnable, true, 2);
    }
}
