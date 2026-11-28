package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* renamed from: jV, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5087jV {
    public final Context a;
    public final String b;
    public final InterfaceC7368sc2 c;
    public final C0123Be0 d;
    public final List e;
    public final boolean f;
    public final int g;
    public final Executor h;
    public final boolean i;
    public final boolean j;
    public final Set k;
    public final List l;
    public final List m;

    public C5087jV(Context context, String str, InterfaceC7368sc2 interfaceC7368sc2, C0123Be0 c0123Be0, ArrayList arrayList, boolean z, int i, Executor executor, Executor executor2, boolean z2, boolean z3, LinkedHashSet linkedHashSet, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = context;
        this.b = str;
        this.c = interfaceC7368sc2;
        this.d = c0123Be0;
        this.e = arrayList;
        this.f = z;
        this.g = i;
        this.h = executor;
        this.i = z2;
        this.j = z3;
        this.k = linkedHashSet;
        this.l = arrayList2;
        this.m = arrayList3;
    }

    public final boolean a(int i, int i2) {
        if ((i > i2 && this.j) || !this.i) {
            return false;
        }
        Set set = this.k;
        return set == null || !set.contains(Integer.valueOf(i));
    }
}
