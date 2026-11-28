package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.work.impl.WorkDatabase_Impl;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.TreeMap;

/* renamed from: ef, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3874ef implements InterfaceC4273gF0, InterfaceC7376se2 {
    public final /* synthetic */ int N;
    public int O;
    public Object P;
    public Object Q;

    public C3874ef(SA1 sa1) {
        this.N = 5;
        this.Q = sa1;
        this.O = 1;
    }

    public static void f(String str) {
        if (AbstractC2396Xa2.o(str, ":memory:")) {
            return;
        }
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = TX2.c(str.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                } else {
                    length--;
                }
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        if (str.subSequence(i, length + 1).toString().length() != 0) {
            try {
                SQLiteDatabase.deleteDatabase(new File(str));
            } catch (Exception unused) {
            }
        }
    }

    @Override // defpackage.InterfaceC4273gF0
    public int a(Object obj) {
        C8871yd1 c8871yd1 = (C8871yd1) this.P;
        int c = c8871yd1.c(obj);
        if (c >= 0) {
            return c8871yd1.c[c];
        }
        return -1;
    }

    public void b(int i, ZE0 ze0) {
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC4244g8.j("size should be >=0, but was ", i).toString());
        }
        if (i == 0) {
            return;
        }
        C2698Zy0 c2698Zy0 = new C2698Zy0(this.O, i, ze0);
        this.O += i;
        ((C2199Vd1) this.P).c(c2698Zy0);
    }

    @Override // defpackage.InterfaceC7376se2
    public Object c() {
        ((C4431gs2) this.P).d.a((C2125Ul) this.Q, this.O + 1, false);
        return null;
    }

    public void d() {
        C8813yP c8813yP;
        ImageView imageView = (ImageView) this.P;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            AbstractC4216g10.a(drawable);
        }
        if (drawable == null || (c8813yP = (C8813yP) this.Q) == null) {
            return;
        }
        C3123bf.c(drawable, c8813yP, imageView.getDrawableState());
    }

    public void e(int i) {
        if (i < 0 || i >= this.O) {
            StringBuilder h = AbstractC1815Rl1.h("Index ", i, ", size ");
            h.append(this.O);
            throw new IndexOutOfBoundsException(h.toString());
        }
    }

    public void g(HA1 ha1) {
        List list = ha1.a;
        int size = list.size();
        int i = 0;
        while (true) {
            SA1 sa1 = (SA1) this.Q;
            if (i >= size) {
                GD0 gd0 = (GD0) this.P;
                if (gd0 == null) {
                    throw new IllegalStateException("layoutCoordinates not set".toString());
                }
                AbstractC4833iT2.p(ha1, gd0.W(0L), new C6916qo1(6, this, sa1), false);
                if (this.O == 2) {
                    int size2 = list.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        ((OA1) list.get(i2)).a();
                    }
                    C4862ib c4862ib = ha1.b;
                    if (c4862ib == null) {
                        return;
                    }
                    c4862ib.O = !sa1.d;
                    return;
                }
                return;
            }
            if (((OA1) list.get(i)).b()) {
                if (this.O == 2) {
                    GD0 gd02 = (GD0) this.P;
                    if (gd02 == null) {
                        throw new IllegalStateException("layoutCoordinates not set".toString());
                    }
                    AbstractC4833iT2.p(ha1, gd02.W(0L), new C6428or1(sa1, 6), true);
                }
                this.O = 3;
                return;
            }
            i++;
        }
    }

    @Override // defpackage.InterfaceC4273gF0
    public Object getKey(int i) {
        int i2 = i - this.O;
        if (i2 >= 0) {
            Object[] objArr = (Object[]) this.Q;
            if (i2 <= objArr.length - 1) {
                return objArr[i2];
            }
        }
        return null;
    }

    public C2698Zy0 h(int i) {
        e(i);
        C2698Zy0 c2698Zy0 = (C2698Zy0) this.Q;
        if (c2698Zy0 != null) {
            int i2 = c2698Zy0.b;
            int i3 = c2698Zy0.a;
            if (i < i2 + i3 && i3 <= i) {
                return c2698Zy0;
            }
        }
        C2199Vd1 c2199Vd1 = (C2199Vd1) this.P;
        C2698Zy0 c2698Zy02 = (C2698Zy0) c2199Vd1.N[PX2.a(i, c2199Vd1)];
        this.Q = c2698Zy02;
        return c2698Zy02;
    }

    public String i(EnumC8867yc1 enumC8867yc1, String str) {
        EnumC8867yc1 enumC8867yc12 = EnumC8867yc1.FAST;
        if (enumC8867yc1 != enumC8867yc12 || ((String) this.Q).length() > 0 || k() != enumC8867yc12) {
            return null;
        }
        this.Q = str;
        return str;
    }

    public void j(int i) {
        int resourceId;
        ImageView imageView = (ImageView) this.P;
        Context context = imageView.getContext();
        int[] iArr = AbstractC8521xE1.e;
        C0556Fi1 r = C0556Fi1.r(context, null, iArr, i, 0);
        AbstractC3941ev2.c(imageView, imageView.getContext(), iArr, null, (TypedArray) r.P, i);
        try {
            Drawable drawable = imageView.getDrawable();
            TypedArray typedArray = (TypedArray) r.P;
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = AbstractC9082zT2.j(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                AbstractC4216g10.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                AbstractC2270Vv0.c(imageView, r.j(2));
            }
            if (typedArray.hasValue(3)) {
                AbstractC2270Vv0.d(imageView, AbstractC4216g10.b(typedArray.getInt(3, -1), null));
            }
            r.v();
        } catch (Throwable th) {
            r.v();
            throw th;
        }
    }

    public EnumC8867yc1 k() {
        EnumC8867yc1 enumC8867yc1 = AbstractC9117zc1.a;
        C3290cK0 c3290cK0 = AbstractC3541dK0.a;
        YJ0 yj0 = AbstractC3541dK0.a.e;
        EnumC8867yc1 enumC8867yc12 = (AbstractC9117zc1.a != EnumC8867yc1.FAST || yj0 == null || yj0 == YJ0.FAST) ? AbstractC9117zc1.a : EnumC8867yc1.EXPRESSIVE;
        if (enumC8867yc12 != ((EnumC8867yc1) this.P)) {
            this.P = enumC8867yc12;
            this.Q = "";
            this.O = 0;
        }
        EnumC8867yc1 enumC8867yc13 = EnumC8867yc1.FAST;
        return (enumC8867yc12 == enumC8867yc13 && ((String) this.Q).length() == 0) ? enumC8867yc13 : EnumC8867yc1.EXPRESSIVE;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006d A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void l(C0019Ae0 c0019Ae0) {
        boolean z;
        List list;
        Cursor J = c0019Ae0.J("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            if (J.moveToFirst()) {
                if (J.getInt(0) == 0) {
                    z = true;
                    PZ2.s(J, null);
                    C1121Kt2 c1121Kt2 = (C1121Kt2) this.Q;
                    c1121Kt2.getClass();
                    C1121Kt2.c(c0019Ae0);
                    if (!z) {
                        C4138fi0 r = C1121Kt2.r(c0019Ae0);
                        if (!r.b) {
                            throw new IllegalStateException("Pre-packaged database has an invalid schema: " + r.a);
                        }
                    }
                    c0019Ae0.w("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                    c0019Ae0.w("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '7d73d21f1bd82c9e5268b6dcf9fde2cb')");
                    WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) c1121Kt2.N;
                    list = workDatabase_Impl.f;
                    if (list == null) {
                        int size = list.size();
                        for (int i = 0; i < size; i++) {
                            ((JG) workDatabase_Impl.f.get(i)).getClass();
                        }
                        return;
                    }
                    return;
                }
            }
            z = false;
            PZ2.s(J, null);
            C1121Kt2 c1121Kt22 = (C1121Kt2) this.Q;
            c1121Kt22.getClass();
            C1121Kt2.c(c0019Ae0);
            if (!z) {
            }
            c0019Ae0.w("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            c0019Ae0.w("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '7d73d21f1bd82c9e5268b6dcf9fde2cb')");
            WorkDatabase_Impl workDatabase_Impl2 = (WorkDatabase_Impl) c1121Kt22.N;
            list = workDatabase_Impl2.f;
            if (list == null) {
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                PZ2.s(J, th);
                throw th2;
            }
        }
    }

    public void m(C0019Ae0 c0019Ae0, int i, int i2) {
        o(c0019Ae0, i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0091 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void n(C0019Ae0 c0019Ae0) {
        boolean z;
        C0519Ez0 c0519Ez0;
        Cursor J = c0019Ae0.J("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
        try {
            if (J.moveToFirst()) {
                if (J.getInt(0) != 0) {
                    z = true;
                    PZ2.s(J, null);
                    if (z) {
                        ((C1121Kt2) this.Q).getClass();
                        C4138fi0 r = C1121Kt2.r(c0019Ae0);
                        if (!r.b) {
                            throw new IllegalStateException("Pre-packaged database has an invalid schema: " + r.a);
                        }
                        c0019Ae0.w("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                        c0019Ae0.w("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '7d73d21f1bd82c9e5268b6dcf9fde2cb')");
                    } else {
                        Cursor G = c0019Ae0.G(new R50("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1", 1));
                        try {
                            String string = G.moveToFirst() ? G.getString(0) : null;
                            PZ2.s(G, null);
                            if (!"7d73d21f1bd82c9e5268b6dcf9fde2cb".equals(string) && !"3071c8717539de5d5353f4c8cd59a032".equals(string)) {
                                throw new IllegalStateException(AbstractC5894mj.s("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: 7d73d21f1bd82c9e5268b6dcf9fde2cb, found: ", string));
                            }
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                PZ2.s(G, th);
                                throw th2;
                            }
                        }
                    }
                    C1121Kt2 c1121Kt2 = (C1121Kt2) this.Q;
                    ((WorkDatabase_Impl) c1121Kt2.N).a = c0019Ae0;
                    c0019Ae0.w("PRAGMA foreign_keys = ON");
                    c0519Ez0 = ((WorkDatabase_Impl) c1121Kt2.N).d;
                    synchronized (c0519Ez0.k) {
                        if (!c0519Ez0.f) {
                            c0019Ae0.w("PRAGMA temp_store = MEMORY;");
                            c0019Ae0.w("PRAGMA recursive_triggers='ON';");
                            c0019Ae0.w("CREATE TEMP TABLE room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
                            c0519Ez0.c(c0019Ae0);
                            c0519Ez0.g = c0019Ae0.g("UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1");
                            c0519Ez0.f = true;
                        }
                    }
                    List list = ((WorkDatabase_Impl) c1121Kt2.N).f;
                    if (list != null) {
                        int size = list.size();
                        for (int i = 0; i < size; i++) {
                            JG jg = (JG) ((WorkDatabase_Impl) c1121Kt2.N).f.get(i);
                            jg.getClass();
                            c0019Ae0.c();
                            try {
                                StringBuilder sb = new StringBuilder("DELETE FROM workspec WHERE state IN (2, 3, 5) AND (last_enqueue_time + minimum_retention_duration) < ");
                                jg.a.getClass();
                                sb.append(System.currentTimeMillis() - ME2.a);
                                sb.append(" AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))");
                                c0019Ae0.w(sb.toString());
                                c0019Ae0.P();
                                c0019Ae0.m();
                            } catch (Throwable th3) {
                                c0019Ae0.m();
                                throw th3;
                            }
                        }
                    }
                    this.P = null;
                    return;
                }
            }
            z = false;
            PZ2.s(J, null);
            if (z) {
            }
            C1121Kt2 c1121Kt22 = (C1121Kt2) this.Q;
            ((WorkDatabase_Impl) c1121Kt22.N).a = c0019Ae0;
            c0019Ae0.w("PRAGMA foreign_keys = ON");
            c0519Ez0 = ((WorkDatabase_Impl) c1121Kt22.N).d;
            synchronized (c0519Ez0.k) {
            }
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                PZ2.s(J, th4);
                throw th5;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0041 A[EDGE_INSN: B:86:0x0041->B:69:0x0041 BREAK  A[LOOP:3: B:48:0x002a->B:70:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void o(C0019Ae0 c0019Ae0, int i, int i2) {
        Iterable iterable;
        TreeMap treeMap;
        boolean z;
        C5087jV c5087jV = (C5087jV) this.P;
        C1121Kt2 c1121Kt2 = (C1121Kt2) this.Q;
        if (c5087jV != null) {
            C0123Be0 c0123Be0 = c5087jV.d;
            c0123Be0.getClass();
            if (i == i2) {
                iterable = H30.N;
            } else {
                boolean z2 = i2 > i;
                ArrayList arrayList = new ArrayList();
                int i3 = i;
                do {
                    if (z2) {
                        if (i3 >= i2) {
                            iterable = arrayList;
                            break;
                        }
                        treeMap = (TreeMap) ((LinkedHashMap) c0123Be0.O).get(Integer.valueOf(i3));
                        if (treeMap == null) {
                            break;
                        }
                        for (Integer num : z2 ? treeMap.descendingKeySet() : treeMap.keySet()) {
                            if (z2) {
                                int i4 = i3 + 1;
                                int intValue = num.intValue();
                                if (i4 <= intValue && intValue <= i2) {
                                    arrayList.add(treeMap.get(num));
                                    i3 = num.intValue();
                                    z = true;
                                    break;
                                }
                            } else {
                                int intValue2 = num.intValue();
                                if (i2 <= intValue2 && intValue2 < i3) {
                                    arrayList.add(treeMap.get(num));
                                    i3 = num.intValue();
                                    z = true;
                                    break;
                                    break;
                                }
                            }
                        }
                        z = false;
                    } else {
                        if (i3 <= i2) {
                            iterable = arrayList;
                            break;
                        }
                        treeMap = (TreeMap) ((LinkedHashMap) c0123Be0.O).get(Integer.valueOf(i3));
                        if (treeMap == null) {
                        }
                    }
                } while (z);
                iterable = null;
            }
            if (iterable != null) {
                c1121Kt2.getClass();
                C5040jJ0 c5040jJ0 = new C5040jJ0();
                Cursor J = c0019Ae0.J("SELECT name FROM sqlite_master WHERE type = 'trigger'");
                while (J.moveToNext()) {
                    try {
                        c5040jJ0.add(J.getString(0));
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            PZ2.s(J, th);
                            throw th2;
                        }
                    }
                }
                PZ2.s(J, null);
                ListIterator listIterator = AbstractC4716i03.e(c5040jJ0).listIterator(0);
                while (true) {
                    C7910un0 c7910un0 = (C7910un0) listIterator;
                    if (!c7910un0.hasNext()) {
                        break;
                    }
                    String str = (String) c7910un0.next();
                    if (AbstractC2396Xa2.u(str, "room_fts_content_sync_", false)) {
                        c0019Ae0.w("DROP TRIGGER IF EXISTS ".concat(str));
                    }
                }
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    ((T91) it.next()).a(c0019Ae0);
                }
                C4138fi0 r = C1121Kt2.r(c0019Ae0);
                if (!r.b) {
                    throw new IllegalStateException("Migration didn't properly handle: " + r.a);
                }
                c0019Ae0.w("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                c0019Ae0.w("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '7d73d21f1bd82c9e5268b6dcf9fde2cb')");
                return;
            }
        }
        C5087jV c5087jV2 = (C5087jV) this.P;
        if (c5087jV2 == null || c5087jV2.a(i, i2)) {
            throw new IllegalStateException(AbstractC6454oy.e(i, i2, "A migration from ", " to ", " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods."));
        }
        c1121Kt2.getClass();
        c0019Ae0.w("DROP TABLE IF EXISTS `Dependency`");
        c0019Ae0.w("DROP TABLE IF EXISTS `WorkSpec`");
        c0019Ae0.w("DROP TABLE IF EXISTS `WorkTag`");
        c0019Ae0.w("DROP TABLE IF EXISTS `SystemIdInfo`");
        c0019Ae0.w("DROP TABLE IF EXISTS `WorkName`");
        c0019Ae0.w("DROP TABLE IF EXISTS `WorkProgress`");
        c0019Ae0.w("DROP TABLE IF EXISTS `Preference`");
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) c1121Kt2.N;
        List list = workDatabase_Impl.f;
        if (list != null) {
            int size = list.size();
            for (int i5 = 0; i5 < size; i5++) {
                ((JG) workDatabase_Impl.f.get(i5)).getClass();
            }
        }
        C1121Kt2.c(c0019Ae0);
    }

    public boolean p(PL1 pl1) {
        String str = pl1.a;
        if (str.length() == 0 || ((LinkedHashSet) this.Q).contains(str)) {
            return false;
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.P;
        PL1 pl12 = (PL1) linkedHashMap.get(str);
        if (pl12 != null && pl1.d.length() == 0) {
            pl1 = PL1.a(pl1, null, pl12.d, 7);
        }
        linkedHashMap.put(str, pl1);
        while (linkedHashMap.size() > this.O) {
            linkedHashMap.remove(SK.J(linkedHashMap.keySet()));
        }
        return true;
    }

    public void q(String str, C3605da0 c3605da0) {
        int i = this.O + 1;
        Object[] objArr = (Object[]) this.P;
        int length = objArr.length;
        int i2 = i + i;
        if (i2 > length) {
            if (i2 < 0) {
                throw new AssertionError("cannot store more than MAX_VALUE elements");
            }
            int i3 = length + (length >> 1) + 1;
            if (i3 < i2) {
                int highestOneBit = Integer.highestOneBit(i2 - 1);
                i3 = highestOneBit + highestOneBit;
            }
            if (i3 < 0) {
                i3 = Reader.READ_DONE;
            }
            this.P = Arrays.copyOf(objArr, i3);
        }
        Object[] objArr2 = (Object[]) this.P;
        int i4 = this.O;
        int i5 = i4 + i4;
        objArr2[i5] = str;
        objArr2[i5 + 1] = c3605da0;
        this.O = i4 + 1;
    }

    public byte[] r(int i) {
        ((C6587pU2) this.Q).h = Boolean.valueOf(1 == (i ^ 1));
        C6587pU2 c6587pU2 = (C6587pU2) this.Q;
        c6587pU2.f = Boolean.FALSE;
        F03 f03 = new F03(c6587pU2);
        C4911in1 c4911in1 = (C4911in1) this.P;
        c4911in1.a = f03;
        try {
            q13.P();
            C1779Rc1 c1779Rc1 = C1779Rc1.e0;
            if (i != 0) {
                DY2 dy2 = new DY2(c4911in1);
                C4526hF2 c4526hF2 = new C4526hF2(5);
                c1779Rc1.n(c4526hF2);
                return new TI2(new HashMap((HashMap) c4526hF2.O), new HashMap((HashMap) c4526hF2.P), (C7504tA0) c4526hF2.Q).b(dy2);
            }
            DY2 dy22 = new DY2(c4911in1);
            C8254wA0 c8254wA0 = new C8254wA0();
            c1779Rc1.n(c8254wA0);
            c8254wA0.Q = true;
            StringWriter stringWriter = new StringWriter();
            try {
                JA0 ja0 = new JA0(stringWriter, c8254wA0.N, c8254wA0.O, c8254wA0.P, c8254wA0.Q);
                ja0.e(dy22);
                ja0.g();
                ja0.b.flush();
            } catch (IOException unused) {
            }
            return stringWriter.toString().getBytes("utf-8");
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }

    public String toString() {
        switch (this.N) {
            case 10:
                StringBuilder sb = new StringBuilder();
                if (((OD1) this.P) == OD1.HTTP_1_0) {
                    sb.append("HTTP/1.0");
                } else {
                    sb.append("HTTP/1.1");
                }
                sb.append(' ');
                sb.append(this.O);
                sb.append(' ');
                sb.append((String) this.Q);
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public C3874ef(C4431gs2 c4431gs2, C2125Ul c2125Ul, int i) {
        this.N = 12;
        this.P = c4431gs2;
        this.Q = c2125Ul;
        this.O = i;
    }

    public /* synthetic */ C3874ef(Object obj, int i, Serializable serializable, int i2) {
        this.N = i2;
        this.P = obj;
        this.O = i;
        this.Q = serializable;
    }

    public C3874ef(C4911in1 c4911in1, int i) {
        this.N = 15;
        this.Q = new Object();
        this.P = c4911in1;
        q13.P();
        this.O = i;
    }

    public C3874ef(C5087jV c5087jV, C1121Kt2 c1121Kt2) {
        this.N = 7;
        this.N = 7;
        this.O = 20;
        this.P = c5087jV;
        this.Q = c1121Kt2;
    }

    public C3874ef(ImageView imageView) {
        this.N = 0;
        this.O = 0;
        this.P = imageView;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x007b, code lost:
    
        if (r9 == null) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C3874ef(C9204zy0 c9204zy0, AbstractC3853eZ2 abstractC3853eZ2) {
        Object nv;
        this.N = 4;
        C3874ef h = abstractC3853eZ2.h();
        int i = c9204zy0.N;
        if (i >= 0) {
            int min = Math.min(c9204zy0.O, h.O - 1);
            if (min < i) {
                this.P = AbstractC2886ai1.a;
                this.Q = new Object[0];
                this.O = 0;
                return;
            }
            int i2 = (min - i) + 1;
            this.Q = new Object[i2];
            this.O = i;
            C8871yd1 c8871yd1 = new C8871yd1(i2);
            h.e(i);
            h.e(min);
            if (min >= i) {
                C2199Vd1 c2199Vd1 = (C2199Vd1) h.P;
                int a = PX2.a(i, c2199Vd1);
                int i3 = ((C2698Zy0) c2199Vd1.N[a]).a;
                while (i3 <= min) {
                    C2698Zy0 c2698Zy0 = (C2698Zy0) c2199Vd1.N[a];
                    InterfaceC0543Ff0 key = ((ZE0) c2698Zy0.c).getKey();
                    int i4 = c2698Zy0.a;
                    int max = Math.max(i, i4);
                    int min2 = Math.min(min, (c2698Zy0.b + i4) - 1);
                    if (max <= min2) {
                        while (true) {
                            if (key != null) {
                                nv = key.l(Integer.valueOf(max - i4));
                            }
                            nv = new NV(max);
                            c8871yd1.f(max, nv);
                            ((Object[]) this.Q)[max - this.O] = nv;
                            max = max != min2 ? max + 1 : max;
                        }
                    }
                    i3 += c2698Zy0.b;
                    a++;
                }
                this.P = c8871yd1;
                return;
            }
            throw new IllegalArgumentException(("toIndex (" + min + ") should be not smaller than fromIndex (" + i + ')').toString());
        }
        throw new IllegalStateException("negative nearestRange.first".toString());
    }

    public C3874ef(Collection collection) {
        Integer num;
        this.N = 11;
        ArrayList arrayList = new ArrayList();
        for (Object obj : collection) {
            if (true ^ AbstractC2396Xa2.p((String) obj)) {
                arrayList.add(obj);
            }
        }
        HashSet o0 = SK.o0(arrayList);
        this.P = o0;
        HashSet hashSet = new HashSet();
        Iterator it = o0.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String str = (String) it.next();
            int length = str.length();
            if (1 <= length) {
                int i = 1;
                while (true) {
                    hashSet.add(str.substring(0, i));
                    i = i != length ? i + 1 : i;
                }
            }
        }
        this.Q = hashSet;
        Iterator it2 = ((HashSet) this.P).iterator();
        if (it2.hasNext()) {
            Integer valueOf = Integer.valueOf(((String) it2.next()).length());
            while (it2.hasNext()) {
                Integer valueOf2 = Integer.valueOf(((String) it2.next()).length());
                if (valueOf.compareTo(valueOf2) < 0) {
                    valueOf = valueOf2;
                }
            }
            num = valueOf;
        } else {
            num = null;
        }
        this.O = num != null ? num.intValue() : 0;
    }

    public C3874ef(int i, byte b) {
        EnumC8867yc1 enumC8867yc1;
        this.N = i;
        switch (i) {
            case 3:
                this.P = new C2199Vd1(new C2698Zy0[16]);
                return;
            case 8:
                this.O = 32;
                this.P = new LinkedHashMap();
                this.Q = new LinkedHashSet();
                return;
            case 9:
                return;
            case TYPE_ENUM_VALUE:
                this.P = new Object[8];
                this.O = 0;
                return;
            default:
                EnumC8867yc1 enumC8867yc12 = AbstractC9117zc1.a;
                C3290cK0 c3290cK0 = AbstractC3541dK0.a;
                YJ0 yj0 = AbstractC3541dK0.a.e;
                if (AbstractC9117zc1.a == EnumC8867yc1.FAST && yj0 != null && yj0 != YJ0.FAST) {
                    enumC8867yc1 = EnumC8867yc1.EXPRESSIVE;
                } else {
                    enumC8867yc1 = AbstractC9117zc1.a;
                }
                this.P = enumC8867yc1;
                this.Q = "";
                return;
        }
    }

    public C3874ef(int i, String str, VE2 ve2) {
        this.N = 13;
        this.O = i;
        this.P = str;
        this.Q = ve2;
    }

    public C3874ef(InterfaceC5194jv2 interfaceC5194jv2) {
        this.N = 1;
        this.P = interfaceC5194jv2;
    }
}
