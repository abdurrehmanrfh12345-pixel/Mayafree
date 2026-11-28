package defpackage;

import java.io.OutputStream;

/* renamed from: uI2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7788uI2 extends OutputStream {
    public final /* synthetic */ int N;
    public long O;

    @Override // java.io.OutputStream
    public final void write(int i) {
        switch (this.N) {
            case 0:
                this.O++;
                return;
            default:
                this.O++;
                return;
        }
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        switch (this.N) {
            case 0:
                this.O += bArr.length;
                return;
            default:
                this.O += bArr.length;
                return;
        }
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        int length;
        int i3;
        int length2;
        int i4;
        switch (this.N) {
            case 0:
                if (i >= 0 && i <= (length = bArr.length) && i2 >= 0 && (i3 = i + i2) <= length && i3 >= 0) {
                    this.O += i2;
                    return;
                }
                throw new IndexOutOfBoundsException();
            default:
                if (i >= 0 && i <= (length2 = bArr.length) && i2 >= 0 && (i4 = i + i2) <= length2 && i4 >= 0) {
                    this.O += i2;
                    return;
                }
                throw new IndexOutOfBoundsException();
        }
    }
}
