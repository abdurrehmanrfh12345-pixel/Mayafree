package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;

/* renamed from: Ex, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0510Ex {
    public HashSet a;

    /* JADX WARN: Type inference failed for: r0v0, types: [Ex, java.lang.Object] */
    public static C0510Ex a() {
        ?? obj = new Object();
        obj.a = new HashSet();
        obj.a.addAll(Arrays.asList(new AbstractC5853mY2[0]));
        return obj;
    }

    public final Object clone() {
        C0510Ex a = a();
        a.a.addAll(Collections.unmodifiableList(new ArrayList(this.a)));
        return a;
    }
}
