package defpackage;

import java.util.Iterator;

/* loaded from: classes2.dex */
public abstract class CC implements Iterable, PA0 {
    public final char N;
    public final char O;
    public final int P = 1;

    public CC(char c, char c2) {
        this.N = c;
        this.O = (char) RT2.b(c, c2, 1);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new DC(this.N, this.O, this.P);
    }
}
