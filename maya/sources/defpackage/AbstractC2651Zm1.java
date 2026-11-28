package defpackage;

/* renamed from: Zm1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2651Zm1 {
    public final int a;
    public final int b;

    public AbstractC2651Zm1(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public abstract void a(NK nk, InterfaceC1693Qh interfaceC1693Qh, C6721q12 c6721q12, XO xo);

    public String b(int i) {
        return "IntParameter(" + i + ')';
    }

    public String c(int i) {
        return "ObjectParameter(" + i + ')';
    }

    public final String toString() {
        String b = AbstractC5784mH1.a(getClass()).b();
        return b == null ? "" : b;
    }

    public /* synthetic */ AbstractC2651Zm1(int i, int i2, int i3) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2);
    }
}
