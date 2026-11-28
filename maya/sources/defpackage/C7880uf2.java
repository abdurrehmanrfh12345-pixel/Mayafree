package defpackage;

import android.database.Cursor;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* renamed from: uf2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7880uf2 {
    public final String a;
    public final Map b;
    public final Set c;
    public final Set d;

    public C7880uf2(String str, Map map, AbstractSet abstractSet, AbstractSet abstractSet2) {
        this.a = str;
        this.b = map;
        this.c = abstractSet;
        this.d = abstractSet2;
    }

    /* JADX WARN: Finally extract failed */
    public static final C7880uf2 a(C0019Ae0 c0019Ae0, String str) {
        Map b;
        C6836qU1 c6836qU1;
        C6836qU1 c6836qU12;
        String str2;
        int i;
        int i2;
        Throwable th;
        C7630tf2 c7630tf2;
        C0019Ae0 c0019Ae02 = c0019Ae0;
        StringBuilder sb = new StringBuilder("PRAGMA table_info(`");
        sb.append(str);
        String str3 = "`)";
        sb.append("`)");
        Cursor J = c0019Ae02.J(sb.toString());
        try {
            String str4 = "name";
            if (J.getColumnCount() <= 0) {
                b = I30.N;
                PZ2.s(J, null);
            } else {
                int columnIndex = J.getColumnIndex("name");
                int columnIndex2 = J.getColumnIndex("type");
                int columnIndex3 = J.getColumnIndex("notnull");
                int columnIndex4 = J.getColumnIndex("pk");
                int columnIndex5 = J.getColumnIndex("dflt_value");
                C7314sP0 c7314sP0 = new C7314sP0();
                while (J.moveToNext()) {
                    String string = J.getString(columnIndex);
                    c7314sP0.put(string, new C6881qf2(J.getInt(columnIndex4), 2, string, J.getString(columnIndex2), J.getString(columnIndex5), J.getInt(columnIndex3) != 0));
                }
                b = c7314sP0.b();
                PZ2.s(J, null);
            }
            J = c0019Ae02.J("PRAGMA foreign_key_list(`" + str + "`)");
            try {
                int columnIndex6 = J.getColumnIndex("id");
                int columnIndex7 = J.getColumnIndex("seq");
                int columnIndex8 = J.getColumnIndex("table");
                int columnIndex9 = J.getColumnIndex("on_delete");
                int columnIndex10 = J.getColumnIndex("on_update");
                int columnIndex11 = J.getColumnIndex("id");
                int columnIndex12 = J.getColumnIndex("seq");
                int columnIndex13 = J.getColumnIndex("from");
                int columnIndex14 = J.getColumnIndex("to");
                C5040jJ0 c5040jJ0 = new C5040jJ0();
                while (J.moveToNext()) {
                    c5040jJ0.add(new C7380sf2(J.getInt(columnIndex11), J.getInt(columnIndex12), J.getString(columnIndex13), J.getString(columnIndex14)));
                    b = b;
                    str4 = str4;
                    columnIndex11 = columnIndex11;
                    columnIndex12 = columnIndex12;
                    columnIndex13 = columnIndex13;
                }
                Map map = b;
                String str5 = str4;
                List j0 = SK.j0(AbstractC4716i03.e(c5040jJ0));
                J.moveToPosition(-1);
                C6836qU1 c6836qU13 = new C6836qU1();
                while (J.moveToNext()) {
                    if (J.getInt(columnIndex7) == 0) {
                        int i3 = J.getInt(columnIndex6);
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj : j0) {
                            List list = j0;
                            if (((C7380sf2) obj).N == i3) {
                                arrayList3.add(obj);
                            }
                            j0 = list;
                        }
                        List list2 = j0;
                        Iterator it = arrayList3.iterator();
                        while (it.hasNext()) {
                            C7380sf2 c7380sf2 = (C7380sf2) it.next();
                            arrayList.add(c7380sf2.P);
                            arrayList2.add(c7380sf2.Q);
                        }
                        c6836qU13.add(new C7130rf2(J.getString(columnIndex8), J.getString(columnIndex9), J.getString(columnIndex10), arrayList, arrayList2));
                        j0 = list2;
                    }
                }
                C6836qU1 a = AbstractC7835uU1.a(c6836qU13);
                PZ2.s(J, null);
                J = c0019Ae02.J("PRAGMA index_list(`" + str + "`)");
                String str6 = str5;
                try {
                    int columnIndex15 = J.getColumnIndex(str6);
                    int columnIndex16 = J.getColumnIndex("origin");
                    int columnIndex17 = J.getColumnIndex("unique");
                    if (columnIndex15 == -1 || columnIndex16 == -1 || columnIndex17 == -1) {
                        c6836qU1 = null;
                        PZ2.s(J, null);
                    } else {
                        C6836qU1 c6836qU14 = new C6836qU1();
                        while (J.moveToNext()) {
                            if ("c".equals(J.getString(columnIndex16))) {
                                String string2 = J.getString(columnIndex15);
                                boolean z = J.getInt(columnIndex17) == 1;
                                J = c0019Ae02.J("PRAGMA index_xinfo(`" + string2 + str3);
                                try {
                                    int columnIndex18 = J.getColumnIndex("seqno");
                                    int columnIndex19 = J.getColumnIndex("cid");
                                    int columnIndex20 = J.getColumnIndex(str6);
                                    int columnIndex21 = J.getColumnIndex("desc");
                                    String str7 = str6;
                                    if (columnIndex18 == -1 || columnIndex19 == -1 || columnIndex20 == -1 || columnIndex21 == -1) {
                                        str2 = str3;
                                        i = columnIndex15;
                                        i2 = columnIndex16;
                                        th = null;
                                        PZ2.s(J, null);
                                        c7630tf2 = null;
                                    } else {
                                        TreeMap treeMap = new TreeMap();
                                        str2 = str3;
                                        TreeMap treeMap2 = new TreeMap();
                                        while (J.moveToNext()) {
                                            if (J.getInt(columnIndex19) >= 0) {
                                                int i4 = J.getInt(columnIndex18);
                                                int i5 = columnIndex15;
                                                String string3 = J.getString(columnIndex20);
                                                int i6 = columnIndex21;
                                                String str8 = J.getInt(columnIndex21) > 0 ? "DESC" : "ASC";
                                                int i7 = columnIndex16;
                                                treeMap.put(Integer.valueOf(i4), string3);
                                                treeMap2.put(Integer.valueOf(i4), str8);
                                                columnIndex15 = i5;
                                                columnIndex16 = i7;
                                                columnIndex21 = i6;
                                            }
                                        }
                                        i = columnIndex15;
                                        i2 = columnIndex16;
                                        c7630tf2 = new C7630tf2(string2, z, SK.q0(treeMap.values()), SK.q0(treeMap2.values()));
                                        PZ2.s(J, null);
                                        th = null;
                                    }
                                    if (c7630tf2 == null) {
                                        PZ2.s(J, th);
                                        c6836qU12 = null;
                                        break;
                                    }
                                    c6836qU14.add(c7630tf2);
                                    c0019Ae02 = c0019Ae0;
                                    str6 = str7;
                                    str3 = str2;
                                    columnIndex15 = i;
                                    columnIndex16 = i2;
                                } finally {
                                }
                            }
                        }
                        c6836qU1 = AbstractC7835uU1.a(c6836qU14);
                        PZ2.s(J, null);
                    }
                    c6836qU12 = c6836qU1;
                    return new C7880uf2(str, map, a, c6836qU12);
                } finally {
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } finally {
                }
            }
        } finally {
            try {
                throw th2;
            } finally {
            }
        }
    }

    public final boolean equals(Object obj) {
        Set set;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7880uf2)) {
            return false;
        }
        C7880uf2 c7880uf2 = (C7880uf2) obj;
        if (!TX2.b(this.a, c7880uf2.a) || !TX2.b(this.b, c7880uf2.b) || !TX2.b(this.c, c7880uf2.c)) {
            return false;
        }
        Set set2 = this.d;
        if (set2 == null || (set = c7880uf2.d) == null) {
            return true;
        }
        return TX2.b(set2, set);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "TableInfo{name='" + this.a + "', columns=" + this.b + ", foreignKeys=" + this.c + ", indices=" + this.d + '}';
    }
}
