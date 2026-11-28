package defpackage;

/* renamed from: Ob2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1464Ob2 {
    public final int a;
    public final String b;

    public /* synthetic */ C1464Ob2(int i) {
        this(i, "");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1464Ob2)) {
            return false;
        }
        C1464Ob2 c1464Ob2 = (C1464Ob2) obj;
        return this.a == c1464Ob2.a && TX2.b(this.b, c1464Ob2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (AbstractC8195vw.C(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Result(verdict=");
        sb.append(AbstractC8232w42.r(this.a));
        sb.append(", evidence=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }

    public C1464Ob2(int i, String str) {
        this.a = i;
        this.b = str;
    }
}
