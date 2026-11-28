package defpackage;

import org.json.JSONObject;

/* loaded from: classes.dex */
public final class MA2 extends OA2 {
    public final JSONObject a;

    public MA2(JSONObject jSONObject) {
        this.a = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MA2) && TX2.b(this.a, ((MA2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "No(answer=" + this.a + ")";
    }
}
