package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class XP1 implements InterfaceC2659Zo1 {
    public final int N;
    public final List O;
    public Float P = null;
    public Float Q = null;
    public PP1 R = null;
    public PP1 S = null;

    public XP1(int i, List list) {
        this.N = i;
        this.O = list;
    }

    @Override // defpackage.InterfaceC2659Zo1
    public final boolean C() {
        return this.O.contains(this);
    }
}
