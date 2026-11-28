package defpackage;

import java.util.Set;

/* loaded from: classes.dex */
public final class QY1 {
    public final C6906qm a;
    public final Set b;

    public QY1(C6906qm c6906qm, Set set) {
        this.a = c6906qm;
        this.b = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QY1)) {
            return false;
        }
        QY1 qy1 = (QY1) obj;
        return TX2.b(this.a, qy1.a) && TX2.b(this.b, qy1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ShownCharacter(character=" + this.a + ", clips=" + this.b + ")";
    }
}
