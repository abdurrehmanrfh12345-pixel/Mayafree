package defpackage;

import java.util.Set;

/* renamed from: nJ1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6042nJ1 {
    public static final Set n;
    public static final Set o;
    public final int a = 2;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;

    static {
        Set h = AbstractC7835uU1.h("no_words", "no_speech", "words_timeout", "noise", "own_voice");
        n = h;
        Set h2 = AbstractC7835uU1.h("far", "decider", "deadline");
        o = h2;
        AbstractC7835uU1.f(h, h2);
    }

    public final boolean a(String str) {
        boolean z = false;
        if (!n.contains(str)) {
            if (o.contains(str)) {
                this.d++;
            }
            return z;
        }
        this.c++;
        int i = this.b;
        int i2 = this.a;
        boolean z2 = i >= i2;
        int i3 = i + 1;
        this.b = i3;
        if (!z2 && i3 >= i2) {
            z = true;
        }
        if (z) {
            this.i++;
        }
        return z;
    }
}
