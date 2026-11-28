package defpackage;

/* renamed from: il, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4901il {
    public static final C4901il c = new C4901il(C0254Cl.i, 0);
    public final C0254Cl a;
    public final int b;

    public C4901il(C0254Cl c0254Cl, int i) {
        if (c0254Cl == null) {
            throw new NullPointerException("Null fallbackQuality");
        }
        this.a = c0254Cl;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C4901il)) {
            return false;
        }
        C4901il c4901il = (C4901il) obj;
        return this.a.equals(c4901il.a) && this.b == c4901il.b;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RuleStrategy{fallbackQuality=");
        sb.append(this.a);
        sb.append(", fallbackRule=");
        return AbstractC5894mj.m(sb, this.b, "}");
    }
}
