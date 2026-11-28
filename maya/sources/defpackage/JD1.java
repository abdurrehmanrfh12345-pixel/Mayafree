package defpackage;

/* loaded from: classes2.dex */
public abstract class JD1 extends AbstractC1749Qv implements WA0 {
    public final boolean T;

    public JD1(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.T = (i & 2) == 2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof JD1) {
            JD1 jd1 = (JD1) obj;
            return e().equals(jd1.e()) && this.Q.equals(jd1.Q) && this.R.equals(jd1.R) && TX2.b(this.O, jd1.O);
        }
        if (obj instanceof WA0) {
            return obj.equals(f());
        }
        return false;
    }

    public final NA0 f() {
        if (this.T) {
            return this;
        }
        NA0 na0 = this.N;
        if (na0 != null) {
            return na0;
        }
        NA0 c = c();
        this.N = c;
        return c;
    }

    public final int hashCode() {
        return this.R.hashCode() + AbstractC2628Zg2.i(e().hashCode() * 31, this.Q, 31);
    }

    public final String toString() {
        NA0 f = f();
        return f != this ? f.toString() : AbstractC6454oy.g(new StringBuilder("property "), this.Q, " (Kotlin reflection is not available)");
    }
}
