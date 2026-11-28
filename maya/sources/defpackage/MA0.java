package defpackage;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import java.util.logging.Logger;

/* loaded from: classes2.dex */
public class MA0 extends AbstractC8108va0 {
    @Override // defpackage.AbstractC8108va0
    public void a(C5173jq1 c5173jq1, C5173jq1 c5173jq12) {
        if (c5173jq1.f().renameTo(c5173jq12.f())) {
            return;
        }
        throw new IOException("failed to move " + c5173jq1 + " to " + c5173jq12);
    }

    @Override // defpackage.AbstractC8108va0
    public final void b(C5173jq1 c5173jq1) {
        if (c5173jq1.f().mkdir()) {
            return;
        }
        M50 e = e(c5173jq1);
        if (e == null || !e.c) {
            throw new IOException("failed to create directory: " + c5173jq1);
        }
    }

    @Override // defpackage.AbstractC8108va0
    public final void c(C5173jq1 c5173jq1) {
        if (Thread.interrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        File f = c5173jq1.f();
        if (f.delete() || !f.exists()) {
            return;
        }
        throw new IOException("failed to delete " + c5173jq1);
    }

    @Override // defpackage.AbstractC8108va0
    public M50 e(C5173jq1 c5173jq1) {
        File f = c5173jq1.f();
        boolean isFile = f.isFile();
        boolean isDirectory = f.isDirectory();
        long lastModified = f.lastModified();
        long length = f.length();
        if (isFile || isDirectory || lastModified != 0 || length != 0 || f.exists()) {
            return new M50(isFile, isDirectory, Long.valueOf(length), null, Long.valueOf(lastModified), null);
        }
        return null;
    }

    @Override // defpackage.AbstractC8108va0
    public final LA0 f(C5173jq1 c5173jq1) {
        return new LA0(false, new RandomAccessFile(c5173jq1.f(), "r"));
    }

    @Override // defpackage.AbstractC8108va0
    public final LA0 g(C5173jq1 c5173jq1) {
        return new LA0(true, new RandomAccessFile(c5173jq1.f(), "rw"));
    }

    @Override // defpackage.AbstractC8108va0
    public final InterfaceC6994r72 h(C5173jq1 c5173jq1) {
        File f = c5173jq1.f();
        Logger logger = AbstractC1907Si1.a;
        return new C0450Ei(1, new FileInputStream(f), C3655dm2.d);
    }

    public String toString() {
        return "JvmSystemFileSystem";
    }
}
