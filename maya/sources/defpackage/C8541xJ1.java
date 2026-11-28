package defpackage;

import java.util.List;

/* renamed from: xJ1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8541xJ1 {
    public final String a;
    public final List b;

    public C8541xJ1(String str, List list) {
        this.a = str;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8541xJ1)) {
            return false;
        }
        C8541xJ1 c8541xJ1 = (C8541xJ1) obj;
        return TX2.b(this.a, c8541xJ1.a) && TX2.b(this.b, c8541xJ1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Filled(text=" + this.a + ", missing=" + this.b + ")";
    }
}
