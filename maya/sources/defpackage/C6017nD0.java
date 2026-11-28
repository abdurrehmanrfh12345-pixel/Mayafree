package defpackage;

/* renamed from: nD0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6017nD0 {
    public final EnumC6267oD0 a;
    public final boolean b;

    public C6017nD0(EnumC6267oD0 enumC6267oD0, boolean z) {
        this.a = enumC6267oD0;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6017nD0)) {
            return false;
        }
        C6017nD0 c6017nD0 = (C6017nD0) obj;
        return this.a == c6017nD0.a && this.b == c6017nD0.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Judged(lang=");
        sb.append(this.a);
        sb.append(", locked=");
        return YK1.c(sb, this.b, ")");
    }
}
