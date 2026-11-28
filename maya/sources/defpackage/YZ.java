package defpackage;

/* loaded from: classes.dex */
public final class YZ extends AbstractC2707a00 {
    public final boolean a;

    public YZ(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof YZ) && this.a == ((YZ) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return "StillFailing(timedOut=" + this.a + ")";
    }
}
