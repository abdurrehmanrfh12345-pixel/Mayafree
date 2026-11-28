package defpackage;

/* loaded from: classes.dex */
public final class QM0 {
    public final C8310wO0 a;
    public final C3557dO0 b;

    public /* synthetic */ QM0() {
        this(new C8310wO0(0, 0), null);
    }

    public static QM0 a(QM0 qm0, C3557dO0 c3557dO0) {
        C8310wO0 c8310wO0 = qm0.a;
        qm0.getClass();
        return new QM0(c8310wO0, c3557dO0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QM0)) {
            return false;
        }
        QM0 qm0 = (QM0) obj;
        return TX2.b(this.a, qm0.a) && TX2.b(this.b, qm0.b);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        C3557dO0 c3557dO0 = this.b;
        return hashCode + (c3557dO0 == null ? 0 : c3557dO0.hashCode());
    }

    public final String toString() {
        return "LudoData(stats=" + this.a + ", current=" + this.b + ")";
    }

    public QM0(C8310wO0 c8310wO0, C3557dO0 c3557dO0) {
        this.a = c8310wO0;
        this.b = c3557dO0;
    }
}
