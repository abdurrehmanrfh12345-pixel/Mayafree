package defpackage;

/* renamed from: Bl, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0150Bl {
    public final C0254Cl a;
    public final int b;

    public C0150Bl(C0254Cl c0254Cl, int i) {
        if (c0254Cl == null) {
            throw new NullPointerException("Null quality");
        }
        this.a = c0254Cl;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0150Bl)) {
            return false;
        }
        C0150Bl c0150Bl = (C0150Bl) obj;
        return this.a.equals(c0150Bl.a) && this.b == c0150Bl.b;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("QualityRatio{quality=");
        sb.append(this.a);
        sb.append(", aspectRatio=");
        return AbstractC5894mj.m(sb, this.b, "}");
    }
}
