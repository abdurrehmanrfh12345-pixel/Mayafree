package defpackage;

/* renamed from: Rf0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC1790Rf0 extends AbstractC1749Qv implements InterfaceC1686Qf0, NA0, InterfaceC0751Hf0 {
    public final int T;
    public final int U;

    public AbstractC1790Rf0(int i, Class cls, String str, String str2, int i2) {
        this(i, i2, cls, C1645Pv.N, str, str2);
    }

    @Override // defpackage.InterfaceC1686Qf0
    public final int b() {
        return this.T;
    }

    @Override // defpackage.AbstractC1749Qv
    public final NA0 c() {
        AbstractC5784mH1.a.getClass();
        return this;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1790Rf0) {
            AbstractC1790Rf0 abstractC1790Rf0 = (AbstractC1790Rf0) obj;
            return this.Q.equals(abstractC1790Rf0.Q) && this.R.equals(abstractC1790Rf0.R) && this.U == abstractC1790Rf0.U && this.T == abstractC1790Rf0.T && TX2.b(this.O, abstractC1790Rf0.O) && TX2.b(e(), abstractC1790Rf0.e());
        }
        if (!(obj instanceof AbstractC1790Rf0)) {
            return false;
        }
        NA0 na0 = this.N;
        if (na0 == null) {
            c();
            this.N = this;
            na0 = this;
        }
        return obj.equals(na0);
    }

    public final int hashCode() {
        return this.R.hashCode() + AbstractC2628Zg2.i(e() == null ? 0 : e().hashCode() * 31, this.Q, 31);
    }

    public final String toString() {
        NA0 na0 = this.N;
        if (na0 == null) {
            c();
            this.N = this;
            na0 = this;
        }
        if (na0 != this) {
            return na0.toString();
        }
        String str = this.Q;
        return "<init>".equals(str) ? "constructor (Kotlin reflection is not available)" : AbstractC1815Rl1.g("function ", str, " (Kotlin reflection is not available)");
    }

    public AbstractC1790Rf0(int i, int i2, Class cls, Object obj, String str, String str2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.T = i;
        this.U = 0;
    }
}
