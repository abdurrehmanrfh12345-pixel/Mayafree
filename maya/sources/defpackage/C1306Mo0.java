package defpackage;

import java.io.IOException;

/* renamed from: Mo0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1306Mo0 extends IOException {
    public final String N;

    public C1306Mo0(String str) {
        super("HostPolicy: ".concat(str));
        this.N = str;
    }
}
