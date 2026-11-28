package defpackage;

import org.json.JSONObject;

/* renamed from: Pa0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1562Pa0 extends AbstractC3066bQ2 {
    public final JSONObject c;

    public C1562Pa0(JSONObject jSONObject) {
        this.c = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1562Pa0) && TX2.b(this.c, ((C1562Pa0) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return "Refused(answer=" + this.c + ")";
    }
}
