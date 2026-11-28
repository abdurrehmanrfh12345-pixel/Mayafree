package defpackage;

import android.content.Context;
import java.io.File;

/* renamed from: Pd, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1573Pd {
    public static final C1573Pd a = new Object();

    public final File a(Context context) {
        return context.getNoBackupFilesDir();
    }
}
