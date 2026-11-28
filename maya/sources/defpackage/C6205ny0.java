package defpackage;

/* renamed from: ny0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6205ny0 extends AbstractC6455oy0 {
    public final EnumC5955my0 a;
    public final boolean b;

    public C6205ny0(EnumC5955my0 enumC5955my0, boolean z) {
        this.a = enumC5955my0;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6205ny0)) {
            return false;
        }
        C6205ny0 c6205ny0 = (C6205ny0) obj;
        return this.a == c6205ny0.a && this.b == c6205ny0.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("YourTap(why=");
        sb.append(this.a);
        sb.append(", shown=");
        return YK1.c(sb, this.b, ")");
    }
}
