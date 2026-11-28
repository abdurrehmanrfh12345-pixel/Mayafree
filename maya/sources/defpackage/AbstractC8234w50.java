package defpackage;

/* renamed from: w50, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC8234w50 extends AbstractC5830mT {
    public static final /* synthetic */ int R = 0;
    public long O;
    public boolean P;
    public C3886ei Q;

    public abstract long A0();

    public final boolean B0() {
        C3886ei c3886ei = this.Q;
        if (c3886ei == null) {
            return false;
        }
        AbstractC6850qY abstractC6850qY = (AbstractC6850qY) (c3886ei.isEmpty() ? null : c3886ei.o());
        if (abstractC6850qY == null) {
            return false;
        }
        abstractC6850qY.run();
        return true;
    }

    public void C0(long j, AbstractRunnableC7484t50 abstractRunnableC7484t50) {
        DV.V.G0(j, abstractRunnableC7484t50);
    }

    public abstract void shutdown();

    public final void v0(boolean z) {
        long j = this.O - (z ? 4294967296L : 1L);
        this.O = j;
        if (j <= 0 && this.P) {
            shutdown();
        }
    }

    public final void w0(AbstractC6850qY abstractC6850qY) {
        C3886ei c3886ei = this.Q;
        if (c3886ei == null) {
            c3886ei = new C3886ei();
            this.Q = c3886ei;
        }
        c3886ei.h(abstractC6850qY);
    }

    public abstract Thread x0();

    public final void y0(boolean z) {
        this.O = (z ? 4294967296L : 1L) + this.O;
        if (z) {
            return;
        }
        this.P = true;
    }

    public final boolean z0() {
        return this.O >= 4294967296L;
    }
}
