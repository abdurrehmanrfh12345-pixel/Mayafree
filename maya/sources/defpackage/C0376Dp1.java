package defpackage;

import java.io.IOException;

/* renamed from: Dp1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0376Dp1 extends IOException {
    public final String N;

    public C0376Dp1(String str) {
        super("read_url blocked: ".concat(str));
        this.N = str;
    }
}
