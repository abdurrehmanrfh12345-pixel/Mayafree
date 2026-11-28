package defpackage;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public final class NO1 extends SQLiteOpenHelper {
    public static final List P = Arrays.asList(LO1.b, LO1.c, LO1.d, LO1.e);
    public final int N;
    public boolean O;

    public NO1(int i, Context context, String str) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, i);
        this.O = false;
        this.N = i;
    }

    public static void c(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        List list = P;
        if (i2 <= list.size()) {
            while (i < i2) {
                ((MO1) list.get(i)).a(sQLiteDatabase);
                i++;
            }
        } else {
            StringBuilder p = AbstractC5894mj.p(i, i2, "Migration from ", " to ", " was requested, but cannot be performed. Only ");
            p.append(list.size());
            p.append(" migrations are provided");
            throw new IllegalArgumentException(p.toString());
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
        this.O = true;
        sQLiteDatabase.rawQuery("PRAGMA busy_timeout=0;", new String[0]).close();
        sQLiteDatabase.setForeignKeyConstraintsEnabled(true);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        if (!this.O) {
            onConfigure(sQLiteDatabase);
        }
        c(sQLiteDatabase, 0, this.N);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.execSQL("DROP TABLE events");
        sQLiteDatabase.execSQL("DROP TABLE event_metadata");
        sQLiteDatabase.execSQL("DROP TABLE transport_contexts");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS event_payloads");
        if (!this.O) {
            onConfigure(sQLiteDatabase);
        }
        c(sQLiteDatabase, 0, i2);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        if (this.O) {
            return;
        }
        onConfigure(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (!this.O) {
            onConfigure(sQLiteDatabase);
        }
        c(sQLiteDatabase, i, i2);
    }
}
