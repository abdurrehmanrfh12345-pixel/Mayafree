package defpackage;

/* renamed from: gn0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4409gn0 extends VT2 {
    public final String b;

    public C4409gn0(String str) {
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4409gn0) && TX2.b(this.b, ((C4409gn0) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Line(text="), this.b, ")");
    }
}
