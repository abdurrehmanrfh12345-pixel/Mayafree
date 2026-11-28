package defpackage;

import java.util.Collections;
import java.util.Map;

/* renamed from: fa0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C4106fa0 {
    public final String a;
    public final Map b;

    public C4106fa0(String str, Map map) {
        this.a = str;
        this.b = map;
    }

    public static C6510pB1 a(String str) {
        return new C6510pB1(str, 7);
    }

    public static C4106fa0 b(String str) {
        return new C4106fa0(str, Collections.emptyMap());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4106fa0)) {
            return false;
        }
        C4106fa0 c4106fa0 = (C4106fa0) obj;
        return this.a.equals(c4106fa0.a) && this.b.equals(c4106fa0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "FieldDescriptor{name=" + this.a + ", properties=" + this.b.values() + "}";
    }
}
