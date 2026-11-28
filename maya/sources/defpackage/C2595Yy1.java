package defpackage;

import org.json.JSONObject;

/* renamed from: Yy1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2595Yy1 extends OS2 {
    public final int a;
    public final JSONObject b;

    public C2595Yy1(int i, JSONObject jSONObject) {
        this.a = i;
        this.b = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2595Yy1)) {
            return false;
        }
        C2595Yy1 c2595Yy1 = (C2595Yy1) obj;
        return this.a == c2595Yy1.a && TX2.b(this.b, c2595Yy1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Ok(id=" + this.a + ", body=" + this.b + ")";
    }
}
