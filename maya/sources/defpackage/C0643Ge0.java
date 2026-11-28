package defpackage;

import android.database.sqlite.SQLiteProgram;

/* renamed from: Ge0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0643Ge0 implements InterfaceC7868uc2 {
    public final SQLiteProgram N;

    public C0643Ge0(SQLiteProgram sQLiteProgram) {
        this.N = sQLiteProgram;
    }

    @Override // defpackage.InterfaceC7868uc2
    public final void B(int i) {
        this.N.bindNull(i);
    }

    @Override // defpackage.InterfaceC7868uc2
    public final void E(int i, double d) {
        this.N.bindDouble(i, d);
    }

    @Override // defpackage.InterfaceC7868uc2
    public final void b0(int i, long j) {
        this.N.bindLong(i, j);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.N.close();
    }

    @Override // defpackage.InterfaceC7868uc2
    public final void h0(int i, byte[] bArr) {
        this.N.bindBlob(i, bArr);
    }

    @Override // defpackage.InterfaceC7868uc2
    public final void q(int i, String str) {
        this.N.bindString(i, str);
    }
}
