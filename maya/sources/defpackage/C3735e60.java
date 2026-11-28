package defpackage;

import android.media.MediaDataSource;
import java.io.IOException;

/* renamed from: e60, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3735e60 extends MediaDataSource {
    public long N;
    public final /* synthetic */ C3986f60 O;

    public C3735e60(C3986f60 c3986f60) {
        this.O = c3986f60;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // android.media.MediaDataSource
    public final long getSize() {
        return -1L;
    }

    @Override // android.media.MediaDataSource
    public final int readAt(long j, byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        if (j < 0) {
            return -1;
        }
        try {
            long j2 = this.N;
            C3986f60 c3986f60 = this.O;
            if (j2 != j) {
                if (j2 >= 0 && j >= j2 + c3986f60.N.available()) {
                    return -1;
                }
                c3986f60.c(j);
                this.N = j;
            }
            if (i2 > c3986f60.N.available()) {
                i2 = c3986f60.N.available();
            }
            int read = c3986f60.read(bArr, i, i2);
            if (read >= 0) {
                this.N += read;
                return read;
            }
        } catch (IOException unused) {
        }
        this.N = -1L;
        return -1;
    }
}
