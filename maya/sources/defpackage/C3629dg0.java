package defpackage;

import java.util.Map;

/* renamed from: dg0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3629dg0 {
    public final String a;
    public final Map b;

    public C3629dg0(String str, Map map) {
        this.a = str;
        this.b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3629dg0)) {
            return false;
        }
        C3629dg0 c3629dg0 = (C3629dg0) obj;
        return TX2.b(this.a, c3629dg0.a) && TX2.b(this.b, c3629dg0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Index(model=" + this.a + ", photos=" + this.b + ")";
    }
}
