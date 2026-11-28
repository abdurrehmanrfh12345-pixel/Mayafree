package defpackage;

import java.io.File;
import java.io.FileFilter;

/* renamed from: wK, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C8293wK implements FileFilter {
    public final /* synthetic */ int a;

    public /* synthetic */ C8293wK(int i) {
        this.a = i;
    }

    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        switch (this.a) {
            case 0:
                return file.isDirectory();
            case 1:
                return file.isDirectory();
            case 2:
                return file.isFile() && AbstractC2396Xa2.m(file.getName(), ".wav", true);
            case 3:
                return file.isFile() && !AbstractC2396Xa2.u(file.getName(), ".", false);
            default:
                return file.isFile() && AbstractC2396Xa2.m(file.getName(), ".wav", false);
        }
    }
}
