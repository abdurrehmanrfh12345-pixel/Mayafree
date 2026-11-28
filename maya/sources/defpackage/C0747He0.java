package defpackage;

import android.database.sqlite.SQLiteStatement;

/* renamed from: He0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0747He0 extends C0643Ge0 implements InterfaceC7868uc2 {
    public final SQLiteStatement O;

    public C0747He0(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        this.O = sQLiteStatement;
    }

    public final long c() {
        return this.O.executeInsert();
    }

    public final int d() {
        return this.O.executeUpdateDelete();
    }
}
