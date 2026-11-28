package defpackage;

import org.json.JSONObject;

/* renamed from: kq0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5423kq0 {
    public final String a;
    public final String b;
    public final JSONObject c;

    public C5423kq0(String str, String str2, JSONObject jSONObject) {
        this.a = str;
        this.b = str2;
        this.c = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5423kq0)) {
            return false;
        }
        C5423kq0 c5423kq0 = (C5423kq0) obj;
        return TX2.b(this.a, c5423kq0.a) && TX2.b(this.b, c5423kq0.b) && TX2.b(this.c, c5423kq0.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        return "Res(id=" + this.a + ", req=" + this.b + ", body=" + this.c + ")";
    }
}
