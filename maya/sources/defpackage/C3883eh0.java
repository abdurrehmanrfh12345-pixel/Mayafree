package defpackage;

/* renamed from: eh0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3883eh0 extends AbstractC5387kh0 {
    public final int f;
    public final String g;

    public C3883eh0(int i, String str) {
        super(EnumC3257cC.a0);
        this.f = i;
        this.g = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3883eh0)) {
            return false;
        }
        C3883eh0 c3883eh0 = (C3883eh0) obj;
        return this.f == c3883eh0.f && TX2.b(this.g, c3883eh0.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + (Integer.hashCode(this.f) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Other(status=");
        sb.append(this.f);
        sb.append(", detail=");
        return AbstractC6454oy.g(sb, this.g, ")");
    }
}
