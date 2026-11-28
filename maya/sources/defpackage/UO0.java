package defpackage;

import org.json.JSONObject;

/* loaded from: classes.dex */
public final class UO0 {
    public final String a;
    public final JSONObject b;

    public UO0(String str, JSONObject jSONObject) {
        this.a = str;
        this.b = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UO0)) {
            return false;
        }
        UO0 uo0 = (UO0) obj;
        return TX2.b(this.a, uo0.a) && TX2.b(this.b, uo0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "MacroStep(tool=" + this.a + ", args=" + this.b + ")";
    }
}
