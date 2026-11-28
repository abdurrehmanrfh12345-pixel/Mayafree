package defpackage;

/* renamed from: Wt, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2365Wt extends C2573Yt {
    public final int R;
    public final int S;

    public C2365Wt(byte[] bArr, int i, int i2) {
        super(bArr);
        C2573Yt.e(i, i + i2, bArr.length);
        this.R = i;
        this.S = i2;
    }

    @Override // defpackage.C2573Yt
    public final byte d(int i) {
        int i2 = this.S;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.O[this.R + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(AbstractC4244g8.j("Index < 0: ", i));
        }
        throw new ArrayIndexOutOfBoundsException(AbstractC3637di0.k(i, i2, "Index > length: ", ", "));
    }

    @Override // defpackage.C2573Yt
    public final void g(int i, byte[] bArr) {
        System.arraycopy(this.O, this.R, bArr, 0, i);
    }

    @Override // defpackage.C2573Yt
    public final int h() {
        return this.R;
    }

    @Override // defpackage.C2573Yt
    public final byte i(int i) {
        return this.O[this.R + i];
    }

    @Override // defpackage.C2573Yt
    public final int size() {
        return this.S;
    }
}
