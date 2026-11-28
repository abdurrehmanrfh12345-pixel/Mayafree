package defpackage;

import org.json.JSONObject;

/* loaded from: classes.dex */
public final class EZ1 implements HZ1 {
    public final JSONObject a;

    public EZ1(JSONObject jSONObject) {
        this.a = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof EZ1) && TX2.b(this.a, ((EZ1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Ok(json=" + this.a + ")";
    }
}
