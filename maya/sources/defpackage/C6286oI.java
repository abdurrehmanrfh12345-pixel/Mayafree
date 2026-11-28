package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: oI, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6286oI {
    public final List a;
    public final List b;

    public C6286oI(List list, List list2) {
        this.a = list;
        this.b = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    public static C6286oI b(C6286oI c6286oI, ArrayList arrayList, ArrayList arrayList2, int i) {
        ArrayList arrayList3 = arrayList;
        if ((i & 1) != 0) {
            arrayList3 = c6286oI.a;
        }
        ArrayList arrayList4 = arrayList2;
        if ((i & 2) != 0) {
            arrayList4 = c6286oI.b;
        }
        return new C6286oI(arrayList3, arrayList4);
    }

    public final String a() {
        List list = this.a;
        if (list.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder("USER KI PASAND (har project pe laagu, pichhle kaam se seekha hua):\n");
        for (C6036nI c6036nI : SK.m0(12, list)) {
            sb.append("- ");
            sb.append(c6036nI.b);
            sb.append('\n');
        }
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6286oI)) {
            return false;
        }
        C6286oI c6286oI = (C6286oI) obj;
        return TX2.b(this.a, c6286oI.a) && TX2.b(this.b, c6286oI.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Snapshot(notes=" + this.a + ", edits=" + this.b + ")";
    }
}
