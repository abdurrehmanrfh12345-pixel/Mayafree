package defpackage;

/* renamed from: tt, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7683tt extends OX2 {
    public final EnumC6934qt a;
    public final String b;

    public C7683tt(EnumC6934qt enumC6934qt, String str) {
        this.a = enumC6934qt;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7683tt)) {
            return false;
        }
        C7683tt c7683tt = (C7683tt) obj;
        return this.a == c7683tt.a && TX2.b(this.b, c7683tt.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NothingToRemove(field=");
        sb.append(this.a);
        sb.append(", value=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
