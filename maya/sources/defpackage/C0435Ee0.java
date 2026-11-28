package defpackage;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Pair;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* renamed from: Ee0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0435Ee0 extends SQLiteOpenHelper {
    public static final /* synthetic */ int U = 0;
    public final Context N;
    public final C0123Be0 O;
    public final C3874ef P;
    public final boolean Q;
    public boolean R;
    public final JC1 S;
    public boolean T;

    public C0435Ee0(Context context, String str, final C0123Be0 c0123Be0, final C3874ef c3874ef, boolean z) {
        super(context, str, null, c3874ef.O, new DatabaseErrorHandler() { // from class: Ce0
            @Override // android.database.DatabaseErrorHandler
            public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                int i = C0435Ee0.U;
                C0123Be0 c0123Be02 = c0123Be0;
                C0019Ae0 c0019Ae0 = (C0019Ae0) c0123Be02.O;
                if (c0019Ae0 == null || !TX2.b(c0019Ae0.N, sQLiteDatabase)) {
                    c0019Ae0 = new C0019Ae0(sQLiteDatabase);
                    c0123Be02.O = c0019Ae0;
                }
                SQLiteDatabase sQLiteDatabase2 = c0019Ae0.N;
                boolean isOpen = sQLiteDatabase2.isOpen();
                C3874ef c3874ef2 = C3874ef.this;
                if (!isOpen) {
                    String path = sQLiteDatabase2.getPath();
                    if (path != null) {
                        c3874ef2.getClass();
                        C3874ef.f(path);
                        return;
                    }
                    return;
                }
                List list = null;
                try {
                    try {
                        list = c0019Ae0.O;
                    } catch (SQLiteException unused) {
                    }
                    try {
                        c0019Ae0.close();
                    } catch (IOException unused2) {
                        if (list != null) {
                            return;
                        }
                    }
                } finally {
                    if (list != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            String str2 = (String) ((Pair) it.next()).second;
                            c3874ef2.getClass();
                            C3874ef.f(str2);
                        }
                    } else {
                        String path2 = sQLiteDatabase2.getPath();
                        if (path2 != null) {
                            c3874ef2.getClass();
                            C3874ef.f(path2);
                        }
                    }
                }
            }
        });
        this.N = context;
        this.O = c0123Be0;
        this.P = c3874ef;
        this.Q = z;
        this.S = new JC1(str == null ? UUID.randomUUID().toString() : str, context.getCacheDir(), false);
    }

    public final C0019Ae0 c(boolean z) {
        JC1 jc1 = this.S;
        try {
            jc1.a((this.T || getDatabaseName() == null) ? false : true);
            this.R = false;
            SQLiteDatabase g = g(z);
            if (!this.R) {
                C0019Ae0 d = d(g);
                jc1.b();
                return d;
            }
            close();
            C0019Ae0 c = c(z);
            jc1.b();
            return c;
        } catch (Throwable th) {
            jc1.b();
            throw th;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public final void close() {
        JC1 jc1 = this.S;
        try {
            jc1.a(jc1.a);
            super.close();
            this.O.O = null;
            this.T = false;
        } finally {
            jc1.b();
        }
    }

    public final C0019Ae0 d(SQLiteDatabase sQLiteDatabase) {
        C0123Be0 c0123Be0 = this.O;
        C0019Ae0 c0019Ae0 = (C0019Ae0) c0123Be0.O;
        if (c0019Ae0 != null && TX2.b(c0019Ae0.N, sQLiteDatabase)) {
            return c0019Ae0;
        }
        C0019Ae0 c0019Ae02 = new C0019Ae0(sQLiteDatabase);
        c0123Be0.O = c0019Ae02;
        return c0019Ae02;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v12, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v9, types: [android.database.sqlite.SQLiteDatabase] */
    public final SQLiteDatabase g(boolean z) {
        File parentFile;
        String databaseName = getDatabaseName();
        Context context = this.N;
        if (databaseName != null && (parentFile = context.getDatabasePath(databaseName).getParentFile()) != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                parentFile.toString();
            }
        }
        try {
            z = z != 0 ? getWritableDatabase() : getReadableDatabase();
            return z;
        } catch (Throwable unused) {
            super.close();
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused2) {
            }
            try {
                z = z != 0 ? getWritableDatabase() : getReadableDatabase();
                return z;
            } catch (Throwable th) {
                super.close();
                if (th instanceof C0331De0) {
                    C0331De0 c0331De0 = th;
                    int C = AbstractC8195vw.C(c0331De0.N);
                    Throwable th2 = c0331De0.O;
                    if (C == 0 || C == 1 || C == 2 || C == 3) {
                        throw th2;
                    }
                    if (!(th2 instanceof SQLiteException)) {
                        throw th2;
                    }
                } else {
                    if (!(th instanceof SQLiteException)) {
                        throw th;
                    }
                    if (databaseName == null || !this.Q) {
                        throw th;
                    }
                }
                context.deleteDatabase(databaseName);
                try {
                    return z != 0 ? getWritableDatabase() : getReadableDatabase();
                } catch (C0331De0 e) {
                    throw e.O;
                }
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
        try {
            C3874ef c3874ef = this.P;
            d(sQLiteDatabase);
            c3874ef.getClass();
        } catch (Throwable th) {
            throw new C0331De0(1, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            this.P.l(d(sQLiteDatabase));
        } catch (Throwable th) {
            throw new C0331De0(2, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        this.R = true;
        try {
            this.P.m(d(sQLiteDatabase), i, i2);
        } catch (Throwable th) {
            throw new C0331De0(4, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        if (!this.R) {
            try {
                this.P.n(d(sQLiteDatabase));
            } catch (Throwable th) {
                throw new C0331De0(5, th);
            }
        }
        this.T = true;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        this.R = true;
        try {
            this.P.o(d(sQLiteDatabase), i, i2);
        } catch (Throwable th) {
            throw new C0331De0(3, th);
        }
    }
}
