package defpackage;

import org.json.JSONObject;

/* loaded from: classes.dex */
public final class KP {
    public final int a;
    public final JSONObject b;

    public KP(int i, JSONObject jSONObject) {
        this.a = i;
        this.b = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KP)) {
            return false;
        }
        KP kp = (KP) obj;
        return this.a == kp.a && TX2.b(this.b, kp.b);
    }

    public final int hashCode() {
        int hashCode = Integer.hashCode(this.a) * 31;
        JSONObject jSONObject = this.b;
        return hashCode + (jSONObject == null ? 0 : jSONObject.hashCode());
    }

    public final String toString() {
        return "FormAnswer(code=" + this.a + ", json=" + this.b + ")";
    }
}
