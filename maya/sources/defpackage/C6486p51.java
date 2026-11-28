package defpackage;

/* renamed from: p51, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6486p51 {
    public final String a;
    public final String b;

    public C6486p51(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6486p51)) {
            return false;
        }
        C6486p51 c6486p51 = (C6486p51) obj;
        return TX2.b(this.a, c6486p51.a) && TX2.b(this.b, c6486p51.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Current(stored=");
        sb.append(this.a);
        sb.append(", shown=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
