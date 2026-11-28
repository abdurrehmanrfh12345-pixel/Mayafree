package defpackage;

import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;

/* renamed from: b60, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2984b60 implements Enumeration {
    public final Enumeration a;

    public C2984b60(C3234c60 c3234c60) {
        this.a = Collections.enumeration(c3234c60.a);
    }

    @Override // java.util.Enumeration
    public final boolean hasMoreElements() {
        return this.a.hasMoreElements();
    }

    @Override // java.util.Enumeration
    public final Object nextElement() {
        return new HashMap((Map) this.a.nextElement());
    }
}
