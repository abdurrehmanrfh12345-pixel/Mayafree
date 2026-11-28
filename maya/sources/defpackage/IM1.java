package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class IM1 implements D50, InterfaceC7626te2 {
    public static final C7230s40 R = new C7230s40("proto");
    public final NO1 N;
    public final C5182js2 O;
    public final C5182js2 P;
    public final C4651hl Q;

    public IM1(C5182js2 c5182js2, C5182js2 c5182js22, C4651hl c4651hl, NO1 no1) {
        this.N = no1;
        this.O = c5182js2;
        this.P = c5182js22;
        this.Q = c4651hl;
    }

    public static Long d(SQLiteDatabase sQLiteDatabase, C2125Ul c2125Ul) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(c2125Ul.a, String.valueOf(AbstractC8013vC1.a(c2125Ul.c))));
        byte[] bArr = c2125Ul.b;
        if (bArr != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(bArr, 0));
        } else {
            sb.append(" and extras is null");
        }
        Cursor query = sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null);
        try {
            return !query.moveToNext() ? null : Long.valueOf(query.getLong(0));
        } finally {
            query.close();
        }
    }

    public static String w(Iterable iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(((C8901yl) it.next()).a);
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public static Object y(Cursor cursor, GM1 gm1) {
        try {
            return gm1.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public final SQLiteDatabase c() {
        NO1 no1 = this.N;
        no1.getClass();
        C5182js2 c5182js2 = this.P;
        long a = c5182js2.a();
        while (true) {
            try {
                return no1.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e) {
                if (c5182js2.a() >= this.Q.c + a) {
                    throw new RuntimeException("Timed out while trying to open db.", e);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.N.close();
    }

    public final Object g(GM1 gm1) {
        SQLiteDatabase c = c();
        c.beginTransaction();
        try {
            Object apply = gm1.apply(c);
            c.setTransactionSuccessful();
            return apply;
        } finally {
            c.endTransaction();
        }
    }

    public final Object m(InterfaceC7376se2 interfaceC7376se2) {
        SQLiteDatabase c = c();
        C5182js2 c5182js2 = this.P;
        long a = c5182js2.a();
        while (true) {
            try {
                c.beginTransaction();
                try {
                    Object c2 = interfaceC7376se2.c();
                    c.setTransactionSuccessful();
                    return c2;
                } finally {
                    c.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e) {
                if (c5182js2.a() >= this.Q.c + a) {
                    throw new RuntimeException("Timed out while trying to acquire the lock.", e);
                }
                SystemClock.sleep(50L);
            }
        }
    }
}
