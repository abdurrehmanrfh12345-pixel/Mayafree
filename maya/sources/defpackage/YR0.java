package defpackage;

import org.json.JSONObject;

/* loaded from: classes.dex */
public final class YR0 extends AbstractC8716y03 {
    public final JSONObject a;

    public YR0(JSONObject jSONObject) {
        this.a = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof YR0) && TX2.b(this.a, ((YR0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Problem(answer=" + this.a + ")";
    }
}
