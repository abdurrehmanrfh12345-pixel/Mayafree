package defpackage;

/* renamed from: xo2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8666xo2 extends AbstractC0061Ao2 {
    public final EnumC6109na0 a;
    public final String b;
    public final String c;

    public C8666xo2(EnumC6109na0 enumC6109na0, String str, String str2) {
        this.a = enumC6109na0;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8666xo2)) {
            return false;
        }
        C8666xo2 c8666xo2 = (C8666xo2) obj;
        return this.a == c8666xo2.a && TX2.b(this.b, c8666xo2.b) && TX2.b(this.c, c8666xo2.c);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        return this.c.hashCode() + ((hashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Failed(why=");
        sb.append(this.a);
        sb.append(", fileId=");
        sb.append(this.b);
        sb.append(", detail=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }

    public /* synthetic */ C8666xo2(EnumC6109na0 enumC6109na0, String str, String str2, int i) {
        this(enumC6109na0, (i & 2) != 0 ? null : str, (i & 4) != 0 ? "" : str2);
    }
}
