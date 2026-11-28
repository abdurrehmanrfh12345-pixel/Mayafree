package defpackage;

/* renamed from: ug2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7884ug2 {
    public final String a;
    public final String b;

    public C7884ug2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7884ug2)) {
            return false;
        }
        C7884ug2 c7884ug2 = (C7884ug2) obj;
        return TX2.b(this.a, c7884ug2.a) && TX2.b(this.b, c7884ug2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Chat(id=");
        sb.append(this.a);
        sb.append(", name=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
