package defpackage;

/* renamed from: Xg1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2419Xg1 {
    public final String a;
    public final String b;

    public C2419Xg1(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2419Xg1)) {
            return false;
        }
        C2419Xg1 c2419Xg1 = (C2419Xg1) obj;
        return TX2.b(this.a, c2419Xg1.a) && TX2.b(this.b, c2419Xg1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NotesApp(pkg=");
        sb.append(this.a);
        sb.append(", label=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
