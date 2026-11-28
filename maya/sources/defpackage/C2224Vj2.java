package defpackage;

import java.util.ArrayList;

/* renamed from: Vj2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2224Vj2 {
    public static final C2224Vj2 b = new C2224Vj2(0);
    public static final C2224Vj2 c = new C2224Vj2(1);
    public static final C2224Vj2 d = new C2224Vj2(2);
    public final int a;

    public C2224Vj2(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2224Vj2) {
            return this.a == ((C2224Vj2) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        int i = this.a;
        if (i == 0) {
            return "TextDecoration.None";
        }
        ArrayList arrayList = new ArrayList();
        if ((i & 1) != 0) {
            arrayList.add("Underline");
        }
        if ((i & 2) != 0) {
            arrayList.add("LineThrough");
        }
        if (arrayList.size() != 1) {
            return AT0.j(new StringBuilder("TextDecoration["), FZ2.c(arrayList, ", ", null, 62), ']');
        }
        return "TextDecoration." + ((String) arrayList.get(0));
    }
}
