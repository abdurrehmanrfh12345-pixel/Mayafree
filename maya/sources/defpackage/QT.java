package defpackage;

/* loaded from: classes.dex */
public final class QT extends AbstractC2127Ul1 {
    public final C2553Yo c;

    public QT(C2553Yo c2553Yo) {
        this.c = c2553Yo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof QT) && TX2.b(this.c, ((QT) obj).c);
    }

    @Override // defpackage.AbstractC2127Ul1
    public final int h(int i, HD0 hd0) {
        return this.c.a(0, i);
    }

    public final int hashCode() {
        return Float.hashCode(this.c.a);
    }

    public final String toString() {
        return "VerticalCrossAxisAlignment(vertical=" + this.c + ')';
    }
}
