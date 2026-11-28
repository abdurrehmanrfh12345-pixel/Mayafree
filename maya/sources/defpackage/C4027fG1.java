package defpackage;

/* renamed from: fG1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4027fG1 {
    public final String a;
    public final String b;

    public C4027fG1(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4027fG1)) {
            return false;
        }
        C4027fG1 c4027fG1 = (C4027fG1) obj;
        return TX2.b(this.a, c4027fG1.a) && TX2.b(this.b, c4027fG1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShareTarget(className=");
        sb.append(this.a);
        sb.append(", label=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
