package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: dZ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3600dZ extends AbstractC6104nZ {
    public final String c;
    public final C3099bZ d;
    public final boolean e;

    public C3600dZ(String str, C3099bZ c3099bZ, boolean z) {
        super(true, null);
        this.c = str;
        this.d = c3099bZ;
        this.e = z;
    }

    @Override // defpackage.AbstractC6104nZ
    public final String a() {
        String str = this.e ? " aur khol diya" : " (khul nahi paaya; Documents me hai)";
        ArrayList arrayList = new ArrayList();
        C3099bZ c3099bZ = this.d;
        List list = c3099bZ.a;
        if (!list.isEmpty()) {
            arrayList.add("nayi/badli " + list.size() + " line: " + C8356wZ2.G((ArrayList) list, 4));
        }
        List list2 = c3099bZ.b;
        if (!list2.isEmpty()) {
            arrayList.add("hatayi " + list2.size() + " line: " + C8356wZ2.G((ArrayList) list2, 3));
        }
        String concat = SK.R(arrayList, "; ", null, null, null, 62).concat(".");
        StringBuilder sb = new StringBuilder("'");
        AbstractC3637di0.o(sb, this.c, "' badal diya, usi naam se", str, ". File me sach me ye badla: ");
        return AbstractC6454oy.g(sb, concat, " Boss ko sirf yahi badlav batao; jo yahan nahi likha wo badla nahi.");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3600dZ)) {
            return false;
        }
        C3600dZ c3600dZ = (C3600dZ) obj;
        return TX2.b(this.c, c3600dZ.c) && TX2.b(this.d, c3600dZ.d) && this.e == c3600dZ.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + ((this.d.hashCode() + (this.c.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Done(fileName=");
        sb.append(this.c);
        sb.append(", change=");
        sb.append(this.d);
        sb.append(", opened=");
        return YK1.c(sb, this.e, ")");
    }
}
