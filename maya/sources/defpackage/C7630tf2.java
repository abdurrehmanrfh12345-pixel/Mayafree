package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: tf2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7630tf2 {
    public final String a;
    public final boolean b;
    public final List c;
    public final List d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
    public C7630tf2(String str, boolean z, List list, List list2) {
        this.a = str;
        this.b = z;
        this.c = list;
        this.d = list2;
        if (list2.isEmpty()) {
            int size = list.size();
            list2 = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                list2.add("ASC");
            }
        }
        this.d = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7630tf2)) {
            return false;
        }
        C7630tf2 c7630tf2 = (C7630tf2) obj;
        if (this.b != c7630tf2.b || !TX2.b(this.c, c7630tf2.c) || !TX2.b(this.d, c7630tf2.d)) {
            return false;
        }
        String str = this.a;
        boolean u = AbstractC2396Xa2.u(str, "index_", false);
        String str2 = c7630tf2.a;
        return u ? AbstractC2396Xa2.u(str2, "index_", false) : str.equals(str2);
    }

    public final int hashCode() {
        String str = this.a;
        return this.d.hashCode() + AbstractC8232w42.d(this.c, (((AbstractC2396Xa2.u(str, "index_", false) ? -1184239155 : str.hashCode()) * 31) + (this.b ? 1 : 0)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Index{name='");
        sb.append(this.a);
        sb.append("', unique=");
        sb.append(this.b);
        sb.append(", columns=");
        sb.append(this.c);
        sb.append(", orders=");
        return AbstractC5894mj.o(sb, this.d, "'}");
    }
}
