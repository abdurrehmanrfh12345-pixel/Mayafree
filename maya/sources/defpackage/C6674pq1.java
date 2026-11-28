package defpackage;

/* renamed from: pq1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6674pq1 extends AbstractC0588Fq1 {
    public final float c;

    public C6674pq1(float f) {
        super(3, false, false);
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6674pq1) && Float.compare(this.c, ((C6674pq1) obj).c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c);
    }

    public final String toString() {
        return AbstractC4244g8.m(new StringBuilder("HorizontalTo(x="), this.c, ')');
    }
}
