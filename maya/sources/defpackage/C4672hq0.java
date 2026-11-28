package defpackage;

import java.util.Map;

/* renamed from: hq0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4672hq0 {
    public final String a;
    public final Map b;

    public C4672hq0(String str, Map map) {
        this.a = str;
        this.b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4672hq0)) {
            return false;
        }
        C4672hq0 c4672hq0 = (C4672hq0) obj;
        return TX2.b(this.a, c4672hq0.a) && TX2.b(this.b, c4672hq0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Changed(id=" + this.a + ", states=" + this.b + ")";
    }
}
