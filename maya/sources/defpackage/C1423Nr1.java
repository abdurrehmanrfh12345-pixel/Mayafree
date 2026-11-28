package defpackage;

import java.io.FilterInputStream;
import java.io.InputStream;

/* renamed from: Nr1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1423Nr1 extends FilterInputStream {
    public final /* synthetic */ TG1 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1423Nr1(InputStream inputStream, TG1 tg1) {
        super(inputStream);
        this.N = tg1;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        int read = super.read(bArr, i, i2);
        if (read > 0) {
            this.N.N += read;
        }
        return read;
    }
}
