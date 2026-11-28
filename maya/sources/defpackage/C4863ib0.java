package defpackage;

import javax.crypto.Mac;

/* renamed from: ib0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4863ib0 {
    public final Mac a;

    public C4863ib0(Mac mac) {
        this.a = mac;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4863ib0) && TX2.b(this.a, ((C4863ib0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Ready(mac=" + this.a + ")";
    }
}
