package defpackage;

/* loaded from: classes.dex */
public final class PT extends AbstractC2127Ul1 {
    public final O8 c;

    public PT(O8 o8) {
        this.c = o8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PT) && TX2.b(this.c, ((PT) obj).c);
    }

    @Override // defpackage.AbstractC2127Ul1
    public final int h(int i, HD0 hd0) {
        return this.c.a(0, i, hd0);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return "HorizontalCrossAxisAlignment(horizontal=" + this.c + ')';
    }
}
