package defpackage;

/* renamed from: pi1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6642pi1 extends AbstractC7391si1 {
    public final String a;
    public final String b;

    public C6642pi1(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6642pi1)) {
            return false;
        }
        C6642pi1 c6642pi1 = (C6642pi1) obj;
        return TX2.b(this.a, c6642pi1.a) && TX2.b(this.b, c6642pi1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("KeyValue(key=");
        sb.append(this.a);
        sb.append(", value=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
