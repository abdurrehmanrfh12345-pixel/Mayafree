package defpackage;

import org.json.JSONObject;

/* renamed from: Jm2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0989Jm2 extends AbstractC8816yP2 {
    public final String b;
    public final JSONObject c;
    public final C1300Mm2 d;

    public C0989Jm2(String str, JSONObject jSONObject, C1300Mm2 c1300Mm2) {
        this.b = str;
        this.c = jSONObject;
        this.d = c1300Mm2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0989Jm2)) {
            return false;
        }
        C0989Jm2 c0989Jm2 = (C0989Jm2) obj;
        return TX2.b(this.b, c0989Jm2.b) && TX2.b(this.c, c0989Jm2.c) && TX2.b(this.d, c0989Jm2.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Run(name=" + this.b + ", args=" + this.c + ", site=" + this.d + ")";
    }
}
