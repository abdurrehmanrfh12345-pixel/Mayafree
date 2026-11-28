package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: ut, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7933ut extends OX2 {
    public final String a;
    public final List b;

    public C7933ut(String str, ArrayList arrayList) {
        this.a = str;
        this.b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7933ut)) {
            return false;
        }
        C7933ut c7933ut = (C7933ut) obj;
        return TX2.b(this.a, c7933ut.a) && TX2.b(this.b, c7933ut.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "UnknownField(raw=" + this.a + ", known=" + this.b + ")";
    }
}
