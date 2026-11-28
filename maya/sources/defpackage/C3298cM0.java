package defpackage;

import java.io.Writer;

/* renamed from: cM0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3298cM0 extends Writer {
    public final StringBuilder N = new StringBuilder(128);

    public final void c() {
        StringBuilder sb = this.N;
        if (sb.length() > 0) {
            sb.toString();
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        c();
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() {
        c();
    }

    @Override // java.io.Writer
    public final void write(char[] cArr, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            char c = cArr[i + i3];
            if (c == '\n') {
                c();
            } else {
                this.N.append(c);
            }
        }
    }
}
