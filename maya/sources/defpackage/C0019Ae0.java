package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.CancellationSignal;
import android.text.TextUtils;
import java.io.Closeable;
import java.util.List;

/* renamed from: Ae0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0019Ae0 implements Closeable {
    public static final String[] P = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};
    public static final String[] Q = new String[0];
    public final SQLiteDatabase N;
    public final List O;

    public C0019Ae0(SQLiteDatabase sQLiteDatabase) {
        this.N = sQLiteDatabase;
        this.O = sQLiteDatabase.getAttachedDbs();
    }

    public final boolean D() {
        return this.N.isWriteAheadLoggingEnabled();
    }

    public final Cursor G(InterfaceC8118vc2 interfaceC8118vc2) {
        return this.N.rawQueryWithFactory(new C9124ze0(new C0318Db(interfaceC8118vc2, 1), 1), interfaceC8118vc2.c(), Q, null);
    }

    public final Cursor I(InterfaceC8118vc2 interfaceC8118vc2, CancellationSignal cancellationSignal) {
        String c = interfaceC8118vc2.c();
        String[] strArr = Q;
        return this.N.rawQueryWithFactory(new C9124ze0(interfaceC8118vc2, 0), c, strArr, null, cancellationSignal);
    }

    public final Cursor J(String str) {
        return G(new R50(str, 1));
    }

    public final void P() {
        this.N.setTransactionSuccessful();
    }

    public final int R(ContentValues contentValues, Object[] objArr) {
        if (contentValues.size() == 0) {
            throw new IllegalArgumentException("Empty values".toString());
        }
        int size = contentValues.size();
        int length = objArr.length + size;
        Object[] objArr2 = new Object[length];
        StringBuilder sb = new StringBuilder("UPDATE ");
        sb.append(P[3]);
        sb.append("WorkSpec SET ");
        int i = 0;
        for (String str : contentValues.keySet()) {
            sb.append(i > 0 ? "," : "");
            sb.append(str);
            objArr2[i] = contentValues.get(str);
            sb.append("=?");
            i++;
        }
        for (int i2 = size; i2 < length; i2++) {
            objArr2[i2] = objArr[i2 - size];
        }
        if (!TextUtils.isEmpty("last_enqueue_time = 0 AND interval_duration <> 0 ")) {
            sb.append(" WHERE last_enqueue_time = 0 AND interval_duration <> 0 ");
        }
        C0747He0 g = g(sb.toString());
        int length2 = objArr2.length;
        int i3 = 0;
        while (i3 < length2) {
            Object obj = objArr2[i3];
            i3++;
            if (obj == null) {
                g.B(i3);
            } else if (obj instanceof byte[]) {
                g.h0(i3, (byte[]) obj);
            } else if (obj instanceof Float) {
                g.E(i3, ((Number) obj).floatValue());
            } else if (obj instanceof Double) {
                g.E(i3, ((Number) obj).doubleValue());
            } else if (obj instanceof Long) {
                g.b0(i3, ((Number) obj).longValue());
            } else if (obj instanceof Integer) {
                g.b0(i3, ((Number) obj).intValue());
            } else if (obj instanceof Short) {
                g.b0(i3, ((Number) obj).shortValue());
            } else if (obj instanceof Byte) {
                g.b0(i3, ((Number) obj).byteValue());
            } else if (obj instanceof String) {
                g.q(i3, (String) obj);
            } else {
                if (!(obj instanceof Boolean)) {
                    throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i3 + " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String");
                }
                g.b0(i3, ((Boolean) obj).booleanValue() ? 1L : 0L);
            }
        }
        return g.O.executeUpdateDelete();
    }

    public final void c() {
        this.N.beginTransaction();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.N.close();
    }

    public final void d() {
        this.N.beginTransactionNonExclusive();
    }

    public final C0747He0 g(String str) {
        return new C0747He0(this.N.compileStatement(str));
    }

    public final boolean isOpen() {
        return this.N.isOpen();
    }

    public final void m() {
        this.N.endTransaction();
    }

    public final void w(String str) {
        this.N.execSQL(str);
    }

    public final void y(Object[] objArr) {
        this.N.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", objArr);
    }

    public final boolean z() {
        return this.N.inTransaction();
    }
}
