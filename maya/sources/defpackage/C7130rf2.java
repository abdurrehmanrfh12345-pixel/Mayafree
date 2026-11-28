package defpackage;

import java.util.List;

/* renamed from: rf2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7130rf2 {
    public final String a;
    public final String b;
    public final String c;
    public final List d;
    public final List e;

    public C7130rf2(String str, String str2, String str3, List list, List list2) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = list;
        this.e = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7130rf2)) {
            return false;
        }
        C7130rf2 c7130rf2 = (C7130rf2) obj;
        if (TX2.b(this.a, c7130rf2.a) && TX2.b(this.b, c7130rf2.b) && TX2.b(this.c, c7130rf2.c) && TX2.b(this.d, c7130rf2.d)) {
            return TX2.b(this.e, c7130rf2.e);
        }
        return false;
    }

    public final int hashCode() {
        return this.e.hashCode() + AbstractC8232w42.d(this.d, AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31), 31);
    }

    public final String toString() {
        return "ForeignKey{referenceTable='" + this.a + "', onDelete='" + this.b + " +', onUpdate='" + this.c + "', columnNames=" + this.d + ", referenceColumnNames=" + this.e + '}';
    }
}
