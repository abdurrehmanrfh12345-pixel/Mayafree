package defpackage;

/* renamed from: Fv, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0606Fv {
    public final EnumC0710Gv a;
    public final String b;

    public C0606Fv(EnumC0710Gv enumC0710Gv, String str) {
        this.a = enumC0710Gv;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0606Fv)) {
            return false;
        }
        C0606Fv c0606Fv = (C0606Fv) obj;
        return this.a == c0606Fv.a && TX2.b(this.b, c0606Fv.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Heard(wish=");
        sb.append(this.a);
        sb.append(", rest=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
