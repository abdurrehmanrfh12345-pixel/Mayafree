package defpackage;

/* loaded from: classes.dex */
public final class G51 implements T51 {
    public final String a;
    public final String b;

    public G51(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof G51)) {
            return false;
        }
        G51 g51 = (G51) obj;
        return TX2.b(this.a, g51.a) && TX2.b(this.b, g51.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BadUpload(kind=");
        sb.append(this.a);
        sb.append(", detail=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
