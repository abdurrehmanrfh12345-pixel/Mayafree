package defpackage;

import java.text.CharacterIterator;

/* loaded from: classes.dex */
public final class FC implements CharacterIterator {
    public final CharSequence N;
    public final int P;
    public final int O = 0;
    public int Q = 0;

    public FC(int i, CharSequence charSequence) {
        this.N = charSequence;
        this.P = i;
    }

    @Override // java.text.CharacterIterator
    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // java.text.CharacterIterator
    public final char current() {
        int i = this.Q;
        if (i == this.P) {
            return (char) 65535;
        }
        return this.N.charAt(i);
    }

    @Override // java.text.CharacterIterator
    public final char first() {
        this.Q = this.O;
        return current();
    }

    @Override // java.text.CharacterIterator
    public final int getBeginIndex() {
        return this.O;
    }

    @Override // java.text.CharacterIterator
    public final int getEndIndex() {
        return this.P;
    }

    @Override // java.text.CharacterIterator
    public final int getIndex() {
        return this.Q;
    }

    @Override // java.text.CharacterIterator
    public final char last() {
        int i = this.O;
        int i2 = this.P;
        if (i == i2) {
            this.Q = i2;
            return (char) 65535;
        }
        int i3 = i2 - 1;
        this.Q = i3;
        return this.N.charAt(i3);
    }

    @Override // java.text.CharacterIterator
    public final char next() {
        int i = this.Q + 1;
        this.Q = i;
        int i2 = this.P;
        if (i < i2) {
            return this.N.charAt(i);
        }
        this.Q = i2;
        return (char) 65535;
    }

    @Override // java.text.CharacterIterator
    public final char previous() {
        int i = this.Q;
        if (i <= this.O) {
            return (char) 65535;
        }
        int i2 = i - 1;
        this.Q = i2;
        return this.N.charAt(i2);
    }

    @Override // java.text.CharacterIterator
    public final char setIndex(int i) {
        if (i > this.P || this.O > i) {
            throw new IllegalArgumentException("invalid position");
        }
        this.Q = i;
        return current();
    }
}
